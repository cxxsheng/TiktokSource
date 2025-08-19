package com.ss.android.ugc.aweme.topic.network.request;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class TabContainerRequest implements Serializable {

    @SerializedName("ch_id")
    public String challengeId;

    @SerializedName("count")
    public int count;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("from_group_id")
    public String fromGroupId;

    @SerializedName("hashtag_name")
    public String hashtagName;

    @SerializedName("is_from_im_friend_recommend")
    public boolean isFromImFriendRecommend;

    @SerializedName("last_visit_time")
    public long lastVisitTime;

    @SerializedName("location_permission")
    public String locationPermission;

    @SerializedName("query_type")
    public int queryType;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("sort_type")
    public int sortType;

    @SerializedName("top_item_id")
    public String topItemId;

    @SerializedName("video_cover_shrink")
    public String videoCoverShrink;

    @SerializedName("type")
    public int type = 5;

    @SerializedName("source")
    public String source = "challenge_video";
}
