# Journal

## Phase 1

I used a final int constant to define the array capacity because the value should remain unchanged throughout the program. An array containing objects has null values in its unassigned slots. Accessing an assigned slot returns an object, while accessing an empty slot returns null. Trying to access a field or method through a null reference causes a NullPointerException.

## Phase 2

A double stores decimal values, while an int stores whole numbers. When casting a double to an int, the decimal portion is removed without rounding. Java requires explicit casting because this conversion can result in data loss. I used an explicit cast to convert the rune's energy level into a whole number.

## Phase 3

Both runes reflect the same change because they reference the same RuneCore object in memory. Changing the power source through one rune updates the shared object. A primitive variable stores a value directly, while a reference variable refers to an object in memory.
