// Arrow Functions Demonstration in TypeScript

// 1. Basic arrow function with single parameter
const greet = (name: string): string => {
  return `Hello, ${name}!`;
};

console.log(greet("Alice"));

// 2. Arrow function with multiple parameters
const add = (a: number, b: number): number => {
  return a + b;
};

console.log(add(5, 3));

// 3. Arrow function with implicit return (one-liner)
const multiply = (x: number, y: number): number => x * y;

console.log(multiply(4, 7));

// 4. Arrow function with no parameters
const getCurrentTime = (): string => new Date().toLocaleTimeString();

console.log(getCurrentTime());

// 5. Arrow function with array methods
const numbers = [1, 2, 3, 4, 5];

const doubled = numbers.map((num) => num * 2);
console.log("Doubled:", doubled);

const evens = numbers.filter((num) => num % 2 === 0);
console.log("Even numbers:", evens);

const sum = numbers.reduce((acc, num) => acc + num, 0);
console.log("Sum:", sum);

// 6. Arrow function with object parameter
interface User {
  id: number;
  name: string;
  email: string;
}

const displayUser = (user: User): void => {
  console.log(`User: ${user.name} (${user.email})`);
};

displayUser({ id: 1, name: "Bob", email: "bob@example.com" });

// 7. Arrow function with destructuring
const calculateArea = ({ width, height }: { width: number; height: number }): number => {
  return width * height;
};

console.log("Area:", calculateArea({ width: 10, height: 5 }));

// 8. Arrow function with generic type
const getFirst = <T,>(arr: T[]): T | undefined => arr[0];

console.log(getFirst([10, 20, 30]));
console.log(getFirst(["apple", "banana", "cherry"]));

// 9. Higher-order arrow function (returns another function)
const multiplier = (factor: number) => (value: number) => value * factor;

const double = multiplier(2);
const triple = multiplier(3);

console.log(double(5));
console.log(triple(5));

// 10. Arrow function with async/await
const fetchData = async (url: string): Promise<void> => {
  try {
    const response = await fetch(url);
    console.log("Response status:", response.status);
  } catch (error) {
    console.error("Error fetching:", error);
  }
};

// Uncomment to test: fetchData("https://api.example.com/data");
