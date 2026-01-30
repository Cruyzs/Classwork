public class Square {
        private int side;
        private String name;

        public Square(){
        int side = 10;
        String name  = "square";
    }
        public int getSide() {
            return side;
        }

        public String getName() {
            return name;
        }

        public String info() {
            return "side: " + side + ", name: " + name;
        }

    }