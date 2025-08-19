package com.ss.android.ugc.nimbleworker.scheduler.helper;

import android.os.Process;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes49.dex */
public final class LockHelper {
    public static volatile boolean enable = true;
    public final int arraySize = 6;
    public final AtomicReferenceArray<LockInfo> infoArray = new AtomicReferenceArray<>(6);
    public final int mainTid;
    public final IThreadScheduler threadScheduler;

    public interface IThreadScheduler {
        int getPriority(int i);

        void setPriority(int i, int i2);
    }

    public static class LockInfo {
        public final IThreadScheduler threadScheduler;
        public volatile AtomicReference<ThreadNode> threads = new AtomicReference<>();

        public void upgrade() {
            for (ThreadNode threadNode = this.threads.get(); threadNode != null; threadNode = threadNode.next) {
                threadNode.upgrade();
            }
        }

        public LockInfo(IThreadScheduler iThreadScheduler) {
            this.threadScheduler = iThreadScheduler;
        }

        public void add(int i) {
            ThreadNode threadNode = new ThreadNode(i, this.threadScheduler);
            while (true) {
                threadNode.next = this.threads.get();
                AtomicReference<ThreadNode> atomicReference = this.threads;
                ThreadNode threadNode2 = threadNode.next;
                while (!atomicReference.compareAndSet(threadNode2, threadNode)) {
                    if (atomicReference.get() != threadNode2) {
                        break;
                    }
                }
                return;
            }
        }

        public void remove(int i) {
            while (true) {
                ThreadNode threadNode = this.threads.get();
                ThreadNode threadNode2 = null;
                while (threadNode != null) {
                    ThreadNode threadNode3 = threadNode.next;
                    if (threadNode.tid != i) {
                        threadNode2 = threadNode;
                    } else if (threadNode2 != null) {
                        threadNode2.next = threadNode3;
                        threadNode.reset();
                    } else {
                        AtomicReference<ThreadNode> atomicReference = this.threads;
                        while (!atomicReference.compareAndSet(threadNode, threadNode3)) {
                            if (atomicReference.get() != threadNode) {
                                break;
                            }
                        }
                    }
                    threadNode = threadNode3;
                }
                return;
            }
        }
    }

    public static class ThreadNode {
        public volatile boolean boost;
        public volatile ThreadNode next;
        public volatile AtomicBoolean op = new AtomicBoolean(false);
        public volatile int priority;
        public volatile boolean remove;
        public final IThreadScheduler threadScheduler;
        public final int tid;

        public void reset() {
            while (!this.op.compareAndSet(false, true)) {
            }
            this.remove = true;
            if (this.boost) {
                IThreadScheduler iThreadScheduler = this.threadScheduler;
                if (iThreadScheduler != null) {
                    iThreadScheduler.setPriority(this.tid, this.priority);
                }
                this.boost = false;
            }
            this.op.set(false);
        }

        public void upgrade() {
            while (!this.op.compareAndSet(false, true)) {
            }
            if (!this.remove && !this.boost) {
                IThreadScheduler iThreadScheduler = this.threadScheduler;
                if (iThreadScheduler != null) {
                    this.priority = iThreadScheduler.getPriority(this.tid);
                    if (this.priority > -20) {
                        this.threadScheduler.setPriority(this.tid, -20);
                    }
                }
                this.boost = true;
            }
            this.op.set(false);
        }

        public ThreadNode(int i, IThreadScheduler iThreadScheduler) {
            this.tid = i;
            this.threadScheduler = iThreadScheduler;
        }
    }

    public void checkPointEndLock(int i) {
        LockInfo lockInfo;
        int iMyTid;
        if (this.mainTid >= 0 && enable && i >= 0 && i < this.arraySize && (lockInfo = this.infoArray.get(i)) != null && (iMyTid = Process.myTid()) != this.mainTid) {
            lockInfo.remove(iMyTid);
        }
    }

    public void checkPointStartLock(int i) {
        LockInfo lockInfo;
        if (this.mainTid < 0 || !enable || i < 0 || i >= this.arraySize) {
            return;
        }
        LockInfo lockInfo2 = null;
        loop0: while (true) {
            lockInfo = this.infoArray.get(i);
            if (lockInfo == null) {
                if (lockInfo2 == null) {
                    lockInfo2 = new LockInfo(this.threadScheduler);
                }
                AtomicReferenceArray<LockInfo> atomicReferenceArray = this.infoArray;
                while (!atomicReferenceArray.compareAndSet(i, null, lockInfo2)) {
                    if (atomicReferenceArray.get(i) != null) {
                        break;
                    }
                }
                lockInfo = lockInfo2;
                break loop0;
            }
            break;
        }
        int iMyTid = Process.myTid();
        if (iMyTid == this.mainTid) {
            lockInfo.upgrade();
        } else {
            lockInfo.add(iMyTid);
        }
    }

    public LockHelper(int i, IThreadScheduler iThreadScheduler) {
        this.mainTid = i;
        this.threadScheduler = iThreadScheduler;
    }
}
