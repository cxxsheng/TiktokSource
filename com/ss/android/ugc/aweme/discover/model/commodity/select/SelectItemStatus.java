package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SelectItemStatus implements Serializable {
    public transient String a;
    public transient String b;
    public transient String c;

    @SerializedName("condition_field")
    public String conditionField = "";

    @SerializedName("condition_value")
    public String conditionValue = "";
    public transient SelectListStatus d;

    @SerializedName("id")
    public String dataId;
    public transient String e;

    @SerializedName("end_time")
    public String endTime;

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("extra_info")
    public Map<String, ? extends Object> extraInfo;
    public transient String f;
    public transient String g;
    public transient Integer h;
    public transient Integer i;

    @SerializedName("is_manual_select")
    public int isManualSelect;
    public transient String j;

    @SerializedName("log_info")
    public Map<String, ? extends Object> logInfo;

    @SerializedName("log_text")
    public String logText;

    @SerializedName("max_interval")
    public Long maxInterval;

    @SerializedName("min_interval")
    public Long minInterval;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("status")
    public int status;

    @SerializedName("type")
    public String type;

    public final String getComponentId() {
        return this.j;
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

    public final String getEndTime() {
        return this.endTime;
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

    public final String getMutex() {
        return this.e;
    }

    public final Integer getOptionRank() {
        return this.h;
    }

    public final String getOptionType() {
        return this.b;
    }

    public final SelectListStatus getParentSelectList() {
        return this.d;
    }

    public final Integer getPosition() {
        return this.i;
    }

    public final String getPostscriptText() {
        return this.c;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getStatusPath() {
        return this.f;
    }

    public final String getText() {
        return this.a;
    }

    public final String getTextType() {
        return this.g;
    }

    public final String getType() {
        return this.type;
    }

    public final int isManualSelect() {
        return this.isManualSelect;
    }

    public int hashCode() {
        String str = this.dataId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setComponentId(String str) {
        this.j = str;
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

    public final void setEndTime(String str) {
        this.endTime = str;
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

    public final void setManualSelect(int i) {
        this.isManualSelect = i;
    }

    public final void setMaxInterval(Long l) {
        this.maxInterval = l;
    }

    public final void setMinInterval(Long l) {
        this.minInterval = l;
    }

    public final void setMutex(String str) {
        this.e = str;
    }

    public final void setOptionRank(Integer num) {
        this.h = num;
    }

    public final void setOptionType(String str) {
        this.b = str;
    }

    public final void setParentSelectList(SelectListStatus selectListStatus) {
        this.d = selectListStatus;
    }

    public final void setPosition(Integer num) {
        this.i = num;
    }

    public final void setPostscriptText(String str) {
        this.c = str;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setStatusPath(String str) {
        this.f = str;
    }

    public final void setText(String str) {
        this.a = str;
    }

    public final void setTextType(String str) {
        this.g = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SelectItemStatus) && Intrinsics.areEqual(this.dataId, ((SelectItemStatus) obj).dataId)) {
            return true;
        }
        return false;
    }
}
