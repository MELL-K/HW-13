public class Main {

    public static void main(String[] args) {

        String[] firstName = {"Nikolai", "Agnia"};
        String[] lastName = {"Nosov", "Barto"};
        String[] title = {"Мишкина каша", "Мишка-воришка"};
        int[] yearOfPublication = {1938, 1925};

        for (int i = 0; i < firstName.length; i++) {
            System.out.println("Имя - " + firstName[i] + " Фамилия - " + lastName[i] + " Книга - " + title[i] + " Год издания - " + yearOfPublication[i]);
        }
        Author nikolai = new Author("Nikolai", "Nosov");
        Book nosov = new Book("Мишкина каша", "Nikolai Nosov", 1938);
        System.out.println("Nikolai.имя = " + nikolai.getFirstName());
        System.out.println("Nikolai.фамилия = " + nikolai.getLastName());
        nosov.setYearOfPublication(1950);
        System.out.println("nosov.getYearOfPublication() = " + nosov.getYearOfPublication());
    }
}