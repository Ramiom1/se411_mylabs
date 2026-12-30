# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction:The line with "second" will fail, because the box holds a number, not text. I think it will fail at run time.
- What happened:The program printed "Name: Sara", then crashed at run time on line 12 with a ClassCastException, because an Integer cannot be cast to a String.

**Part 3.** What does the compiler say when `max` has no bound, and why?
The compiler says: That the method compareTo is undefined
It is right because T can be any type, and it can't be always compared

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`? 
- My prediction: Yes, because every Integer is a Number, so the list will be treated as numbers.

- After the experiment: Java refused. If it allowed the call, sum could add a Double like 3.14 to the list, but my list should only have Integers, so the list would be wrong.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?
