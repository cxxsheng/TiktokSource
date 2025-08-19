package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes18.dex */
public class AwemeAdStatus extends BaseResponse {

    @SerializedName("ad_exist")
    public boolean adExist;

    @SerializedName("ad_id")
    public String adId;

    @SerializedName("event_params")
    public Map<String, String> eventParams;

    @SerializedName("host")
    public String host;

    @SerializedName("page_url")
    public String pageUrl;

    @SerializedName("pass")
    public boolean pass;

    @SerializedName("url")
    public String url;

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.eventParams;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.host;
    }

    public final String LJJLIIJ() {
        return this.pageUrl;
    }

    public final String LJJLJ() {
        return this.url;
    }
}
