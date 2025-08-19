package com.ss.avframework.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class JniCommon {
    public static native void nativeAddRef(long j);

    public static native ByteBuffer nativeAllocateByteBuffer(long j);

    public static native void nativeFreeByteBuffer(ByteBuffer byteBuffer);

    public static native void nativeReleaseRef(long j);

    public static ByteBuffer allocateDirectByteBuffer(int i) {
        try {
            return ByteBuffer.allocateDirect(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ut.JniCommon", "allocateDirectByteBuffer", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
