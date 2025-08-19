package com.relax.embedding.module;

import X.C1780420wK5;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class NativeModuleCallback {
    public long mPtr;
    public boolean mWithCodec;
    public Handler mainHandler;

    private native void nativeOnInvokeFailed(long j, int i, String str);

    private native void nativeOnInvokeSucceeded(long j, byte[] bArr);

    private native void nativeOnInvokeSucceededNoCodec(long j, Object obj);

    public native void nativeDestroyNativeModuleCallback(long j);

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public void destroy() {
        final long j = this.mPtr;
        if (j != 0) {
            this.mainHandler.post(new Runnable() { // from class: X.0wK8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.nativeDestroyNativeModuleCallback(j);
                }
            });
            this.mPtr = 0L;
        }
    }

    public void onSucceeded(Object obj) {
        if (this.mWithCodec) {
            ByteBuffer byteBufferLIZIZ = C1780420wK5.LIZIZ(obj);
            byteBufferLIZIZ.flip();
            byte[] bArr = new byte[byteBufferLIZIZ.remaining()];
            byteBufferLIZIZ.get(bArr);
            nativeOnInvokeSucceeded(this.mPtr, bArr);
            return;
        }
        nativeOnInvokeSucceededNoCodec(this.mPtr, obj);
    }

    public void onFailed(int i, String str) {
        nativeOnInvokeFailed(this.mPtr, i, str);
    }

    public NativeModuleCallback(long j, boolean z) {
        this.mWithCodec = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NativeModuleCallback_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.mPtr = j;
        this.mWithCodec = z;
    }
}
