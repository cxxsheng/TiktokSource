package com.bytedance.jarvis.experience.metric.alloc;

import X.InterfaceC1262310iqQ;
import X.InterfaceC1262320iqR;
import Y.ARunnableS363S0100000_27;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.jarvis.experience.metric.EventLooper;
import com.bytedance.jarvis.experience.metric.SoLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public class JavaAllocAutoSignal {
    public static JavaAllocAutoSignal sInstance;
    public InterfaceC1262310iqQ getter;
    public Handler handler;
    public long lastBytes;
    public ConcurrentLinkedQueue<InterfaceC1262320iqR> handlers = new ConcurrentLinkedQueue<>();
    public boolean inited = false;
    public int sizeUnit = 4194304;
    public int countUnit = 104857;
    public int checkInterval = 100;
    public final Runnable checkRunnable = new ARunnableS363S0100000_27(this, 8);

    public static native void nativeCheck(long j);

    public static native void nativeInit(int i, int i2, int i3);

    public static native void start();

    public static native void stop();

    public long getCurrentBytes() {
        InterfaceC1262310iqQ interfaceC1262310iqQ = this.getter;
        if (interfaceC1262310iqQ != null) {
            return interfaceC1262310iqQ.getBytes();
        }
        return 0L;
    }

    public static JavaAllocAutoSignal getInstance() {
        if (sInstance == null) {
            synchronized (JavaAllocAutoSignal.class) {
                if (sInstance == null) {
                    sInstance = new JavaAllocAutoSignal();
                }
            }
        }
        return sInstance;
    }

    public boolean uninit() {
        if (!this.inited) {
            return true;
        }
        if (!SoLoader.hasInitialized()) {
            return false;
        }
        stop();
        if (this.getter == null) {
            JavaAllocDetailMetrics.LIZIZ().LJ();
        } else {
            QmiHandler.removeCallbacks2(this.handler, this.checkRunnable);
        }
        this.inited = false;
        return true;
    }

    public boolean init() {
        if (this.inited) {
            return true;
        }
        if (!SoLoader.hasInitialized() || !EventLooper.LIZ()) {
            return false;
        }
        start();
        nativeInit(this.sizeUnit, this.countUnit, this.checkInterval * 1000 * 1000);
        if (this.getter == null) {
            if (!JavaAllocDetailMetrics.LIZIZ().LIZLLL(8)) {
                return false;
            }
            this.inited = true;
            return true;
        }
        if (Looper.myLooper() == null) {
            return false;
        }
        if (this.handler == null) {
            this.handler = new QmiHandler("JavaAllocAutoSignal_init_handler");
        }
        this.lastBytes = getCurrentBytes();
        this.handler.postDelayed(this.checkRunnable, this.checkInterval);
        this.inited = true;
        return true;
    }

    public void addHandler(InterfaceC1262320iqR interfaceC1262320iqR) {
        this.handlers.add(interfaceC1262320iqR);
    }

    public void removeHandler(InterfaceC1262320iqR interfaceC1262320iqR) {
        this.handlers.remove(interfaceC1262320iqR);
        if (this.handlers.isEmpty()) {
            uninit();
        }
    }

    public void setConfig(int i, int i2, int i3, InterfaceC1262310iqQ interfaceC1262310iqQ) {
        this.sizeUnit = i;
        this.countUnit = i2;
        this.checkInterval = i3;
        this.getter = interfaceC1262310iqQ;
    }

    public static void notify(int i, float f, float f2, float f3, float f4) {
        getInstance().notifyInner(i, f, f2, f3, f4);
    }

    private void notifyInner(int i, float f, float f2, float f3, float f4) {
        if (this.inited && !this.handlers.isEmpty()) {
            Iterator<InterfaceC1262320iqR> it = this.handlers.iterator();
            while (it.hasNext()) {
                it.next().LIZ(f3, f4);
            }
        }
    }
}
