package com.ss.avframework.transport;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class ABRManager extends NativeObject {
    public Listener mListener;

    public interface Listener {
        void onMessage(int i, int i2, long j, String str);
    }

    private native int nativeCreate();

    private native int nativeSetABRLevelRange(int i, int i2);

    private native void nativeSetParameter(int i, int i2, String str);

    private native void nativeSetValid(boolean z);

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mListener = null;
        super.release();
    }

    public void setValid(boolean z) {
        nativeSetValid(z);
    }

    public ABRManager(Listener listener) {
        this.mListener = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABRManager <init>: listener ");
        sb.append(listener);
        AVLog.ioi("ABRManager", StringBuilderCache.release(sb));
        nativeCreate();
    }

    public void setABRLevelRange(int i, int i2) {
        nativeSetABRLevelRange(i, i2);
    }

    public void setParameter(int i, int i2, String str) {
        nativeSetParameter(i, i2, str);
    }

    private void onMessage(int i, int i2, long j, String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage from c++ ABRManager code1: ");
            sb.append(i);
            sb.append(" , code2: ");
            sb.append(i2);
            sb.append(" , code3 : ");
            sb.append(j);
            sb.append(", msg: ");
            sb.append(str);
            AVLog.logKibana(4, "ABRManager", StringBuilderCache.release(sb), null);
            listener.onMessage(i, i2, j, str);
        }
    }
}
