package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public class UserPreferVideoModel extends BaseResponse {

    @SerializedName("video_list")
    public List<UserPreferVideo> videoList;

    public List<UserPreferVideo> getVideoList() {
        return this.videoList;
    }
}
