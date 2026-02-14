public class Main {

    public static void main(String[] args) {
        Author nikolai = new Author("Николай", "Носов");
        Author agnia = new Author("Агния", "Барто");

        Book kasha = new Book("Мишкина каша", nikolai, 1938);
        Book mishka = new Book("Мишка-воришка", agnia, 1925);

        System.out.println(kasha.getTitle() + " " + kasha.getAuthor().getFirstName() + " " + kasha.getAuthor().getLastName() + " " + kasha.getYearOfPublication());
        System.out.println(mishka.getTitle() + " " + mishka.getAuthor().getFirstName() + " " + mishka.getAuthor().getLastName() + " " + mishka.getYearOfPublication());

        kasha.setYearOfPublication(1950);

        System.out.println(kasha.getTitle() + " " + kasha.getAuthor().getFirstName() + " " + kasha.getAuthor().getLastName() + " " + kasha.getYearOfPublication());
    }
}