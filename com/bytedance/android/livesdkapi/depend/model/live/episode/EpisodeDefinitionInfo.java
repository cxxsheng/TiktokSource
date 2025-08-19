package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public class EpisodeDefinitionInfo extends FlexModelBase<IEpisodeDefinitionInfo> implements IEpisodeDefinitionInfo {

    @SerializedName("definition")
    public String definition;

    @SerializedName("disable")
    public int disable;

    @SerializedName("fps")
    public int fps;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public String getDefinition() {
        return this.definition;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public int getDisable() {
        return this.disable;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public int getFps() {
        return this.fps;
    }

    public EpisodeDefinitionInfo() {
        super(IEpisodeDefinitionInfo.class);
        this.definition = "";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public void setDefinition(String str) {
        this.definition = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public void setDisable(int i) {
        this.disable = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeDefinitionInfo
    public void setFps(int i) {
        this.fps = i;
    }
}
