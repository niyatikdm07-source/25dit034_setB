import package kitchen.model;
public final class Menu {
    private Menu() {
        
    }

    public static int price(String item) throws ItemUnavailableException {
        if ("Pizza".equals(item)) {
            return 300;
        }
        if ("Pasta".equals(item)) {
            return 250;
        }
        if ("Soup".equals(item)) {
            return 150;
        }
        throw new ItemUnavailableException(item + " is not on the menu.");
    }
}
         

