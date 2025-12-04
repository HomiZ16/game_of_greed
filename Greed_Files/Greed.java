import java.util.*;

public class Greed {
    private static Player player;
    private static List<Scenario> scenarios;
    private static final Scanner sc = new Scanner(System.in);
    private static int currentScenarioIndex = 0;
    private static final int MAX_SCENARIOS = 6;
    private static final Random random = new Random();
    public static final String CURRENCY = "$"; // Dollar sign

    public static void main(String[] args) {
        try (sc) {
            Typewriter.clearScreen();
            showGameIntro();
            
            // Ask if user wants typing effects
            Typewriter.type("Enable typing animation? (y/n, default y): ", Typewriter.Speed.FAST);
            String enableEffects = sc.nextLine().toLowerCase();
            Typewriter.setEffectsEnabled(!enableEffects.equals("n"));
            
            if (Typewriter.isEffectsEnabled()) {
                Typewriter.print("Typing animation ENABLED");
            } else {
                System.out.println("Typing animation DISABLED");
            }
            
            Typewriter.dramaticPause();
            initializeGame();
            
            boolean playing = true;
            while (playing && currentScenarioIndex < MAX_SCENARIOS) {
                showStats();
                playing = showMainMenu();
            }
            
            endGameSummary();
        }
    }
    
    private static void showGameIntro() {
        Typewriter.printSeparator("=", 50);
        Typewriter.print("GAME OF GREED", Typewriter.Speed.SLOW, Typewriter.Style.DRAMATIC);
        Typewriter.printSeparator("=", 50);
        Typewriter.dramaticPause();
        
        Typewriter.print("Welcome to the Game of Greed!");
        Typewriter.dramaticPause();
        
        Typewriter.print("Where your decisions will shape who you become.");
        Typewriter.dramaticPause();
        
        Typewriter.print("Will greed consume you?");
        Typewriter.print("Or will morality guide your path?");
        Typewriter.mediumPause();
        
        Typewriter.print("\nIn this game, your choices matter.");
        Typewriter.print("Face " + MAX_SCENARIOS + " life-changing scenarios.");
        Typewriter.print("Choose wisely...");
        Typewriter.dramaticPause();
    }

    private static void initializeGame() {
        player = new Player();
        scenarios = new ArrayList<>();
        
        Typewriter.print("\nLoading scenarios");
        Typewriter.loadingDots(3, 300);

        // Load embedded scenarios (no file needed!)
        createEmbeddedScenarios();
        
        // Shuffle scenarios for replayability
        Collections.shuffle(scenarios, random);
        
        Typewriter.print("Loaded " + scenarios.size() + " scenarios.");
        Typewriter.print("You will play " + Math.min(MAX_SCENARIOS, scenarios.size()) + " of them.");
        Typewriter.mediumPause();
        Typewriter.clearScreen();
    }

