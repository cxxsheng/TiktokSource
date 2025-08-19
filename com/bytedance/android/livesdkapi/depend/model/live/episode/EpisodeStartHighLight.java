package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeStartHighLight extends FlexModelBase<IEpisodeStartHighLight> implements IEpisodeStartHighLight {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("location")
    public long location;

    @SerializedName("standard")
    public boolean standard;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStartHighLight
    public String getDescription() {
        return this.description;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStartHighLight
    public long getLocation() {
        return this.location;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStartHighLight
    public boolean isStandard() {
        return this.standard;
    }

    public EpisodeStartHighLight() {
        super(IEpisodeStartHighLight.class);
    }
}
