package com.ss.android.portrait.api;

/* loaded from: classes36.dex */
public enum PortraitSrcType {
    VideoPortrait("video_portraits"),
    UserPortrait("user_portraits"),
    AdVideoPortrait("ad_video_portraits"),
    AdUserPortrait("ad_user_portraits");

    public final String src;

    public final String getSrc() {
        return this.src;
    }

    PortraitSrcType(String str) {
        this.src = str;
    }
}
