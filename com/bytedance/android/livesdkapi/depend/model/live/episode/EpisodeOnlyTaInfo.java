package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes51.dex */
public class EpisodeOnlyTaInfo {

    @SerializedName("full_avatar")
    public IImageModel fullAvatar;

    @SerializedName("full_text")
    public String fullText;

    @SerializedName("Tas")
    public List<EpisodeOnlyTaSegments> segments;
}
