
# Petri Lab: Grow Your First Colony

**Author:** Amina Yergalikyzy

## 1. Project Description

Petri Lab is a Java program that simulates the growth
of microorganisms in a Petri dish. Each microbe can
eat, consume energy, reproduce and die. The PetriDish
class stores microbes in an array and manages their
life cycle. The simulation demonstrates eight ticks,
including reproduction and death.

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile the project:

```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

The project can also be executed directly in IntelliJ IDEA.

## 3. Screenshots

### Microbe Division

Four new daughters were added during the first tick.

![Division](docs/screenshots/division.png)

### Microbe Death

Tiny died during the fourth tick because its energy
reached zero.

![Death](docs/screenshots/death.png)

### Final Results

After eight ticks, eight microbes remained alive.
Bob was the strongest microbe with 35 energy.
The average energy was 19.75.

![Final Results](docs/screenshots/final.png)

### Test Results

All 19 tests passed with zero failures.

![Tests](docs/screenshots/tests.png)

### UML Class Diagram

![UML](docs/classes.png)

## 4. Reflection

### Why are there no setters for species, energy and generation?

Species is final because it should not change after
construction. Energy is modified through eat(), live()
and divide() to maintain valid values between 0 and 100.
Generation is determined during reproduction.
External setters could break these rules.

### Why does tick() save before?

The variable before stores the number of microbes
present at the beginning of a tick. Although newborn
daughters cannot divide immediately, saving the original
count ensures that only existing microbes are processed.
It also prevents incorrect behavior if the reproduction
rules change in the future.

### Bug and Solution

During Git configuration, I accidentally combined
multiple commands without separators, which caused
pathspec errors. I solved this by separating commands
with semicolons and executing them correctly.

## 5. AI Usage

OpenAI ChatGPT was used to generate draft implementations
of Microbe.java, PetriDish.java, Main.java and
PetriTests.java, explain Java concepts, create the UML
diagram, assist with documentation and troubleshoot
Git commands.

The program was executed and tested in IntelliJ IDEA.
All 19 tests passed successfully.
