package com.bytedance.common.jato.gc;

import android.os.HandlerThread;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class GCMonitor {
    public static AsyncCallbackThreadProvider asyncCallbackThreadProvider = null;
    public static int monitorFlags = 7;
    public final AtomicInteger asyncAllThreadWaitCount;
    public HandlerThread asyncCallbackThread;
    public final AtomicInteger asyncListenerCount;
    public GCListener[] asyncListeners;
    public final boolean inited;
    public final AtomicInteger syncAllThreadWaitCount;
    public final AtomicInteger syncListenerCount;
    public GCListener[] syncListeners;

    public interface AsyncCallbackThreadProvider {
        HandlerThread getHandlerThread();
    }

    public static final class InstanceHolder {
        public static final GCMonitor sInstance = new GCMonitor();
    }

    private native boolean init(int i);

    private native void notifyJavaCallbackCountChange(int i, int i2, int i3, int i4);

    private native boolean registerCallbackPtr(long j, long j2, long j3, boolean z);

    private native void setForceClearSoft(boolean z);

    private native boolean unregisterCallbackPtr(long j, long j2, long j3, boolean z);

    public native void initNotificationInWorkingThread();

    public static GCMonitor getInstance() {
        return InstanceHolder.sInstance;
    }

    public static class DefaultAsyncCallbackThreadProvider implements AsyncCallbackThreadProvider {
        public HandlerThread handlerThread;

        @Override // com.bytedance.common.jato.gc.GCMonitor.AsyncCallbackThreadProvider
        public HandlerThread getHandlerThread() {
            if (this.handlerThread == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("gc_notification");
                this.handlerThread = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
            }
            return this.handlerThread;
        }
    }

    private void ensureAsyncThreadInited() {
        if (this.asyncCallbackThread == null) {
            HandlerThread handlerThread = asyncCallbackThreadProvider.getHandlerThread();
            TransmitHandler transmitHandler = new TransmitHandler(handlerThread.getLooper());
            QmiHandler.setName2(transmitHandler, "GCMonitor_ensureAsyncThreadInited_handler");
            transmitHandler.post(new Runnable() { // from class: com.bytedance.common.jato.gc.GCMonitor.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GCMonitor.this.initNotificationInWorkingThread();
                }
            });
            this.asyncCallbackThread = handlerThread;
        }
    }

    public GCMonitor() {
        this.syncListeners = new GCListener[1];
        this.syncListenerCount = new AtomicInteger(0);
        this.syncAllThreadWaitCount = new AtomicInteger(0);
        this.asyncListeners = new GCListener[1];
        this.asyncListenerCount = new AtomicInteger(0);
        this.asyncAllThreadWaitCount = new AtomicInteger(0);
        if (asyncCallbackThreadProvider == null) {
            asyncCallbackThreadProvider = new DefaultAsyncCallbackThreadProvider();
        }
        this.inited = JatoNativeLoader.loadLibrary() && init(monitorFlags);
    }

    public static void setMonitorFlags(int i) {
        monitorFlags = i;
    }

    public boolean addListener(GCListener gCListener) {
        return addListener(gCListener, true);
    }

    public boolean removeListener(GCListener gCListener) {
        return removeListener(gCListener, true);
    }

    public static boolean setAsyncCallbackThreadProvider(AsyncCallbackThreadProvider asyncCallbackThreadProvider2) {
        if (asyncCallbackThreadProvider != null) {
            return false;
        }
        asyncCallbackThreadProvider = asyncCallbackThreadProvider2;
        return true;
    }

    public boolean setClearSoft(boolean z) {
        if (this.inited) {
            setForceClearSoft(z);
            return true;
        }
        return false;
    }

    public synchronized boolean addListener(GCListener gCListener, boolean z) {
        boolean z2 = false;
        if (gCListener != null) {
            if (this.inited) {
                if (!z) {
                    GCListener[] gCListenerArrRegisterInArray = registerInArray(gCListener, this.syncListeners, this.syncListenerCount, this.syncAllThreadWaitCount);
                    if (gCListenerArrRegisterInArray != null) {
                        if (gCListenerArrRegisterInArray != this.syncListeners) {
                            this.syncListeners = gCListenerArrRegisterInArray;
                        }
                        z2 = true;
                        notifyJavaCallbackCountChange(this.syncListenerCount.get(), this.asyncListenerCount.get(), this.syncAllThreadWaitCount.get(), this.asyncAllThreadWaitCount.get());
                    }
                    return z2;
                }
                GCListener[] gCListenerArrRegisterInArray2 = registerInArray(gCListener, this.asyncListeners, this.asyncListenerCount, this.asyncAllThreadWaitCount);
                if (gCListenerArrRegisterInArray2 != null) {
                    if (gCListenerArrRegisterInArray2 != this.asyncListeners) {
                        this.asyncListeners = gCListenerArrRegisterInArray2;
                    }
                    ensureAsyncThreadInited();
                    z2 = true;
                    notifyJavaCallbackCountChange(this.syncListenerCount.get(), this.asyncListenerCount.get(), this.syncAllThreadWaitCount.get(), this.asyncAllThreadWaitCount.get());
                }
                return z2;
            }
        }
        return false;
    }

    public synchronized boolean removeListener(GCListener gCListener, boolean z) {
        boolean zUnregisterInArray;
        if (gCListener != null) {
            if (this.inited) {
                if (z) {
                    zUnregisterInArray = unregisterInArray(gCListener, this.asyncListeners, this.asyncListenerCount, this.asyncAllThreadWaitCount);
                    if (zUnregisterInArray) {
                        ensureAsyncThreadInited();
                        notifyJavaCallbackCountChange(this.syncListenerCount.get(), this.asyncListenerCount.get(), this.syncAllThreadWaitCount.get(), this.asyncAllThreadWaitCount.get());
                    }
                    return zUnregisterInArray;
                }
                zUnregisterInArray = unregisterInArray(gCListener, this.syncListeners, this.syncListenerCount, this.syncAllThreadWaitCount);
                if (zUnregisterInArray) {
                    notifyJavaCallbackCountChange(this.syncListenerCount.get(), this.asyncListenerCount.get(), this.syncAllThreadWaitCount.get(), this.asyncAllThreadWaitCount.get());
                }
                return zUnregisterInArray;
            }
        }
        return false;
    }

    public synchronized boolean addNativeListener(long j, long j2, long j3, boolean z) {
        if (!this.inited || (j == 0 && j2 == 0 && j3 == 0)) {
            return false;
        }
        return registerCallbackPtr(j, j2, j3, z);
    }

    public synchronized boolean removeNativeListener(long j, long j2, long j3, boolean z) {
        if (!this.inited || (j == 0 && j2 == 0 && j3 == 0)) {
            return false;
        }
        return unregisterCallbackPtr(j, j2, j3, z);
    }

    private synchronized void dispatchGCStart(boolean z, int i, int i2, int i3) {
        GCListener[] gCListenerArr;
        AtomicInteger atomicInteger;
        if (z) {
            gCListenerArr = this.asyncListeners;
            atomicInteger = this.asyncListenerCount;
        } else {
            gCListenerArr = this.syncListeners;
            atomicInteger = this.syncListenerCount;
        }
        int i4 = atomicInteger.get();
        for (int i5 = 0; i5 < i4; i5++) {
            GCListener gCListener = gCListenerArr[i5];
            if (gCListener != null) {
                gCListener.onGCStart(i, i2, i3);
            }
        }
    }

    private GCListener[] registerInArray(GCListener gCListener, GCListener[] gCListenerArr, AtomicInteger atomicInteger, AtomicInteger atomicInteger2) {
        int i = atomicInteger.get();
        if (i == gCListenerArr.length) {
            GCListener[] gCListenerArr2 = new GCListener[i * 2];
            System.arraycopy(gCListenerArr, 0, gCListenerArr2, 0, i);
            gCListenerArr = gCListenerArr2;
        } else if (i > gCListenerArr.length) {
            return null;
        }
        gCListenerArr[i] = gCListener;
        if (!atomicInteger.compareAndSet(i, i + 1)) {
            return null;
        }
        if (!gCListener.callbackOnMainThreadWaitOnly()) {
            atomicInteger2.incrementAndGet();
        }
        return gCListenerArr;
    }

    private boolean unregisterInArray(GCListener gCListener, GCListener[] gCListenerArr, AtomicInteger atomicInteger, AtomicInteger atomicInteger2) {
        int i = atomicInteger.get();
        if (i == 0) {
            return false;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            if (gCListenerArr[i2] == gCListener) {
                if (i2 != -1) {
                    int i3 = i - 1;
                    if (atomicInteger.compareAndSet(i, i3)) {
                        if (!gCListener.callbackOnMainThreadWaitOnly()) {
                            atomicInteger2.decrementAndGet();
                        }
                        if (i2 < i3) {
                            gCListenerArr[i2] = gCListenerArr[i3];
                            return true;
                        }
                        return true;
                    }
                }
            } else {
                i2++;
            }
        }
        return false;
    }

    private synchronized void dispatchWaitGC(boolean z, boolean z2, int i, int i2, int i3) {
        GCListener[] gCListenerArr;
        AtomicInteger atomicInteger;
        if (z) {
            gCListenerArr = this.asyncListeners;
            atomicInteger = this.asyncListenerCount;
        } else {
            gCListenerArr = this.syncListeners;
            atomicInteger = this.syncListenerCount;
        }
        int i4 = atomicInteger.get();
        for (int i5 = 0; i5 < i4; i5++) {
            GCListener gCListener = gCListenerArr[i5];
            if (gCListener != null && (!gCListener.callbackOnMainThreadWaitOnly() || z2)) {
                gCListener.onWaitGc(i, i2, i3);
            }
        }
    }

    private synchronized void dispatchGCEnd(boolean z, int i, int i2, int i3, long j, boolean z2, long j2, long j3, long j4, long j5, long j6) {
        GCListener[] gCListenerArr;
        AtomicInteger atomicInteger;
        if (z) {
            gCListenerArr = this.asyncListeners;
            atomicInteger = this.asyncListenerCount;
        } else {
            gCListenerArr = this.syncListeners;
            atomicInteger = this.syncListenerCount;
        }
        int i4 = atomicInteger.get();
        for (int i5 = 0; i5 < i4; i5++) {
            GCListener gCListener = gCListenerArr[i5];
            if (gCListener != null) {
                gCListener.onGCEnd(i, i2, i3, j, z2, j2, j3, j4, j5, j6);
            }
        }
    }
}
