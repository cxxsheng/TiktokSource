package com.ss.android.ugc.aweme.profile.widget.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class ProfileCollectWidgetResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("widget_info_list")
    public final List<ProfileCollectWidgetData> widgetInfoList;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final List<ProfileCollectWidgetData> getWidgetInfoList() {
        return this.widgetInfoList;
    }
}
