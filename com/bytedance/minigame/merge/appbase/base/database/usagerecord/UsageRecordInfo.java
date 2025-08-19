package com.bytedance.minigame.merge.appbase.base.database.usagerecord;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class UsageRecordInfo {
    public long duration;
    public long startTime;
    public String appID = "";
    public String scene = "";
    public String subScene = "";

    public final String getAppID() {
        return this.appID;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getScene() {
        return this.scene;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getSubScene() {
        return this.subScene;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setAppID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appID = str;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public final void setSubScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subScene = str;
    }
}
