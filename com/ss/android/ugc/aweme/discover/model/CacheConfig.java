package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CacheConfig implements Serializable {

    @SerializedName("current_session")
    public final boolean currentSession;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("is_cache_displayed")
    public boolean isCacheDisplayed;

    @SerializedName("max_count")
    public final int maxCount = 10;

    @SerializedName("end_time")
    public final long endTime = (System.currentTimeMillis() / 1000) + 300;

    @SerializedName("session_id_sug_cache")
    public int sessionIdSugCache = -1;

    @SerializedName("tab_type")
    public String tabType = "";

    public final boolean getCurrentSession() {
        return this.currentSession;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final int getSessionIdSugCache() {
        return this.sessionIdSugCache;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final boolean isCacheDisplayed() {
        return this.isCacheDisplayed;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setCacheDisplayed(boolean z) {
        this.isCacheDisplayed = z;
    }

    public final void setSessionIdSugCache(int i) {
        this.sessionIdSugCache = i;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }
}
