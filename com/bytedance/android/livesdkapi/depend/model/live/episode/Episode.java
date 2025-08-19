package com.bytedance.android.livesdkapi.depend.model.live.episode;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class Episode extends FlexModelBase<IEpisode> implements IEpisode {

    @SerializedName("attach_room_id")
    public long attachRoomId;

    @SerializedName("attach_room_id_str")
    public String attachRoomIdStr;

    @SerializedName("background")
    public IImageModel background;

    @SerializedName("brief_info_json")
    public String briefInfoJson;

    @SerializedName("collected")
    public boolean collected;

    @SerializedName("item_comment_icon")
    public IImageModel commentIcon;

    @SerializedName("cover")
    public IImageModel cover;

    @SerializedName("cover_vertical")
    public IImageModel coverVertical;

    @SerializedName("current_period")
    public String currentPeriod;

    @SerializedName("draw_sub_title")
    public String drawSubTitle;

    @SerializedName("episode_basic_info")
    public EpisodeBasicInfo episodeBasicInfo;

    @SerializedName("episode_correlation_season_info")
    public EpisodeCorrelationSeasonInfo episodeCorrelationSeasonInfo;

    @SerializedName("episode_extra_basic_info")
    public EpisodeExtraBasicInfo episodeExtraBasicInfo;

    @SerializedName("episode_type")
    public EpisodeMod episodeMod;

    @SerializedName("status")
    public int episodeStatus;

    @SerializedName("stats")
    public EpisodeStats episodeTopRightStats;

    @SerializedName("watch_info")
    public EpisodeWatchInfo episodeWatchInfo;

    @SerializedName("player_extention_config")
    public String extensionConfig;

    @SerializedName("player_extention_config_h5")
    public String extensionConfigH5;

    @SerializedName("extention_using_collect")
    public boolean extensionUsingCollect;

    @SerializedName("play_control")
    public EpisodePremierePlay firstShowPlayControl;

    @SerializedName("gift_pannel")
    public VSGiftPannel giftPannel;

    @SerializedName("start_hl_first")
    public boolean highLightFirst;

    @SerializedName("highlights")
    public List<EpisodeHighLight> highlights;

    @SerializedName("episode_id")
    public long id;

    @SerializedName("episode_id_str")
    public String idStr;

    @SerializedName("index_in_album_list")
    public long indexInAlbumList;

    @SerializedName("item_comment")
    public ItemComment itemComment;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("latest_period_str")
    public String lastPeriodStr;

    @SerializedName("latest_period")
    public long latestPeriod;

    @SerializedName("live_id")
    public String liveId;
    public String logPb;

    @SerializedName("comment_config")
    public CommentConfig mCommentConfig;

    @SerializedName("more_high_light_list")
    public MoreHighLightList moreHighLightList;

    @IgnoreProtoDecode
    public MoreSpectacular moreSpectacular;

    @SerializedName("multi_season_tag")
    public String multiSeasonTag;
    public boolean notReportPV;

    @SerializedName("only_ta")
    public EpisodeOnlyTaInfo onlyTaInfo;

    @SerializedName("operation_place_text_list")
    public List<String> operationPlaceTextList;

    @SerializedName("owner")
    public IBaseUser owner;

    @SerializedName("paid_info")
    public EpisodePaidInfo paidInfo;

    @SerializedName("pannel_icon")
    public VSPanelIcon panelIcon;

    @SerializedName("pannel_toolbar")
    public List<VSToolbarConfigData> pannelToolbarList;

    @SerializedName("current_period_raw")
    public int period;
    public long pingDuration;

    @SerializedName("priority_camera")
    public VSCameraInfo priorityCameraInfo;

    @SerializedName("relation_place_text")
    public String relationPlaceText;

    @SerializedName("release_time")
    public String releaseTime;
    public String requestId;
    public String requestLogID;

    @SerializedName("room_auth")
    public IRoomAuthStatus roomAuthStatus;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("season_basic_info")
    public SeasonBasicInfo seasonBasicInfo;

    @SerializedName("season_cover")
    public IImageModel seasonCover;

    @SerializedName("season_cover_vertical")
    public IImageModel seasonCoverVertical;

    @SerializedName("season_id")
    public String seasonId;

    @SerializedName("season_pv")
    public long seasonPV;

    @SerializedName("season_type_name")
    public String seasonTypeName;

    @SerializedName("season_update_status")
    public int seasonUpdateStatus;

    @SerializedName("season_watch_info")
    public EpisodeWatchInfo seasonWatchInfo;

    @SerializedName("selection_url")
    public String selectionUrl;

    @SerializedName("share")
    public EpisodeShare share;

    @SerializedName("show_distribution_info")
    public ShowDistributionInfo showDistributionInfo;

    @SerializedName("show_experience_info")
    public ShowExperienceInfo showExperienceInfo;

    @SerializedName("show_general_info")
    public ShowGeneralInfo showGeneralInfo;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("start_hl")
    public EpisodeStartHighLight startHighLight;

    @SerializedName("statistics")
    public EpisodeStatistics statistics;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("toolbar_background_config")
    public ToolbarBackgroundConfig toolbarBackgroundConfig;

    @SerializedName("toolbar_list")
    public List<VSToolbarConfigData> toolbarList;

    @SerializedName("lynx_topic_info_url")
    public String topicInfoLynxUrl;

    @SerializedName("topic_info_url")
    public String topicInfoUrl;

    @SerializedName("topic_list")
    public List<VsTopicInfo> topicList;

    @SerializedName("user_statistics")
    public EpisodeUserStatistics userStatistics;

    @SerializedName("video_info")
    public EpisodeVideo video;

    @SerializedName("vs_bar")
    public VSBar vsBar;

    @SerializedName("vs_watermark")
    public VSWatermark vsWatermark;

    @SerializedName("watch_period_text_v2")
    public String watchPeriodTextV2;

    @SerializedName("watch_pv_raw")
    public String watchPvRaw;

    public List<Object> getDislikeReason() {
        return null;
    }

    public IBaseUser author() {
        return this.owner;
    }

    public IImageModel cover() {
        return this.cover;
    }

    public IImageModel getCommentIcon() {
        return this.commentIcon;
    }

    public EpisodeBasicInfo getEpisodeBasicInfo() {
        return this.episodeBasicInfo;
    }

    public EpisodeCorrelationSeasonInfo getEpisodeCorrelationSeasonInfo() {
        return this.episodeCorrelationSeasonInfo;
    }

    public EpisodeMod getEpisodeMod() {
        return this.episodeMod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public VSGiftPannel getGiftPanel() {
        return this.giftPannel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public long getIdExt() {
        return this.id;
    }

    public long getLatestPeriod() {
        return this.latestPeriod;
    }

    public String getLogPb() {
        return this.logPb;
    }

    public IBaseUser getOwner() {
        return this.owner;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public IBaseUser getOwnerExt() {
        return this.owner;
    }

    public VSPanelIcon getPanelIcon() {
        return this.panelIcon;
    }

    public int getPeriod() {
        return this.period;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRequestLogID() {
        return this.requestLogID;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public IRoomAuthStatus getRoomAuthStatus() {
        return this.roomAuthStatus;
    }

    public long getRoomId() {
        return this.roomId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public long getRoomIdExt() {
        return this.roomId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public String getSeasonIdFlex() {
        return this.seasonId;
    }

    public int getSeasonUpdateStatus() {
        return this.seasonUpdateStatus;
    }

    public String getTitleOpt() {
        return this.title;
    }

    public String title() {
        return this.title;
    }

    public String getMixId() {
        return String.valueOf(this.id);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public List<IVSToolbarConfigData> getPannelToolbarList() {
        return KotlinTypeUtilsKt.LIZ(this.pannelToolbarList);
    }

    public Episode() {
        super(IEpisode.class);
        this.highLightFirst = true;
        this.indexInAlbumList = -1L;
    }

    public String getPlayVideoId() {
        String str;
        EpisodeVideo episodeVideo = this.video;
        if (episodeVideo != null && (str = episodeVideo.vid) != null) {
            return str;
        }
        return "";
    }

    public String getPlayVideoModel() {
        EpisodeVideoModelContainer episodeVideoModelContainer;
        String str;
        EpisodeVideo episodeVideo = this.video;
        if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null && (str = episodeVideoModelContainer.json) != null) {
            return str;
        }
        return "";
    }

    public boolean isMatchEpisode() {
        EpisodeMod episodeMod = this.episodeMod;
        if (episodeMod != null && episodeMod.episodeSubType == 3) {
            return true;
        }
        return false;
    }

    public boolean isReplay() {
        EpisodeMod episodeMod = this.episodeMod;
        if (episodeMod != null && episodeMod.episodeStage == 4) {
            return true;
        }
        return false;
    }

    public boolean isStreamVideoType() {
        EpisodeVideo episodeVideo = this.video;
        if (episodeVideo != null && episodeVideo.isStreamVideoType()) {
            return true;
        }
        return false;
    }

    public boolean isSupportAIDanmaku() {
        EpisodeVideoModelContainer episodeVideoModelContainer;
        EpisodeVideo episodeVideo = this.video;
        if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null && !TextUtils.isEmpty(episodeVideoModelContainer.json) && this.video.isSupportSpecialEffectComment()) {
            return true;
        }
        return false;
    }

    public void setCover(IImageModel iImageModel) {
        this.cover = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public void setId(long j) {
        this.id = j;
    }

    public void setLogPb(String str) {
        this.logPb = str;
    }

    public void setOwner(IBaseUser iBaseUser) {
        this.owner = iBaseUser;
    }

    public void setPlayVideoModel(EpisodeVideo episodeVideo) {
        this.video = episodeVideo;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setRequestLogID(String str) {
        this.requestLogID = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public void setRoomAuthStatus(IRoomAuthStatus iRoomAuthStatus) {
        this.roomAuthStatus = iRoomAuthStatus;
    }
}
