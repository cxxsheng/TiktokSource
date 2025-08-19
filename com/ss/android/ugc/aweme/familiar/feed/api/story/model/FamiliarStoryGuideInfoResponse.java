package com.ss.android.ugc.aweme.familiar.feed.api.story.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public final class FamiliarStoryGuideInfoResponse extends BaseResponse {

    @SerializedName("story_publish_days")
    public int a;

    @SerializedName("last_video_vv_count")
    public long b;

    @SerializedName("popup_guide_config")
    public PopupGuideConfig c;
}
