class Hello {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Hello <name>");
            return;
        }

        System.out.println("Hello " + args[0]);
    }
}