package com.bytedance.crash.resource;

import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class NativeResourceMonitor {
    public static native int nFakeOpen(String str);

    public static native int nFdTrackDoCommand(int i);

    public static native int nFdTrackDumpNative(int i, String str);

    public static native int nFdTrackGetFdCount(int i);

    public static native int nNativeBridgeInit(int i, int i2, String str, String str2, String str3, String str4);

    public static native int nNativeDoCommnad(int i);

    public static native long nNativeGetHeapLeakSize();

    public static native long nNativeGetHeapSize();

    public static native void nNativeNeedDumpMemInfo(int i);

    public static native void nNativeSetDumpThreshold(long j);

    public static native void nNativeSetMinSizeByte(long j);

    public static native int nVmMonitorDoCommand(int i, int i2);

    public static native void nVmMonitorDumpMaps(String str);

    public static native int nVmMonitorDumpNative(int i, int i2, String str);

    public static native int nXasanInit(int i, String str, String str2);

    public static long LJFF() {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1L;
        }
        return nNativeGetHeapLeakSize();
    }

    public static long LJI() {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1L;
        }
        return nNativeGetHeapSize();
    }

    public static int LIZJ(int i) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1;
        }
        return nFdTrackDoCommand(i);
    }

    public static int LIZLLL(int i) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1;
        }
        return nFdTrackGetFdCount(i);
    }

    public static int LJ(int i) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1;
        }
        return nNativeDoCommnad(i);
    }

    public static void LJIIIIZZ(String str) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return;
        }
        nVmMonitorDumpMaps(str);
    }

    public static int LJII(int i, int i2) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return -1;
        }
        return nVmMonitorDoCommand(i, i2);
    }

    public static void LIZIZ(int i, String str, String str2) {
        if (!NativeBridge.LJJIJIIJIL()) {
            return;
        }
        nXasanInit(i, str, str2);
    }

    public static int LIZ(int i, int i2, String str, String str2, String str3, String str4) {
        if (!NativeBridge.LJJIJIIJIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorType:");
            sb.append(i2);
            sb.append(" soName:");
            sb.append(str);
            StringBuilderCache.release(sb);
            return -1;
        }
        return nNativeBridgeInit(i, i2, str, str2, str3, str4);
    }
}
