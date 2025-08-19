package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C2556109tE;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MultiCameraBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.SharePosterInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeExtraInfo extends FlexModelBase<IEpisodeExtraInfo> implements IEpisodeExtraInfo {

    @SerializedName("background")
    public IImageModel background;

    @SerializedName("business_configure")
    public List<BusinessConfigure> businessConfigure;

    @SerializedName("camera_infos")
    public List<VSCameraInfo> cameraInfos;

    @SerializedName("camera_infos_table_title")
    public String cameraInfosTableTitle;

    @SerializedName("chat_tray_color")
    public String chatTrayColor;

    @SerializedName("collected")
    public boolean collected;

    @SerializedName("cover")
    public IImageModel cover;

    @IgnoreProtoDecode
    public long currentCameraId;

    @SerializedName("current_period")
    public String currentPeriod;

    @SerializedName("default_camera_id")
    public long defaultCameraId;

    @SerializedName("default_camera_id_str")
    public String defaultCameraIdStr;

    @SerializedName("draw_sub_title")
    public String drawSubTitle;

    @SerializedName("episode_id_str")
    public String episodeIdStr;

    @SerializedName("episode_list_h5")
    public String episodeListH5;

    @SerializedName("episode_mod")
    public EpisodeMod episodeMod;

    @SerializedName("watch_info")
    public EpisodeWatchInfo episodeWatchInfo;

    @SerializedName("finish_url")
    public String finishUrl;

    @SerializedName("play_control")
    public EpisodePremierePlay firstShowPlayControl;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("start_hl_first")
    @IgnoreProtoDecode
    public boolean highLightFirst;

    @SerializedName("highlights")
    @IgnoreProtoDecode
    public List<EpisodeHighLight> highlights;

    @SerializedName("episode_id")
    public long id;

    @SerializedName("is_interact_config_exist")
    public boolean isInteractConfigExist;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("latest_period")
    public long latestPeriod;

    @SerializedName("owner")
    @IgnoreProtoDecode
    public IBaseUser liveUser;

    @SerializedName("main_camera_cover")
    public IImageModel mainCameraCover;

    @SerializedName("main_camera_match_info")
    public MainCameraMatchInfo mainCameraMatchInfo;

    @SerializedName("main_camera_title")
    public String mainCameraTitle;

    @SerializedName("match_room_info")
    public MatchRoomInfo matchRoomInfo;

    @SerializedName("mod")
    public EpisodeMod mod;

    @SerializedName("multi_camera_basic_info")
    public MultiCameraBasicInfo multiCameraBasicInfo;

    @SerializedName("multi_season_tag")
    public String multiSeasonTag;

    @SerializedName("multi_tab")
    public MultiTab multiTab;

    @SerializedName("next_special_episode_id")
    public long nextSpecialEpisodeId;

    @SerializedName("operation_place_text_list")
    public List<String> operationPlaceTextList;

    @SerializedName("owner_user_id")
    @IgnoreProtoDecode
    public long ownerUserId;

    @SerializedName("paid_info")
    @IgnoreProtoDecode
    public EpisodePaidInfo paidInfo;

    @SerializedName("pannel_icon")
    public VSPanelIcon panelIcon;

    @SerializedName("pannel_toolbar")
    public List<VSToolbarConfigData> pannelToolbarList;

    @SerializedName("current_period_raw")
    public int period;

    @SerializedName("preview_background")
    public IImageModel previewBackground;

    @SerializedName("preview_bottom")
    public EpisodePreviewBottom previewBottom;

    @SerializedName("preview_bottom_text")
    @IgnoreProtoDecode
    public String previewBottomText;

    @SerializedName("preview_image")
    public EpisodePreviewImage previewImage;

    @SerializedName("priority_camera")
    public VSCameraInfo priorityCameraInfo;

    @SerializedName("privilege_info")
    public Map<Integer, C2556109tE> privilegeInfo;

    @SerializedName("privilege_info_v2")
    public Map<String, C2556109tE> privilegeInfoV2;

    @SerializedName("public_screen_color")
    public String publicScreenColor;

    @SerializedName("relation_place_text")
    public String relationPlaceText;

    @SerializedName("release_time")
    @IgnoreProtoDecode
    public String releaseTime;

    @SerializedName("room_id")
    @IgnoreProtoDecode
    public long roomId;

    @SerializedName("season_cover_vertical")
    public IImageModel seasonCoverVertical;

    @SerializedName("season_id")
    public String seasonId;

    @SerializedName("season_id_str")
    public String seasonIdStr;

    @SerializedName("season_type_name")
    public String seasonTypeName;

    @SerializedName("season_watch_info")
    public EpisodeWatchInfo seasonWatchInfo;

    @SerializedName("selection_url")
    public String selectionUrl;

    @SerializedName("share_poster_info")
    public SharePosterInfo sharePosterInfo;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("start_hl")
    @IgnoreProtoDecode
    public EpisodeStartHighLight startHighLight;

    @SerializedName("statistics")
    @IgnoreProtoDecode
    public EpisodeStatistics statistics;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_icon")
    public VSTitleIcon titleIcon;

    @SerializedName("toolbar_list")
    public List<VSToolbarConfigData> toolbarConfigList;

    @SerializedName("user_statistics")
    @IgnoreProtoDecode
    public EpisodeUserStatistics userStatistics;

    @SerializedName("video_info")
    @IgnoreProtoDecode
    public EpisodeVideo video;

    @SerializedName("vs_bar")
    public VSBar vsBar;

    @SerializedName("vs_config_drawer")
    public VSConfigDrawer vsConfigDrawer;

    @SerializedName("gift_pannel")
    public VSGiftPannel vsGiftPannel;

    @SerializedName("link_room_info")
    public VSLinkedRoomInfo vsLinkedRoomInfo;

    @SerializedName("premiere_toast")
    public VSPremiereToast vsPremiereToast;

    @SerializedName("vs_watermark")
    public VSWatermark vsWatermark;

    @SerializedName("watch_period")
    public long watchPeriod;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String currentPeriod() {
        return this.currentPeriod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public List<? extends IVSCameraInfo> getCameraInfos() {
        return this.cameraInfos;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IImageModel getCover() {
        return this.cover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getCurrentPeriod() {
        return this.currentPeriod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public long getDefaultCameraId() {
        return this.defaultCameraId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getEpisodeIdStr() {
        return this.episodeIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public EpisodeMod getEpisodeMod() {
        return this.mod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeWatchInfo getEpisodeWatchInfo() {
        return this.episodeWatchInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodePremierePlay getFirstShowPlayControl() {
        return this.firstShowPlayControl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public boolean getHighLightFirst() {
        return this.highLightFirst;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getItemId() {
        return this.itemId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public long getLatestPeriod() {
        return this.latestPeriod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IBaseUser getLiveUser() {
        return this.liveUser;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public MatchRoomInfo getMatchRoomInfo() {
        return this.matchRoomInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IBaseEpisodeMod getMod() {
        return this.mod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IMultiTab getMultiTab() {
        return this.multiTab;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public List<String> getOperationPlaceTextList() {
        return this.operationPlaceTextList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodePaidInfo getPaidInfo() {
        return this.paidInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IImageModel getPreviewBackground() {
        return this.previewBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodePreviewBottom getPreviewBottom() {
        return this.previewBottom;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getPreviewBottomText() {
        return this.previewBottomText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodePreviewImage getPreviewImage() {
        return this.previewImage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IVSCameraInfo getPriorityCameraInfo() {
        return this.priorityCameraInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public Map<String, C2556109tE> getPrivilegeInfo() {
        return this.privilegeInfoV2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getPublicScreenColor() {
        return this.publicScreenColor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getRelationPlaceText() {
        return this.relationPlaceText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public long getRoomId() {
        return this.roomId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IImageModel getSeasonCoverVertical() {
        return this.seasonCoverVertical;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeWatchInfo getSeasonWatchInfo() {
        return this.seasonWatchInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getShowName() {
        return this.showName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeStartHighLight getStartHighLight() {
        return this.startHighLight;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeStatistics getStatistics() {
        return this.statistics;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IVSTitleIcon getTitleIcon() {
        return this.titleIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeUserStatistics getUserStatistics() {
        return this.userStatistics;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfoBase
    public IVSGiftPanel getVSGiftPanel() {
        return this.vsGiftPannel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IEpisodeVideo getVideo() {
        return this.video;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public IVSWatermark getVsWatermark() {
        return this.vsWatermark;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public long getWatchPeriod() {
        return this.watchPeriod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public boolean isInteractConfigExist() {
        return this.isInteractConfigExist;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String multiSeasonTag() {
        return this.multiSeasonTag;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String releaseTime() {
        return this.releaseTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String seasonId() {
        return this.seasonId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public int style() {
        return this.style;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String title() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public List<IEpisodeHighLight> getHighlights() {
        return ModelXCastToKt.castToRealModelList(this.highlights);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public Long getId() {
        return Long.valueOf(this.id);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public BaseEpisodeMod getRealMod() {
        EpisodeMod episodeMod = this.mod;
        if (episodeMod != null) {
            return episodeMod;
        }
        return this.episodeMod;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public String getOwnerUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.ownerUserId), "0");
    }

    public EpisodeExtraInfo() {
        super(IEpisodeExtraInfo.class);
        this.groupId = 0L;
        this.highLightFirst = true;
        this.currentCameraId = 0L;
    }

    public void setInteractConfigExist(boolean z) {
        this.isInteractConfigExist = z;
    }

    public void setPrivilegeInfo(Map<String, C2556109tE> map) {
        this.privilegeInfoV2 = map;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public void setStyle(int i) {
        this.style = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo
    public void updateStyle(int i) {
        this.style = i;
    }
}
