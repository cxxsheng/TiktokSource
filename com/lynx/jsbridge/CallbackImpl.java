package com.lynx.jsbridge;

import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableArray;
import com.lynx.tasm.base.LLog;

/* loaded from: classes26.dex */
public final class CallbackImpl implements Callback {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public boolean mInvoked = false;
    public long mNativePtr;

    private native void nativeInvoke(long j, WritableArray writableArray);

    private native void nativeReleaseNativePtr(long j);

    public void resetNativePtr() {
        this.mNativePtr = 0L;
    }

    public void finalize() throws Throwable {
        super.finalize();
        nativeReleaseNativePtr(this.mNativePtr);
    }

    public CallbackImpl(long j) {
        this.mNativePtr = j;
    }

    @Override // com.lynx.react.bridge.Callback
    public void invoke(Object... objArr) {
        LynxBridgeHook.INSTANCE.hookCallback(this, objArr);
        synchronized (this) {
            if (this.mInvoked) {
                LLog.report("LynxModule", "Illegal callback invocation from native module. This callback type only permits a single invocation from native code.");
                return;
            }
            this.mInvoked = true;
            long j = this.mNativePtr;
            if (j == 0) {
                LLog.e("LynxModule", "callback invoke failed: mNativePtr is NULL");
            } else {
                nativeInvoke(j, JavaOnlyArray.of(objArr));
            }
        }
    }

    public void invokeCallback(Object... objArr) {
        synchronized (this) {
            if (this.mInvoked) {
                LLog.report("LynxModule", "Illegal callback invocation from native module. This callback type only permits a single invocation from native code.");
                return;
            }
            this.mInvoked = true;
            long j = this.mNativePtr;
            if (j == 0) {
                LLog.e("LynxModule", "callback invoke failed: mNativePtr is NULL");
            } else {
                nativeInvoke(j, JavaOnlyArray.of(objArr));
            }
        }
    }
}
