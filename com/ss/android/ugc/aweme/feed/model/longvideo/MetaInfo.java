package com.ss.android.ugc.aweme.feed.model.longvideo;

import X.AnonymousClass0946;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.List;

/* loaded from: classes45.dex */
public final class MetaInfo extends BaseResponse {

    @SerializedName("album_info")
    public AlbumInfoStruct albumInfoStruct;

    @SerializedName("album_list")
    public List<AlbumInfoStruct> albumList;

    @SerializedName("appointment_info")
    public LVideoMetaAppointmentInfo appointmentInfo;

    @SerializedName("block_info")
    public LVideoMetaBlockInfo blockInfo;

    @SerializedName("episode_list")
    public List<EpisodeInfoStructNew> episodeList;

    @SerializedName("guide_config")
    public final GuideConfig guideConfig;

    @SerializedName("latest_history")
    public WatchHistory latestHistory;

    @SerializedName("lbmember_info")
    public AnonymousClass0946 lbmemberInfo;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("theater_guide")
    public TheaterGuide theaterGuide;

    public final AlbumInfoStruct LJJLIIIJLJLI() {
        return this.albumInfoStruct;
    }

    public final List<AlbumInfoStruct> getAlbumList() {
        return this.albumList;
    }

    public final List<EpisodeInfoStructNew> getEpisodeList() {
        return this.episodeList;
    }

    public final AnonymousClass0946 getLbmemberInfo() {
        return this.lbmemberInfo;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }
}
