package com.lynx.tasm.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes48.dex */
public class CleanupReference extends PhantomReference<Object> {
    public static final Thread sReaperThread;
    public static ConcurrentLinkedQueue sReaperThreadPendingRefs;
    public static Set<CleanupReference> sReaperThreadRefs;
    public static Set<CleanupReference> sUiThreadRefs;
    public final boolean mCleanupOnUiThread;
    public Runnable mCleanupTask;
    public static ReferenceQueue<Object> sGcQueue = new ReferenceQueue<>();
    public static Object sCleanupMonitor = new Object();

    public boolean hasCleanedUp() {
        if (this.mCleanupTask == null) {
            return true;
        }
        return false;
    }

    public static class LazyHolder {
        public static final Handler sHandler;

        static {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.lynx.tasm.base.CleanupReference.LazyHolder.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        com_lynx_tasm_base_CleanupReference$LazyHolder$1_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public void com_lynx_tasm_base_CleanupReference$LazyHolder$1_fork_by_async_handleMessage(Message message) {
                    try {
                        TraceEvent.beginSection("CleanupReference.LazyHolder.handleMessage");
                        CleanupReference cleanupReference = (CleanupReference) message.obj;
                        int i = message.what;
                        if (i != 1) {
                            if (i == 2) {
                                cleanupReference.runCleanupTaskInternal(CleanupReference.sUiThreadRefs);
                            } else {
                                LLog.e("CleanupReference", String.format("Bad message=%d", Integer.valueOf(i)));
                            }
                        } else {
                            CleanupReference.sUiThreadRefs.add(cleanupReference);
                        }
                        synchronized (CleanupReference.sCleanupMonitor) {
                            while (true) {
                                CleanupReference cleanupReference2 = (CleanupReference) CleanupReference.sGcQueue.poll();
                                if (cleanupReference2 != null) {
                                    if (!cleanupReference2.mCleanupOnUiThread) {
                                        CleanupReference.sReaperThreadPendingRefs.offer(cleanupReference2);
                                    } else {
                                        cleanupReference2.runCleanupTaskInternal(CleanupReference.sUiThreadRefs);
                                    }
                                } else {
                                    CleanupReference.sCleanupMonitor.notifyAll();
                                }
                            }
                        }
                    } finally {
                        TraceEvent.endSection("CleanupReference.LazyHolder.handleMessage");
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "CleanupReference$LazyHolder_<clinit>_sHandler");
            sHandler = transmitHandler;
        }
    }

    static {
        TransmitThread transmitThread = new TransmitThread("CleanupReference") { // from class: com.lynx.tasm.base.CleanupReference.1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_lynx_tasm_base_CleanupReference$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_lynx_tasm_base_CleanupReference$1_fork_by_async_run() {
                while (true) {
                    try {
                        CleanupReference cleanupReference = (CleanupReference) CleanupReference.sGcQueue.remove();
                        synchronized (CleanupReference.sCleanupMonitor) {
                            if (!cleanupReference.mCleanupOnUiThread) {
                                CleanupReference.sReaperThreadPendingRefs.offer(cleanupReference);
                            } else {
                                Message.obtain(LazyHolder.sHandler, 2, cleanupReference).sendToTarget();
                                CleanupReference.sCleanupMonitor.wait(500L);
                            }
                            while (true) {
                                CleanupReference cleanupReference2 = (CleanupReference) CleanupReference.sReaperThreadPendingRefs.poll();
                                if (cleanupReference2 == null) {
                                    break;
                                }
                                TraceEvent.beginSection("CleanupReference.ReaperThread.runCleanupTask");
                                cleanupReference2.runCleanupTaskInternal(CleanupReference.sReaperThreadRefs);
                                TraceEvent.endSection("CleanupReference.ReaperThread.runCleanupTask");
                            }
                        }
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Queue remove exception:");
                        sb.append(e.toString());
                        LLog.e("CleanupReference", StringBuilderCache.release(sb));
                    }
                }
            }
        };
        sReaperThread = transmitThread;
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
        sUiThreadRefs = new HashSet();
        sReaperThreadRefs = ConcurrentHashMap.newKeySet();
        sReaperThreadPendingRefs = new ConcurrentLinkedQueue();
    }

    public void cleanupNow() {
        if (!this.mCleanupOnUiThread) {
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
                TraceEvent.beginSection("CleanupReference.InvokingThread.runCleanupTask");
                runCleanupTaskInternal(sReaperThreadRefs);
                TraceEvent.endSection("CleanupReference.InvokingThread.runCleanupTask");
                return;
            }
            return;
        }
        handleOnUiThread(2);
    }

    public void runCleanupTaskInternal(Set<CleanupReference> set) {
        set.remove(this);
        Runnable runnable = this.mCleanupTask;
        this.mCleanupTask = null;
        if (runnable != null) {
            runnable.run();
        }
        clear();
    }

    private void handleOnUiThread(int i) {
        Message messageObtain = Message.obtain(LazyHolder.sHandler, i, this);
        if (Looper.myLooper() == messageObtain.getTarget().getLooper()) {
            messageObtain.getTarget().handleMessage(messageObtain);
            messageObtain.recycle();
        } else {
            messageObtain.sendToTarget();
        }
    }

    public CleanupReference(Object obj, Runnable runnable, boolean z) {
        super(obj, sGcQueue);
        this.mCleanupTask = runnable;
        this.mCleanupOnUiThread = z;
        if (!z) {
            sReaperThreadRefs.add(this);
        } else {
            handleOnUiThread(1);
        }
    }
}
