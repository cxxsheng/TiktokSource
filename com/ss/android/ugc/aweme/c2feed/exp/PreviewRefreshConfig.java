package com.ss.android.ugc.aweme.c2feed.exp;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class PreviewRefreshConfig {

    @SerializedName("enable")
    public int enable;

    @SerializedName("refresh_time_threshold")
    public long refreshTimeThre = 60;

    @SerializedName("need_animation")
    public int needAnim = 1;

    @SerializedName("animated_time")
    public float animTime = 0.2f;

    public final float getAnimTime() {
        return this.animTime;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final int getNeedAnim() {
        return this.needAnim;
    }

    public final long getRefreshTimeThre() {
        return this.refreshTimeThre;
    }

    public final void setAnimTime(float f) {
        this.animTime = f;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setNeedAnim(int i) {
        this.needAnim = i;
    }

    public final void setRefreshTimeThre(long j) {
        this.refreshTimeThre = j;
    }
}
