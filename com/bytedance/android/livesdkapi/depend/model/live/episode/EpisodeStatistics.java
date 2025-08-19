package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeStatistics extends FlexModelBase<IEpisodeStatistics> implements IEpisodeStatistics {

    @SerializedName("comment_count")
    public long commentCount;

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("download_count")
    public long downloadCount;

    @SerializedName("forward_count")
    public long forwardCount;

    @SerializedName("id")
    public String id;

    @SerializedName("lose_comment_count")
    public int loseCommentCount;

    @SerializedName("lose_count")
    public int loseCount;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("share_count")
    public long shareSount;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getCommentCount() {
        return this.commentCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getDiggCount() {
        return this.diggCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getDownloadCount() {
        return this.downloadCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getForwardCount() {
        return this.forwardCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public String getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public int getLoseCommentCount() {
        return this.loseCommentCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public int getLoseCount() {
        return this.loseCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getPlayCount() {
        return this.playCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics
    public long getShareSount() {
        return this.shareSount;
    }

    public EpisodeStatistics() {
        super(IEpisodeStatistics.class);
    }
}
