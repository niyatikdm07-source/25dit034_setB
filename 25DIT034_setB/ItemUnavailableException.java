import package kitchen.model;
class ItemUnavailableException extends Exception {

    public ItemUnavailableException(String item) {
        super(item + " is not in the menu");
    }
}
