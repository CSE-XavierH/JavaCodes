//Xavier harris
package lab05;

//Declaration of ProcessScheduler class

public class ProcessScheduler {

//Declare process as type of LinkedListQueue type

LinkedListQueue<Process> processes;

//Declare CurrentProcess as type of Process

Process CurrentProcess;

//Default constructor

public ProcessScheduler()

{

  processes = new LinkedListQueue<Process>();

  CurrentProcess = null;

}

//Implementation of getCurrentProcess method

public Process getCurrentProcess()

{

  return CurrentProcess;

}

//Implementation of addProcess method

void addProcess(Process p)

{

  if(CurrentProcess == null)

    CurrentProcess = p;

  else

    //add process to queue

    processes.Enqueue(p);

}

//Implementation of runNextProcess method

void runNextProcess()

{

  CurrentProcess = processes.Deque();

}

//Implementation of cancelCurrentProcess method

void cancelCurrentProcess()

{

  CurrentProcess = processes.Deque();

}

//Implementation of printProcessQueue method

void printProcessQueue()

{

  processes.Print();

}

}