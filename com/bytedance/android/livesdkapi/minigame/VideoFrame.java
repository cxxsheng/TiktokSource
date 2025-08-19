package com.bytedance.android.livesdkapi.minigame;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VideoFrame implements Serializable {
    public int colorFormat;
    public ByteBuffer data;
    public int height;
    public long timestamp;
    public int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.colorFormat), Long.valueOf(this.timestamp), this.data};
    }

    public final VideoFrame copy(int i, int i2, int i3, long j, ByteBuffer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new VideoFrame(i, i2, i3, j, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoFrame) {
            return CheckNpe.checkEqual(((VideoFrame) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoFrame:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getColorFormat() {
        return this.colorFormat;
    }

    public final ByteBuffer getData() {
        return this.data;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setColorFormat(int i) {
        this.colorFormat = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setData(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
        this.data = byteBuffer;
    }

    public VideoFrame(int i, int i2, int i3, long j, ByteBuffer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.width = i;
        this.height = i2;
        this.colorFormat = i3;
        this.timestamp = j;
        this.data = data;
    }
}
