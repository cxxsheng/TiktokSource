package com.ss.android.ugc.aweme.discover.model.request;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchSugRequest implements Serializable {

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_second")
    public String enterFromSecond;
    public transient String generalSearchRequestParamsJson;

    @SerializedName("gid")
    public String gid;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("penetrate_params")
    public String penetrateParams;

    @SerializedName("pitaya_upload_info")
    public String pitayaUploadInfo;

    @SerializedName("session_info_json")
    public String sessionInfoJson;

    @SerializedName("source")
    public String source;

    @SerializedName("sug_active_search_query")
    public String sugActiveSearchQuery;

    @SerializedName("sug_enter_type")
    public Integer sugEnterType;

    @SerializedName("sug_gap_time")
    public long sugGapTime;

    @SerializedName("sug_server_extra")
    public String sugServerExtra;
}
