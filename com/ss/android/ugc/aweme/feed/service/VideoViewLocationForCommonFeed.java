package com.ss.android.ugc.aweme.feed.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class VideoViewLocationForCommonFeed implements Serializable {
    public static final Companion Companion = new Companion();
    public static transient Aweme aweme;
    public String aid;
    public int height;
    public long token;
    public int width;
    public int x;
    public int y;
    public boolean oneOff = true;
    public int transitionDuration = CameraPositionSearchWaitTime.DEFAULT;

    public final String getAid() {
        return this.aid;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getOneOff() {
        return this.oneOff;
    }

    public final long getToken() {
        return this.token;
    }

    public final int getTransitionDuration() {
        return this.transitionDuration;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public static final class Companion {
        public final void setAweme(Aweme aweme) {
            VideoViewLocationForCommonFeed.aweme = aweme;
        }
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setOneOff(boolean z) {
        this.oneOff = z;
    }

    public final void setToken(long j) {
        this.token = j;
    }

    public final void setTransitionDuration(int i) {
        this.transitionDuration = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setX(int i) {
        this.x = i;
    }

    public final void setY(int i) {
        this.y = i;
    }
}
