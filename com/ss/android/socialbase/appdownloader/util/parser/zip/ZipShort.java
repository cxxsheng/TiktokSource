package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public final class ZipShort implements Cloneable {
    public final int value;

    public static byte[] getBytes(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i & 65280) >> 8)};
    }

    public int getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value;
    }

    public byte[] getBytes() {
        byte[] bArr = new byte[2];
        putShort(this.value, bArr, 0);
        return bArr;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip5", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZipShort value: ");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public ZipShort(byte[] bArr) {
        this(bArr, 0);
    }

    public static int getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public ZipShort(int i) {
        this.value = i;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ZipShort) && this.value == ((ZipShort) obj).getValue()) {
            return true;
        }
        return false;
    }

    public ZipShort(byte[] bArr, int i) {
        this.value = getValue(bArr, i);
    }

    public static int getValue(byte[] bArr, int i) {
        return ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255);
    }

    public static void putShort(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i & 65280) >> 8);
    }
}
