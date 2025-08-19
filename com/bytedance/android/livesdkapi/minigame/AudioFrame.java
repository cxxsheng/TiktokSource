package com.bytedance.android.livesdkapi.minigame;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudioFrame implements Serializable {
    public int bitWidth;
    public int channel;
    public ByteBuffer data;
    public int sampleCount;
    public int sampleHZ;
    public long timestamp;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.sampleHZ), Integer.valueOf(this.channel), Integer.valueOf(this.bitWidth), Integer.valueOf(this.sampleCount), Long.valueOf(this.timestamp), this.data};
    }

    public final AudioFrame copy(int i, int i2, int i3, int i4, long j, ByteBuffer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new AudioFrame(i, i2, i3, i4, j, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AudioFrame) {
            return CheckNpe.checkEqual(((AudioFrame) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AudioFrame:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBitWidth() {
        return this.bitWidth;
    }

    public final int getChannel() {
        return this.channel;
    }

    public final ByteBuffer getData() {
        return this.data;
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public final int getSampleHZ() {
        return this.sampleHZ;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setBitWidth(int i) {
        this.bitWidth = i;
    }

    public final void setChannel(int i) {
        this.channel = i;
    }

    public final void setSampleCount(int i) {
        this.sampleCount = i;
    }

    public final void setSampleHZ(int i) {
        this.sampleHZ = i;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setData(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
        this.data = byteBuffer;
    }

    public AudioFrame(int i, int i2, int i3, int i4, long j, ByteBuffer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.sampleHZ = i;
        this.channel = i2;
        this.bitWidth = i3;
        this.sampleCount = i4;
        this.timestamp = j;
        this.data = data;
    }
}
