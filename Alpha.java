class Alpha {
    public static void main(String[] args){
        char ch = 'f';
        char lowerCh = Character.toLowerCase(ch);
        if(!Character.isLetter(lowerCh)){
            System.out.println(ch + "is not a letter");
        }
        else{
            switch(lowerCh){
                case 'a','e','i','o','u'->System.out.println(ch + "is a vowel");
                default->System.out.println(ch + " is a consonant");
            }
        }
    }
}
