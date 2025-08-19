package com.ss.android.ugc.aweme.feed.model.poi;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes51.dex */
public class PoiOpTabStruct {

    @SerializedName("activity_id")
    public int activityId;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("url")
    public String url;
}
