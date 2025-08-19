package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABG;
import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class VsTopicInfo {

    @SerializedName("challenge_id")
    public long challengeId;

    @SerializedName("cover")
    public IImageModel cover;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("see_time")
    public C0ABG timePoint;

    @SerializedName("challenge_name")
    public String title;
}
