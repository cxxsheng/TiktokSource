package com.bytedance.vmsdk.jsbridge;

/* loaded from: classes26.dex */
public class JSBridgeShellAndroid {
    public long mNativePtr;

    public static native long nativeCreateShellAndroid(JSModuleManager jSModuleManager);

    public static native void nativeEvaluateJS(long j, String str);

    public void evaluateJS(String str) {
        nativeEvaluateJS(this.mNativePtr, str);
    }

    public void init(JSModuleManager jSModuleManager) {
        this.mNativePtr = nativeCreateShellAndroid(jSModuleManager);
    }
}
