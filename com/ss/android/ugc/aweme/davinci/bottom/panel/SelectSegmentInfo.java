package com.ss.android.ugc.aweme.davinci.bottom.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SelectSegmentInfo {
    public long dropTime;
    public long duration;
    public long end;
    public final int height;
    public boolean isSelect;
    public final String key;
    public final String path;
    public float speed;
    public long start;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.key, this.path, Long.valueOf(this.start), Long.valueOf(this.end), Long.valueOf(this.duration), Float.valueOf(this.speed), Integer.valueOf(this.width), Integer.valueOf(this.height), Boolean.valueOf(this.isSelect), Long.valueOf(this.dropTime)};
    }

    public final SelectSegmentInfo copy(String key, String path, long j, long j2, long j3, float f, int i, int i2, boolean z, long j4) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        return new SelectSegmentInfo(key, path, j, j2, j3, f, i, i2, z, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectSegmentInfo) {
            return CheckNpe.checkEqual(((SelectSegmentInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SelectSegmentInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDropTime() {
        return this.dropTime;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPath() {
        return this.path;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final long getStart() {
        return this.start;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public SelectSegmentInfo() {
        this("", "", 0L, 0L, 0L, 1.0f, 0, 0, false, 0L);
    }

    public final void setDropTime(long j) {
        this.dropTime = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public SelectSegmentInfo(String key, String path, long j, long j2, long j3, float f, int i, int i2, boolean z, long j4) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        this.key = key;
        this.path = path;
        this.start = j;
        this.end = j2;
        this.duration = j3;
        this.speed = f;
        this.width = i;
        this.height = i2;
        this.isSelect = z;
        this.dropTime = j4;
    }
}
