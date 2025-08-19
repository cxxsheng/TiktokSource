package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public class PlayletInfo implements Serializable {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("related_item_tag_infos")
    public List<RelatedItemTagInfo> relatedItemTagInfos;

    @SerializedName("series_info")
    public SeriesStructV2 seriesInfo;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;
}
