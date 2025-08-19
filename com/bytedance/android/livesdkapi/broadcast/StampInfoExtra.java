package com.bytedance.android.livesdkapi.broadcast;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public class StampInfoExtra {

    @SerializedName("customized_cover")
    public ImageModel customized_cover;

    @SerializedName("from_review")
    public boolean from_review;

    @SerializedName("review_status")
    public int review_status;

    @SerializedName("customized_cover_uri")
    public String customized_cover_uri = "";

    @SerializedName("can_modify_cover")
    public boolean can_modify_cover = true;
}