    private static void createEmbeddedScenarios() {
        Typewriter.print("Creating scenarios from embedded data...");
        
List<Choice> choices1 = Arrays.asList(
    new Choice("Pretend you forgot your wallet and keep the money.", 20, -10, 500, "You saved a lot of money but lost some trust."),
    new Choice("You jokingly pass the treat to someone else, saving face and some money.", 10, -10, 100, "You avoided the full cost but annoyed your friend."),
    new Choice("You treat everyone to merienda.", 0, 20, -300, "They appreciate your generosity.")
);
scenarios.add(new JSONScenario("Libre Ko Na ’To (Treating the Group)", 
    "You're with friends after class and the group decides to get merienda. Everyone looks at you expectantly—it’s your turn to treat.", 
    choices1));

List<Choice> choices2 = Arrays.asList(
    new Choice("You act like you'll pay next time, but sneak away.", 20, -10, 300, "You saved money but damaged your reputation."),
    new Choice("You insist on sharing the fare.", 10, 10, -100, "You earned respect and a discount next time."),
    new Choice("You thank them and ride for free.", 0, 50, 0, "The driver respects your honesty.")
);
scenarios.add(new JSONScenario("Sabay Ka Na! (Free Ride Offer)", 
    "A friendly tricycle driver offers you a free ride home. No one else is around to see.", 
    choices2));

List<Choice> choices3 = Arrays.asList(
    new Choice("You pretend you didn’t see the message.", 20, -10, 0, "You saved ₱10 but strained your relationship."),
    new Choice("You give load but ask for ₱15 back later.", 10, -10, 5, "They agree reluctantly, feeling pressured."),
    new Choice("You share your load.", 0, 20, -10, "Your friend repays you with trust.")
);
scenarios.add(new JSONScenario("Load Borrowing (Utang Load)", 
    "Your cousin texts you: 'Pahiram load, ₱10 lang. Bayad bukas.' You have enough balance.", 
    choices3));

List<Choice> choices4 = Arrays.asList(
    new Choice("You stash the treats in your room and enjoy them alone.", 20, -10, 30, "You enjoyed the snacks alone but family noticed."),
    new Choice("You give out some but keep the chocolates for yourself.", 10, -10, 10, "You shared partially but kept the best part."),
    new Choice("You divide the pasalubong equally.", 0, 20, -20, "Your family trusts you more.")
);
scenarios.add(new JSONScenario("May Pasalubong!", 
    "Your Tita arrives with a box of snacks from abroad. She leaves it in the kitchen for everyone.", 
    choices4));

List<Choice> choices5 = Arrays.asList(
    new Choice("You slip away with extra money.", 20, -10, 50, "The vendor remembers your face."),
    new Choice("You haggle hard and save some cash.", 10, -10, 25, "You annoyed the vendor slightly."),
    new Choice("You pay honestly.", 0, 20, 0, "The vendor smiles and gives you extra sukli next time.")
);
scenarios.add(new JSONScenario("Palengke Bargain", 
    "At the wet market, the vendor is distracted. You could easily underpay for the vegetables.", 
    choices5));

List<Choice> choices6 = Arrays.asList(
    new Choice("You act clueless and keep the extra.", 20, -10, 20, "The driver eyes you suspiciously."),
    new Choice("You pay with ₱100, making the driver give change.", 10, 10, -10, "Slightly annoying other passengers."),
    new Choice("You give exact fare.", 0, 20, 0, "The driver nods in respect.")
);
scenarios.add(new JSONScenario("Jeepney 'Barya Lang Po Sa Umaga'", 
    "The jeepney driver calls out, 'Exact fare please.' You have coins, but also a larger bill.", 
    choices6));

List<Choice> choices7 = Arrays.asList(
    new Choice("You pretend you're busy.", 20, -10, 0, "They don't ask for help again."),
    new Choice("You assist but hint you'll need something in return.", 10, -10, 0, "They help but feel obligated."),
    new Choice("You help gladly.", 0, 20, 0, "They remember your kindness and help you later.")
);
scenarios.add(new JSONScenario("Neighbor Favor (Utang Na Loob Moment)", 
    "Your kapitbahay asks you to watch their house for five minutes while they run an errand.", 
    choices7));

List<Choice> choices8 = Arrays.asList(
    new Choice("You slack off and let others do the work.", 20, -10, 40, "The group notices and excludes you later."),
    new Choice("You submit something basic, barely passing.", 10, -10, 20, "You earned a small share but little respect."),
    new Choice("You do your part properly.", 0, 20, 0, "Your group succeeds and everyone rewards your effort.")
);
scenarios.add(new JSONScenario("Group Project", 
    "Your groupmate messages you the night before the deadline: 'Did you finish your part?' You haven't started.", 
    choices8));

List<Choice> choices9 = Arrays.asList(
    new Choice("You quietly claim the whole serving.", 20, -10, 30, "Others notice your greed."),
    new Choice("You take a portion discreetly.", 10, -10, 20, "You took more than your share."),
    new Choice("You offer some to others.", 0, 20, 10, "They appreciate your gesture.")
);
scenarios.add(new JSONScenario("May Extra Rice Pa?", 
    "At the carinderia, you notice an extra serving of rice left on the counter. No one else seems to see it.", 
    choices9));

List<Choice> choices10 = Arrays.asList(
    new Choice("You keep the imported sweets in your bag.", 20, -10, 60, "You enjoy them secretly."),
    new Choice("You give out most items but sneak a few chocolates.", 10, -10, 30, "You shared but kept the best."),
    new Choice("You distribute fairly to everyone.", 0, 20, 0, "Your family praises your fairness.")
);
scenarios.add(new JSONScenario("Balikbayan Box Distribution", 
    "Your Tito from abroad sends a box full of goodies. You're the one unpacking it.", 
    choices10));

List<Choice> choices11 = Arrays.asList(
    new Choice("You pretend not to see their struggle.", 20, -10, 0, "They remember your indifference."),
    new Choice("You assist but take a small item as 'payment'.", 10, -10, 10, "They accept help but feel used."),
    new Choice("You help willingly.", 0, 20, -20, "The barangay rewards your kindness later.")
);
scenarios.add(new JSONScenario("Tulong Para Sa Kapitbahay (Community Help)", 
    "Your neighbor's house is flooded after heavy rain. They're moving belongings to higher ground.", 
    choices11));

List<Choice> choices12 = Arrays.asList(
    new Choice("You stash the expensive item.", 20, -10, 100, "Weeks later, a delivery fee issue arises."),
    new Choice("You return it but hint for a discount.", 10, -10, 30, "The seller gives you a small reward."),
    new Choice("You report the mistake.", 0, 20, 0, "The seller rewards your honesty.")
);
scenarios.add(new JSONScenario("Wrong Shopee/Lazada Delivery", 
    "A delivery rider hands you a package with a high-end gadget inside—addressed to your neighbor.", 
    choices12));

List<Choice> choices13 = Arrays.asList(
    new Choice("You quickly claim the extra water.", 20, -10, 25, "Others look disappointed."),
    new Choice("You fill your bottle mostly.", 10, -10, 15, "You left just a bit for others."),
    new Choice("You offer some to others waiting.", 0, 20, 0, "They thank you warmly.")
);
scenarios.add(new JSONScenario("Libre Tubig Sa Refill Station", 
    "The water refill station attendant gives you extra cold water by mistake. Others are waiting behind you.", 
    choices13));

List<Choice> choices14 = Arrays.asList(
    new Choice("You return with items but pocket the sukli.", 20, -10, 15, "You kept the change secretly."),
    new Choice("You agree but ask for a small extra.", 10, -10, 5, "They pay reluctantly."),
    new Choice("You do the favor.", 0, 20, -10, "They tip you later out of gratitude.")
);
scenarios.add(new JSONScenario("Pabili Po Ng Yosi / Softdrinks", 
    "Your elderly neighbor asks you to buy something from the sari-sari store and hands you money.", 
    choices14));

List<Choice> choices15 = Arrays.asList(
    new Choice("You take an extra ticket from the box.", 20, -10, 40, "Later, you're caught on camera."),
    new Choice("You secretly exchange for a better prize.", 10, -10, 20, "You got a better chance."),
    new Choice("You donate to someone in need.", 0, 20, 0, "The barangay honors your generosity.")
);
scenarios.add(new JSONScenario("Barangay Raffle", 
    "Your barangay is holding a raffle. You notice an extra ticket left unattended on the table.", 
    choices15));

List<Choice> choices16 = Arrays.asList(
    new Choice("You finish everything alone.", 20, -10, 35, "Your siblings are upset."),
    new Choice("You give some but save the nicest suman.", 10, -10, 15, "You enjoyed the best piece."),
    new Choice("You divide the kakanin fairly.", 0, 20, 0, "Your lola smiles proudly.")
);
scenarios.add(new JSONScenario("Suman at Kakanin from Lola", 
    "Your lola hands you a plate of freshly made kakanin to share with your brothers and sisters.", 
    choices16));

List<Choice> choices17 = Arrays.asList(
    new Choice("You laugh it off and say no.", 20, -10, 0, "They remember your attitude."),
    new Choice("You do it but ask them to cover full cost plus extra.", 10, -10, 10, "They pay reluctantly."),
    new Choice("You pay a little extra for them.", 0, 20, -5, "They return the favor later.")
);
scenarios.add(new JSONScenario("Photocopy Mo Na Rin Ako", 
    "Your classmate forgot to photocopy notes and asks you to add theirs to your order.", 
    choices17));

List<Choice> choices18 = Arrays.asList(
    new Choice("You take the clothes inside.", 20, -10, 35, "Later, they ask around the neighborhood."),
    new Choice("You return it but ask for help later.", 10, -10, 0, "They owe you a favor."),
    new Choice("You hand back the fallen laundry.", 0, 20, 0, "Your neighbor thanks you.")
);
scenarios.add(new JSONScenario("Sabit or Hanger Incident", 
    "Your neighbor's newly washed shirt falls from their sampayan into your yard.", 
    choices18));

List<Choice> choices19 = Arrays.asList(
    new Choice("You pocket the money.", 20, -10, 50, "Later, they review CCTV and track you down."),
    new Choice("You return ₱25 and keep the rest.", 10, -10, 25, "You claimed that was all you got."),
    new Choice("You give back the ₱50.", 0, 20, 0, "The cashier is relieved and thanks you.")
);
scenarios.add(new JSONScenario("Wrong Change at Mercury/SM", 
    "The cashier accidentally gives you ₱50 extra in your change at the supermarket.", 
    choices19));

List<Choice> choices20 = Arrays.asList(
    new Choice("You take it without a word.", 20, -10, 10, "The vendor later realizes the mistake."),
    new Choice("You point out the error and ask to pay half.", 10, -10, 5, "You negotiated a deal."),
    new Choice("You pay extra for the bigger buko.", 0, 20, -10, "The vendor appreciates your honesty.")
);
scenarios.add(new JSONScenario("Coconutter (Buko Vendor) Mistake", 
    "The buko vendor hands you a larger coconut than what you paid for. They haven't noticed yet.", 
    choices20));

List<Choice> choices21 = Arrays.asList(
    new Choice("You say no and push ahead.", 20, -10, 20, "Others in line side-eye you."),
    new Choice("You allow it but ask to swap later.", 10, -10, 0, "They agree to return the favor."),
    new Choice("You smile and let them pass.", 0, 20, 0, "They thank you sincerely.")
);
scenarios.add(new JSONScenario("Can I Go Ahead? Queue Dilemma", 
    "Someone with just one item asks to cut in front of you in a long Jollibee line.", 
    choices21));

List<Choice> choices22 = Arrays.asList(
    new Choice("You walk away with the sweeter taho.", 20, -10, 15, "Later, the vendor recognizes you."),
    new Choice("You tell them but ask for double next time.", 10, -10, 0, "They laugh and agree."),
    new Choice("You point out the extra arnibal.", 0, 20, 0, "They thank you and give you extra next time.")
);
scenarios.add(new JSONScenario("Taho Vendor Situation", 
    "The taho vendor accidentally pours extra arnibal into your cup. They're busy with other customers.", 
    choices22));

List<Choice> choices23 = Arrays.asList(
    new Choice("You take the cash inside.", 20, -10, 200, "Later, guilt and karma catch up."),
    new Choice("You return wallet but keep some cash.", 10, -10, 100, "You took a reward for yourself."),
    new Choice("You track down the owner.", 0, 20, 50, "They reward you with cash and gratitude.")
);
scenarios.add(new JSONScenario("Lost Wallet on the Street", 
    "You find a wallet on the sidewalk. It contains ₱500 and an ID.", 
    choices23));

List<Choice> choices24 = Arrays.asList(
    new Choice("You unplug appliances and blame others.", 20, -10, 0, "Your housemates distrust you."),
    new Choice("You pay but make passive-aggressive comments.", 10, -10, -30, "You paid but annoyed everyone."),
    new Choice("You pay your fair amount.", 0, 20, -40, "Your housemates trust you more.")
);
scenarios.add(new JSONScenario("Electricity Bill Sharing", 
    "It's time to split the monthly electricity bill in your boarding house. Your usage was higher this month.", 
    choices24));

List<Choice> choices25 = Arrays.asList(
    new Choice("You show up empty-handed and eat anyway.", 20, -10, 0, "People notice your lack of contribution."),
    new Choice("You drop ₱5 into the box.", 10, -10, -5, "Barely noticeable contribution."),
    new Choice("You donate ₱20 willingly.", 0, 20, -20, "At the fiesta, you're treated like family.")
);
scenarios.add(new JSONScenario("Fiesta Preparations", 
    "Your barangay is preparing for the annual fiesta. They're collecting voluntary contributions.", 
    choices25));

List<Choice> choices26 = Arrays.asList(
    new Choice("You say you're out.", 20, -10, 0, "They notice your bottle is half-full."),
    new Choice("You agree but ask to borrow their hair gel.", 10, -10, 0, "They agree reluctantly."),
    new Choice("You lend your shampoo gladly.", 0, 20, 0, "Your cousin returns it with a small gift.")
);
scenarios.add(new JSONScenario("Pahiram ng Baby Powder / Shampoo", 
    "Your cousin runs out of shampoo and asks to borrow yours.", 
    choices26));

List<Choice> choices27 = Arrays.asList(
    new Choice("You keep the bag.", 20, -10, 120, "Later, you're fined for possession."),
    new Choice("You peek inside, take cash, then turn it in.", 10, -10, 80, "You took a finder's fee."),
    new Choice("You hand the bag to an MRT guard.", 0, 20, 50, "The owner later rewards you.")
);
scenarios.add(new JSONScenario("MRT/LRT Lost & Found", 
    "You see an unattended bag on the train seat as you're about to get off.", 
    choices27));

List<Choice> choices28 = Arrays.asList(
    new Choice("You show up empty-handed and eat the most.", 20, -10, 0, "Coworkers notice your freeloading."),
    new Choice("You bring a small pack of crackers.", 10, -10, -5, "Barely enough to share."),
    new Choice("You contribute food.", 0, 20, -20, "Your coworkers appreciate your effort.")
);
scenarios.add(new JSONScenario("Office Potluck", 
    "Your team is having a potluck lunch. Everyone is expected to bring something.", 
    choices28));

List<Choice> choices29 = Arrays.asList(
    new Choice("You walk past.", 20, -10, 0, "You feel a pang of guilt later."),
    new Choice("You help but ask neighbors to donate.", 10, 10, -10, "You started a small fundraiser."),
    new Choice("You take it to a vet.", 0, 20, -20, "Good karma follows you.")
);
scenarios.add(new JSONScenario("Stray Dog Rescue", 
    "You see an injured stray dog limping near your street. It looks up at you helplessly.", 
    choices29));

List<Choice> choices30 = Arrays.asList(
    new Choice("You say you have homework and avoid it.", 20, -10, 0, "They do it annoyed."),
    new Choice("You take it out but grumble loudly.", 10, -10, 0, "You complained but did it."),
    new Choice("You do the chore without complaint.", 0, 20, 0, "Your family trusts you more.")
);
scenarios.add(new JSONScenario("Tapon Mo Naman Yung Basura", 
    "Your mom asks you to take out the overflowing trash before dinner.", 
    choices30));
    }
    public static void showStats() {
        Typewriter.print("\n--- CURRENT STATS ---");
        Typewriter.print("Greed:      " + player.getGreed());
        Typewriter.print("Morality:   " + player.getMorality());
        Typewriter.print("Money:      " + CURRENCY + String.format("%,d", player.getMoney()));
        Typewriter.print("Scenarios:  " + currentScenarioIndex + "/" + MAX_SCENARIOS);
        Typewriter.print("---------------------\n");
        Typewriter.shortPause();
    }

