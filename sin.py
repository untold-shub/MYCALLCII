from sympy import symbols, sin, cos, expand_trig

# Define the symbols
x, y = symbols('x y')

# Define the trigonometric expression
expr = sin(x + y)

# Expand the expression
expanded_expr = expand_trig(expr)

# Display the result
print("Original Expression:", expr)
print("Expanded Expression:", expanded_expr)