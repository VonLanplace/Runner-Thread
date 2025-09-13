package controller;

import java.util.concurrent.Semaphore;

public class Walking {
	public Walking() {
		super();
	}

	public void exec() {
		Semaphore mutexDoor = new Semaphore(1);
		Semaphore mutexTerm = new Semaphore(1);

		for (int i = 0; i < 4; i++) {
			Person p = new Person(i, mutexDoor, mutexTerm);
			p.start();
		}
	}
}
