package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;

/* loaded from: classes49.dex */
public final class ZipLong implements Cloneable {
    public final long value;
    public static final ZipLong CFH_SIG = new ZipLong(33639248);
    public static final ZipLong LFH_SIG = new ZipLong(67324752);
    public static final ZipLong DD_SIG = new ZipLong(134695760);
    public static final ZipLong ZIP64_MAGIC = new ZipLong(4294967295L);

    public int hashCode() {
        return (int) this.value;
    }

    public long getValue() {
        return this.value;
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip7", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZipLong value: ");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public ZipLong(byte[] bArr) {
        this(bArr, 0);
    }

    public static byte[] getBytes(long j) {
        byte[] bArr = new byte[4];
        putLong(j, bArr, 0);
        return bArr;
    }

    public static long getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public ZipLong(long j) {
        this.value = j;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ZipLong) && this.value == ((ZipLong) obj).getValue()) {
            return true;
        }
        return false;
    }

    public void putLong(byte[] bArr, int i) {
        putLong(this.value, bArr, i);
    }

    public ZipLong(byte[] bArr, int i) {
        this.value = getValue(bArr, i);
    }

    public static long getValue(byte[] bArr, int i) {
        return ((bArr[i + 3] << 24) & EnvExperiment.NORMAL_THREAD_COUNT_MASK) + ((bArr[i + 2] << 16) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) + ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255);
    }

    public static void putLong(long j, byte[] bArr, int i) {
        int i2 = i + 1;
        bArr[i] = (byte) (255 & j);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((65280 & j) >> 8);
        bArr[i3] = (byte) ((EnvExperiment.LOW_THREAD_COUNT_MASK & j) >> 16);
        bArr[i3 + 1] = (byte) ((j & EnvExperiment.NORMAL_THREAD_COUNT_MASK) >> 24);
    }
}
