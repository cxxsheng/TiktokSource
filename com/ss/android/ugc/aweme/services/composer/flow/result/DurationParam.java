package com.ss.android.ugc.aweme.services.composer.flow.result;

import java.io.Serializable;

/* loaded from: classes9.dex */
public final class DurationParam implements Serializable {
    public long duration;
    public String enterMethod;
    public int isClickAll;
    public int isPicAdd;
    public int isShowLimitPrompt;
    public int isSlide;

    public final long getDuration() {
        return this.duration;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int isClickAll() {
        return this.isClickAll;
    }

    public final int isPicAdd() {
        return this.isPicAdd;
    }

    public final int isShowLimitPrompt() {
        return this.isShowLimitPrompt;
    }

    public final int isSlide() {
        return this.isSlide;
    }

    public DurationParam() {
        this(0L, 0, 0, 0, 0, null);
    }

    public final void setClickAll(int i) {
        this.isClickAll = i;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setPicAdd(int i) {
        this.isPicAdd = i;
    }

    public final void setShowLimitPrompt(int i) {
        this.isShowLimitPrompt = i;
    }

    public final void setSlide(int i) {
        this.isSlide = i;
    }

    public DurationParam(long j, int i, int i2, int i3, int i4, String str) {
        this.duration = j;
        this.isPicAdd = i;
        this.isClickAll = i2;
        this.isSlide = i3;
        this.isShowLimitPrompt = i4;
        this.enterMethod = str;
    }
}
