package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LogEventInfo {

    @SerializedName("click_event_name")
    public String clickEventName;

    @SerializedName("close_event_name")
    public String closeEventName;

    @SerializedName("log_extra")
    public JsonElement extra;

    @SerializedName("show_event_name")
    public String showEventName;

    @SerializedName("success_event_name")
    public String successEventName;

    public final LogEventInfo copy(String str, String str2, String str3, String str4, JsonElement jsonElement) {
        return new LogEventInfo(str, str2, str3, str4, jsonElement);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogEventInfo)) {
            return false;
        }
        LogEventInfo logEventInfo = (LogEventInfo) obj;
        return Intrinsics.areEqual(this.showEventName, logEventInfo.showEventName) && Intrinsics.areEqual(this.clickEventName, logEventInfo.clickEventName) && Intrinsics.areEqual(this.closeEventName, logEventInfo.closeEventName) && Intrinsics.areEqual(this.successEventName, logEventInfo.successEventName) && Intrinsics.areEqual(this.extra, logEventInfo.extra);
    }

    public int hashCode() {
        String str = this.showEventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clickEventName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeEventName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.successEventName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonElement jsonElement = this.extra;
        return iHashCode4 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogEventInfo(showEventName=");
        sb.append(this.showEventName);
        sb.append(", clickEventName=");
        sb.append(this.clickEventName);
        sb.append(", closeEventName=");
        sb.append(this.closeEventName);
        sb.append(", successEventName=");
        sb.append(this.successEventName);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClickEventName() {
        return this.clickEventName;
    }

    public final String getCloseEventName() {
        return this.closeEventName;
    }

    public final JsonElement getExtra() {
        return this.extra;
    }

    public final String getShowEventName() {
        return this.showEventName;
    }

    public final String getSuccessEventName() {
        return this.successEventName;
    }

    public LogEventInfo() {
        this("", "", "", "", null);
    }

    public final void setClickEventName(String str) {
        this.clickEventName = str;
    }

    public final void setCloseEventName(String str) {
        this.closeEventName = str;
    }

    public final void setExtra(JsonElement jsonElement) {
        this.extra = jsonElement;
    }

    public final void setShowEventName(String str) {
        this.showEventName = str;
    }

    public final void setSuccessEventName(String str) {
        this.successEventName = str;
    }

    public LogEventInfo(String str, String str2, String str3, String str4, JsonElement jsonElement) {
        this.showEventName = str;
        this.clickEventName = str2;
        this.closeEventName = str3;
        this.successEventName = str4;
        this.extra = jsonElement;
    }
}
