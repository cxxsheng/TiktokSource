package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BaseEpisodeMod extends FlexModelBase<IBaseEpisodeMod> implements IBaseEpisodeMod {

    @SerializedName("episode_record_type")
    public int episodeRecordType;

    @SerializedName("episode_stage")
    public int episodeStage;

    @SerializedName("episode_sub_type")
    public int episodeSubType;

    @SerializedName("episode_type")
    public int episodeType;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod
    public int getEpisodeRecordType() {
        return this.episodeRecordType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod
    public int getEpisodeStage() {
        return this.episodeStage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod
    public int getEpisodeSubType() {
        return this.episodeSubType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod
    public int getEpisodeType() {
        return this.episodeType;
    }

    public BaseEpisodeMod() {
        super(IBaseEpisodeMod.class);
    }

    public String getLogStage() {
        int i = this.episodeStage;
        if (i == 1) {
            return "live";
        }
        if (i == 3) {
            return "record";
        }
        if (i == 3) {
            return "premiere";
        }
        return "unknown";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"episodeStage\":");
        sb.append(this.episodeStage);
        sb.append(", \"episodeType\":");
        sb.append(this.episodeType);
        sb.append(", \"episodeRecordType\":");
        sb.append(this.episodeRecordType);
        sb.append(", \"episodeSubType\":");
        sb.append(this.episodeSubType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
