# ExpressionEvaluator

A lightweight, efficient library for evaluating mathematical expressions in code. Supports variables, custom functions, and a variety of operators.

## Features

- Parse and evaluate arithmetic expressions (e.g., `2 + 3 * (4 - x)`)
- Support for variables and constants
- Custom function support (e.g., `sin(x)`, `max(a, b)`)
- Operator precedence and parenthesis handling
- Clear error messages for invalid input

## Getting Started

### Installation

Clone the repository:

```bash
git clone https://github.com/itaischwarz/expressionevaluator.git
```

Or add the source files to your project.

### Usage

```python
from expressionevaluator import ExpressionEvaluator

evaluator = ExpressionEvaluator()
result = evaluator.evaluate("2 + 3 * (4 - 1)")
print(result) # Output: 11
```

#### With Variables

```python
variables = {'x': 5}
result = evaluator.evaluate("2 * x + 1", variables)
print(result) # Output: 11
```

#### With Custom Functions

```python
def square(x):
    return x * x

evaluator.add_function('square', square)
result = evaluator.evaluate("square(3) + 1")
print(result) # Output: 10
```

## Supported Operators

- Addition: `+`
- Subtraction: `-`
- Multiplication: `*`
- Division: `/`
- Exponentiation: `^`
- Parentheses: `( )`

## Error Handling

If an invalid expression or unknown variable is used, an exception with a clear message will be raised.

## Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss what you would like to change.

## License

MIT License

## Author

[itaischwarz](https://github.com/itaischwarz)
