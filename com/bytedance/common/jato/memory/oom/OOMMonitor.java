package com.bytedance.common.jato.memory.oom;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.gc.GCListener;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class OOMMonitor {
    public volatile boolean inited;
    public OOMListener mListener;
    public volatile GCListener[] listeners = new GCListener[1];
    public final AtomicInteger listenerCount = new AtomicInteger(0);

    public static final class InstanceHolder {
        public static final OOMMonitor sInstance = new OOMMonitor();
    }

    public interface OOMListener {
        void onNativeOOMReport();
    }

    private native void init();

    public static OOMMonitor getInstance() {
        return InstanceHolder.sInstance;
    }

    private void dispatchOOM() {
        OOMListener oOMListener = this.mListener;
        if (oOMListener != null) {
            oOMListener.onNativeOOMReport();
        }
    }

    public OOMMonitor() {
        tryInit();
    }

    private synchronized void tryInit() {
        if (!this.inited) {
            if (JatoNativeLoader.loadLibrary()) {
                init();
            }
            this.inited = true;
        }
    }

    public void setListener(OOMListener oOMListener) {
        this.mListener = oOMListener;
    }
}
