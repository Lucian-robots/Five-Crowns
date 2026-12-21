# Five Crowns
I made it just for fun and bc my family always plays it
<img width="1235" height="423" alt="Screenshot 2026-12-21 at 5 07 09 PM" src="https://github.com/user-attachments/assets/19f29e72-2866-4c53-84b3-a0d1beb546b4" />


A Java version of the Five Crowns card game.

## Run on macOS

1. Download `FiveCrowns-macOS.zip` from the Releases section.
2. Unzip it.
3. Keep `FiveCrowns.app` and `Run-FiveCrowns.command` together.
4. Double-click `Run-FiveCrowns.command` to start the game.

The packaged app includes Java, so you don’t need to install it. If macOS blocks the launcher, right-click it, choose **Open**, then confirm.

## How to play

The goal is to finish the game with the **lowest total score**. A standard game has 11 rounds. Players get 3 cards in round one, then one additional card each round, up to 13 cards in the last round. Jokers are always wild; the rank matching the number of cards dealt is also wild for that round—for example, 3s are wild in the first round, and Kings in the last. <citation src="2"></citation>

On your turn, draw from the draw pile or take the top card of the discard pile, then discard one card. Try to arrange your hand into:

- **Books:** three or more cards of the same rank.
- **Runs:** three or more consecutive cards of the same suit.

When a player goes out, each other player gets one final turn. Players score the cards left unused in their hands; after all 11 rounds, the lowest total score wins. <citation src="2"></citation>

Follow the prompts shown by the program to play.

## Source files

The Java source files are in `src/`:

- `driver.java` — application entry point
- `cards.java` — card class