    public static boolean showMainMenu() {
        Typewriter.print("What would you like to do?");
        Typewriter.print("1. Begin Next Scenario");
        Typewriter.print("2. View Stats Only");
        Typewriter.print("3. Quit Game");
        Typewriter.type("Enter choice: ");

        int choice = getIntInput();

        switch (choice) {
            case 1 -> playNextScenario();
            case 2 -> {
                showStats();
                return true;
            }
            case 3 -> {
                Typewriter.type("\nAre you sure you want to quit? (y/n): ");
                String confirm = sc.nextLine().toLowerCase();
                if (confirm.equals("y")) {
                    Typewriter.print("Game saved. Farewell.");
                    return false;
                }
                return true;
            }
            default -> Typewriter.print("Invalid choice.");
        }
        
        return currentScenarioIndex < MAX_SCENARIOS;
    }

    private static void playNextScenario() {
        if (currentScenarioIndex < MAX_SCENARIOS) {
            if (currentScenarioIndex < scenarios.size()) {
                Typewriter.clearScreen();
                
                Typewriter.print("\n[ SCENARIO " + (currentScenarioIndex + 1) + " / " + MAX_SCENARIOS + " ]");
                Typewriter.dramaticPause();
                
                Scenario currentScenario = scenarios.get(currentScenarioIndex);
                currentScenario.play(player);
                currentScenarioIndex++;
                
                if (currentScenarioIndex < MAX_SCENARIOS) {
                    Typewriter.print("\nPress Enter to continue to next scenario...");
                    sc.nextLine();
                    Typewriter.clearScreen();
                }
            } else {
                Typewriter.print("No more scenarios available!");
            }
        } else {
            Typewriter.print("You have completed all " + MAX_SCENARIOS + " scenarios!");
        }
    }

