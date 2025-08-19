package com.ss.android.ugc.aweme.stash.cache.db.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StashDbEntity {
    public long expireTimeStamp;
    public String id = "";
    public String jsonEntity = "";
    public String stashKey = "";
    public String scene = "";

    public final long getExpireTimeStamp() {
        return this.expireTimeStamp;
    }

    public final String getId() {
        return this.id;
    }

    public final String getJsonEntity() {
        return this.jsonEntity;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getStashKey() {
        return this.stashKey;
    }

    public final void setExpireTimeStamp(long j) {
        this.expireTimeStamp = j;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setJsonEntity(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jsonEntity = str;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public final void setStashKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stashKey = str;
    }
}
