package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes51.dex */
public class EpisodeOnlyTaSegments {

    @SerializedName("avatar")
    public IImageModel avatar;

    @SerializedName("segments")
    public List<EpisodeOnlyTaSegmentScope> scopes;

    @SerializedName("ta_id")
    public long taId;

    @SerializedName("ta_nick_name")
    public String taNickname;
}
