package com.relax.runtime.gen;

/* loaded from: classes50.dex */
public class NativeModuleBridge {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native Object nativegetNativeModuleInfo(long j);

    private native void nativeinvokeWithCallback(long j, String str, Object obj, NativeModuleBridgeCallback nativeModuleBridgeCallback, String str2);
}
