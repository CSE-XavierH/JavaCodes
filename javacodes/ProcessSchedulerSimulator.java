//xavier harris
package lab05;

import java.util.*;

public class ProcessSchedulerSimulator    {

        //Declare MAX_SIM_TIME as type of final integer

        // maximum cycle times

        public static final int MAX_SIM_TIME = 29;

        public static final double MAX_PROC_TIME = 15.0;

        public static final int RAND_ADD_VAL = 3;

        public static final int RAND_CANCEL_VAL = 23;

        public static Random rng = new Random(10);

        public static void main(String[] args) {

                //Creating process scheduler

                ProcessScheduler scheduler = new ProcessScheduler();

                int currProcCount = 0;

                Process currProcess;

                printHeader("Welcome to the\nprocess scheduler\nsimulator");

                System.out.println("\n");

                //Iterate the loop

                for(int i=0;i<MAX_SIM_TIME;i++)

                {

                        printHeader("Time Step "+i);

                        //Possibly add a new process

                        if(rng.nextInt()%RAND_ADD_VAL == 0)

                        {

                                addRandomProcess(scheduler,++currProcCount);

                        }

                        //Possibly remove a process

                        if(rng.nextInt()%RAND_CANCEL_VAL == 0)

                        {

                                printAction("Cancelling current Process");

                                scheduler.cancelCurrentProcess();

                        }

                        //Get status of the current process

                        currProcess = scheduler.getCurrentProcess();

                        if(currProcess == null)

                        {

                                printAction("No processes currently running");

                        }

                        else if(currProcess.getCompletionTime() > 0.0)

                        {

                                printAction("Current Process "+currProcess.toString());

                                currProcess.setCompletionTime(currProcess.getCompletionTime()-1.0);

                                printAction("Updating Completion Time "+currProcess.toString());

                        }

                        else

                        {

                                printAction("Current Process Complete");

                                scheduler.runNextProcess();

                                currProcess = scheduler.getCurrentProcess();

                                if(currProcess!=null)

                                {

                                        printAction("New current process "+currProcess.toString());

                                }

                                else

                                {

                                        printAction("No current process");

                                }

                        }

                        //Display and Check status of the process queue

                        printAction("Current Process Queue");

                        scheduler.printProcessQueue();

                }

        }

        //Implementation of addRandomProcess method

        public static void addRandomProcess(ProcessScheduler scheduler, int count)

        {

                String name = "Process"+(count);

                double randTime = rng.nextDouble()*MAX_PROC_TIME;

                Process p = new Process(name,randTime);

                printAction("Adding a new Process " + p.toString());

                scheduler.addProcess(p);

        }

        //Implementation of printHeader method

        public static void printHeader(String data)

        {

                //Display Header

                System.out.println("---------------------------\n"+data+"\n---------------------------");

        }

        //Implementation of printAction Method

        public static void printAction(String data)

        {

                System.out.println("***"+data+"***");

        }

       

}
