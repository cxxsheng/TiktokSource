package com.ss.android.ugc.aweme.innerpush.api.model;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes44.dex */
public final class InnerPushExitCheckInfo {
    public String dimension;
    public String name;
    public int notClickCount;
    public long notClickExitPeriod;
    public int slideCount;
    public long slideExitPeriod;

    public final String getDimension() {
        return this.dimension;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNotClickCount() {
        return this.notClickCount;
    }

    public final long getNotClickExitPeriod() {
        return this.notClickExitPeriod;
    }

    public final int getSlideCount() {
        return this.slideCount;
    }

    public final long getSlideExitPeriod() {
        return this.slideExitPeriod;
    }

    public InnerPushExitCheckInfo() {
        this(null, null, UserPublishActiveness.INVALID_VALUE, 0L, UserPublishActiveness.INVALID_VALUE, 0L);
    }

    public final void setDimension(String str) {
        this.dimension = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNotClickCount(int i) {
        this.notClickCount = i;
    }

    public final void setNotClickExitPeriod(long j) {
        this.notClickExitPeriod = j;
    }

    public final void setSlideCount(int i) {
        this.slideCount = i;
    }

    public final void setSlideExitPeriod(long j) {
        this.slideExitPeriod = j;
    }

    public InnerPushExitCheckInfo(String str, String str2, int i, long j, int i2, long j2) {
        this.dimension = str;
        this.name = str2;
        this.notClickCount = i;
        this.notClickExitPeriod = j;
        this.slideCount = i2;
        this.slideExitPeriod = j2;
    }
}
