# ICSI 409 - Option 2

## Language & Membership Module

Selected proof: the regular-language Pumping Lemma for

L = {0^n 1^n | n >= 0}

This language contains all strings with the same number of 0s and 1s, where every 0 comes before every 1. The empty string is included because n may be 0.

Examples in the language: `""`, `01`, `0011`, `000111`.

Examples not in the language: `0`, `001`, `0101`, `111000`.

## Files

- `Language.java`: defines the language and checks whether a string is a member.
- `LanguageTest.java`: runs 16 membership tests.

## Run

Open a terminal in this folder with Java installed:

```sh
javac Language.java LanguageTest.java
java Language
java LanguageTest
```

## How the group uses this module

The other modules can call:

```java
boolean belongs = Language.isMember("0011");
String description = Language.getDescription();
```

`isMember` returns `true` for a valid string and `false` otherwise. No objects need to be created because these methods are `static`.

## How the membership check works

1. Return false if the input is null.
2. Count all zeros at the start of the string.
3. Count all ones immediately after the zeros.
4. Return true only if the entire string was processed and the counts match.

The empty string is valid since it has zero zeros followed by zero ones. Strings such as `0101` are invalid because a zero appears after a one.


## Pumping Setup Module

Witness: w = 0^p 1^p. It is in L, has length 2p >= p, and its first p symbols are all 0s, so y contains only 0s.

Use `PumpingSetup.chosenString(p)` (p >= 1) and `PumpingSetup.isValidChosenString(w, p)`. Requires Java 11+.

```sh
javac Language.java PumpingSetup.java PumpingSetupTest.java
java PumpingSetup
java PumpingSetupTest
```

## Pumping Analysis Module

This module generates all valid decompositions of the string based on the Pumping Lemma conditions:

The module also constructs pumped strings using two pumping values:
Pumping down: (j = 0)
Pumping up: (j = 2)

Use `PumpingAnalysis.getDecompositionList(w, p)` to generate valid decompositions , `PumpingAnalysis.pumpedString(x, y, z, j)` to construct pumped strings, `PumpingAnalysis.pumpDown( list, w)` to pump down and `PumpingAnalysis.pumpUp( list, w)` to pump up. Requires Java 11+.

```sh
javac PumpingAnalysis.java PumpingSetup.java
java PumpingAnalysis
```


## Role 4: Contradiction, Integration & Validation

`Main.java` combines the language, pumping setup, and pumping analysis modules into one proof demonstration. It runs with p = 1, 3, and 7.

For each valid decomposition, Main pumps down with j = 0 and uses `Language.isMember()` to check the result. Since y contains k zeros, removing it leaves p-k zeros and p ones. The counts differ, so the pumped string is not in L.

Main prints each decomposition, the pumped string, its membership result, and why it fails. It then explains the general contradiction: every valid decomposition fails for j = 0, but the Pumping Lemma requires some valid decomposition to work for every j >= 0. Therefore, L is not regular.

### Run the complete program

With JDK 11 or newer, open a terminal in this folder:

```sh
javac Language.java PumpingSetup.java PumpingAnalysis.java Main.java
java Main
```

No input is required. To save the output:

```sh
java Main > proof-output.txt
```

### Validation results

| p | Valid decompositions checked | All pumped-down strings outside L |
| --- | --- | --- |
| 1 | 1 | Yes |
| 3 | 6 | Yes |
| 7 | 28 | Yes |

All 35 decompositions produced `In L: false`, and each case summary reported that all decompositions were rejected. The separate membership and setup tests also passed: 16/16 and 15/15, respectively.

The three example values demonstrate the implementation. The general argument for any p >= 1 provides the proof that L is not regular.
