package com.ss.android.ugc.aweme.discover.hotspot.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class HotSpotDetailStruct extends BaseResponse {

    @SerializedName("timeline_info")
    public SearchTimeLineResponse b;

    @SerializedName("related_user_infos")
    public List<UserInfoStruct> c;

    @SerializedName("comments")
    public List<CommentStruct> d;

    @SerializedName("articles")
    public List<ArticleStruct> e;

    @SerializedName("hotspot_desc")
    public String a = "";

    @SerializedName("topic_id")
    public String f = "";

    @SerializedName("desc_article_id")
    public String g = "";
}
