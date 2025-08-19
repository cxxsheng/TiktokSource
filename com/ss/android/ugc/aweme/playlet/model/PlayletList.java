package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public class PlayletList extends BaseResponse implements Serializable {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("max_cursor")
    public long cursor;

    @SerializedName("fail_reason")
    public String failReason;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("min_cursor")
    public long minCursor;

    @SerializedName("selection_panel_conf")
    public SelectionPanelConf selectionPanelConf;
}
