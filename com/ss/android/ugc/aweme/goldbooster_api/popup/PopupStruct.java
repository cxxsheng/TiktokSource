package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1142520fjD;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes19.dex */
public final class PopupStruct {
    public static final C1142520fjD Companion = new Object() { // from class: X.0fjD
    };

    @SerializedName("fe_data")
    public final String feData;

    @SerializedName("key")
    public final String key;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    @SerializedName("manage_info")
    public final PopupManageInfo manageInfo;

    @SerializedName("no_std_popup")
    public final String noStdPopup;

    @SerializedName("report_pop_url")
    public final String reportPopUrl;

    @SerializedName("type")
    public final int type;

    @SerializedName("ui_info")
    public final PopupUIStruct uiInfo;

    public final String getFeData() {
        return this.feData;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final PopupManageInfo getManageInfo() {
        return this.manageInfo;
    }

    public final String getNoStdPopup() {
        return this.noStdPopup;
    }

    public final String getReportPopUrl() {
        return this.reportPopUrl;
    }

    public final int getType() {
        return this.type;
    }

    public final PopupUIStruct getUiInfo() {
        return this.uiInfo;
    }

    public PopupStruct() {
        this(null, 0, null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupStruct(key=");
        sb.append(this.key);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", lynxSchema=");
        sb.append(this.lynxSchema);
        sb.append(", feData=");
        sb.append(this.feData);
        sb.append(", reportPopUrl=");
        sb.append(this.reportPopUrl);
        sb.append(", uiInfo=");
        sb.append(this.uiInfo);
        sb.append(", manageInfo=");
        sb.append(this.manageInfo);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PopupStruct(String str, int i, String str2, String str3, String str4, PopupUIStruct popupUIStruct, PopupManageInfo popupManageInfo, Map<String, String> map, String str5) {
        this.key = str;
        this.type = i;
        this.lynxSchema = str2;
        this.feData = str3;
        this.reportPopUrl = str4;
        this.uiInfo = popupUIStruct;
        this.manageInfo = popupManageInfo;
        this.logExtra = map;
        this.noStdPopup = str5;
    }
}
