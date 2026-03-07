
# The money example (part I) of Kent Becks' TDD book

## How to start


- Make sure jdk 11 or 17 is installed. Use sdkman.
- Make sure maven is installed. `sdk install mvn`. A version like 3.9.9 should work.
- You can also import the project into IntelliJ via File → New → Project from Existing Sources,
  selecting the root directory of the project and then using the Maven option.
- This is a standard maven project. Production code goes under `src/main` directory while tests under `src/test`.
- Some basic maven commands to help you get started:
    - `mvn clean` # removes all the build artifacts.
    - `mvn compile` # compiles code under `src/main`.
    - `mvn clean test` # compiles code under `src/main`, `src/test` and then runs tests.
    - `mvn package` # compiles code under `src/main`, runs tests and if that succeeds,
      packages all classes under `target` to a jar based on the project name.

## How to work

Start reading (I would start at the introduction just before Part I).
Before starting a new feature, check out a relevant branch. Add some todos in `TODOS.md`.
Test Driven Development goes like this: GREEN → RED → GREEN → REFACTOR.
In more detail,

1. Start at green. All tests pass. #GREEN
2. Write a failing test.
3. Run the test. See it fail, understands that fails as expected. #RED
4. Update code so that that unique test pass.
5. Run the test again. #GREEN
6. Refactor the code, if there's any duplication. #REFACTOR
7. Repeat. Cross out todo items, commit
8. When the feature is complete, merge the branch to master.

Finally, there's already set up a src and test structure, containing a broken test.
Tests should always exercise the public interface of the object under test.
For that reason, tests go under a different package (in this case under `unit.tests`) than production code.