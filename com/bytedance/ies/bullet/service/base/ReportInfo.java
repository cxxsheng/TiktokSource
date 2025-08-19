package com.bytedance.ies.bullet.service.base;

import com.bytedance.ies.bullet.service.base.utils.Identifier;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ReportInfo {
    public static final Companion Companion = new Companion();
    public String bizTag;
    public JSONObject category;
    public JSONObject common;
    public String eventName;
    public JSONObject extra;
    public Boolean highFrequency;
    public JSONObject metrics;
    public String monitorId;
    public Identifier pageIdentifier;
    public String platform;
    public Integer sampleLevel;
    public String url;
    public String virtualAID;

    public static final class Companion {
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final JSONObject getCategory() {
        return this.category;
    }

    public final JSONObject getCommon() {
        return this.common;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final Boolean getHighFrequency() {
        return this.highFrequency;
    }

    public final JSONObject getMetrics() {
        return this.metrics;
    }

    public final String getMonitorId() {
        return this.monitorId;
    }

    public final Identifier getPageIdentifier() {
        return this.pageIdentifier;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final Integer getSampleLevel() {
        return this.sampleLevel;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVirtualAID() {
        return this.virtualAID;
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setCategory(JSONObject jSONObject) {
        this.category = jSONObject;
    }

    public final void setCommon(JSONObject jSONObject) {
        this.common = jSONObject;
    }

    public final void setExtra(JSONObject jSONObject) {
        this.extra = jSONObject;
    }

    public final void setHighFrequency(Boolean bool) {
        this.highFrequency = bool;
    }

    public final void setMetrics(JSONObject jSONObject) {
        this.metrics = jSONObject;
    }

    public final void setMonitorId(String str) {
        this.monitorId = str;
    }

    public final void setPageIdentifier(Identifier identifier) {
        this.pageIdentifier = identifier;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final void setSampleLevel(Integer num) {
        this.sampleLevel = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVirtualAID(String str) {
        this.virtualAID = str;
    }

    public final void setEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventName = str;
    }

    public ReportInfo(String eventName, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, Boolean bool, JSONObject jSONObject3, JSONObject jSONObject4) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.url = str;
        this.platform = str2;
        this.category = jSONObject;
        this.metrics = jSONObject2;
        this.highFrequency = bool;
        this.common = jSONObject3;
        this.extra = jSONObject4;
    }
}
