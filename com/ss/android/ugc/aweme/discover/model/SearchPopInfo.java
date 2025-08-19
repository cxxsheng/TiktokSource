package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public final class SearchPopInfo implements Serializable {

    @SerializedName("common_log")
    public Map<String, ? extends Object> commonLog;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> extra;

    @SerializedName("pop_name")
    public String popName;

    @SerializedName("priority")
    public Integer priority;

    @SerializedName("report_url")
    public String reportUrl;

    @SerializedName("type")
    public String type;

    public final Map<String, Object> getCommonLog() {
        return this.commonLog;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final String getPopName() {
        return this.popName;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getReportUrl() {
        return this.reportUrl;
    }

    public final String getType() {
        return this.type;
    }

    public final Map<String, Object> toMap() {
        Map<String, ? extends Object> map = this.extra;
        String str = this.popName;
        Integer num = this.priority;
        String str2 = this.type;
        String str3 = this.reportUrl;
        Map<String, ? extends Object> map2 = this.commonLog;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, map);
        }
        if (str != null) {
            linkedHashMap.put("pop_name", str);
        }
        if (num != null) {
            linkedHashMap.put("priority", num);
        }
        if (str2 != null) {
            linkedHashMap.put("type", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("report_url", str3);
        }
        if (map2 != null) {
            linkedHashMap.put("common_log", map2);
        }
        return linkedHashMap;
    }

    public final void setCommonLog(Map<String, ? extends Object> map) {
        this.commonLog = map;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setPopName(String str) {
        this.popName = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setReportUrl(String str) {
        this.reportUrl = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
