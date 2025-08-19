package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeVideo extends FlexModelBase<IEpisodeVideo> implements IEpisodeVideo {

    @SerializedName("cast_info")
    public EpisodeVideoModelContainer castInfo;

    @SerializedName("comment_special_effect_data")
    public CommentSpecialEffectData commentSpecialEffectData;

    @SerializedName("download_sizes")
    public List<DefinitionInfo> definitionInfoList;

    @SerializedName("duration")
    public long duration;

    @SerializedName("play_info")
    public EpisodeVideoModelContainer playInfo;

    @SerializedName("refresh")
    public boolean refresh;

    @SerializedName("replay_stream_url")
    public ReplayStreamUrl replayStreamUrl;

    @SerializedName("segment_flow_time_list")
    public List<SegmentFlowTime> segmentFlowTimeList;

    @SerializedName("start_position")
    public StartLocation startPosition;

    @SerializedName("vid")
    public String vid;

    @SerializedName("video_code")
    public int videoCode;

    @SerializedName("definition_infos")
    public List<EpisodeDefinitionInfo> videoDefinitionInfoList;

    @SerializedName("video_model_type")
    public int videoModelType;

    @SerializedName("watermarked_encrypt")
    public EpisodeVideoModelContainer watermarkedEncrypt;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class StartLocation extends FlexModelBase<IStartLocation> implements IStartLocation {

        @SerializedName("loc")
        public long loc;

        @SerializedName("time")
        public long time;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStartLocation
        public long getLoc() {
            return this.loc;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStartLocation
        public long getTime() {
            return this.time;
        }

        public StartLocation() {
            super(IStartLocation.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStartLocation
        public void setLoc(long j) {
            this.loc = j;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStartLocation
        public void setTime(long j) {
            this.time = j;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public EpisodeVideoModelContainer getCastInfo() {
        return this.castInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public CommentSpecialEffectData getCommentSpecialEffectData() {
        return this.commentSpecialEffectData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public List<DefinitionInfo> getDefinitionInfoList() {
        return this.definitionInfoList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public long getDuration() {
        return this.duration;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public EpisodeVideoModelContainer getPlayInfo() {
        return this.playInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public ReplayStreamUrl getReplayStreamUrl() {
        return this.replayStreamUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public List<SegmentFlowTime> getSegmentFlowTimeList() {
        return this.segmentFlowTimeList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public StartLocation getStartPosition() {
        return this.startPosition;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public String getVid() {
        return this.vid;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public int getVideoCode() {
        return this.videoCode;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public List<EpisodeDefinitionInfo> getVideoDefinitionInfoList() {
        return this.videoDefinitionInfoList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public int getVideoModelType() {
        return this.videoModelType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public EpisodeVideoModelContainer getWatermarkedEncrypt() {
        return this.watermarkedEncrypt;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo
    public boolean isRefresh() {
        return this.refresh;
    }

    public EpisodeVideo() {
        super(IEpisodeVideo.class);
    }

    public boolean isStreamVideoType() {
        if (this.videoModelType == 1) {
            return true;
        }
        return false;
    }

    public boolean isSupportSpecialEffectComment() {
        CommentSpecialEffectData commentSpecialEffectData = this.commentSpecialEffectData;
        if (commentSpecialEffectData != null && commentSpecialEffectData.isSupportSpecialEffectComment()) {
            return true;
        }
        return false;
    }
}
