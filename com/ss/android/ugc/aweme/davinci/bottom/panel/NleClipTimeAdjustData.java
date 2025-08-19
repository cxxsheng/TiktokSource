package com.ss.android.ugc.aweme.davinci.bottom.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class NleClipTimeAdjustData {
    public long duration;
    public long endTime;
    public String id;
    public float speed;
    public long startTime;

    private Object[] getObjects() {
        return new Object[]{this.id, Long.valueOf(this.startTime), Long.valueOf(this.endTime), Float.valueOf(this.speed), Long.valueOf(this.duration)};
    }

    public final NleClipTimeAdjustData copy(String id, long j, long j2, float f, long j3) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new NleClipTimeAdjustData(id, j, j2, f, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NleClipTimeAdjustData) {
            return CheckNpe.checkEqual(((NleClipTimeAdjustData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NleClipTimeAdjustData:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public NleClipTimeAdjustData(String id, long j, long j2, float f, long j3) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.startTime = j;
        this.endTime = j2;
        this.speed = f;
        this.duration = j3;
    }
}