    public static int getIntInput() {
        while (!sc.hasNextInt()) {
            Typewriter.type("Invalid input. Enter a number: ");
            sc.next();
        }
        int input = sc.nextInt();
        sc.nextLine();
        return input;
    }

    public static void endGameSummary() {
        Typewriter.clearScreen();
        Typewriter.printSeparator("=", 60);
        Typewriter.print("GAME OVER - FINAL RESULTS", Typewriter.Speed.SLOW, Typewriter.Style.DRAMATIC);
        Typewriter.printSeparator("=", 60);
        Typewriter.dramaticPause();
        
        Typewriter.print("Scenarios Completed: " + currentScenarioIndex + "/" + MAX_SCENARIOS);
        Typewriter.mediumPause();
        
        Typewriter.print("Final Greed:      " + player.getGreed());
        Typewriter.print("Final Morality:   " + player.getMorality());
        Typewriter.print("Final Wealth:     " + CURRENCY + String.format("%,d", player.getMoney()));
        Typewriter.mediumPause();
        
        int greed = player.getGreed();
        int morality = player.getMorality();
        
        
        /*
        Typewriter.print("\nYour Moral Alignment:");
        Typewriter.shortPause();
        
        if (difference > 20) {
            Typewriter.print("Pure Greed");
        } else if (difference > 10) {
            Typewriter.print("Mostly Greedy");
        } else if (difference > 5) {
            Typewriter.print("Slightly Greedy");
        } else if (difference < -20) {
            Typewriter.print("Pure Morality");
        } else if (difference < -10) {
            Typewriter.print("Mostly Moral");
        } else if (difference < -5) {
            Typewriter.print("Slightly Moral");
        } else {
            Typewriter.print("Perfect Balance");
        }
         */
        
        Typewriter.dramaticPause();
        
        String ending = player.getEnding();
        Typewriter.print("\n" + "=".repeat(40));
        Typewriter.print("YOUR DESTINY");
        Typewriter.print("=".repeat(40));
        Typewriter.dramaticPause();
        
        Typewriter.print(ending);
        Typewriter.dramaticPause();
        
        int money = player.getMoney();
        String wealthMsg = "";
        if (money > 1000000) {
            wealthMsg = "MILLIONAIRE - Legendary wealth achieved!";
        } else if (money > 500000) {
            wealthMsg = "ELITE - Among the wealthiest 1%";
        } else if (money > 100000) {
            wealthMsg = "COMFORTABLE - Financial security assured";
        } else if (money > 0) {
            wealthMsg = "STABLE - Modest but growing wealth";
        } else if (money == 0) {
            wealthMsg = "BREAK EVEN - Ended where you began";
        } else {
            wealthMsg = "IN DEBT - Owing " + CURRENCY + String.format("%,d", -money);
        }
        
        Typewriter.print("\n" + "=".repeat(40));
        Typewriter.print("WEALTH EVALUATION");
        Typewriter.print("=".repeat(40));
        Typewriter.print(wealthMsg);
        Typewriter.dramaticPause();
        
        Typewriter.print("\n" + "=".repeat(60));
        Typewriter.print("Thank you for playing GAME OF GREED");
        Typewriter.print("May your choices shape a better tomorrow.");
        Typewriter.print("=".repeat(60));
    }
}

