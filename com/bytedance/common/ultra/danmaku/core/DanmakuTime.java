package com.bytedance.common.ultra.danmaku.core;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuTime {
    public static final int $stable = 8;
    public long playTime;
    public long videoTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.videoTime), Long.valueOf(this.playTime)};
    }

    public final DanmakuTime copy(long j, long j2) {
        return new DanmakuTime(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DanmakuTime) {
            return CheckNpe.checkEqual(((DanmakuTime) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DanmakuTime:%s,%s", getObjects());
    }

    public final long getPlayTime() {
        return this.playTime;
    }

    public final long getVideoTime() {
        return this.videoTime;
    }

    public final void setPlayTime(long j) {
        this.playTime = j;
    }

    public final void setVideoTime(long j) {
        this.videoTime = j;
    }

    public final DanmakuTime plus(long j) {
        return copy(this.videoTime + j, this.playTime + j);
    }

    public DanmakuTime(long j, long j2) {
        this.videoTime = j;
        this.playTime = j2;
    }

    public final List<DanmakuTime> getStepList(DanmakuTime end, long j) {
        Intrinsics.checkNotNullParameter(end, "end");
        ArrayList arrayList = new ArrayList();
        if (this.videoTime <= end.videoTime && this.playTime <= end.playTime) {
            DanmakuTime danmakuTimePlus = this;
            while (danmakuTimePlus.playTime < end.playTime && danmakuTimePlus.videoTime < end.videoTime) {
                arrayList.add(danmakuTimePlus);
                danmakuTimePlus = danmakuTimePlus.plus(j);
            }
        }
        return arrayList;
    }
}
