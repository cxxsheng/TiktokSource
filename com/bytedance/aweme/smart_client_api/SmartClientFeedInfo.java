package com.bytedance.aweme.smart_client_api;

import com.bytedance.aweme.smart_client_api.model.SmartClientAwemeInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class SmartClientFeedInfo {

    @SerializedName("pitaya_features")
    public String pitayaFeatures;

    @SerializedName("feed")
    public List<SmartClientAwemeInfo> smartClientAwemeInfoList;

    public final String getPitayaFeatures() {
        return this.pitayaFeatures;
    }

    public final List<SmartClientAwemeInfo> getSmartClientAwemeInfoList() {
        return this.smartClientAwemeInfoList;
    }

    public SmartClientFeedInfo() {
        this(null, null);
    }

    public final void setPitayaFeatures(String str) {
        this.pitayaFeatures = str;
    }

    public final void setSmartClientAwemeInfoList(List<SmartClientAwemeInfo> list) {
        this.smartClientAwemeInfoList = list;
    }

    public SmartClientFeedInfo(List<SmartClientAwemeInfo> list, String str) {
        this.smartClientAwemeInfoList = list;
        this.pitayaFeatures = str;
    }
}
