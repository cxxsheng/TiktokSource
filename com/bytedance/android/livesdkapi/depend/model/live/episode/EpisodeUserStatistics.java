package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeUserStatistics extends FlexModelBase<IEpisodeUserStatistics> implements IEpisodeUserStatistics {

    @SerializedName("watch_duration")
    public long watchDuration;

    @SerializedName("watch_ratio")
    public float watchRatio;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeUserStatistics
    public long getWatchDuration() {
        return this.watchDuration;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeUserStatistics
    public float getWatchRatio() {
        return this.watchRatio;
    }

    public EpisodeUserStatistics() {
        super(IEpisodeUserStatistics.class);
    }
}
