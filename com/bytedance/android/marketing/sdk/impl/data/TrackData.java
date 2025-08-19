package com.bytedance.android.marketing.sdk.impl.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TrackData {

    @SerializedName("hit_cache")
    public int hitCache;

    @SerializedName("t_marketing_first_screen")
    public long tMarketingFirstScreen;

    @SerializedName("t_net_end")
    public long tNetEnd;

    @SerializedName("t_net_start")
    public long tNetStart;

    @SerializedName("t_open_time")
    public long tOpenTime;

    @SerializedName("t_register_action")
    public long tRegisterAction;

    @SerializedName("t_register_time")
    public long tRegisterTime;

    @SerializedName("t_show_action")
    public long tShowAction;

    @SerializedName("log_id")
    public String logId = "";

    @SerializedName("page_name")
    public String pageName = "";

    @SerializedName("enter_from")
    public String enterFrom = "";

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getHitCache() {
        return this.hitCache;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final long getTMarketingFirstScreen() {
        return this.tMarketingFirstScreen;
    }

    public final long getTNetEnd() {
        return this.tNetEnd;
    }

    public final long getTNetStart() {
        return this.tNetStart;
    }

    public final long getTOpenTime() {
        return this.tOpenTime;
    }

    public final long getTRegisterAction() {
        return this.tRegisterAction;
    }

    public final long getTRegisterTime() {
        return this.tRegisterTime;
    }

    public final long getTShowAction() {
        return this.tShowAction;
    }

    public final void setHitCache(int i) {
        this.hitCache = i;
    }

    public final void setTMarketingFirstScreen(long j) {
        this.tMarketingFirstScreen = j;
    }

    public final void setTNetEnd(long j) {
        this.tNetEnd = j;
    }

    public final void setTNetStart(long j) {
        this.tNetStart = j;
    }

    public final void setTOpenTime(long j) {
        this.tOpenTime = j;
    }

    public final void setTRegisterAction(long j) {
        this.tRegisterAction = j;
    }

    public final void setTRegisterTime(long j) {
        this.tRegisterTime = j;
    }

    public final void setTShowAction(long j) {
        this.tShowAction = j;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setLogId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logId = str;
    }

    public final void setPageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageName = str;
    }
}
