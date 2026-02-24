void main() {
        /* Elijah Labissiere 02/10/26

         */
        Scanner my_scanner = new Scanner(System.in);
        double min_installment =5000/36;
        double student_total_monthly_expense =0;

        System.out.println("Welcome to Howard University CREDIT UNION. ");

        for(int i=1;i <=4; i++)
        {
            System.out.println("What is your name? ");
            String name = my_scanner.next();
            my_scanner.nextLine();
            System.out.println("What is your credit score? ");
            int credit_score = my_scanner.nextInt();
            my_scanner.nextLine();
            if (credit_score>=520)
            {
                System.out.println("What is your monthly income after taxes? ");
                double student_monthly_income = my_scanner.nextDouble();
                my_scanner.nextLine();
                double student_monthly_expense = 0;
                String expense_types = "";
                String answer = "yes";

                while(answer.equalsIgnoreCase("yes"))
                {
                    System.out.println("What is the expense for? ");
                    my_scanner.nextLine();
                    expense_types += my_scanner.nextLine();
                    System.out.println("How much is this expense? ");
                    student_total_monthly_expense += my_scanner.nextDouble();
                    my_scanner.nextLine();

                    System.out.println("What you like to add another expense? ");
                    answer = my_scanner.nextLine();
                }
                double savings = student_monthly_income-student_total_monthly_expense;
                System.out.println( name + " you saved this month " + savings);

                if(savings>=min_installment)
                {
                    System.out.println( " you are approved. ");
                }
                else System.out.println(" your average saving is insufficient");

            }
            else
                System.out.println("I am sorry " + name + " You are not eligible for this loan ");
        }
    }
