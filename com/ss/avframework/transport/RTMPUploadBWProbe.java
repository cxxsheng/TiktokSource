package com.ss.avframework.transport;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class RTMPUploadBWProbe extends NativeObject {
    public Listener mListener;
    public Transport.EventObserver mObserver;

    public interface Listener {
        void onMessage(int i, int i2, long j, String str);
    }

    private native int nativeCreate(boolean z, boolean z2);

    private native void nativeOnEvent(int i, int i2, long j, String str);

    private native void nativeSendLogInfo(String str);

    private native void nativeSetParameter(TEBundle tEBundle, TEBundle tEBundle2, String str);

    private native void nativeStartBWTest(String str, boolean z, String str2, String str3);

    private native void nativeStartPrePushStream(String str);

    private native void nativeStopBWTest();

    public void stopBWTest() {
        nativeStopBWTest();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mListener = null;
        super.release();
    }

    public void SendLogInfo(String str) {
        nativeSendLogInfo(str);
    }

    public void startPrePushStream(String str) {
        nativeStartPrePushStream(str);
    }

    public void setParameter(TEBundle tEBundle, TEBundle tEBundle2, String str) {
        nativeSetParameter(tEBundle, tEBundle2, str);
    }

    public RTMPUploadBWProbe(boolean z, boolean z2, Listener listener) {
        this.mListener = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTMPUploadBWProbe.<init>: listener ");
        sb.append(listener);
        AVLog.ioi("RTMPUploadBWProbe", StringBuilderCache.release(sb));
        nativeCreate(z, z2);
    }

    public void OnEvent(int i, int i2, long j, String str) {
        nativeOnEvent(i, i2, j, str);
    }

    public void startBWTest(String str, boolean z, String str2, String str3) {
        nativeStartBWTest(str, z, str2, str3);
    }

    private void onMessage(int i, int i2, long j, String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage from c++ RTMPUploadBWProbe code1: ");
            sb.append(i);
            sb.append(" , code2: ");
            sb.append(i2);
            sb.append(" , code3 : ");
            sb.append(j);
            sb.append(", msg: ");
            sb.append(str);
            AVLog.logKibana(4, "RTMPUploadBWProbe", StringBuilderCache.release(sb), null);
            listener.onMessage(i, i2, j, str);
        }
    }
}
