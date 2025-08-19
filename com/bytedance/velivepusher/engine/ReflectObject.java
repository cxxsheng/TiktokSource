package com.bytedance.velivepusher.engine;

/* loaded from: classes.dex */
public class ReflectObject {
    private native void nativeTest(int i, String str);

    public static native void nativeTestStatic(int i, String str);

    public static String[] getIpList(String str) {
        String[] strArr = {"TestCallback"};
        nativeTestStatic(0, strArr[0]);
        return strArr;
    }
}
