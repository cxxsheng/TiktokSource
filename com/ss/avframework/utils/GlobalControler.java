package com.ss.avframework.utils;

/* loaded from: classes8.dex */
public class GlobalControler {
    public static int mYuvBufferAlignment = 4;
    public static int mYuvConverterBufferPoolCnt;
    public static boolean mYuvConverterCpuPerfOpt;

    public static int getYuvBufferAlignment() {
        return mYuvBufferAlignment;
    }

    public static int getYuvConverterBufferPoolCnt() {
        return mYuvConverterBufferPoolCnt;
    }

    public static boolean getYuvConverterCpuPerfOpt() {
        return mYuvConverterCpuPerfOpt;
    }

    public static void setYuvBufferAlignment(int i) {
        mYuvBufferAlignment = i;
    }

    public static void setYuvConverterBufferPoolCnt(int i) {
        mYuvConverterBufferPoolCnt = i;
    }

    public static void setYuvConverterCpuPerfOpt(boolean z) {
        mYuvConverterCpuPerfOpt = z;
    }
}
