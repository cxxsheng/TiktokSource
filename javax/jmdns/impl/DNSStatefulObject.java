package javax.jmdns.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public interface DNSStatefulObject {
    boolean advanceState(DNSTask dNSTask);

    void associateWithTask(DNSTask dNSTask, DNSState dNSState);

    boolean cancelState();

    boolean closeState();

    JmDNSImpl getDns();

    boolean isAnnounced();

    boolean isAnnouncing();

    boolean isAssociatedWithTask(DNSTask dNSTask, DNSState dNSState);

    boolean isCanceled();

    boolean isCanceling();

    boolean isClosed();

    boolean isClosing();

    boolean isProbing();

    boolean recoverState();

    void removeAssociationWithTask(DNSTask dNSTask);

    boolean revertState();

    boolean waitForAnnounced(long j);

    boolean waitForCanceled(long j);

    public static class DefaultImplementation extends ReentrantLock implements DNSStatefulObject {
        public static final String TAG = DefaultImplementation.class.getSimpleName();
        public static final long serialVersionUID = -3264781576883412227L;
        public volatile JmDNSImpl _dns;
        public volatile DNSTask _task;
        public volatile DNSState _state = DNSState.PROBING_1;
        public final DNSStatefulObjectSemaphore _announcing = new DNSStatefulObjectSemaphore("Announce");
        public final DNSStatefulObjectSemaphore _canceling = new DNSStatefulObjectSemaphore("Cancel");

        @Override // javax.jmdns.impl.DNSStatefulObject
        public JmDNSImpl getDns() {
            return this._dns;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isAnnounced() {
            return this._state.isAnnounced();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isAnnouncing() {
            return this._state.isAnnouncing();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isCanceled() {
            return this._state.isCanceled();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isCanceling() {
            return this._state.isCanceling();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isClosed() {
            return this._state.isClosed();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isClosing() {
            return this._state.isClosing();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean isProbing() {
            return this._state.isProbing();
        }

        private boolean willCancel() {
            if (!this._state.isCanceled() && !this._state.isCanceling()) {
                return false;
            }
            return true;
        }

        private boolean willClose() {
            if (!this._state.isClosed() && !this._state.isClosing()) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean recoverState() {
            lock();
            try {
                setState(DNSState.PROBING_1);
                setTask(null);
                unlock();
                return false;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean cancelState() {
            boolean z = false;
            if (!willCancel()) {
                lock();
                try {
                    if (!willCancel()) {
                        setState(DNSState.CANCELING_1);
                        setTask(null);
                        z = true;
                    }
                } finally {
                    unlock();
                }
            }
            return z;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean closeState() {
            boolean z = false;
            if (!willClose()) {
                lock();
                try {
                    if (!willClose()) {
                        setState(DNSState.CLOSING);
                        setTask(null);
                        z = true;
                    }
                } finally {
                    unlock();
                }
            }
            return z;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean revertState() {
            if (!willCancel()) {
                lock();
                try {
                    if (!willCancel()) {
                        setState(this._state.revert());
                        setTask(null);
                    }
                    return true;
                } finally {
                    unlock();
                }
            }
            return true;
        }

        @Override // java.util.concurrent.locks.ReentrantLock
        public String toString() {
            String strRelease;
            String strRelease2 = "NO DNS";
            try {
                StringBuilder sb = StringBuilderCache.get();
                if (this._dns == null) {
                    strRelease = "NO DNS";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DNS: ");
                    sb2.append(this._dns.getName());
                    sb2.append(" [");
                    sb2.append(this._dns.getInetAddress());
                    sb2.append("]");
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                sb.append(" state: ");
                sb.append(this._state);
                sb.append(" task: ");
                sb.append(this._task);
                return StringBuilderCache.release(sb);
            } catch (IOException unused) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (this._dns != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("DNS: ");
                    sb4.append(this._dns.getName());
                    strRelease2 = StringBuilderCache.release(sb4);
                }
                sb3.append(strRelease2);
                sb3.append(" state: ");
                sb3.append(this._state);
                sb3.append(" task: ");
                sb3.append(this._task);
                return StringBuilderCache.release(sb3);
            }
        }

        public void setDns(JmDNSImpl jmDNSImpl) {
            this._dns = jmDNSImpl;
        }

        public void setTask(DNSTask dNSTask) {
            this._task = dNSTask;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public void removeAssociationWithTask(DNSTask dNSTask) {
            if (this._task == dNSTask) {
                lock();
                try {
                    if (this._task == dNSTask) {
                        setTask(null);
                    }
                } finally {
                    unlock();
                }
            }
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean advanceState(DNSTask dNSTask) {
            if (this._task == dNSTask) {
                lock();
                try {
                    if (this._task == dNSTask) {
                        setState(this._state.advance());
                    } else {
                        String str = TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Trying to advance state whhen not the owner. owner: ");
                        sb.append(this._task);
                        sb.append(" perpetrator: ");
                        sb.append(dNSTask);
                        JmdnsLogger.warn(str, StringBuilderCache.release(sb));
                    }
                    return true;
                } finally {
                    unlock();
                }
            }
            return true;
        }

        public void setState(DNSState dNSState) {
            lock();
            try {
                this._state = dNSState;
                if (isAnnounced()) {
                    this._announcing.signalEvent();
                }
                if (isCanceled()) {
                    this._canceling.signalEvent();
                    this._announcing.signalEvent();
                }
            } finally {
                unlock();
            }
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean waitForCanceled(long j) throws InterruptedException {
            if (!isCanceled()) {
                this._canceling.waitForEvent(j);
            }
            if (!isCanceled()) {
                this._canceling.waitForEvent(10L);
                if (!isCanceled() && !willClose()) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Wait for canceled timed out: ");
                    sb.append(this);
                    JmdnsLogger.warn(str, StringBuilderCache.release(sb));
                }
            }
            return isCanceled();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public boolean waitForAnnounced(long j) throws InterruptedException {
            if (!isAnnounced() && !willCancel()) {
                this._announcing.waitForEvent(j + 10);
            }
            if (!isAnnounced()) {
                this._announcing.waitForEvent(10L);
                if (!isAnnounced()) {
                    if (!willCancel() && !willClose()) {
                        String str = TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Wait for announced timed out: ");
                        sb.append(this);
                        JmdnsLogger.warn(str, StringBuilderCache.release(sb));
                    } else {
                        String str2 = TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Wait for announced cancelled: ");
                        sb2.append(this);
                        JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                    }
                }
            }
            return isAnnounced();
        }

        @Override // javax.jmdns.impl.DNSStatefulObject
        public void associateWithTask(DNSTask dNSTask, DNSState dNSState) {
            if (this._task == null && this._state == dNSState) {
                lock();
                try {
                    if (this._task == null && this._state == dNSState) {
                        setTask(dNSTask);
                    }
                } finally {
                    unlock();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
        @Override // javax.jmdns.impl.DNSStatefulObject
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean isAssociatedWithTask(javax.jmdns.impl.tasks.DNSTask r2, javax.jmdns.impl.constants.DNSState r3) {
            /*
                r1 = this;
                r1.lock()
                javax.jmdns.impl.tasks.DNSTask r0 = r1._task     // Catch: java.lang.Throwable -> L12
                if (r0 != r2) goto Ld
                javax.jmdns.impl.constants.DNSState r0 = r1._state     // Catch: java.lang.Throwable -> L12
                if (r0 != r3) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                r1.unlock()
                return r0
            L12:
                r0 = move-exception
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.DNSStatefulObject.DefaultImplementation.isAssociatedWithTask(javax.jmdns.impl.tasks.DNSTask, javax.jmdns.impl.constants.DNSState):boolean");
        }
    }

    /* loaded from: classes41.dex */
    public static final class DNSStatefulObjectSemaphore {
        public static final String TAG = DNSStatefulObjectSemaphore.class.getSimpleName();
        public final String _name;
        public final ConcurrentMap<Thread, Semaphore> _semaphores = new ConcurrentHashMap(50);

        public void signalEvent() {
            Collection<Semaphore> collectionValues = this._semaphores.values();
            for (Semaphore semaphore : collectionValues) {
                semaphore.release();
                collectionValues.remove(semaphore);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(1000);
            sb.append("Semaphore: ");
            sb.append(this._name);
            if (this._semaphores.size() == 0) {
                sb.append(" no semaphores.");
            } else {
                sb.append(" semaphores:\n");
                for (Map.Entry<Thread, Semaphore> entry : this._semaphores.entrySet()) {
                    sb.append("\tThread: ");
                    sb.append(entry.getKey().getName());
                    sb.append(' ');
                    sb.append(entry.getValue());
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        public DNSStatefulObjectSemaphore(String str) {
            this._name = str;
        }

        public void waitForEvent(long j) throws InterruptedException {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            if (this._semaphores.get(threadCurrentThread) == null) {
                Semaphore semaphore = new Semaphore(1, true);
                semaphore.drainPermits();
                this._semaphores.putIfAbsent(threadCurrentThread, semaphore);
            }
            try {
                this._semaphores.get(threadCurrentThread).tryAcquire(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception ");
                sb.append(e);
                JmdnsLogger.debug(str, StringBuilderCache.release(sb));
            }
        }
    }
}
