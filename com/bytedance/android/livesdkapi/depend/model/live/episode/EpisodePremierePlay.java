package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodePremierePlay extends FlexModelBase<IEpisodePremierePlay> implements IEpisodePremierePlay {

    @SerializedName("highlights")
    public List<EpisodeHighLight> highlights;

    @SerializedName("play_text")
    public String playText;

    @SerializedName("play_type")
    public int playType;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("text_duration")
    public long textDuration;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay
    public List<IEpisodeHighLight> getHighlights() {
        return this.highlights;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay
    public String getPlayText() {
        return this.playText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay
    public int getPlayType() {
        return this.playType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay
    public long getTextDuration() {
        return this.textDuration;
    }

    public EpisodePremierePlay() {
        super(IEpisodePremierePlay.class);
    }
}
