
List<Integer> numbers = Arrays.asList(45, 23, 67, 89, 12, 90, 34, 56, 78, 11);

ystem.out.println("=== Top 3 Maximum Elements ===");
        List<Integer> top3Max = numbers.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(top3Max);  // Output: [90, 89, 78]

        System.out.println("\n=== Top 3 Minimum Elements ===");
        List<Integer> top3Min = numbers.stream()
                .distinct()
                .sorted()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(top3Min);  // Output: [11, 12, 23]

======================================================================

  List<Employee> employees = Arrays.asList(
                new Employee("John", 50000),
                new Employee("Alice", 75000),
                new Employee("Bob", 60000),
                new Employee("Charlie", 90000),
                new Employee("David", 55000)
        );

        List<Employee> top3HighestSalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Top 3 Highest Salary:");
        top3HighestSalary.forEach(emp ->
                System.out.println(emp.getName() + " - $" + emp.getSalary())
        );
