package com.bytedance.ies.ugc.aweme.cube.mob;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PoiLynxKitReportInfo {
    public JSONObject category;
    public String enterFrom;
    public String eventName;
    public JSONObject metrics;
    public String url;

    public final PoiLynxKitReportInfo copy(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3) {
        return new PoiLynxKitReportInfo(str, str2, jSONObject, jSONObject2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiLynxKitReportInfo)) {
            return false;
        }
        PoiLynxKitReportInfo poiLynxKitReportInfo = (PoiLynxKitReportInfo) obj;
        return Intrinsics.areEqual(this.eventName, poiLynxKitReportInfo.eventName) && Intrinsics.areEqual(this.url, poiLynxKitReportInfo.url) && Intrinsics.areEqual(this.metrics, poiLynxKitReportInfo.metrics) && Intrinsics.areEqual(this.category, poiLynxKitReportInfo.category) && Intrinsics.areEqual(this.enterFrom, poiLynxKitReportInfo.enterFrom);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.metrics;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.category;
        int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        String str3 = this.enterFrom;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiLynxKitReportInfo(eventName=");
        sb.append(this.eventName);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", metrics=");
        sb.append(this.metrics);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject getCategory() {
        return this.category;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final JSONObject getMetrics() {
        return this.metrics;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiLynxKitReportInfo() {
        this(null, null, null, null, null);
    }

    public final void setCategory(JSONObject jSONObject) {
        this.category = jSONObject;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public final void setMetrics(JSONObject jSONObject) {
        this.metrics = jSONObject;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public PoiLynxKitReportInfo(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3) {
        this.eventName = str;
        this.url = str2;
        this.metrics = jSONObject;
        this.category = jSONObject2;
        this.enterFrom = str3;
    }
}
