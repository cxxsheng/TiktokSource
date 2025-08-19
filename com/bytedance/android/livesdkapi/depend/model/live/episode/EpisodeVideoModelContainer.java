package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeVideoModelContainer extends FlexModelBase<IEpisodeVideoModelContainer> implements IEpisodeVideoModelContainer {

    @SerializedName("json")
    public String json;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideoModelContainer
    public String getJson() {
        return this.json;
    }

    public EpisodeVideoModelContainer() {
        super(IEpisodeVideoModelContainer.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideoModelContainer
    public void setJson(String str) {
        this.json = str;
    }
}
