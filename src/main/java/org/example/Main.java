public class Main {
    public static void main(String[] args) {
        // 1. მისალმება
        String name = "Teona";
        System.out.println("გამარჯობა, " + name + "! შენი პირველი ავტომატიზაციის ნაბიჯი წარმატებულია.");

        // 2. პატარა ლოგიკური ტესტი
        int testCasesPassed = 19;
        int testCasesFailed = 2;
        int totalTests = testCasesPassed + testCasesFailed;

        System.out.println("სულ ჩატარდა ტესტი: " + totalTests);
        System.out.println("წარმატებული ტესტების პროცენტი: " + (testCasesPassed * 100 / totalTests) + "%");

        // ეს ხაზი დაამატე:
        System.out.println("ეს ცვლილება ავტომატურად აიტვირთება!");
    }
}