package controller;

public class ThreadId extends Thread {
	
	public ThreadId() {
		super();
	}
	
	@Override
	public void run() {
		getThreadId();
	}
	
	private void getThreadId() {
		int id = (int) threadId();
		System.out.println("Thread #" + id);
	}
}
