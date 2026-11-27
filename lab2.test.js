'use strict';

const assert = require('node:assert/strict');
const { describe, test } = require('node:test');
const { pow, gcd, minDigit, fibb, pluralizeRecords, getSortedArray, cesar, Calculator, isPrime } = require('./lab2');

describe('pow', () => {
  for (const [x, n, expected] of [
    [2, 1, 2], [2, 10, 1024], [0, 5, 0], [1, 100, 1],
    [-2, 3, -8], [-2, 4, 16], [0.5, 3, 0.125], [2n, 60, 1152921504606846976n],
  ]) {
    test(`pow(${x}, ${n}) возвращает ${expected}`, () => {
      assert.equal(pow(x, n), expected);
    });
  }

  for (const n of [0, -1, 1.5, Infinity, NaN, '2']) {
    test(`отклоняет степень ${n} (тип ${typeof n})`, () => {
      assert.throws(() => pow(2, n), RangeError);
    });
  }
});

describe('gcd', () => {
  for (const [a, b, expected] of [
    [48, 18, 6], [18, 48, 6], [7, 13, 1], [12, 36, 12], [10, 10, 10],
    [0, 9, 9], [9, 0, 9], [0, 0, 0], [12000000000000000000n, 18000000000000000000n, 6000000000000000000n],
  ]) {
    test(`gcd(${a}, ${b}) возвращает ${expected}`, () => {
      assert.equal(gcd(a, b), expected);
    });
  }
});

describe('minDigit', () => {
  for (const [value, expected] of [
    [0, 0], [7, 7], [11111, 1], [9876, 6], [1689, 1], [96489, 4],
    [506, 0], [50, 0], [Number.MAX_SAFE_INTEGER, 0], [456789012345678901234567890n, 0n],
  ]) {
    test(`minDigit(${value}) возвращает ${expected}`, () => {
      assert.equal(minDigit(value), expected);
    });
  }
});

describe('fibb', () => {
  const thousandth = BigInt(
    '434665576869374564356885276750406258025646605173717804024817290895365554' +
    '179490518904038798400792551692959225930803226347752096896232398733224711' +
    '61642996440906533187938298969649928516003704476137795166849228875',
  );

  for (const [n, expected] of [
    [0, 0n], [1, 1n], [2, 1n], [3, 2n], [10, 55n], [79, 14472334024676221n], [1000, thousandth],
  ]) {
    test(`возвращает точное значение F(${n})`, () => {
      assert.equal(fibb(n), expected);
    });
  }

  for (const n of [-1, 1001, 1.5, Infinity]) {
    test(`отклоняет номер ${n}`, () => {
      assert.throws(() => fibb(n), RangeError);
    });
  }
});

describe('pluralizeRecords', () => {
  for (const [numbers, verb, noun] of [
    [[1, 21, 101, 100000000000000000001n], 'была найдена', 'запись'],
    [[2, 3, 4, 22, 23, 24, 104], 'было найдено', 'записи'],
    [[0, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 19, 20, 25, 100, 111, 112, 113, 114], 'было найдено', 'записей'],
  ]) {
    for (const n of numbers) {
      test(`согласует слова для количества ${n}`, () => {
        assert.equal(pluralizeRecords(n), `В результате выполнения запроса ${verb} ${n} ${noun}`);
      });
    }
  }
});

describe('getSortedArray', () => {
  for (const [name, values, expectedOrder] of [
    ['пустой массив', [], []],
    ['один элемент', [2], [0]],
    ['числа по возрастанию с дубликатами', [-2, 3.5, 3.5, 10], [0, 1, 2, 3]],
    ['числа по убыванию', [10, 0, -2], [2, 1, 0]],
    ['дубликаты в разных частях массива', [4, 2, 4, 1, 2], [3, 1, 4, 0, 2]],
    ['строки в лексикографическом порядке', ['Вера', 'Анна', 'Борис', 'Анна'], [1, 3, 2, 0]],
    ['числа перед строками', ['10', 2, '2', 10], [1, 3, 0, 2]],
  ]) {
    test(`сортирует ${name} и сохраняет исходный порядок входного массива`, () => {
      const original = values.map((score, id) => Object.freeze({ id, score }));
      const input = Object.freeze([...original]);
      const sorted = getSortedArray(input, 'score');

      assert.notEqual(sorted, input);
      assert.deepEqual(sorted, expectedOrder.map(index => original[index]));
      assert.deepEqual(input, original);
    });
  }

  test('учитывает переданный ключ', () => {
    const anna = { name: 'Анна', age: 28 };
    const boris = { name: 'Борис', age: 19 };
    const input = [boris, anna];

    assert.deepEqual(getSortedArray(input, 'name'), [anna, boris]);
    assert.deepEqual(getSortedArray(input, 'age'), [boris, anna]);
  });
});

describe('cesar', () => {
  for (const [plain, shift, encoded] of [
    ['', 8, ''],
    ['хакуна матата', 8, 'эзтыхз фзъзъз'],
    ['Ёж, Я! Hello 42 🚀', 1, 'Жз, А! Hello 42 🚀'],
    ['Ее', 1, 'Ёё'],
    ['Аа', -1, 'Яя'],
    ['Аа', -34, 'Яя'],
    ['Аа', 34, 'Бб'],
    ['Привет!', 0, 'Привет!'],
    ['Привет!', 33, 'Привет!'],
    ['Hello 42 🚀', 8, 'Hello 42 🚀'],
  ]) {
    test(`шифрует и расшифровывает ${JSON.stringify(plain)} со сдвигом ${shift}`, () => {
      assert.equal(cesar(plain, shift, 'encode'), encoded);
      assert.equal(cesar(encoded, shift, 'decode'), plain);
    });
  }

  test('отклоняет неизвестное действие', () => {
    assert.throws(() => cesar('текст', 1, 'encrypt'), RangeError);
  });

  test('отклоняет дробный сдвиг', () => {
    assert.throws(() => cesar('текст', 1.5, 'encode'), RangeError);
  });
});

describe('Calculator', () => {
  const calculator = new Calculator();

  for (const [method, cases] of [
    ['add', [[2, 3, 5], [-2, 3, 1], [0, 3, 3], [0.5, 1.25, 1.75]]],
    ['subtract', [[7, 3, 4], [2, 5, -3], [2, -5, 7], [0, 0, 0]]],
    ['multiply', [[2, 3, 6], [-2, 3, -6], [-2, -3, 6], [0, 5, 0], [0.5, 4, 2]]],
    ['divide', [[12, 3, 4], [-12, 3, -4], [1, 4, 0.25], [0, 3, 0]]],
  ]) {
    for (const [a, b, expected] of cases) {
      test(`${method}(${a}, ${b}) возвращает ${expected}`, () => {
        assert.equal(calculator[method](a, b), expected);
      });
    }
  }

  for (const [a, b] of [[1, 0], [0, 0], [1, -0]]) {
    test(`divide(${a}, ${Object.is(b, -0) ? '-0' : b}) выбрасывает ошибку`, () => {
      assert.throws(() => calculator.divide(a, b), RangeError);
    });
  }
});

describe('isPrime', () => {
  for (const [value, expected] of [
    [-7, false], [0, false], [1, false], [2, true], [3, true], [4, false],
    [9, false], [21, false], [25, false], [49, false], [97, true],
    [997, true], [2.5, false], [Infinity, false], [NaN, false], ['7', false],
  ]) {
    test(`isPrime(${value}, тип ${typeof value}) возвращает ${expected}`, () => {
      assert.equal(isPrime(value), expected);
    });
  }
});
