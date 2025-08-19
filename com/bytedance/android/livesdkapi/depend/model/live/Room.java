package com.bytedance.android.livesdkapi.depend.model.live;

import X.C06WB;
import X.C09XP;
import X.C0A1K;
import X.C0AG8;
import X.C0AGE;
import X.C0AGM;
import X.C0AGT;
import X.C0AHG;
import X.C0AOS;
import X.C0AOU;
import X.C0AQ5;
import X.C0ATR;
import X.C0C2R;
import X.C0E5W;
import X.C1445830ncQ;
import X.C1779206rD;
import X.C2456609dB;
import X.C2556109tE;
import X.C262500AAj;
import X.C263800AFj;
import X.C263850AFo;
import X.C263970AGa;
import X.C264010AGe;
import X.C264080AGl;
import X.C264180AGv;
import X.C266480APr;
import X.C300580BjZ;
import X.C918490Zts;
import X.InterfaceC1712306gQ;
import X.InterfaceC18487075u;
import X.InterfaceC18531077m;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkInitResult;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.GlobalRoomCache;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.easteregg.EasterEggData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.RoomStreamDataObject;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ProtoMessage("webcast.data.Room")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class Room extends FlexModelBase<IRoom> implements InterfaceC18487075u, IBaseRoom, IRoom, InterfaceC1712306gQ, InterfaceC18531077m {
    public static final long ROOM_TYPE_OFFICIAL_ACTIVITY = 1;

    @SerializedName("acquaintance_status")
    public long acquaintanceStatus;

    @SerializedName("activity_data")
    public C2456609dB activityData;

    @SerializedName("activity_room_skin_info")
    public ActivityRoomSkinInfo activityRoomSkinInfo;
    public boolean adLegacyDislikeEnableRequest;
    public String adRawString;
    public transient AdStrategyFeatures adStrategyFeatures;

    @SerializedName("admin_user_ids")
    public List<Long> adminUserIds;

    @SerializedName("admin_user_open_ids")
    public List<String> adminUserOpenIds;

    @SerializedName(alternate = {"anchor_abmap"}, value = "AnchorABMap")
    public Map<String, String> anchorAbMap;

    @IgnoreProtoFieldCheck
    @SerializedName("AnchorABMapV2")
    public Map<String, String> anchorAbMapV2;

    @SerializedName("anchor_data")
    public AnchorData anchorData;

    @SerializedName("anchor_scheduled_time_text")
    public String anchorScheduledTimeText;

    @SerializedName("anchor_share_text")
    public String anchorShareText;

    @SerializedName("anchor_tab_label")
    public AnchorTabLabel anchorTabLabel;

    @SerializedName("anchor_tab_type")
    public int anchorTabType;

    @SerializedName("announcement_info")
    public com.bytedance.android.livesdk.announce.SimpleAnnouncementInfo announcementInfo;

    @SerializedName(Constants.APP_ID)
    public long appId;

    @SerializedName("appearance")
    public RoomAppearance appearance;
    public boolean appendSuccess;

    @SerializedName("assist_label")
    public LabelInfo assistLabel;

    @SerializedName("assist_label_list")
    public List<LabelInfo> assistLabelInfos;

    @SerializedName("auto_cover")
    public long autoCover;

    @SerializedName("avatar_live_info")
    public AvatarLiveInfo avatarLiveInfo;

    @SerializedName("background")
    public ImageModel background;

    @SerializedName("beautify_info")
    public RoomBeautifyInfo beautifyInfo;

    @SerializedName("border_info")
    public RoomBorderInfo borderInfo;

    @SerializedName("burst")
    public C263800AFj burstInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("business_live")
    public int businessLive;
    public PlayerInfoListData cachedListPlayerInfoData;
    public volatile Pair<Long, String> cachedOwnerUserIdPair;

    @SerializedName("cast_screen_data")
    public CastScreenData castScreen;

    @SerializedName("cell_style")
    public long cellStyle;

    @SerializedName("circle_info")
    public CircleInfo circleInfo;

    @SerializedName("city_top_background")
    public ImageModel cityTopBackground;

    @SerializedName("city_top_distance")
    public String cityTopDistance;

    @SerializedName("city_top_linker_users")
    public C0AHG cityTopLinkUsers;

    @SerializedName("client_component_data")
    public ClientComponent clientComponentData;

    @SerializedName("client_version")
    public String clientVersion;

    @SerializedName("commentary_room_info")
    public CommentaryRoomInfo commentaryRoomInfo;
    public String contentCategory;

    @SerializedName("content_label")
    public ImageModel contentLabel;

    @SerializedName("content_tag")
    public String contentTag;

    @SerializedName("corner_mark_reach")
    public C264010AGe cornerMarkReach;

    @SerializedName("cover")
    public ImageModel cover;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("sun_daily_icon_content")
    public String dailyRankContent;

    @SerializedName("deco_list")
    public List<RoomDecoration> decorationList;

    @SerializedName("desire_info")
    public DesireInfo desireInfo;

    @SerializedName("like_count")
    public long diggCount;

    @SerializedName("distance")
    public String distance;

    @SerializedName("distance_city")
    public String distanceCity;

    @SerializedName("distance_km")
    public String distanceKm;
    public String drawerDistance;

    @SerializedName("dynamic_cover")
    public ImageModel dynamicCover;

    @SerializedName("dynamic_cover_dict")
    public Map<Long, String> dynamicCoverDict;

    @SerializedName("dynamic_cover_low")
    public ImageModel dynamicCoverLow;

    @SerializedName("dynamic_cover_uri")
    public String dynamicCoverUri;

    @SerializedName("dynamic_label")
    public LabelInfo dynamicLabel;

    @SerializedName("easter_egg_data")
    public EasterEggData easterEggData;

    @SerializedName("ecom_data")
    public EcomData ecomData;
    public boolean enableAutoEnter;

    @SerializedName("enable_room_perspective")
    public boolean enableRoomPerspective;
    public String enterLogId;

    @SerializedName("episode_extra")
    public EpisodeExtraInfo episodeExtra;

    @SerializedName("preview_expose")
    public PreviewExposeData exposeData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public RoomExtra extra;

    @SerializedName("fans_group_admin_user_ids")
    public List<Long> fansGroupAdminUserIds;

    @SerializedName("fans_group_admin_user_open_ids")
    public List<String> fansGroupAdminUserOpenIds;

    @SerializedName("fansclub_msg_style")
    public int fansMessageStyle;

    @SerializedName("feed_room_label")
    public ImageModel feedRoomLabel;

    @SerializedName("filter_words")
    public List<FilterWordToutiao> filterWords;

    @SerializedName("finish_time")
    public long finishTime;

    @SerializedName("finish_url")
    public String finish_url;

    @SerializedName("follow_msg_style")
    public int followMessageStyle;
    public int fromInnerPush;

    @SerializedName("game_cp")
    public GameCPData gameCPData;

    @IgnoreProtoFieldCheck
    @SerializedName("game_category")
    public C1445830ncQ gameCategoryInfo;

    @SerializedName("game_extra")
    public C0AOU gameExtraInfo;
    public Set<Integer> gameStickerTypes;

    @SerializedName("gift_msg_style")
    public int giftMessageStyle;

    @SerializedName("has_commerce_goods")
    public boolean hasCommerceGoods;

    @SerializedName("has_promotion_games")
    public long hasGamePromote;

    @SerializedName("health_score")
    public C263850AFo healthScoreInfo;

    @SerializedName("hide_nickname")
    @IgnoreProtoDecode
    public boolean hideNickName;

    @SerializedName("ranklist_audience_type")
    public int hideOnlineCountEnable;

    @SerializedName("hide_status_tag")
    @IgnoreProtoDecode
    public boolean hideStatusTag;

    @SerializedName("hide_title")
    @IgnoreProtoDecode
    public boolean hideTitle;

    @SerializedName("hide_user_count")
    @IgnoreProtoDecode
    public boolean hideUserCount;

    @SerializedName("highlight")
    public boolean highlight;

    @SerializedName("hot_room_info")
    public HotRoomInfo hotRoomInfo;
    public String hybridAdExtra;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("industry_service_info")
    public IMIndustryServiceInfo imIndustryServiceInfo;
    public Long initTime;

    @SerializedName("interact_open_extra")
    public C0AGM interactOpenExtra;

    @SerializedName("introduction")
    public String introduction;
    public boolean isDouPlusPromotion;
    public boolean isEcomCartHasShowed;
    public boolean isFromRecommendCard;
    public boolean isLiveTabPreviewBackup;

    @SerializedName("is_official_channel_room")
    public boolean isOfficialChannelRoom;

    @SerializedName("live_type_official")
    public boolean isOfficialType;
    public boolean isPrefetch;

    @SerializedName("is_replay")
    public boolean isReplay;

    @SerializedName("live_type_screenshot")
    public boolean isScreenshot;
    public boolean isSimilarRoom;

    @SerializedName("live_type_third_party")
    public boolean isThirdParty;

    @SerializedName("item_explicit_info")
    public String itemExplicitInfo;

    @SerializedName("common_label_list")
    public String labels;

    @SerializedName("last_ping_time")
    public long lastPingTime;

    @SerializedName("layout")
    public long layout;

    @SerializedName("life_groupon_info")
    public RoomLifeGrouponInfo lifeGrouponInfo;
    public String lifeShareId;
    public LinkInitResult linkInitResult;

    @SerializedName("linker_map")
    public Map<String, Long> linkMap;

    @SerializedName("link_mic")
    public RoomLinkInfo linkMicInfoGson;

    @SerializedName("linkmic_layout")
    public long linkMicLayout;
    public int linkMicScene;

    @SerializedName("linker_detail")
    public LinkerDetail linkerDetail;

    @SerializedName("linker_users")
    public LinkerUsers linkerUsers;

    @SerializedName("linkmic_display_type")
    public int linkmicDisplayType;
    public transient int linkmicLayout;
    public C300580BjZ liveHashTagInfo;

    @SerializedName("challenge_info")
    public String liveHashTagJson;
    public C1779206rD liveHotSpotInfo;

    @SerializedName("hot_sentence_info")
    public String liveHotSpotJson;

    @SerializedName("live_id")
    public long liveId;

    @SerializedName("live_platform_source")
    public String livePlatformSource;
    public String liveReason;
    public String liveRecommendInfo;

    @SerializedName("live_room_mode")
    public long liveRoomMode;
    public List<C0C2R> liveRoomStampInfos;

    @SerializedName("stamps")
    public String liveRoomStampsJson;

    @SerializedName("live_status_info")
    public LiveStatusInfo liveStatusInfo;

    @SerializedName("live_type_audio")
    public boolean liveTypeAudio;

    @SerializedName("live_type_linkmic")
    @IgnoreProtoDecode
    public boolean liveTypeLinkmic;

    @SerializedName("live_type_normal")
    @IgnoreProtoDecode
    public boolean liveTypeNormal;

    @IgnoreProtoFieldCheck
    @SerializedName("live_type_sandbox")
    public boolean liveTypeSandbox;

    @SerializedName("live_type_vs_live")
    public boolean liveTypeVsLive;

    @SerializedName("live_type_vs_premiere")
    public boolean liveTypeVsPremiere;

    @SerializedName("living_room_attrs")
    @IgnoreProtoDecode
    public C0AGT livingRoomAttrs;

    @SerializedName("location")
    public String location;
    public String logPb;

    @SerializedName("basis")
    public RoomBasisData mBasisRoomData;

    @IgnoreProtoFieldCheck
    @SerializedName("live_feedback_card")
    public FeedbackCard mFeedbackCard;

    @SerializedName("group_id")
    public long mGroupId;

    @SerializedName("group_source")
    public int mGroupSource;

    @SerializedName("guide_button")
    public ImageModel mGuideButton;

    @SerializedName("lottery_finish_time")
    public long mLotteryFinishTime;

    @SerializedName("activity_tag")
    public C263970AGa mPlayTagInfo;

    @SerializedName("portrait_cover")
    public ImageModel mPortraitCover;

    @SerializedName("preview_copy")
    public String mPreviewCopy;
    public String mRequestId;

    @SerializedName("room_auth")
    public RoomAuthStatus mRoomAuthStatus;

    @SerializedName("im_info")
    public RoomIMInfo mRoomIMInfo;

    @SerializedName("room_tabs")
    public List<C264080AGl> mRoomTabs;

    @SerializedName("short_touch_auth")
    public ShortTouchAuth mShortTouchAuth;
    public long mUserFrom;

    @SerializedName("vertical_type_info")
    public VerticalTypeInfo mVerticalTypeInfo;

    @SerializedName("wait_copy")
    public String mWaitCopy;

    @SerializedName("match_info")
    public C262500AAj matchInfo;

    @SerializedName("match")
    public MatchRoomData matchRoomData;
    public Map<String, String> mergedAnchorAbMap;

    @IgnoreProtoFieldCheck
    @SerializedName("message")
    public String message;

    @SerializedName("mosaic_status")
    public int mosaicStatus;

    @SerializedName("mosaic_tip")
    public String mosaicTip;

    @SerializedName("new_cell_style")
    @IgnoreProtoDecode
    public int newCellStyle;
    public long nowTime;

    @SerializedName("official_channel_extra")
    public C06WB officialChannelExtraInfo;

    @SerializedName("official_channel")
    public OfficialChannelInfo officialChannelInfo;

    @SerializedName("official_channel_uid")
    public long officialChannelUid;

    @SerializedName("official_room_info")
    public C0A1K officialRoomInfo;

    @SerializedName("operation_label")
    public ImageModel operationLabel;

    @SerializedName("orientation")
    public int orientation;

    @IgnoreProtoFieldCheck
    @SerializedName("originalRoomId")
    public String originalRoomId;

    @SerializedName("others")
    public RoomOthersData others;

    @SerializedName("owner")
    public User owner;

    @SerializedName("owner_open_id")
    public String ownerOpenId;

    @SerializedName("owner_user_id")
    public long ownerUserId;

    @SerializedName("paid_live_data")
    public PaidLiveData paidLiveData;

    @SerializedName("pico_info")
    public PicoInfo picoInfo;

    @SerializedName("comment_wall_info")
    public C0AOS pinContent;

    @SerializedName("comment_wall_position")
    public C0AGE pinPosition;

    @SerializedName("os_type")
    public int platform;

    @SerializedName("popularity")
    public long popularity;

    @SerializedName("pre_enter_time")
    public long preEnterTime;

    @SerializedName("private_info")
    public String privateInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("prompts")
    public String prompts;
    public int propsActivityType;

    @SerializedName("public_screen_bottom_info")
    public PublicScreenBottomInfo publicScreenBottomInfo;

    @SerializedName("sharing_music_id_list")
    public List<String> publishMusicIds;
    public int pullType;

    @SerializedName("quiz_extra")
    public C0AG8 quizExtra;

    @SerializedName("real_distance")
    public String realDistance;

    @SerializedName("luckymoney_num")
    public int redEnvelopeNumber;

    @SerializedName("relevant_recommendation")
    public RelevantRecommendation relevantRecommendation;

    @SerializedName("replay")
    public boolean replay;

    @SerializedName("replay_info")
    public ReplayInfo replayInfo;

    @SerializedName("replay_location")
    public int replayLocation;

    @SerializedName("req_user")
    public RoomReqUserData reqUserRoomData;

    @SerializedName("room_audit_status")
    public long roomAuditStatus;

    @SerializedName("room_cart")
    public RoomCart roomCart;

    @SerializedName("room_channel")
    public C0AQ5 roomChannel;

    @SerializedName("feed_data")
    public RoomFeedData roomFeedData;
    public RoomFlushInfo roomFlushInfo;

    @SerializedName("game_data")
    public RoomGameData roomGameData;

    @SerializedName("interact")
    public RoomInteractData roomInteractData;

    @SerializedName("room_layout")
    public int roomLayout;

    @SerializedName("platform_components_data")
    public RoomPlatformComponentsData roomPlatformComponentsData;

    @SerializedName("revenue")
    public RoomRevenueData roomRevenueData;
    public RoomStreamDataObject roomStreamDataObject;

    @SerializedName("scene_type_info")
    public RoomSpecificSceneTypeInfo sceneTypeInfo;

    @SerializedName("screen_capture_sharing_title")
    public String screenCaptureSharingTitle;

    @SerializedName("scroll_config")
    public String scrollConfig;

    @SerializedName("share_msg_style")
    public int shareMessageStyle;

    @SerializedName("share_resource")
    public ShareResource shareResource;

    @SerializedName("share_url")
    public String shareUrl;

    @SerializedName("short_touch_area_config")
    public ShortTermIndicatorConfig shortTermIndicatorConfig;

    @SerializedName("short_title")
    public String shortTitle;

    @SerializedName("is_show_user_card_switch")
    public boolean showBanUserCardSwitch;

    @SerializedName("is_show_inquiry_ball")
    public boolean showInquiryBall;

    @SerializedName("sofa_layout")
    public long sofaLayout;

    @IgnoreProtoFieldCheck
    @SerializedName("source_type")
    public String sourceType;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("stats")
    public RoomStats stats;

    @SerializedName("status")
    public int status;

    @SerializedName("stream_close_time")
    public long streamCloseTime;

    @SerializedName("stream_id")
    public long streamId;

    @SerializedName("stream_id_str")
    public String streamIdStr;

    @SerializedName("stream_provider")
    public long streamProvider;

    @SerializedName("stream_url")
    public StreamUrl streamUrl;
    public Room subMicRoom;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_recommend")
    public boolean titleRecommend;

    @SerializedName("toolbar_data")
    public LiveToolbarData toolbarData;

    @SerializedName("top_fans")
    public List<C264180AGv> topFanTickets;

    @SerializedName("top_users")
    @IgnoreProtoDecode
    public List<User> topUsers;

    @SerializedName("tv")
    public LiveNearbyTVInfo tvInfo;

    @SerializedName("union_live_info")
    public UnionLiveInfo unionLiveInfo;

    @SerializedName("use_filter")
    public boolean unusedEffect;

    @SerializedName("upper_right_widget_data_list")
    public List<C09XP> upperRightWidgetDataList;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("user_share_text")
    public String userShareText;

    @SerializedName("vid")
    public String vid;

    @SerializedName("video_feed_tag")
    public String videoFeedTag;

    @SerializedName("room_view_stats")
    public RoomViewStats viewStats;

    @SerializedName("vip_data")
    public VipData vipData;

    @SerializedName("visibility_range")
    public int visibilityRange;

    @SerializedName("AudioRoomBGImage")
    public VoiceLiveTheme voiceLiveTheme;

    @SerializedName("vs_roles")
    public List<Integer> vsRoles;

    @SerializedName("webcast_sdk_version")
    public long webcastSdkVersion;

    @SerializedName("welfare_project_info")
    public WelfareProjectInfo welfareProjectInfo;

    @SerializedName("with_aggregate_column")
    public boolean withAggregateColumn;

    @SerializedName("with_draw_something")
    public boolean withDrawSomething;

    @SerializedName("with_ktv")
    public boolean withKtv;

    @SerializedName("with_linkmic")
    public boolean withLinkMic;

    public List<Object> getDislikeReason() {
        return null;
    }

    public String getOwnerUnionId() {
        return "";
    }

    public String getVideoUrl() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isMatchRoom() {
        return false;
    }

    public boolean isOfficial() {
        return false;
    }

    public String subtitle() {
        return "";
    }

    @Override // X.C0B2E
    public IUser author() {
        return this.owner;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IBaseUser authorFlex() {
        return this.owner;
    }

    public ImageModel cover() {
        return this.cover;
    }

    public boolean enableAdLegacyDislikeRequest() {
        return this.adLegacyDislikeEnableRequest;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomExtra extra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getAcquaintanceStatus() {
        return this.acquaintanceStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ActivityRoomSkinInfo getActivityRoomSkinInfo() {
        return this.activityRoomSkinInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public AdStrategyFeatures getAdStrategyFeatures() {
        return this.adStrategyFeatures;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Map<String, String> getAnchorABMap() {
        return this.anchorAbMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Map<String, String> getAnchorAbMapFlex() {
        return this.anchorAbMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IAnchorData getAnchorData() {
        return this.anchorData;
    }

    public String getAnchorShareText() {
        return this.anchorShareText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public AnchorTabLabel getAnchorTabLabel() {
        return this.anchorTabLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getAnchorTabType() {
        return this.anchorTabType;
    }

    public RoomAppearance getAppearance() {
        return this.appearance;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRoomAppearance getAppearanceFlex() {
        return this.appearance;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILabelInfo getAssistLabel() {
        return this.assistLabel;
    }

    public List<LabelInfo> getAssistLabelInfos() {
        return this.assistLabelInfos;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getAutoCover() {
        return this.autoCover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IBaseUser getBaseOwner() {
        return this.owner;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRoomBasisData getBasisRoomData() {
        return this.mBasisRoomData;
    }

    public C263800AFj getBurstInfo() {
        return this.burstInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getBusinessLive() {
        return this.businessLive;
    }

    public PlayerInfoListData getCachedListPlayerInfoData() {
        return this.cachedListPlayerInfoData;
    }

    public long getCellStyle() {
        return this.cellStyle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ICircleInfo getCircleInfo() {
        return this.circleInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public CommentaryRoomInfo getCommentaryRoomInfo() {
        return this.commentaryRoomInfo;
    }

    public String getContentCategory() {
        return this.contentCategory;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IImageModel getContentLabel() {
        return this.contentLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getContentTag() {
        return this.contentTag;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ImageModel getCover() {
        return this.cover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getCreateTime() {
        return this.createTime;
    }

    public String getDailyRankContent() {
        return this.dailyRankContent;
    }

    public List<RoomDecoration> getDecorationList() {
        return this.decorationList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public DesireInfo getDesireInfo() {
        return this.desireInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getDiggCount() {
        return this.diggCount;
    }

    public String getDistance() {
        return this.distance;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getDistanceCity() {
        return this.distanceCity;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getDistanceKm() {
        return this.distanceKm;
    }

    public String getDrawerDistance() {
        return this.drawerDistance;
    }

    public ImageModel getDynamicCover() {
        return this.dynamicCover;
    }

    public Map<Long, String> getDynamicCoverDict() {
        return this.dynamicCoverDict;
    }

    public ImageModel getDynamicCoverLow() {
        return this.dynamicCoverLow;
    }

    public String getDynamicCoverUri() {
        return this.dynamicCoverUri;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILabelInfo getDynamicLabel() {
        return this.dynamicLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getEnterLogId() {
        return this.enterLogId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public EpisodeExtraInfo getEpisodeExtra() {
        return this.episodeExtra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IPreviewExposeData getExposeData() {
        return this.exposeData;
    }

    public RoomExtra getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getFansMessageStyle() {
        return this.fansMessageStyle;
    }

    public ImageModel getFeedRoomLabel() {
        return this.feedRoomLabel;
    }

    public List<FilterWordToutiao> getFilterWords() {
        return this.filterWords;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getFinishTime() {
        return this.finishTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getFollowMessageStyle() {
        return this.followMessageStyle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IGameCPData getGameCPData() {
        return this.gameCPData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getGiftMessageStyle() {
        return this.giftMessageStyle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean getHasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getHasGamePromote() {
        return this.hasGamePromote;
    }

    public C263850AFo getHealthScoreInfo() {
        return this.healthScoreInfo;
    }

    @Override // X.C0B2E
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public String getIdStr() {
        return this.idStr;
    }

    public IMIndustryServiceInfo getImIndustryServiceInfo() {
        return this.imIndustryServiceInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Long getInitTime() {
        return this.initTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getIntroduction() {
        return this.introduction;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getItemExplicitInfo() {
        return this.itemExplicitInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLabels() {
        return this.labels;
    }

    public long getLastPingTime() {
        return this.lastPingTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getLayoutExt() {
        return this.layout;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLifeShareId() {
        return this.lifeShareId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILinkInitResult getLinkInitResult() {
        return this.linkInitResult;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Map<String, Long> getLinkMap() {
        return this.linkMap;
    }

    public RoomLinkInfo getLinkMicInfo() {
        return this.linkMicInfoGson;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getLinkMicLayout() {
        return this.linkMicLayout;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getLinkMicScene() {
        return this.linkMicScene;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public com.bytedance.android.livesdk.link.model.ILinkerDetail getLinkerDetail() {
        return this.linkerDetail;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILinkerUsers getLinkerUsers() {
        return this.linkerUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getLinkmicDisplayType() {
        return this.linkmicDisplayType;
    }

    public int getLinkmicLayout() {
        return this.linkmicLayout;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLiveHashTagJsonStr() {
        return this.liveHashTagJson;
    }

    public String getLiveHotSpotJsonStr() {
        return this.liveHotSpotJson;
    }

    public long getLiveId() {
        return this.liveId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLivePlatformSource() {
        return this.livePlatformSource;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLiveReason() {
        return this.liveReason;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getLiveRoomMode() {
        return this.liveRoomMode;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLiveRoomStampsJson() {
        return this.liveRoomStampsJson;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILiveStatusInfo getLiveStatusInfo() {
        return this.liveStatusInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean getLiveTypeVsLive() {
        return this.liveTypeVsLive;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean getLiveTypeVsPremiere() {
        return this.liveTypeVsPremiere;
    }

    public C0AGT getLivingRoomAttrs() {
        return this.livingRoomAttrs;
    }

    public String getLocation() {
        return this.location;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getLog_pb() {
        return this.logPb;
    }

    public MatchRoomData getMatchRoomData() {
        return this.matchRoomData;
    }

    public int getMosaicStatus() {
        return this.mosaicStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getMosaicStatusFlex() {
        return this.mosaicStatus;
    }

    public String getMosaicTip() {
        return this.mosaicTip;
    }

    public int getNewCellStyle() {
        return this.newCellStyle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public C06WB getOfficialChannelExtraInfo() {
        return this.officialChannelExtraInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IOfficialChannelInfo getOfficialChannelInfo() {
        return this.officialChannelInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getOfficialChannelUid() {
        return this.officialChannelUid;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IImageModel getOperationLabel() {
        return this.operationLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getOrientation() {
        return this.orientation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomOthersData getOthers() {
        return this.others;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public User getOwner() {
        return this.owner;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public PaidLiveData getPaidLiveData() {
        return this.paidLiveData;
    }

    public PicoInfo getPicoInfo() {
        return this.picoInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getPlatform() {
        return this.platform;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getPreEnterTime() {
        return this.preEnterTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getPrivateInfo() {
        return this.privateInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getPullType() {
        return this.pullType;
    }

    public String getRealDistance() {
        return this.realDistance;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getRedEnvelopeNumber() {
        return this.redEnvelopeNumber;
    }

    public RelevantRecommendation getRelevantRecommendation() {
        return this.relevantRecommendation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRelevantRecommendation getRelevantRecommendationFlex() {
        return this.relevantRecommendation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IReplayInfo getReplayInfo() {
        return this.replayInfo;
    }

    @Override // X.InterfaceC18487075u
    public String getRequestId() {
        return this.mRequestId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomAuthStatus getRoomAuthStatus() {
        return this.mRoomAuthStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRoomCart getRoomCart() {
        return this.roomCart;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomGameData getRoomGameData() {
        return this.roomGameData;
    }

    public RoomIMInfo getRoomIMInfo() {
        return this.mRoomIMInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getRoomId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomIMInfo getRoomImInfo() {
        return this.mRoomIMInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomInteractData getRoomInteractData() {
        return this.roomInteractData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getRoomLayout() {
        return this.roomLayout;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRoomOthersData getRoomOthers() {
        return this.others;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomStreamDataObject getRoomStreamDataObject() {
        return this.roomStreamDataObject;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getRoomVisibilityRange() {
        return this.visibilityRange;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public IRoomSpecificSceneTypeInfo getSceneTypeInfo() {
        return this.sceneTypeInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getShareMessageStyle() {
        return this.shareMessageStyle;
    }

    public ShareResource getShareResource() {
        return this.shareResource;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getShareUrl() {
        return this.shareUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ShortTermIndicatorConfig getShortTermIndicatorConfig() {
        return this.shortTermIndicatorConfig;
    }

    public ShortTouchAuth getShortTouchAuth() {
        return this.mShortTouchAuth;
    }

    public boolean getShowBanUserCardSwitch() {
        return this.showBanUserCardSwitch;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getSourceType() {
        return this.sourceType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getStartTimeFlex() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomStats getStats() {
        return this.stats;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getStatus() {
        return this.status;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getStreamCloseTime() {
        return this.streamCloseTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getStreamId() {
        return this.streamId;
    }

    public String getStreamIdStr() {
        return this.streamIdStr;
    }

    public long getStreamProvider() {
        return this.streamProvider;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILiveToolbarData getToolbarData() {
        return this.toolbarData;
    }

    public List<C264180AGv> getTopFanTickets() {
        return this.topFanTickets;
    }

    public List<User> getTopUsers() {
        return this.topUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public ILiveNearbyTVInfo getTvInfo() {
        return this.tvInfo;
    }

    public List<C09XP> getUpperRightWidgetDataList() {
        return this.upperRightWidgetDataList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getUserCount() {
        return this.userCount;
    }

    public long getUserFrom() {
        return this.mUserFrom;
    }

    public String getUserShareText() {
        return this.userShareText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getVid() {
        return this.vid;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getVideoFeedTag() {
        return this.videoFeedTag;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public RoomViewStats getViewStats() {
        return this.viewStats;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public VoiceLiveTheme getVoiceLiveTheme() {
        return this.voiceLiveTheme;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean hasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    @Override // X.InterfaceC18531077m
    public boolean isDouPlusPromotion() {
        return this.isDouPlusPromotion;
    }

    public boolean isEnableRoomPerspective() {
        return this.enableRoomPerspective;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isFromRecommendCard() {
        return this.isFromRecommendCard;
    }

    public boolean isHasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    public boolean isHideNickName() {
        return this.hideNickName;
    }

    public boolean isHideStatusTag() {
        return this.hideStatusTag;
    }

    public boolean isHideTitle() {
        return this.hideTitle;
    }

    public boolean isHideUserCount() {
        return this.hideUserCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public boolean isLiveTypeAudio() {
        return this.liveTypeAudio;
    }

    public boolean isLiveTypeLinkmic() {
        return this.liveTypeLinkmic;
    }

    public boolean isLiveTypeNormal() {
        return this.liveTypeNormal;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isLiveTypeSandbox() {
        return this.liveTypeSandbox;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isOfficialChannelRoom() {
        return this.isOfficialChannelRoom;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isOfficialType() {
        return this.isOfficialType;
    }

    public boolean isPrefetch() {
        return this.isPrefetch;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isReplay() {
        return this.isReplay;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isScreenshot() {
        return this.isScreenshot;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isThirdParty() {
        return this.isThirdParty;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isThirdPartyFlex() {
        return this.isThirdParty;
    }

    public boolean isUnusedEffect() {
        return this.unusedEffect;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isWithLinkMic() {
        return this.withLinkMic;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean replay() {
        return this.replay;
    }

    public String title() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IExtension getExtensionFlex() {
        return getExtension();
    }

    @Override // X.C0B2E
    public String getMixId() {
        return String.valueOf(this.id);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getOfficialChannelUidString() {
        return String.valueOf(this.officialChannelUid);
    }

    public String getOwnerUserIdAsString() {
        return getOwnerUserIdString();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getOwnerUserIdString() {
        return getCachedOwnerUserIdString(this.ownerUserId);
    }

    public String getRoomTag() {
        String str = this.originalRoomId;
        if (str != null) {
            return str;
        }
        return this.idStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public List<String> getStrategyFeatWhitelist() {
        return this.shortTermIndicatorConfig.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IStreamUrlExtra getStreamUrlExtraSafelyFlex() {
        return getStreamUrlExtraSafely();
    }

    public boolean isHideOnlineCount() {
        if (this.hideOnlineCountEnable == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isUnionLiveInfoNotNull() {
        if (this.unionLiveInfo != null) {
            return true;
        }
        return false;
    }

    public boolean allowFansClub() {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        if (roomAuthStatus != null && !roomAuthStatus.enableFansClub()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean allowGift() {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        if (roomAuthStatus != null && !roomAuthStatus.enableGift) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String buildPullUrl() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return buildPullUrl(streamUrl.defaultQualityName);
    }

    public boolean enableLiveCast() {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        if (roomAuthStatus == null || roomAuthStatus.castScreen != 1) {
            return false;
        }
        return true;
    }

    public boolean enableLiveCastExplicit() {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        if (roomAuthStatus == null || roomAuthStatus.castScreenExplicit != 1) {
            return false;
        }
        return true;
    }

    public List<String> getAdminUserIdStrList() {
        return UserIdCompat.CC.userIds(this.adminUserIds, this.adminUserOpenIds);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getAnchorId() {
        User user = this.owner;
        if (user == null) {
            return getOwnerUserIdString();
        }
        return user.getIdStr();
    }

    public String getAudienceLinkOpt() {
        return String.valueOf(getAnchorAbValue("opt_audience_linkmic"));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getAudienceType() {
        RoomReqUserData roomReqUserData = this.reqUserRoomData;
        if (roomReqUserData == null) {
            return "";
        }
        return roomReqUserData.getAudienceType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getCompoundSceneType() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            return streamUrl.getCompoundSceneType();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getCompoundStreamData() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            return streamUrl.getCompoundStreamData();
        }
        return null;
    }

    public long getCornerMarkShowDuration() {
        C264010AGe c264010AGe = this.cornerMarkReach;
        if (c264010AGe == null) {
            return 0L;
        }
        return c264010AGe.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public LiveCoreSDKData.Extension getExtension() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getExtension();
    }

    public List<String> getFansGroupAdminUserIdStrList() {
        return UserIdCompat.CC.userIds(this.fansGroupAdminUserIds, this.fansGroupAdminUserOpenIds);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getLandscapeCommentStyle() {
        RoomInteractData roomInteractData = this.roomInteractData;
        if (roomInteractData != null) {
            return roomInteractData.LIZ;
        }
        return 0L;
    }

    public String getMultiStreamDataFromPullDatas() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getMultiStreamDataFromPullDatas();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getMultiStreamDefaultQualitySdkKey() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getMultiStreamDefaultQualitySdkKey();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public PSSelectedMessageInfo getPSSelectedMessageInfo() {
        RoomInteractData roomInteractData = this.roomInteractData;
        if (roomInteractData != null) {
            return roomInteractData.selectedMessageInfo;
        }
        return null;
    }

    public int getPcOpenCamera() {
        return C918490Zts.LIZLLL(getAnchorAbValue("live_pc_helper_new_layout"));
    }

    public Map<String, C2556109tE> getPrivilegeInfo() {
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo == null) {
            return null;
        }
        return episodeExtraInfo.getPrivilegeInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public PublicScreenSpeedConfig getPublicScreenSpeedConfig() {
        RoomInteractData roomInteractData = this.roomInteractData;
        if (roomInteractData != null) {
            return roomInteractData.LIZJ;
        }
        return null;
    }

    public List<LiveCoreSDKData.Quality> getPullQualityList() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getQualityList();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IRoomIntroLabel getRoomIntroLabel() {
        RoomInteractData roomInteractData = this.roomInteractData;
        if (roomInteractData != null) {
            return roomInteractData.LIZLLL;
        }
        return null;
    }

    public int getRoomSecretStatus() {
        User user = this.owner;
        if (user == null) {
            return -1;
        }
        return user.getSecret();
    }

    public StreamUrlExtra.SrConfig getStreamSrConfig() {
        StreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        if (streamUrlExtra == null) {
            return null;
        }
        return streamUrlExtra.getSrConfig();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public StreamUrlExtra getStreamUrlExtra() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getExtra();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public StreamUrlExtra getStreamUrlExtraSafely() {
        StreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        if (streamUrlExtra == null) {
            return new StreamUrlExtra();
        }
        return streamUrlExtra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int getVRType() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            return streamUrl.vrType;
        }
        return 0;
    }

    public boolean hasMicRoomField() {
        if (this.roomLayout == 2 && this.officialChannelInfo != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isCompoundScene() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null && streamUrl.isCompoundScene()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isD3Room() {
        if (this.layout == 4) {
            return true;
        }
        return false;
    }

    public boolean isFinish() {
        if (this.status == 4) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public int isGameRoom() {
        RoomGameData roomGameData = this.roomGameData;
        if (roomGameData != null) {
            return roomGameData.isGame();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isKoiRoom() {
        if (this.layout == 3) {
            return true;
        }
        return false;
    }

    public boolean isLocalLifeRoom() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = this.sceneTypeInfo;
        if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isLife()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    public boolean isMediaRoom() {
        if (this.roomLayout == 1 || this.layout == 1) {
            return true;
        }
        return false;
    }

    public boolean isMultiPullDataValid() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null && streamUrl.isMultiPullDataValid()) {
            return true;
        }
        return false;
    }

    public boolean isPaidLive() {
        int i;
        PaidLiveData paidLiveData = this.paidLiveData;
        if (paidLiveData != null && (i = paidLiveData.paidType) != 0 && i != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isPaidRoom() {
        PaidLiveData paidLiveData = this.paidLiveData;
        if (paidLiveData != null && paidLiveData.paidType == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isPullUrlValid() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null && streamUrl.isPullUrlValid()) {
            return true;
        }
        return false;
    }

    public boolean isRoomAuditStatusFail() {
        if (this.roomAuditStatus == 0) {
            return true;
        }
        return false;
    }

    public boolean isRoomAuditStatusSuccess() {
        if (this.roomAuditStatus == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isSofaRoom() {
        if (this.sofaLayout == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isStar() {
        if (this.layout == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isSupportCamera() {
        return TextUtils.equals(getAnchorAbValue("big_party_enable_open_camera"), "2");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isUnionLiveRoom() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = this.sceneTypeInfo;
        if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isVideoCameraVersion() {
        if (this.webcastSdkVersion >= 1950) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isVipRoom() {
        VipData vipData = this.vipData;
        if (vipData != null && vipData.vipRoom == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isVrRoom() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            int i = streamUrl.vrType;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean needShowIntroductionView() {
        if (isMediaRoom() && isPaidRoom()) {
            return true;
        }
        return false;
    }

    public int getAudienceCount() {
        RoomStats roomStats;
        int i = this.userCount;
        if (isMediaRoom() && (roomStats = this.stats) != null) {
            return roomStats.getTotalUser();
        }
        return i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public EpisodeExtraInfo getEpisodeComponentData() {
        IEpisodeExtraInfo iEpisodeExtraInfo;
        RoomInteractData roomInteractData = this.roomInteractData;
        if (roomInteractData != null && (iEpisodeExtraInfo = roomInteractData.LIZIZ) != null) {
            return (EpisodeExtraInfo) ModelXCastToKt.toModel(iEpisodeExtraInfo);
        }
        return this.episodeExtra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Long getGameTagId() {
        RoomGameData roomGameData = this.roomGameData;
        if (roomGameData != null) {
            return Long.valueOf(roomGameData.gameTagId());
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getMultiStreamData() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        if (streamUrl.isEncryptStreamUrl()) {
            return this.streamUrl.openStreamUrlEncrypt.streamData;
        }
        return this.streamUrl.getMultiStreamData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getMultiStreamDataFromPool() {
        RoomRevenueData roomRevenueData;
        if (this.streamUrl != null && (roomRevenueData = this.roomRevenueData) != null && roomRevenueData.getOpenGame() != null) {
            return this.streamUrl.getMultiStreamDataFromPullDatas(this.roomRevenueData.getOpenGame().c);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getRoomRevenueOpenGameAppId() {
        RoomRevenueData roomRevenueData = this.roomRevenueData;
        if (roomRevenueData != null && roomRevenueData.getOpenGame() != null && this.roomRevenueData.getOpenGame().b != null) {
            return this.roomRevenueData.getOpenGame().b;
        }
        return "";
    }

    public String getSdkParams() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return getSdkParams(streamUrl.defaultQualityName);
    }

    public long getShareCount() {
        RoomPlatformComponentsData roomPlatformComponentsData = this.roomPlatformComponentsData;
        if (roomPlatformComponentsData != null && roomPlatformComponentsData.getShareComponentInfo() != null) {
            return this.roomPlatformComponentsData.getShareComponentInfo().getShareCount();
        }
        return 0L;
    }

    public TicketData getTicketInfo() {
        IMainPaidLiveData iMainPaidLiveData;
        PaidLiveData paidLiveData = this.paidLiveData;
        if (paidLiveData == null || (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) == null) {
            return null;
        }
        return iMainPaidLiveData.getTicketSession();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean hasValidImInfo() {
        List<String> list;
        RoomIMInfo roomIMInfo = this.mRoomIMInfo;
        if (roomIMInfo != null && (list = roomIMInfo.welcomeMessage) != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void init() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            streamUrl.validatePullUrl();
            if (this.streamUrl.getLiveCoreSDKData() != null) {
                this.streamUrl.validateMultiPullData();
            }
        }
    }

    public String isLifeCart() {
        RoomLifeGrouponInfo roomLifeGrouponInfo = this.lifeGrouponInfo;
        if (roomLifeGrouponInfo != null && roomLifeGrouponInfo.getAggCardId() != null && this.lifeGrouponInfo.getAggCardId().longValue() > 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isLifeLocal() {
        RoomLifeGrouponInfo roomLifeGrouponInfo = this.lifeGrouponInfo;
        if (roomLifeGrouponInfo != null && roomLifeGrouponInfo.getPermissionStatus() != null && this.lifeGrouponInfo.getPermissionStatus().longValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isMergeFirstShow() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    public boolean isMergeVSRoom() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.mod) != null) {
            int i = episodeMod.episodeStage;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isNeedCornerMarkReach() {
        C264010AGe c264010AGe = this.cornerMarkReach;
        if (c264010AGe == null || !c264010AGe.LIZ || c264010AGe.LIZJ == 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isTemplateEnable() {
        ClientComponent clientComponent = this.clientComponentData;
        if (clientComponent != null && clientComponent.isOpen().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isVsLive() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.mod) != null) {
            int i = episodeMod.episodeStage;
            if (i == 1 || i == 2 || i == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isVsRoom() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.episodeMod) != null) {
            int i = episodeMod.episodeStage;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C266480APr getCertRoomInfo() {
        if (getOwner() != null && getOwner().industryCertification != null && getOwner().industryCertification.getRoom() != null) {
            return getOwner().industryCertification.getRoom().getRoomOwner();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getCoverUrl() {
        ImageModel cover = getCover();
        if (cover != null && cover.getUrls() != null && cover.getUrls().size() > 0 && cover.getUrls().get(0) != null) {
            return cover.getUrls().get(0);
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public C300580BjZ getLiveHashTagInfo() {
        try {
            if (this.liveHashTagInfo == null) {
                this.liveHashTagInfo = (C300580BjZ) GsonHelper.get().fromJson(this.liveHashTagJson, C300580BjZ.class);
            }
            return this.liveHashTagInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "glivhastagi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C1779206rD getLiveHotSpotInfo() {
        try {
            if (this.liveHotSpotInfo == null) {
                this.liveHotSpotInfo = (C1779206rD) GsonHelper.get().fromJson(this.liveHotSpotJson, C1779206rD.class);
            }
            return this.liveHotSpotInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "glivhotspoi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public List<C0C2R> getRoomStamps() {
        try {
            if (this.liveRoomStampInfos == null) {
                this.liveRoomStampInfos = (List) GsonHelper.get().fromJson(this.liveRoomStampsJson, new TypeToken<List<C0C2R>>() { // from class: X.0AJS
                }.getType());
            }
            return this.liveRoomStampInfos;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "grosta14", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1712306gQ
    public LiveMode getStreamType() {
        if (this.roomLayout == 1) {
            return LiveMode.MEDIA;
        }
        if (this.layout == 1) {
            return LiveMode.MEDIA;
        }
        if (this.isScreenshot) {
            return LiveMode.SCREEN_RECORD;
        }
        if (this.isThirdParty) {
            return LiveMode.THIRD_PARTY;
        }
        if (this.liveTypeAudio) {
            return LiveMode.AUDIO;
        }
        return LiveMode.VIDEO;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String isEcomCart() {
        RoomCartV2 roomCartV2;
        EcomData ecomData = this.ecomData;
        if (ecomData != null && (roomCartV2 = ecomData.roomCartV2) != null && roomCartV2.showCart == 1) {
            return ProfileManager.VERSION;
        }
        RoomCart roomCart = this.roomCart;
        if ((roomCart != null && roomCart.showCart == 1) || this.isEcomCartHasShowed) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isGameCPRoom() {
        if (this.hasGamePromote == 1) {
            return true;
        }
        LiveToolbarData liveToolbarData = this.toolbarData;
        if (liveToolbarData != null && liveToolbarData.getToolbarDataList() != null) {
            Iterator<IToolbarComponentData> it = this.toolbarData.getToolbarDataList().iterator();
            while (it.hasNext()) {
                if (it.next().getId() == 5) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isPaidSubscribeRoom() {
        PaidLiveData paidLiveData = this.paidLiveData;
        if (paidLiveData != null && paidLiveData.getPrivilegeInfo() != null && this.paidLiveData.getPrivilegeInfo().get(String.valueOf(101)) != null && this.paidLiveData.getPrivilegeInfo().get(String.valueOf(101)).c == 101) {
            return true;
        }
        return false;
    }

    public Room() {
        super(IRoom.class);
        this.liveRecommendInfo = "";
        this.contentCategory = "0";
        this.idStr = "";
        this.shortTermIndicatorConfig = new ShortTermIndicatorConfig();
        this.contentTag = "";
        this.linkMap = new HashMap();
        this.titleRecommend = false;
        this.isFromRecommendCard = false;
        this.isLiveTabPreviewBackup = false;
        this.liveReason = "";
        this.itemExplicitInfo = "";
        this.isSimilarRoom = false;
        this.enableAutoEnter = true;
        this.pullType = -1;
        this.mergedAnchorAbMap = null;
        this.appendSuccess = false;
        this.cachedOwnerUserIdPair = null;
        this.adLegacyDislikeEnableRequest = true;
        this.fromInnerPush = 0;
        this.isEcomCartHasShowed = false;
        GlobalRoomCache.INSTANCE.getClass();
        GlobalRoomCache.LIZ.add(new C0ATR(this));
        this.initTime = Long.valueOf(System.currentTimeMillis());
    }

    private Map<String, String> getAnchorAbMapSaasMerged() {
        if (this.appendSuccess) {
            return this.anchorAbMap;
        }
        Map<String, String> map = this.mergedAnchorAbMap;
        if (map != null) {
            return map;
        }
        Map<String, String> map2 = this.anchorAbMapV2;
        if (map2 != null && !map2.isEmpty()) {
            Map<String, String> map3 = this.anchorAbMap;
            if (map3 != null && !map3.isEmpty()) {
                try {
                    this.anchorAbMap.putAll(this.anchorAbMapV2);
                    this.appendSuccess = true;
                    return this.anchorAbMap;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "gancabmasaamer1", "java/lang/Exception", ProfileManager.VERSION);
                    HashMap map4 = new HashMap(this.anchorAbMap.size() + this.anchorAbMapV2.size());
                    this.mergedAnchorAbMap = map4;
                    map4.putAll(this.anchorAbMap);
                    this.mergedAnchorAbMap.putAll(this.anchorAbMapV2);
                    return this.mergedAnchorAbMap;
                }
            }
            return this.anchorAbMapV2;
        }
        return this.anchorAbMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getDygamePromoteInstanceId() {
        List<IToolbarComponentData> toolbarDataList;
        try {
            GameCPData gameCPData = this.gameCPData;
            if (gameCPData != null && gameCPData.getPromoteInstanceId() != null) {
                return this.gameCPData.getPromoteInstanceId().toString();
            }
            LiveToolbarData liveToolbarData = this.toolbarData;
            if (liveToolbarData == null || (toolbarDataList = liveToolbarData.getToolbarDataList()) == null) {
                return null;
            }
            for (int size = toolbarDataList.size() - 1; size >= 0; size--) {
                IToolbarComponentData iToolbarComponentData = toolbarDataList.get(size);
                if (iToolbarComponentData.getId() == 5) {
                    String extraData = iToolbarComponentData.getExtraData();
                    if (extraData == null) {
                        return "";
                    }
                    return C0E5W.LIZLLL.parse(extraData).getAsJsonObject().get("game_info").getAsJsonArray().get(0).getAsJsonObject().get("promote_instance_id").getAsString();
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "gdygpro6ins1id", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public Set<Integer> getGameStickerTypes() {
        if (this.gameStickerTypes == null) {
            this.gameStickerTypes = new HashSet();
        }
        RoomGameData roomGameData = this.roomGameData;
        if (roomGameData != null && roomGameData.getGameRoomSticker() != null) {
            int stickerType = this.roomGameData.getGameRoomSticker().getStickerType();
            List<Long> stickerTypeList = this.roomGameData.getGameRoomSticker().getStickerTypeList();
            addGameStickerType(Integer.valueOf(stickerType));
            if (stickerTypeList != null) {
                Iterator<Long> it = stickerTypeList.iterator();
                while (it.hasNext()) {
                    addGameStickerType(Integer.valueOf((int) it.next().longValue()));
                }
            }
        }
        return this.gameStickerTypes;
    }

    public boolean isTcMediaLive() {
        List<Integer> levelList;
        User user = this.owner;
        if (user != null && user.getAuthenticationInfo() != null && (levelList = this.owner.getAuthenticationInfo().getLevelList()) != null && levelList.size() == 2) {
            if (levelList.get(0).intValue() == 1 && levelList.get(1).intValue() == 2) {
                return true;
            }
            if (levelList.get(0).intValue() == 1 && levelList.get(1).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public void setAcquaintanceStatus(long j) {
        this.acquaintanceStatus = j;
    }

    public void setAdLegacyDislikeShouldRequest(boolean z) {
        this.adLegacyDislikeEnableRequest = z;
    }

    public void setAdStrategyFeatures(AdStrategyFeatures adStrategyFeatures) {
        this.adStrategyFeatures = adStrategyFeatures;
    }

    public void setAnchorShareText(String str) {
        this.anchorShareText = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setAnchorTabLabel(AnchorTabLabel anchorTabLabel) {
        this.anchorTabLabel = anchorTabLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setAnchorTabType(int i) {
        this.anchorTabType = i;
    }

    public void setAppearance(RoomAppearance roomAppearance) {
        this.appearance = roomAppearance;
    }

    public void setCachedListPlayerInfoData(PlayerInfoListData playerInfoListData) {
        this.cachedListPlayerInfoData = playerInfoListData;
    }

    public void setCellStyle(long j) {
        this.cellStyle = j;
    }

    public void setClientVersion(String str) {
        this.clientVersion = str;
    }

    public void setContentCategory(String str) {
        this.contentCategory = str;
    }

    @SerializedName("cover")
    public void setCover(ImageModel imageModel) {
        this.cover = imageModel;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDailyRankContent(String str) {
        this.dailyRankContent = str;
    }

    public void setDecorationList(List<RoomDecoration> list) {
        this.decorationList = list;
    }

    public void setDistance(String str) {
        this.distance = str;
    }

    public void setDistanceCity(String str) {
        this.distanceCity = str;
    }

    public void setDistanceKm(String str) {
        this.distanceKm = str;
    }

    @Override // X.InterfaceC18531077m
    public void setDouPlusPromotion(boolean z) {
        this.isDouPlusPromotion = z;
    }

    public void setDynamicCover(ImageModel imageModel) {
        this.dynamicCover = imageModel;
    }

    public void setDynamicCoverDict(Map<Long, String> map) {
        this.dynamicCoverDict = map;
    }

    public void setDynamicCoverLow(ImageModel imageModel) {
        this.dynamicCoverLow = imageModel;
    }

    public void setDynamicCoverUri(String str) {
        this.dynamicCoverUri = str;
    }

    public void setEcomCartHasShowed(boolean z) {
        this.isEcomCartHasShowed = z;
    }

    public void setEnableRoomPerspective(boolean z) {
        this.enableRoomPerspective = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setEnterLogId(String str) {
        this.enterLogId = str;
    }

    public void setFeedRoomLabel(ImageModel imageModel) {
        this.feedRoomLabel = imageModel;
    }

    public void setFilterWords(List<FilterWordToutiao> list) {
        this.filterWords = list;
    }

    public void setFinishTime(long j) {
        this.finishTime = j;
    }

    public void setHasCommerceGoods(boolean z) {
        this.hasCommerceGoods = z;
    }

    public void setHealthScoreInfo(C263850AFo c263850AFo) {
        this.healthScoreInfo = c263850AFo;
    }

    public void setHideNickName(boolean z) {
        this.hideNickName = z;
    }

    public void setHideStatusTag(boolean z) {
        this.hideStatusTag = z;
    }

    public void setHideTitle(boolean z) {
        this.hideTitle = z;
    }

    public void setHideUserCount(boolean z) {
        this.hideUserCount = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setId(long j) {
        this.id = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public void setIdStr(String str) {
        this.idStr = str;
    }

    public void setImIndustryServiceInfo(IMIndustryServiceInfo iMIndustryServiceInfo) {
        this.imIndustryServiceInfo = iMIndustryServiceInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setIntroduction(String str) {
        this.introduction = str;
    }

    public void setIsPrefetch(boolean z) {
        this.isPrefetch = z;
    }

    public void setLabels(String str) {
        this.labels = str;
    }

    public void setLastPingTime(long j) {
        this.lastPingTime = j;
    }

    public void setLinkMap(Map<String, Long> map) {
        this.linkMap = map;
    }

    public void setLinkMicInfo(RoomLinkInfo roomLinkInfo) {
        this.linkMicInfoGson = roomLinkInfo;
    }

    public void setLinkMicLayout(long j) {
        this.linkMicLayout = j;
    }

    public void setLiveId(long j) {
        this.liveId = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setLiveRoomStampsInfo(List<C0C2R> list) {
        this.liveRoomStampInfos = list;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setLiveRoomStampsJson(String str) {
        this.liveRoomStampsJson = str;
    }

    public void setLiveTypeAudio(boolean z) {
        this.liveTypeAudio = z;
    }

    public void setLiveTypeLinkmic(boolean z) {
        this.liveTypeLinkmic = z;
    }

    public void setLiveTypeNormal(boolean z) {
        this.liveTypeNormal = z;
    }

    public void setLiveTypeSandbox(boolean z) {
        this.liveTypeSandbox = z;
    }

    public void setLivingRoomAttrs(C0AGT c0agt) {
        this.livingRoomAttrs = c0agt;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setLog_pb(String str) {
        this.logPb = str;
    }

    public void setMosaicStatus(int i) {
        this.mosaicStatus = i;
    }

    public void setMosaicTip(String str) {
        this.mosaicTip = str;
    }

    public void setNewCellStyle(int i) {
        this.newCellStyle = i;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public void setOthers(RoomOthersData roomOthersData) {
        this.others = roomOthersData;
    }

    public void setOwner(User user) {
        this.owner = user;
    }

    public void setPicoInfo(PicoInfo picoInfo) {
        this.picoInfo = picoInfo;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public void setPrivateInfo(String str) {
        this.privateInfo = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setPullType(int i) {
        this.pullType = i;
    }

    public void setRealDistance(String str) {
        this.realDistance = str;
    }

    public void setRelevantRecommendation(RelevantRecommendation relevantRecommendation) {
        this.relevantRecommendation = relevantRecommendation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setRequestId(String str) {
        this.mRequestId = str;
    }

    public void setRoomAuthStatus(RoomAuthStatus roomAuthStatus) {
        this.mRoomAuthStatus = roomAuthStatus;
    }

    public void setRoomIMInfo(RoomIMInfo roomIMInfo) {
        this.mRoomIMInfo = roomIMInfo;
    }

    public void setRoomLayout(int i) {
        this.roomLayout = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setRoomStreamDataObject(RoomStreamDataObject roomStreamDataObject) {
        this.roomStreamDataObject = roomStreamDataObject;
    }

    public void setShareResource(ShareResource shareResource) {
        this.shareResource = shareResource;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setShortTermIndicatorConfig(ShortTermIndicatorConfig shortTermIndicatorConfig) {
        this.shortTermIndicatorConfig = shortTermIndicatorConfig;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setShortTitle(String str) {
        this.shortTitle = str;
    }

    public void setShortTouchAuth(ShortTouchAuth shortTouchAuth) {
        this.mShortTouchAuth = shortTouchAuth;
    }

    public void setShowBanUserCardSwitch(boolean z) {
        this.showBanUserCardSwitch = z;
    }

    public void setSourceType(String str) {
        this.sourceType = str;
    }

    public void setStats(RoomStats roomStats) {
        this.stats = roomStats;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setStatus(int i) {
        this.status = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setStreamId(long j) {
        this.streamId = j;
    }

    public void setStreamIdStr(String str) {
        this.streamIdStr = str;
    }

    public void setStreamProvider(long j) {
        this.streamProvider = j;
    }

    @SerializedName("stream_url")
    public void setStreamUrl(StreamUrl streamUrl) {
        this.streamUrl = streamUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setTitle(String str) {
        this.title = str;
    }

    public void setTopFanTickets(List<C264180AGv> list) {
        this.topFanTickets = list;
    }

    public void setTopUsers(List<User> list) {
        this.topUsers = list;
    }

    public void setUnusedEffect(boolean z) {
        this.unusedEffect = z;
    }

    public void setUpperRightWidgetDataList(List<C09XP> list) {
        this.upperRightWidgetDataList = list;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public void setUserFrom(long j) {
        this.mUserFrom = j;
    }

    public void setUserShareText(String str) {
        this.userShareText = str;
    }

    public void setVideoFeedTag(String str) {
        this.videoFeedTag = str;
    }

    public void setViewStats(RoomViewStats roomViewStats) {
        this.viewStats = roomViewStats;
    }

    public void setWithLinkMic(boolean z) {
        this.withLinkMic = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setBasisRoomData(IRoomBasisData iRoomBasisData) {
        this.mBasisRoomData = (RoomBasisData) iRoomBasisData;
    }

    public void setCornerMarkReach(boolean z) {
        C264010AGe c264010AGe = this.cornerMarkReach;
        if (c264010AGe == null) {
            return;
        }
        c264010AGe.LIZ = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setVoiceLiveTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        this.voiceLiveTheme = (VoiceLiveTheme) iVoiceLiveTheme;
    }

    public String getSdkParams(String str) {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.sdkParamsMap.get(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setBaseOwner(IBaseUser iBaseUser) {
        this.owner = (User) ModelXCastToKt.getFlexOriginInstance(iBaseUser);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        if (iBaseStreamUrl instanceof StreamUrl) {
            this.streamUrl = (StreamUrl) iBaseStreamUrl;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setLinkInitResult(ILinkInitResult iLinkInitResult) {
        this.linkInitResult = (LinkInitResult) ModelXCastToKt.getFlexOriginInstance(iLinkInitResult);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void setOwner(IBaseUser iBaseUser) {
        this.owner = (User) ModelXCastToKt.getFlexOriginInstance(iBaseUser);
    }

    public void setOwnerUserIdString(String str) {
        this.ownerOpenId = str;
        long awemeUserId = UserIdCompat.CC.toAwemeUserId(str);
        this.ownerUserId = awemeUserId;
        refreshCachedOwnerUserIdString(awemeUserId);
    }

    public static boolean isValid(IRoom iRoom) {
        if (iRoom != null && iRoom.getId() > 0 && iRoom.getOwner() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public void addGameStickerType(Integer num) {
        if (this.gameStickerTypes == null) {
            this.gameStickerTypes = new HashSet();
        }
        if (num.intValue() >= 0) {
            this.gameStickerTypes.add(num);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public String getAnchorAbValue(String str) {
        String str2;
        Map<String, String> map = this.anchorAbMap;
        if (map != null) {
            str2 = map.get(str);
            if (str2 != null) {
                return str2;
            }
        } else {
            str2 = null;
        }
        Map<String, String> map2 = this.anchorAbMapV2;
        if (map2 != null) {
            return map2.get(str);
        }
        return str2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isEnableChat(boolean z) {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        if (roomAuthStatus == null) {
            return false;
        }
        if (z) {
            return roomAuthStatus.isEnableLandscapeChat();
        }
        return roomAuthStatus.isEnableChat();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public boolean isGuestAnchor(String str) {
        UnionLiveInfo unionLiveInfo;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = this.sceneTypeInfo;
        if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom() && (unionLiveInfo = this.unionLiveInfo) != null && unionLiveInfo.isGuestAnchor(str)) {
            return true;
        }
        return false;
    }

    public void setLiveHashTagInfo(String str) {
        this.liveHashTagJson = str;
        try {
            this.liveHashTagInfo = (C300580BjZ) GsonHelper.get().fromJson(this.liveHashTagJson, C300580BjZ.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "selivhastagi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setLiveHotSpotInfo(String str) {
        this.liveHotSpotJson = str;
        try {
            this.liveHotSpotInfo = (C1779206rD) GsonHelper.get().fromJson(this.liveHotSpotJson, C1779206rD.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "selivhotspoi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setShareCount(long j) {
        RoomPlatformComponentsData roomPlatformComponentsData = this.roomPlatformComponentsData;
        if (roomPlatformComponentsData != null && roomPlatformComponentsData.getShareComponentInfo() != null) {
            this.roomPlatformComponentsData.getShareComponentInfo().setShareCount(j);
        }
    }

    private String getCachedOwnerUserIdString(long j) {
        if (j <= 0) {
            return UserIdCompat.CC.userId(Long.valueOf(j), this.ownerOpenId);
        }
        Pair<Long, String> pair = this.cachedOwnerUserIdPair;
        if (pair == null) {
            refreshCachedOwnerUserIdString(j);
            pair = this.cachedOwnerUserIdPair;
        }
        if (((Long) pair.first).longValue() == j) {
            return (String) pair.second;
        }
        return UserIdCompat.CC.userId(Long.valueOf(j), this.ownerOpenId);
    }

    public void setRoomStamps(String str) {
        this.liveRoomStampsJson = str;
        try {
            this.liveRoomStampInfos = (List) GsonHelper.get().fromJson(str, new TypeToken<List<C0C2R>>() { // from class: X.0AJT
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.roo3", "serosta14", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private String buildEncryptPullUrl(String str) {
        LinkedHashMap<String, String> linkedHashMap;
        String str2;
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null || (linkedHashMap = streamUrl.qualityMap) == null || (str2 = linkedHashMap.get(str)) == null) {
            return null;
        }
        UrlBuilder urlBuilder = new UrlBuilder();
        urlBuilder.addParam("anchor_device_platform", this.platform);
        urlBuilder.addParam("anchor_version", this.clientVersion);
        urlBuilder.addParam("room_id", this.id);
        urlBuilder.addParam("anchor_id", getOwnerUserIdString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("liveEncryptSplit");
        sb.append(urlBuilder.build());
        return StringBuilderCache.release(sb);
    }

    private void refreshCachedOwnerUserIdString(long j) {
        if (j <= 0) {
            return;
        }
        if (this.cachedOwnerUserIdPair == null) {
            synchronized (this) {
                if (this.cachedOwnerUserIdPair == null) {
                    this.cachedOwnerUserIdPair = new Pair<>(Long.valueOf(j), UserIdCompat.CC.userId(Long.valueOf(j), this.ownerOpenId));
                }
            }
        } else if (((Long) this.cachedOwnerUserIdPair.first).longValue() != j) {
            synchronized (this) {
                if (((Long) this.cachedOwnerUserIdPair.first).longValue() != j) {
                    this.cachedOwnerUserIdPair = new Pair<>(Long.valueOf(j), UserIdCompat.CC.userId(Long.valueOf(j), this.ownerOpenId));
                }
            }
        }
    }

    public String buildPullUrl(String str) {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        if (streamUrl.isEncryptStreamUrl()) {
            return buildEncryptPullUrl(str);
        }
        String str2 = this.streamUrl.qualityMap.get(str);
        if (str2 == null) {
            return null;
        }
        UrlBuilder urlBuilder = new UrlBuilder(str2);
        urlBuilder.addParam("anchor_device_platform", this.platform);
        urlBuilder.addParam("anchor_version", this.clientVersion);
        urlBuilder.addParam("room_id", this.id);
        urlBuilder.addParam("anchor_id", getOwnerUserIdString());
        return urlBuilder.build();
    }
}
