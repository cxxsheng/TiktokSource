package com.bytedance.velivepusher.app;

import X.InterfaceC627330OcK;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class LiveCoreApp {
    public static WeakReference<InterfaceC627330OcK> exceptionProcessor;
    public static boolean inited;

    public static native void nativeCheckMemory(boolean z, boolean z2);

    public static native int nativeCoreObjectAddRef(long j);

    public static native void nativeCoreObjectDecRef(long j);

    public static native void nativeDeInit();

    public static native int nativeGetIntProp(long j, String str);

    public static native Object nativeGetObjectProp(long j, String str);

    public static native void nativeInit();

    public static native void nativeReleaseObject(long j);

    public static native void nativeSetFloatArrayProp(long j, String str, float[] fArr, int i);

    public static native void nativeSetFloatArrayPropCpp(long j, String str, float[] fArr, int i);

    public static native void nativeSetIntProp(long j, String str, int i);

    public static native void nativeSetStringArrayProp(long j, String str, String[] strArr, int i);

    public static native void nativeSetStringProp(long j, String str, String str2);

    public static void init() {
        nativeInit();
    }

    public static void setExceptionProcessor(InterfaceC627330OcK interfaceC627330OcK) {
        exceptionProcessor = new WeakReference<>(interfaceC627330OcK);
    }

    public static void onJniException(Throwable th, String str) {
        InterfaceC627330OcK interfaceC627330OcK;
        WeakReference<InterfaceC627330OcK> weakReference = exceptionProcessor;
        if (weakReference != null && (interfaceC627330OcK = weakReference.get()) != null && th != null) {
            interfaceC627330OcK.onJniException(th, str);
        }
    }
}
