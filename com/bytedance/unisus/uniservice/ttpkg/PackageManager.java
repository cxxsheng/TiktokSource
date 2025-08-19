package com.bytedance.unisus.uniservice.ttpkg;

import com.bytedance.unisus.uniservice.ErrorCodeException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class PackageManager {
    public static final PackageManager INSTANCE = new PackageManager();

    @JvmStatic
    public static final native void closeHandle(long j);

    @JvmStatic
    public static final native long jniOpen(String str);

    @JvmStatic
    public static final native long jniOpenStreaming(String str, String str2, String str3);

    @JvmStatic
    public static final native int maxBytes(long j);

    @JvmStatic
    public static final native long openForRead(long j, String str);

    @JvmStatic
    public static final native void read(long j, String str, Function2<? super ErrorCodeException, ? super byte[], Unit> function2);

    @JvmStatic
    public static final native byte[] readSync(long j, String str);

    @JvmStatic
    public static final native int readerFill(long j, byte[] bArr, int i, int i2, int i3);

    @JvmStatic
    public static final native byte readerReadOneByte(long j, int i);

    @JvmStatic
    public static final PackageFile open(String str) {
        return new PackageFile(jniOpen(str));
    }

    @JvmStatic
    public static final PackageFile openStreaming(String str, String str2, String str3) {
        return new PackageFile(jniOpenStreaming(str, str2, str3));
    }
}
