# Step 3 (Auto-generated Tests + Mutation Coverage)

This project is configured to compare:

- Manual tests: `src/test/java/TestWeightHelper.java`
- Auto-generated tests: place them in `src/generated-test/java`

## 1) Generate tests automatically (Randoop example)

Compile the project first:

```bash
mvn -q -DskipTests test-compile
```

Download a Randoop standalone JAR (example version):

```bash
mkdir -p tools
curl -L -o tools/randoop-all-4.3.4.jar https://github.com/randoop/randoop/releases/download/v4.3.4/randoop-all-4.3.4.jar
```

Generate tests for `WeightHelper`:

```bash
java -classpath "tools/randoop-all-4.3.4.jar:target/classes" \
  randoop.main.Main gentests \
  --testclass=WeightHelper \
  --junit-output-dir=src/generated-test/java \
  --time-limit=20
```

Notes:

- Randoop often generates JUnit 4 tests. The `pom.xml` already includes JUnit 4 + JUnit Vintage so they can run.
- It may generate more than one file (e.g., regression + error tests).

## 2) Run manual tests only

```bash
mvn -q -Dtest=TestWeightHelper test
```

## 3) Run auto-generated tests only

Replace `RegressionTest*` with the actual generated class names if needed.

```bash
mvn -q '-Dtest=RegressionTest*,ErrorTest*' test
```

## 4) Mutation coverage with PIT (manual suite)

```bash
mvn -q '-Dpit.targetTests=TestWeightHelper' org.pitest:pitest-maven:mutationCoverage
```

Report output:

- HTML: `target/pit-reports/index.html`
- XML: `target/pit-reports/mutations.xml`

## 5) Mutation coverage with PIT (auto-generated suite)

Replace the target pattern with the generated test class names.

```bash
mvn -q '-Dpit.targetTests=RegressionTest*' org.pitest:pitest-maven:mutationCoverage
```

If Randoop generated multiple relevant classes:

```bash
mvn -q '-Dpit.targetTests=RegressionTest*,ErrorTest*' org.pitest:pitest-maven:mutationCoverage
```

## 6) Compare and write up

Suggested structure for your report:

- Readability:
  - Manual tests are organized by equivalence classes and boundaries.
  - Auto-generated tests may be harder to read (less semantic names, setup noise, edge-value focus).
- Mutation efficacy:
  - Record mutation score (%) for manual suite.
  - Record mutation score (%) for generated suite.
  - Mention surviving mutants and what behavior they reveal is untested.
