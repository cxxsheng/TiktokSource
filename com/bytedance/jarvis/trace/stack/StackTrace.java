package com.bytedance.jarvis.trace.stack;

/* loaded from: classes21.dex */
public class StackTrace {
    public static native long capture();

    public static native String[] symbolize(long[] jArr, long[] jArr2);
}