class Choice {
    String text;
    int greed;
    int morality;
    int money;
    String outcome;
    
    public Choice(String text, int greed, int morality, int money, String outcome) {
        this.text = text;
        this.greed = greed;
        this.morality = morality;
        this.money = money;
        this.outcome = outcome;
    }
}

abstract class Scenario {
    protected String title;
    protected String description;
    protected List<String> choices;
    
    public Scenario(String title, String description) {
        this.title = title;
        this.description = description;
        this.choices = new ArrayList<>();
    }
    
    public abstract void play(Player player);
    
    protected void displayScenario() {
        Typewriter.printSeparator("=", 50);
        Typewriter.print(title.toUpperCase(), Typewriter.Speed.SLOW, Typewriter.Style.DRAMATIC);
        Typewriter.printSeparator("=", 50);
        Typewriter.mediumPause();
        
        Typewriter.print(description);
        Typewriter.mediumPause();
        
        Typewriter.print("\nWhat do you do?");
        Typewriter.mediumPause();
        
        for (int i = 0; i < choices.size(); i++) {
            Typewriter.print("\n" + (i + 1) + ". " + choices.get(i));
        }
        
        Typewriter.type("\n\nEnter your choice (1-" + choices.size() + "): ");
    }
}

class JSONScenario extends Scenario {
    private final List<Choice> choiceList;
    
