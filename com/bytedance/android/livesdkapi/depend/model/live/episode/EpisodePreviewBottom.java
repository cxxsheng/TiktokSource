package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodePreviewBottom extends FlexModelBase<IEpisodePreviewBottom> implements IEpisodePreviewBottom {

    @SerializedName("latest_period_str")
    public String latestPeriodStr;

    @SerializedName("watch_period_str")
    public String watchPeriodStr;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePreviewBottom
    public String getLatestPeriodStr() {
        return this.latestPeriodStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePreviewBottom
    public String getWatchPeriodStr() {
        return this.watchPeriodStr;
    }

    public EpisodePreviewBottom() {
        super(IEpisodePreviewBottom.class);
    }
}
