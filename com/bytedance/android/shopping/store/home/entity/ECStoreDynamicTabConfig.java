package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreDynamicTabConfig implements Serializable {

    @SerializedName("tab_api_extra_params")
    public String apiExtraParams;

    @SerializedName("tab_api_path")
    public String apiPath;

    @SerializedName("tab_event_extra_params")
    public String eventExtraParams;

    @SerializedName("tab_event_name")
    public String eventName;

    @SerializedName("need_dynamic_data")
    public boolean needDynamicData;

    public final String getApiExtraParams() {
        return this.apiExtraParams;
    }

    public final String getApiPath() {
        return this.apiPath;
    }

    public final String getEventExtraParams() {
        return this.eventExtraParams;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final boolean getNeedDynamicData() {
        return this.needDynamicData;
    }

    public final void setApiExtraParams(String str) {
        this.apiExtraParams = str;
    }

    public final void setApiPath(String str) {
        this.apiPath = str;
    }

    public final void setEventExtraParams(String str) {
        this.eventExtraParams = str;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public final void setNeedDynamicData(boolean z) {
        this.needDynamicData = z;
    }
}
