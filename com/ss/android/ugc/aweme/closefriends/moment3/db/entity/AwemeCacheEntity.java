package com.ss.android.ugc.aweme.closefriends.moment3.db.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AwemeCacheEntity {
    public String aid = "";
    public String authorUid = "";
    public String aweme = "";
    public String sources = "";
    public long updateTimeStamp;

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final String getAweme() {
        return this.aweme;
    }

    public final String getSources() {
        return this.sources;
    }

    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final void setUpdateTimeStamp(long j) {
        this.updateTimeStamp = j;
    }

    public final void setAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aid = str;
    }

    public final void setAuthorUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorUid = str;
    }

    public final void setAweme(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aweme = str;
    }

    public final void setSources(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sources = str;
    }
}
