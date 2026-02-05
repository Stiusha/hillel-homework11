public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("John", 30, "Інженер");
        Person person2 = new Person("Mary", 25, "Вчитель");
        Person person3 = new Person("Bob", 35, "Лікар");
        System.out.println("1.\t" + person1);
        System.out.println("\t" + person2);
        System.out.println("\t" + person3);
        System.out.println();
        System.out.println();

        Person person4 = new Person("Alice", 28, "Архітектор");
        System.out.println("2.\t" + person4);
        person4.setProfession("Дизайнер");
        System.out.println("\t(Після оновлення професії)");
        System.out.println("\t" + person4);
    }
}