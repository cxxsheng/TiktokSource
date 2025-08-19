package com.bytedance.bdp.appbase.service.protocol.media.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioRecorderConfig {
    public long LIZ;
    public int LIZIZ;
    public int LIZJ;
    public short LIZLLL;
    public String LJ;
    public int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Short.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final AudioRecorderConfig copy(long j, int i, int i2, short s, String format, int i3) {
        Intrinsics.checkNotNullParameter(format, "format");
        return new AudioRecorderConfig(j, i, i2, s, format, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AudioRecorderConfig) {
            return CheckNpe.checkEqual(((AudioRecorderConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AudioRecorderConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final long getDuration() {
        return this.LIZ;
    }

    public final int getEncodeBitRate() {
        return this.LIZJ;
    }

    public final String getFormat() {
        return this.LJ;
    }

    public final int getFrameSize() {
        return this.LJFF;
    }

    public final short getNumberOfChannels() {
        return this.LIZLLL;
    }

    public final int getSampleRate() {
        return this.LIZIZ;
    }

    public final void setDuration(long j) {
        this.LIZ = j;
    }

    public final void setEncodeBitRate(int i) {
        this.LIZJ = i;
    }

    public final void setFrameSize(int i) {
        this.LJFF = i;
    }

    public final void setNumberOfChannels(short s) {
        this.LIZLLL = s;
    }

    public final void setSampleRate(int i) {
        this.LIZIZ = i;
    }

    public final void setFormat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public AudioRecorderConfig(long j, int i, int i2, short s, String format, int i3) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = s;
        this.LJ = format;
        this.LJFF = i3;
    }
}
