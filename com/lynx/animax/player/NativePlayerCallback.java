package com.lynx.animax.player;

/* loaded from: classes30.dex */
public class NativePlayerCallback {
    public static native void nativeOnError(long j, String str);

    public static void LIZ(long j, String str) {
        nativeOnError(j, str);
    }
}
