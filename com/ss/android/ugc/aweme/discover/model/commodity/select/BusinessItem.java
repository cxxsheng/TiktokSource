package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BusinessItem implements Serializable {
    public static final Companion Companion = new Companion();
    public transient String a;
    public transient String b;
    public transient String c;

    @SerializedName("condition_field")
    public String conditionField;

    @SerializedName("condition_value")
    public String conditionValue;
    public transient String d;

    @SerializedName("data_id")
    public String dataId;
    public transient String e;

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("extra_info")
    public Map<String, ? extends Object> extraInfo;
    public transient Set<RenderItem> f = new LinkedHashSet();

    @SerializedName("log_info")
    public Map<String, ? extends Object> logInfo;

    @SerializedName("log_text")
    public String logText;

    @SerializedName("max_interval")
    public Long maxInterval;

    @SerializedName("min_interval")
    public Long minInterval;

    @SerializedName("type")
    public String type;

    public static final class Companion {
    }

    public final String getComponentId() {
        return this.e;
    }

    public final String getConditionField() {
        return this.conditionField;
    }

    public final String getConditionValue() {
        return this.conditionValue;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final String getExtraData() {
        return this.extraData;
    }

    public final Map<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final String getLogText() {
        return this.logText;
    }

    public final Long getMaxInterval() {
        return this.maxInterval;
    }

    public final Long getMinInterval() {
        return this.minInterval;
    }

    public final String getNeedMutex() {
        return this.a;
    }

    public final Set<RenderItem> getRenderItemList() {
        return this.f;
    }

    public final String getStatusPath() {
        return this.c;
    }

    public final String getText() {
        return this.b;
    }

    public final String getTextType() {
        return this.d;
    }

    public final String getType() {
        return this.type;
    }

    public final void setComponentId(String str) {
        this.e = str;
    }

    public final void setConditionField(String str) {
        this.conditionField = str;
    }

    public final void setConditionValue(String str) {
        this.conditionValue = str;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setExtraData(String str) {
        this.extraData = str;
    }

    public final void setExtraInfo(Map<String, ? extends Object> map) {
        this.extraInfo = map;
    }

    public final void setLogInfo(Map<String, ? extends Object> map) {
        this.logInfo = map;
    }

    public final void setLogText(String str) {
        this.logText = str;
    }

    public final void setMaxInterval(Long l) {
        this.maxInterval = l;
    }

    public final void setMinInterval(Long l) {
        this.minInterval = l;
    }

    public final void setNeedMutex(String str) {
        this.a = str;
    }

    public final void setStatusPath(String str) {
        this.c = str;
    }

    public final void setText(String str) {
        this.b = str;
    }

    public final void setTextType(String str) {
        this.d = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setRenderItemList(Set<RenderItem> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f = set;
    }
}
