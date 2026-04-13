class Main {
  public static void main(String[] args) {
   //Create a map called creditHours
   MyMap<String, Integer> creditHours = new MyHashMap<>();
   
   //Add the course numbers and credit hours
   creditHours.put("IT-1025", 3);
   creditHours.put("IT1050", 3);
   creditHours.put("IT-1150", 3);
   creditHours.put("IT-2310",3);
   creditHours.put("IT-2320",4);
   creditHours.put("IT-2351", 4);
   creditHours.put("IT-2650",4);
   creditHours.put("IT-2660",4);
   creditHours.put("IT-2030",4);

   //Check if the map has these keys
   System.out.println("Does the map have IT-1025? "+ creditHours.containsKey("IT-1025"));
   System.out.println("Does the map have IT-2110? "+ creditHours.containsKey("IT-2110"));

   //Print all contents of the map
   System.out.println("\nAll key and value pairs in the map:");
   System.out.println(creditHours);

   //Remove IT-2030 and IT-1150
   creditHours.remove("IT-2030");
   creditHours.remove("IT-1150");

   //Print all values
   System.out.println("\nValues only after removing IT-2030 and IT-1150:");
   for (Integer value : creditHours.values()){
    System.out.println(value);
   }
  }
}