package controller;

import java.util.concurrent.Semaphore;

public class Person extends Thread {
	private static int CORRIDOR_SIZE = 200; // Meters
	private static int SECOND = 1000; // A second in miliseconds

	private Semaphore mutexDoor;
	private Semaphore mutexTerm;
	private int id;
	private int speed; // Meters per second

	public Person(int id, Semaphore mutexDoor, Semaphore mutexTerm) {
		this.mutexDoor = mutexDoor;
		this.mutexTerm = mutexTerm;
		this.id = id + 1;
		this.speed = randomInt(4, 6);
	}

	@Override
	public void run() {
		try {
			go();
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	public int randomInt(int min, int max) {
		return (int) ((Math.random() * (max - min + 1)) + min);
	}

	private void go() throws Exception {
		if (this.speed <= 0)
			throw new IllegalArgumentException();
		for (int position = 0; position < CORRIDOR_SIZE; position += this.speed) {
			sleep(SECOND);
			printStatus(position);
		}

		try {
			printDoor(false);
			mutexDoor.acquire();
			sleep(randomInt(SECOND, 2 * SECOND));
		} catch (Exception e) {
			throw e;
		} finally {
			mutexDoor.release();
			printDoor(true);
		}
	}

	private void printStatus(int position) throws Exception {
		StringBuffer text = new StringBuffer();
		text.append("Person ").append(this.id).append(" is ");
		text.append(CORRIDOR_SIZE - position).append("m from the Door.");
		printSafe(text.toString());
	}

	private void printDoor(boolean passed) throws Exception {
		StringBuffer text = new StringBuffer();
		if (passed) {
			text.append("Person ").append(this.id).append(" went througth the Door.");
		} else {
			text.append("Person ").append(this.id).append(" is in front of the Door.");
		}
		printSafe(text.toString());
	}

	private void printSafe(String text) throws Exception {
		try {
			mutexTerm.acquire();
			System.out.println(text);
		} catch (Exception e) {
			throw e;
		} finally {
			mutexTerm.release();
		}
	}
}