    public JSONScenario(String title, String description, List<Choice> choices) {
        super(title, description);
        this.choiceList = choices;
        
        for (Choice choice : choiceList) {
            this.choices.add(choice.text);
        }
    }
    
    @Override
    public void play(Player player) {
        displayScenario();
        int choice = Greed.getIntInput();
        
        if (choice >= 1 && choice <= choiceList.size()) {
            Choice selected = choiceList.get(choice - 1);
            
            Typewriter.print("\n" + "=".repeat(40));
            Typewriter.print("RESULT");
            Typewriter.print("=".repeat(40));
            Typewriter.shortPause();
            
            Typewriter.print(selected.outcome);
            Typewriter.mediumPause();
            
            player.adjustStats(selected.greed, selected.morality, selected.money);
            
            Typewriter.print("\nStat Changes:");
            
            if (selected.greed != 0) {
                String greedChange = selected.greed > 0 ? 
                    "+" + selected.greed + " Greed" : 
                    selected.greed + " Greed";
                Typewriter.print("  • " + greedChange);
            }
            
            if (selected.morality != 0) {
                String moralityChange = selected.morality > 0 ? 
                    "+" + selected.morality + " Morality" : 
                    selected.morality + " Morality";
                Typewriter.print("  • " + moralityChange);
            }
            
            if (selected.money != 0) {
                String moneyChange = selected.money > 0 ? 
                    "+" + Greed.CURRENCY + String.format("%,d", selected.money) : 
                    "-" + Greed.CURRENCY + String.format("%,d", Math.abs(selected.money));
                Typewriter.print("  • " + moneyChange);
            }
            
            Typewriter.print("=".repeat(40));
            Typewriter.mediumPause();
            
        } else {
            Typewriter.print("\nInvalid choice. The opportunity passes you by...");
            Typewriter.mediumPause();
        }
    }
}

class Player {
    private int greed;
    private int morality;
    private int money;
    
    public Player() {
        this.greed = 0;
        this.morality = 0;
        this.money = 1000;
    }
    
    public int getGreed() {
        return greed;
    }
    
    public int getMorality() {
        return morality;
    }
    
    public int getMoney() {
        return money;
    }
    
    public void adjustStats(int greedChange, int moralityChange, int moneyChange) {
        this.greed = Math.max(0, this.greed + greedChange);
        this.morality = Math.max(0, this.morality + moralityChange);
        this.money = this.money + moneyChange;
    }
    
    public String getEnding() {
        int greedScore = greed;
        int moralScore = morality;
        
        if (money > 500000) {
            greedScore += 5;
        } else if (money < 0) {
            moralScore += 3;
        }
        
        if (greedScore > moralScore) {
            return "Congratulations! you died in a savage way, truck kissed you in the head";
        } else if (greedScore < moralScore) {
            return "You Obtained a Slot besides Jesus Christ now you're an angel";
        } else {
            return "You lived a balanced life, neither too greedy nor too moral, Congratulations, I guess?";
        }
    }
}