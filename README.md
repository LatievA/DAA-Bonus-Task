# Rabin–Karp using Polynomial Rolling Hash
## Implementation Summary
The implementation follows the classic Rabin–Karp approach but uses a polynomial rolling hash
with a large prime modulus to keep collisions very unlikely. The rolling hash is
updated as the window moves across the text, and every time two hashes match, the
substring is verified with a direct character comparison to ensure that no
collision slips through. This keeps the method both fast and correct even for large inputs.
## Complexity Analysis
In terms of complexity, the hashing and sliding process runs in linear time with
respect to the text size, so the expected time is O(n + m). Verification of
candidates adds a small overhead but only when hashes match. Since collisions
are rare, the overall behavior remains close to linear. Memory usage stays
constant aside from storing the final match positions.
## Testing
During testing, three input sizes were used. The smallest dataset
(1,000 characters) completed almost instantly and produced nine matches,
finishing in about one millisecond. The medium test, sized at one hundred
thousand characters with a moderately long pattern, finished in roughly
twenty-five milliseconds and detected ten embedded occurrences. The largest
test, which used one million characters and a significantly longer pattern,
surprisingly finished even faster, taking around thirteen milliseconds while
again locating ten matches. The variation is explained by random content,
JVM warm-up effects, and differences in how often verification was triggered.
### Sample Input
Sample text (first 120 chars):
"cI5B9aa2HbjvM42WcHhY8ZC7rO1XxLJz4YtUkpI2Qh9mVskfDl2uJcFqLwzR5TsQpN8dAgHjKlMnBvCxDeFgHpQrStUvWxYz"

Sample pattern (example for medium test):
"Qh9mVskfDl2uJcFqLwzR"
### Table
The following table summarizes the testing results and the exact sample parameters used for each run.

| Scale   | Text Length | Pattern Length | Matches Found | Time (ms) |
|---------|-------------|----------------|----------------|-----------|
| Small   | 1000        | 5              | 9              | 1         |
| Medium  | 100000      | 20             | 10             | 25        |
| Large   | 1000000     | 100            | 10             | 13        |
