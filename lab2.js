'use strict';

function pow(x, n) {
  if (!Number.isSafeInteger(n) || n < 1) {
    throw new RangeError('Степень должна быть натуральным числом.');
  }

  let result = x;
  for (let i = 1; i < n; i++) {
    result *= x;
  }
  return result;
}

function gcd(a, b) {
  while (b > 0) {
    const remainder = a % b;
    a = b;
    b = remainder;
  }
  return a;
}

function minDigit(x) {
  const base = typeof x === 'bigint' ? 10n : 10;
  let minimum = x % base;

  while (x >= base && minimum > 0) {
    x = (x - x % base) / base;
    const digit = x % base;
    if (digit < minimum) {
      minimum = digit;
    }
  }

  return minimum;
}

function fibb(n) {
  if (!Number.isInteger(n) || n < 0 || n > 1000) {
    throw new RangeError('Номер числа Фибоначчи должен быть целым от 0 до 1000.');
  }

  let current = 0n;
  let next = 1n;
  for (let i = 0; i < n; i++) {
    const sum = current + next;
    current = next;
    next = sum;
  }
  return current;
}

function pluralizeRecords(n) {
  const count = BigInt(n);
  const lastTwoDigits = count % 100n;
  const lastDigit = count % 10n;

  let wording = `было найдено ${count} записей`;
  if (lastTwoDigits < 11n || lastTwoDigits > 14n) {
    if (lastDigit === 1n) {
      wording = `была найдена ${count} запись`;
    } else if (lastDigit >= 2n && lastDigit <= 4n) {
      wording = `было найдено ${count} записи`;
    }
  }

  return `В результате выполнения запроса ${wording}`;
}

function getSortedArray(array, key) {
  const sorted = [];

  for (let i = 0; i < array.length; i++) {
    const item = array[i];
    const value = item[key];
    let position = i;

    while (position > 0) {
      const previous = sorted[position - 1][key];
      const comesAfter = typeof previous === typeof value
        ? previous > value
        : typeof previous === 'string';
      if (!comesAfter) {
        break;
      }
      sorted[position] = sorted[position - 1];
      position--;
    }

    sorted[position] = item;
  }

  return sorted;
}

const lowercase = 'абвгдеёжзийклмнопрстуфхцчшщъыьэюя';
const uppercase = 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ';

function cesar(str, shift, action) {
  if (action !== 'encode' && action !== 'decode') {
    throw new RangeError('Допустимые действия — encode и decode.');
  }
  if (!Number.isSafeInteger(shift)) {
    throw new RangeError('Сдвиг должен быть целым числом.');
  }

  const size = lowercase.length;
  const offset = ((action === 'encode' ? shift : -shift) % size + size) % size;
  let result = '';
  for (const character of str) {
    const alphabet = uppercase.includes(character) ? uppercase : lowercase;
    const index = alphabet.indexOf(character);
    result += index === -1 ? character : alphabet[(index + offset) % size];
  }
  return result;
}

// «эзтыхз фзъзъз» при сдвиге 8 расшифровывается как «хакуна матата».

class Calculator {
  add(a, b) {
    return a + b;
  }

  subtract(a, b) {
    return a - b;
  }

  multiply(a, b) {
    return a * b;
  }

  divide(a, b) {
    if (b === 0) {
      throw new RangeError('Деление на ноль.');
    }
    return a / b;
  }
}

function isPrime(n) {
  if (!Number.isSafeInteger(n) || n < 2) {
    return false;
  }

  for (let divisor = 2; divisor * divisor <= n; divisor++) {
    if (n % divisor === 0) {
      return false;
    }
  }
  return true;
}

if (require.main === module) {
  const people = [
    { name: 'Анна', age: 28 },
    { name: 'Борис', age: 19 },
    { name: 'Вера', age: 24 },
  ];

  console.log('Исходный массив', people);
  console.log('Массив после сортировки по возрасту', getSortedArray(people, 'age'));
}

module.exports = { pow, gcd, minDigit, fibb, pluralizeRecords, getSortedArray, cesar, Calculator, isPrime };
