package com.bytedance.jarvis.trace.fps;

import X.C1260800inz;
import X.InterfaceC1260750inu;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public final class JankFrameObserver {
    public static final JankFrameObserver INSTANCE = new JankFrameObserver();
    public final List<InterfaceC1260750inu> frameEndListeners = new CopyOnWriteArrayList();
    public boolean started;

    public static native void nativeInit(int i);

    public static native void nativeUpdateLevel(int i);

    public synchronized void removeOnFrameEndListener(InterfaceC1260750inu interfaceC1260750inu) {
        synchronized (this.frameEndListeners) {
            this.frameEndListeners.remove(interfaceC1260750inu);
        }
    }

    public void addOnFrameEndListener(InterfaceC1260750inu interfaceC1260750inu) {
        synchronized (this.frameEndListeners) {
            this.frameEndListeners.add(interfaceC1260750inu);
            if (!this.started) {
                nativeInit(interfaceC1260750inu.getFrameDropLevel());
                this.started = true;
            } else {
                nativeUpdateLevel(interfaceC1260750inu.getFrameDropLevel());
            }
        }
    }

    public static void onFrameEnd(long j, long j2) {
        JankFrameObserver jankFrameObserver = INSTANCE;
        if (!jankFrameObserver.frameEndListeners.isEmpty()) {
            C1260800inz c1260800inz = new C1260800inz(j, j2);
            Iterator<InterfaceC1260750inu> it = jankFrameObserver.frameEndListeners.iterator();
            while (it.hasNext()) {
                it.next().onFrameEnd(c1260800inz);
            }
        }
    }
}
