public class SinavaHazirlik14 {
//ImageFilter
    static void main() {

        int [][] img = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        int avg;
        int [] [] newImg = new int[img.length][img[0].length];

        for(int i = 0; i < img.length; i++) {
            for (int j = 0; j < img[0].length; j++) {

                int sum = 0;
                int count = 0;

                sum += img[i][j];
                count++;


                if (i - 1 >= 0){
                    sum += img[i - 1] [j];
                    count++;


                }
                if (i + 1 < img.length){
                    sum += img[i + 1] [j];
                    count++;


                }
                if (j - 1 >= 0){
                    sum += img[i][j - 1];
                    count++;


                }
                if (j + 1 < img[0].length){
                    sum += img[i][j + 1];
                    count++;
                }


                avg = sum / count;
                newImg[i][j] = avg;


                if(newImg[i][j] < 0) newImg[i][j] = 0; //gri tonlamalı bir pikselin aralığı
                if(newImg[i][j] > 255) newImg[i][j] = 255;


            }

        }

        for(int i = 0; i < newImg.length; i++) {
            for(int j = 0; j < newImg[0].length; j++) {
                System.out.print(newImg[i][j] + " ");
            }
            System.out.println();
        }
    }
}
