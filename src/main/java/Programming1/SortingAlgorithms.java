package Programming1;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class SortingAlgorithms {

        static String Default = "\033[0m";
        static String Coral = "\033[38;5;204m";
        static String SeaGreen = "\033[38;5;158m";
        static String Orange = "\033[38;5;208m";
        static String Cyan = "\033[36;1m";

        static long bubbleIterations = 0;
        static long selectionIterations = 0;
        static long mergeIterations = 0;
        static long radixIterations = 0;

        public static void main(String[] args) throws IOException
        {
            Scanner infile = new Scanner(new File("src/main/java/Programming1/primes1.txt"));            //create arrays to store data
            int [] bubbleData = new int[100000];
            int [] selectionData = new int[100000];
            ArrayList<Integer> mergeData = new ArrayList<Integer>();
            ArrayList<Integer> radixData = new ArrayList<Integer>();
            //read in data files primestxt1
            System.out.println(Cyan + "Reading Primes1 data file..." + Default);
            int n = 0; // dataset size
            int data = 0;
            while (infile.hasNextInt())
            {
                data = infile.nextInt();
                bubbleData[n] = data;
                selectionData[n] = data;
                mergeData.add(data);
                radixData.add(data);
                n++;
            }

            System.out.println (Cyan + n + " prime numbers read from file" + Default);

            //bubble sorting data
            System.out.println();
            System.out.println();
            System.out.println(Coral + "Bubble sorting data..." + Default);
            long BeginTime = System.currentTimeMillis();
            // n is the dataset size
            int Temp;
            for (int x=0; x<n; x++)
            {
                for (int y=0; y<n-1-x; y++)
                {
                    bubbleIterations++;
                    // compare data[y] & data[y+1] and swap if needed
                    if (bubbleData[y] > bubbleData[y+1])
                    {
                        Temp = bubbleData[y];
                        bubbleData[y] = bubbleData[y+1];
                        bubbleData[y+1] = Temp;
                    }
                }
            }
            long EndTime = System.currentTimeMillis();
            System.out.println(Orange + "Iterations: " + SeaGreen + bubbleIterations + Default);
            System.out.println(Orange + "Elasped seconds: " + SeaGreen + ((EndTime - BeginTime)/1000.0) + Default);
            System.out.println (Orange + "First 10 sorted: " + SeaGreen);
            for (int i=0; i<10; i++)
                System.out.print (bubbleData[i] + " ");
            System.out.println(Default);
            System.out.println(Orange + "Last 10 sorted: " + SeaGreen);
            for (int i=n-10; i<n; i++)
                System.out.print(bubbleData[i] + " ");
            System.out.println(Default);


            System.out.println();
            System.out.println();
            //Selection Sort
            System.out.println(Coral + "~~~~~~~~~~~~~~~~~Selection Sort~~~~~~~~~~~~~~~~~" + Default);
            BeginTime = System.currentTimeMillis();
            int min;
            for (int x=0; x<n; x++)
            {
                min = x;  // data[x] will start as the smallest value
                for (int y=x; y<n; y++)
                {
                    selectionIterations++;
                    if (selectionData[y] < selectionData[min])
                    {
                        min = y;
                    }
                }
                // swap data[x] with data[min]
                Temp = selectionData[x];
                selectionData[x] = selectionData[min];
                selectionData[min] = Temp;
            }
            EndTime = System.currentTimeMillis();
            System.out.println(Orange + "Iterations: " + SeaGreen + selectionIterations + Default);
            System.out.println(Orange + "Elapsed seconds: " + SeaGreen + ((EndTime - BeginTime)/1000.0) + Default);

            System.out.println(Orange + "First 10 sorted numbers: " + SeaGreen);
            for (int i=0; i<10; i++)
                System.out.print(selectionData[i] + " ");

            System.out.println();

            System.out.println(Orange + "Last 10 sorted numbers: " + SeaGreen);
            for (int i=n-10; i<n; i++)
                System.out.print(selectionData[i] + " ");






            System.out.println();
            System.out.println();
            //Merge Sort
            System.out.println(Coral + "~~~~~~~~~~~~~~~~~Merge Sort~~~~~~~~~~~~~~~~~" + Default);
            BeginTime = System.currentTimeMillis();
            mergeData = MergeSort(mergeData);
            EndTime = System.currentTimeMillis();
            System.out.println(Orange + "Elasped seconds: " + SeaGreen + ((EndTime - BeginTime)/1000.0) + Default);
            System.out.println(Orange + "Iterations: " + SeaGreen + mergeIterations + Default);
            System.out.println(Orange + "First 10 sorted numbers: " + SeaGreen);
            for (int i=0; i<10; i++)
                System.out.print (mergeData.get(i) + ", ");
            System.out.println();
            System.out.println(Orange + "Last 10 sorted numbers: " + SeaGreen);
            for (int i=n-10; i<n; i++)
                System.out.print(mergeData.get(i) + " ");





            System.out.println();
            System.out.println();
            //Radix Sort
            System.out.println(Coral + "~~~~~~~~~~~~~~~~~Radix Sort~~~~~~~~~~~~~~~~~" + Default);
            BeginTime = System.currentTimeMillis();
            radixData = RadixSort(radixData);
            EndTime = System.currentTimeMillis();
            System.out.println(Orange + "Elasped seconds: " + SeaGreen + ((EndTime - BeginTime)/1000.0) + Default);
            System.out.println(Orange + "Iterations: " + SeaGreen + radixIterations + Default);
            System.out.println(Orange + "First 10 sorted numbers: " + SeaGreen);
            for (int i=0; i<10; i++)
                System.out.print (radixData.get(i) + ", ");
            System.out.println();
            System.out.println(Orange + "Last 10 sorted numbers: " + SeaGreen);
            for (int i=n-10; i<n; i++)
                System.out.print(radixData.get(i) + " ");
            System.out.println(infile.hasNextInt());
        }   // end main

        static ArrayList<Integer> RadixSort(ArrayList<Integer> dataset)
        {
            ArrayList<Integer> dataset2 = new ArrayList<Integer>();
            for (int k=1; k<=1000000; k*=10)
            {
                for (int i=0; i<=9; i++)
                {
                    for (int j=0; j<dataset.size(); j++)
                    {
                        radixIterations++;
                        if (dataset.get(j)/k%10 == i)
                            dataset2.add(dataset.get(j));
                    }
                }

                dataset.clear();
                for (int m=0; m<dataset2.size(); m++)
                {
                    dataset.add(dataset2.get(m));
                }
                dataset2.clear();
            }
            return dataset;
        }


        static ArrayList<Integer> MergeSort(ArrayList<Integer> dataset)
        {
            mergeIterations++;
            if (dataset.size() == 1) return dataset;
            else
            {
                // split data into 2 parts
                ArrayList<Integer> LeftData = new ArrayList<Integer>(dataset.subList(0,dataset.size()/2));
                ArrayList<Integer> RightData = new ArrayList<Integer>(dataset.subList(dataset.size()/2,dataset.size()));
                dataset = Merge(MergeSort(LeftData), MergeSort(RightData));
            }
            return dataset;
        }

        // merge the left and right lists together
        static ArrayList<Integer> Merge(ArrayList<Integer> LeftData, ArrayList<Integer> RightData)
        {
            ArrayList<Integer> MergedData = new ArrayList<Integer>();
            while (LeftData.size() > 0 || RightData.size() > 0)
            {
                mergeIterations++;
                if (RightData.size() == 0)
                {
                    MergedData.add(LeftData.get(0));
                    LeftData.remove(0);
                }
                else if (LeftData.size() == 0)
                {
                    MergedData.add(RightData.get(0));
                    RightData.remove(0);
                }
                else if (LeftData.get(0) < RightData.get(0))
                {
                    MergedData.add(LeftData.get(0));
                    LeftData.remove(0);
                }
                else
                {
                    MergedData.add(RightData.get(0));
                    RightData.remove(0);
                }
            }
            return MergedData;
        }

    }
