package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.TrackInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECPromotionSearchHint implements Serializable {

    @SerializedName("hint_text")
    public final String hintText;

    @SerializedName("show_track_info")
    public final TrackInfo showTrackInfo;

    @SerializedName("tag_icon")
    public final ECUrlModel tagIcon;

    public final String getHintText() {
        return this.hintText;
    }

    public final TrackInfo getShowTrackInfo() {
        return this.showTrackInfo;
    }

    public final ECUrlModel getTagIcon() {
        return this.tagIcon;
    }
}
