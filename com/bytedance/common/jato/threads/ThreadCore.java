package com.bytedance.common.jato.threads;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class ThreadCore {
    public static boolean blockGc() {
        return ThreadNative.nativeSuspendThreadByName("HeapTaskDaemon");
    }

    public static boolean resumeGc() {
        return ThreadNative.nativeResumeThreadByName("HeapTaskDaemon");
    }

    public static void blockJit() {
        ThreadInfo[] threadInfoArrNativeGetAllThreadInfo = ThreadNative.nativeGetAllThreadInfo(false);
        if (threadInfoArrNativeGetAllThreadInfo != null && threadInfoArrNativeGetAllThreadInfo.length != 0) {
            for (ThreadInfo threadInfo : threadInfoArrNativeGetAllThreadInfo) {
                String threadName = threadInfo.getThreadName();
                if (threadName != null && threadName.startsWith("Jit thread pool worker thread")) {
                    ThreadNative.nativeSuspendThread(threadInfo.getTid());
                }
            }
        }
    }

    public static void resumeJit() {
        ThreadInfo[] threadInfoArrNativeGetAllThreadInfo = ThreadNative.nativeGetAllThreadInfo(false);
        if (threadInfoArrNativeGetAllThreadInfo != null && threadInfoArrNativeGetAllThreadInfo.length != 0) {
            for (ThreadInfo threadInfo : threadInfoArrNativeGetAllThreadInfo) {
                String threadName = threadInfo.getThreadName();
                if (threadName != null && threadName.startsWith("Jit thread pool worker thread")) {
                    ThreadNative.nativeResumeThread(threadInfo.getTid());
                }
            }
        }
    }

    public static List<ThreadStats> getAllThreadStats() throws NoSuchMethodException, SecurityException {
        byte[] bArr;
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.apache.harmony.dalvik.ddmc.DdmVmInternal").getDeclaredMethod("getThreadStats", new Class[0]);
            declaredMethod.setAccessible(true);
            bArr = (byte[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.threads.ThreadCore", "getAllThreadStats", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, bArr.length);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        byteBufferWrap.get();
        byteBufferWrap.get();
        int i = byteBufferWrap.getShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new ThreadStats(byteBufferWrap.getInt(), byteBufferWrap.get() & 255, byteBufferWrap.getInt(), byteBufferWrap.getInt(), byteBufferWrap.getInt(), byteBufferWrap.get() & 255));
        }
        return arrayList;
    }

    public static ThreadInfo[] getAllThreadInfo(boolean z) {
        return ThreadNative.nativeGetAllThreadInfo(z);
    }

    public static boolean resumeThread(String str) {
        return ThreadNative.nativeResumeThreadByName(str);
    }

    public static boolean suspendThread(String str) {
        return ThreadNative.nativeSuspendThreadByName(str);
    }

    public static int[] getThreadStats(Thread thread) {
        int iNativeGetThreadTid = ThreadNative.nativeGetThreadTid(thread);
        if (iNativeGetThreadTid > 0) {
            return ThreadNative.nativeGetThreadStats(iNativeGetThreadTid);
        }
        return null;
    }

    public static boolean resumeThread(Thread thread) {
        int iNativeGetThreadTid = ThreadNative.nativeGetThreadTid(thread);
        if (iNativeGetThreadTid > 0) {
            return ThreadNative.nativeResumeThread(iNativeGetThreadTid);
        }
        return false;
    }

    public static boolean suspendThread(Thread thread) {
        int iNativeGetThreadTid = ThreadNative.nativeGetThreadTid(thread);
        if (iNativeGetThreadTid > 0) {
            return ThreadNative.nativeSuspendThread(iNativeGetThreadTid);
        }
        return false;
    }

    public static void biasedMainThread(int i, int i2, int i3, int i4) {
        ThreadNative.nativeBiasedMainThread(i, i2, i3, i4);
    }
}
