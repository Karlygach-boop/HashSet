void main(String[] args) {

//    LinkedHashSet <Integer> set = new LinkedHashSet<>(Set.of(10,20,30,40,50));
//    set.remove(30);
//    System.out.println(set);
//
//    System.out.println(set.contains(20));
//
//
//    System.out.println(set.size());
//set.clear();
//    System.out.println(set);
//
//    System.out.println(set.isEmpty());

//EX2
    Set<String> countries = new LinkedHashSet<>(Set.of("Canada",
            "France", "Spain", "Kyrgyzstan", "Germany"  ));

    for (String c: countries) {
        System.out.println(c);
    }
    System.out.println();

    Iterator <String> iterator = countries.iterator ();  {
         while (iterator.hasNext()) {
             System.out.println(iterator.next());
         }
    }
    System.out.println();
    List<String> countryList = new ArrayList<>();
    System.out.println(countryList.addAll(countries));
    System.out.println(countryList);


}


