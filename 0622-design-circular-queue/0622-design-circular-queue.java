class MyCircularQueue {

    int[] deq;
    int K;
    int front;
    int rear;
    int currentCount;

    public MyCircularQueue(int k) {
        this.K = k;
        deq = new int[K];

        front = 0;
        rear = -1;
        currentCount = 0;
    }

    public boolean enQueue(int value) {

        if (isFull()) {
            return false;
        }

        rear = (rear + 1) % K;
        deq[rear] = value;
        currentCount++;

        return true;
    }

    public boolean deQueue() {

        if (isEmpty()) {
            return false;
        }

        front = (front + 1) % K;
        currentCount--;

        return true;
    }

    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return deq[front];
    }

    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        return deq[rear];
    }

    public boolean isEmpty() {
        return currentCount == 0;
    }

    public boolean isFull() {
        return currentCount == K;
    }
}