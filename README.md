# java-dsl-scene-renderer
Advanced Programming Languages Project 1 - UMGC

## How it Works:

1. Lexing -> Converts characters into tokens
2. Parsing -> Validates grammar and constructs scene/shape objects
3. Rendering -> Instantiates AWT components and calls draw(Graphics) on each shape.

## Implementations:

1. Extended lexer to recognize STRING tokens for TEXT implementation
2. Added polygon subclass files (PARALLELOGRAM, REGULAR_POLYGON, ISOSCELES)
3. Updated tokens for Parser
4. Modified Parser to handle newly added subclass shapes