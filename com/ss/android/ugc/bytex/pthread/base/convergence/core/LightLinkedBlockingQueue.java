package com.ss.android.ugc.bytex.pthread.base.convergence.core;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadUtils;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes21.dex */
public class LightLinkedBlockingQueue<E> extends AbstractQueue<E> implements Serializable, BlockingQueue<E> {
    public static final long serialVersionUID = -6903933977591709194L;
    public final int capacity;
    public final AtomicInteger count;
    public transient Node<E> head;
    public final AtomicBoolean isSignalNotEmpty;
    public transient Node<E> last;
    public final Condition notEmpty;
    public final Condition notFull;
    public final boolean onlyMainOpt;
    public final ReentrantLock putLock;
    public final ReentrantLock takeLock;

    public class Itr implements Iterator<E> {
        public Node<E> current;
        public E currentElement;
        public Node<E> lastRet;

        public Itr() {
            LightLinkedBlockingQueue.this.fullyLock();
            try {
                Node<E> node = LightLinkedBlockingQueue.this.head.next;
                this.current = node;
                if (node != null) {
                    this.currentElement = node.item;
                }
            } finally {
                LightLinkedBlockingQueue.this.fullyUnlock();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current != null;
        }

        @Override // java.util.Iterator
        public E next() {
            LightLinkedBlockingQueue.this.fullyLock();
            try {
                Node<E> node = this.current;
                if (node == null) {
                    throw new NoSuchElementException();
                }
                this.lastRet = node;
                E e = null;
                do {
                    Node<E> node2 = node.next;
                    node = node2 == node ? LightLinkedBlockingQueue.this.head.next : node2;
                    if (node == null) {
                        break;
                    }
                    e = node.item;
                } while (e == null);
                this.current = node;
                E e2 = this.currentElement;
                this.currentElement = e;
                return e2;
            } finally {
                LightLinkedBlockingQueue.this.fullyUnlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        
            r4.this$0.unlink(r2, r1);
         */
        @Override // java.util.Iterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void remove() {
            /*
                r4 = this;
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue$Node<E> r0 = r4.lastRet
                if (r0 == 0) goto L2c
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.this
                r0.fullyLock()
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue$Node<E> r3 = r4.lastRet     // Catch: java.lang.Throwable -> L25
                r0 = 0
                r4.lastRet = r0     // Catch: java.lang.Throwable -> L25
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L25
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue$Node<E> r0 = r0.head     // Catch: java.lang.Throwable -> L25
            L12:
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue$Node<E> r2 = r0.next     // Catch: java.lang.Throwable -> L25
                r1 = r0
                r0 = r2
                if (r2 == 0) goto L1f
                if (r2 != r3) goto L12
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L25
                r0.unlink(r2, r1)     // Catch: java.lang.Throwable -> L25
            L1f:
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.this
                r0.fullyUnlock()
                return
            L25:
                r1 = move-exception
                com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.this
                r0.fullyUnlock()
                throw r1
            L2c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue.Itr.remove():void");
        }
    }

    public static class Node<E> {
        public E item;
        public Node<E> next;

        public Node(E e) {
            this.item = e;
        }
    }

    public LightLinkedBlockingQueue(int i, boolean z) {
        this.count = new AtomicInteger();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.takeLock = reentrantLock;
        this.notEmpty = reentrantLock.newCondition();
        ReentrantLock reentrantLock2 = new ReentrantLock();
        this.putLock = reentrantLock2;
        this.notFull = reentrantLock2.newCondition();
        this.isSignalNotEmpty = new AtomicBoolean();
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.capacity = i;
        this.onlyMainOpt = z;
        Node<E> node = new Node<>(null);
        this.head = node;
        this.last = node;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightLinkedBlockingQueue(Collection<? extends E> collection) {
        this(UserPublishActiveness.INVALID_VALUE, false);
        int i = 0;
        ReentrantLock reentrantLock = this.putLock;
        reentrantLock.lock();
        try {
            for (E e : collection) {
                if (e == null) {
                    throw new NullPointerException();
                }
                if (i == this.capacity) {
                    throw new IllegalStateException("Queue full");
                }
                enqueue(new Node<>(e));
                i++;
            }
            this.count.set(i);
        } finally {
            reentrantLock.unlock();
        }
    }

    public LightLinkedBlockingQueue(boolean z) {
        this(UserPublishActiveness.INVALID_VALUE, z);
    }

    private E dequeue() {
        Node<E> node = this.head;
        Node<E> node2 = node.next;
        node.next = node;
        this.head = node2;
        E e = node2.item;
        node2.item = null;
        return e;
    }

    private void enqueue(Node<E> node) {
        this.last.next = node;
        this.last = node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.count.set(0);
        Node<E> node = new Node<>(null);
        this.head = node;
        this.last = node;
        while (true) {
            Object object = objectInputStream.readObject();
            if (object == null) {
                return;
            } else {
                add(object);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x002e: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:17:0x0033, block:B:15:0x002e */
    private void signalNotEmpty() {
        boolean z;
        ReentrantLock reentrantLock = this.takeLock;
        try {
            if (this.onlyMainOpt && !ThreadUtils.isMainThread()) {
                reentrantLock.lock();
            } else if (!reentrantLock.tryLock()) {
                this.isSignalNotEmpty.set(true);
                return;
            }
            this.isSignalNotEmpty.set(false);
            this.notEmpty.signal();
            reentrantLock.unlock();
        } catch (Throwable th) {
            if (z) {
                reentrantLock.unlock();
            }
            throw th;
        }
    }

    private void signalNotFull() {
        ReentrantLock reentrantLock = this.putLock;
        reentrantLock.lock();
        try {
            this.notFull.signal();
        } finally {
            reentrantLock.unlock();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        fullyLock();
        try {
            objectOutputStream.defaultWriteObject();
            Node<E> node = this.head;
            while (true) {
                node = node.next;
                if (node == null) {
                    objectOutputStream.writeObject(null);
                    return;
                }
                objectOutputStream.writeObject(node.item);
            }
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        fullyLock();
        try {
            Node<E> node = this.head;
            while (true) {
                Node<E> node2 = node.next;
                if (node2 == null) {
                    break;
                }
                node.next = node;
                node2.item = null;
                node = node2;
            }
            this.head = this.last;
            if (this.count.getAndSet(0) == this.capacity) {
                this.notFull.signal();
            }
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        fullyLock();
        try {
            Node<E> node = this.head;
            do {
                node = node.next;
                if (node == null) {
                    return false;
                }
            } while (!obj.equals(node.item));
            fullyUnlock();
            return true;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        return drainTo(collection, UserPublishActiveness.INVALID_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        if (collection == null) {
            throw null;
        }
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        boolean z = false;
        if (i <= 0) {
            return 0;
        }
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lock();
        try {
            int iMin = Math.min(i, this.count.get());
            Node<E> node = this.head;
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    Node<E> node2 = node.next;
                    collection.add(node2.item);
                    node2.item = null;
                    node.next = node;
                    i2++;
                    node = node2;
                } finally {
                    if (i2 > 0) {
                        this.head = node;
                        if (this.count.getAndAdd(-i2) == this.capacity) {
                        }
                    }
                }
            }
            return iMin;
        } finally {
            reentrantLock.unlock();
            if (0 != 0) {
                signalNotFull();
            }
        }
    }

    public void fullyLock() {
        this.putLock.lock();
        this.takeLock.lock();
    }

    public void fullyUnlock() {
        this.takeLock.unlock();
        this.putLock.unlock();
    }

    public boolean isNeedSignal() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new Itr();
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e) {
        int andIncrement;
        if (e == null) {
            throw null;
        }
        AtomicInteger atomicInteger = this.count;
        if (atomicInteger.get() == this.capacity) {
            return false;
        }
        Node<E> node = new Node<>(e);
        ReentrantLock reentrantLock = this.putLock;
        reentrantLock.lock();
        try {
            if (atomicInteger.get() < this.capacity) {
                enqueue(node);
                andIncrement = atomicInteger.getAndIncrement();
                if (andIncrement + 1 < this.capacity) {
                    this.notFull.signal();
                }
            } else {
                andIncrement = -1;
            }
            if (andIncrement == 0 || isNeedSignal()) {
                signalNotEmpty();
            }
            return andIncrement >= 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long j, TimeUnit timeUnit) throws InterruptedException {
        if (e == null) {
            throw null;
        }
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.putLock;
        AtomicInteger atomicInteger = this.count;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == this.capacity) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.notFull.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
        enqueue(new Node<>(e));
        int andIncrement = atomicInteger.getAndIncrement();
        if (andIncrement + 1 < this.capacity) {
            this.notFull.signal();
        }
        if (andIncrement != 0 && !isNeedSignal()) {
            return true;
        }
        signalNotEmpty();
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        if (this.count.get() == 0) {
            return null;
        }
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lock();
        try {
            return this.count.get() > 0 ? this.head.next.item : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public E poll() {
        int andDecrement;
        AtomicInteger atomicInteger = this.count;
        E eDequeue = null;
        if (atomicInteger.get() == 0) {
            return null;
        }
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lock();
        try {
            if (atomicInteger.get() > 0) {
                eDequeue = dequeue();
                andDecrement = atomicInteger.getAndDecrement();
                if (andDecrement > 1) {
                    this.isSignalNotEmpty.set(false);
                    this.notEmpty.signal();
                }
            } else {
                andDecrement = -1;
            }
            reentrantLock.unlock();
            if (andDecrement == this.capacity) {
                signalNotFull();
            }
            return eDequeue;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        AtomicInteger atomicInteger = this.count;
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == 0) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return null;
                }
                nanos = this.notEmpty.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        E eDequeue = dequeue();
        int andDecrement = atomicInteger.getAndDecrement();
        if (andDecrement > 1) {
            this.isSignalNotEmpty.set(false);
            this.notEmpty.signal();
        }
        reentrantLock.unlock();
        if (andDecrement == this.capacity) {
            signalNotFull();
        }
        return eDequeue;
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        if (e == null) {
            throw null;
        }
        Node<E> node = new Node<>(e);
        ReentrantLock reentrantLock = this.putLock;
        AtomicInteger atomicInteger = this.count;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == this.capacity) {
            try {
                this.notFull.await();
            } finally {
                reentrantLock.unlock();
            }
        }
        enqueue(node);
        int andIncrement = atomicInteger.getAndIncrement();
        if (andIncrement + 1 < this.capacity) {
            this.notFull.signal();
        }
        if (andIncrement == 0 || isNeedSignal()) {
            signalNotEmpty();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.capacity - this.count.get();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object obj) {
        Node<E> node;
        Node<E> node2;
        if (obj == null) {
            return false;
        }
        fullyLock();
        try {
            Node<E> node3 = this.head;
            do {
                node = node3.next;
                node2 = node3;
                node3 = node;
                if (node == null) {
                    return false;
                }
            } while (!obj.equals(node.item));
            unlink(node, node2);
            fullyUnlock();
            return true;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.count.get();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        AtomicInteger atomicInteger = this.count;
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == 0) {
            try {
                this.notEmpty.await();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        E eDequeue = dequeue();
        int andDecrement = atomicInteger.getAndDecrement();
        if (andDecrement > 1) {
            this.isSignalNotEmpty.set(false);
            this.notEmpty.signal();
        }
        reentrantLock.unlock();
        if (andDecrement == this.capacity) {
            signalNotFull();
        }
        return eDequeue;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        fullyLock();
        try {
            Object[] objArr = new Object[this.count.get()];
            Node<E> node = this.head.next;
            int i = 0;
            while (node != null) {
                objArr[i] = node.item;
                node = node.next;
                i++;
            }
            return objArr;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        fullyLock();
        try {
            int i = this.count.get();
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            Node<E> node = this.head.next;
            int i2 = 0;
            while (node != null) {
                tArr[i2] = node.item;
                node = node.next;
                i2++;
            }
            if (tArr.length > i2) {
                tArr[i2] = null;
            }
            return tArr;
        } finally {
            fullyUnlock();
        }
    }

    public void trySignalNotEmpty() {
        if (this.isSignalNotEmpty.compareAndSet(true, false)) {
            ReentrantLock reentrantLock = this.takeLock;
            reentrantLock.lock();
            try {
                this.notEmpty.signal();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public void unlink(Node<E> node, Node<E> node2) {
        node.item = null;
        node2.next = node.next;
        if (this.last == node) {
            this.last = node2;
        }
        if (this.count.getAndDecrement() == this.capacity) {
            this.notFull.signal();
        }
    }
}
