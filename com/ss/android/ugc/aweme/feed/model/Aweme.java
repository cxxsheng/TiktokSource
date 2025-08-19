package com.ss.android.ugc.aweme.feed.model;

import O.O;
import X.C09E0;
import X.C157800cH;
import X.C399650Fey;
import X.C399680Ff1;
import X.C404380Fmb;
import X.C405150Fnq;
import X.C440401gl;
import X.C445510HSg;
import X.C709902j8;
import X.InterfaceC1331780keT;
import X.InterfaceC156900c8;
import X.InterfaceC399540Fen;
import X.InterfaceC405140Fnp;
import X.InterfaceC405160Fnr;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.ContainerJsonDeserializer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseInfo;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commerce.model.PromotionOtherInfo;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.commercialize.model.CommerceStickerInfo;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.commonmodel.CommonModelConstants$AdAwemeSource;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.IntervenedItemInfo;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchMusicPosition;
import com.ss.android.ugc.aweme.exp.AwemePoiExp;
import com.ss.android.ugc.aweme.exp.AwemeUpdateImageInsCreationExp;
import com.ss.android.ugc.aweme.exp.FeedCommonAnchorNullUpdateEnable;
import com.ss.android.ugc.aweme.feed.model.ad.AdNearbyCardStruct;
import com.ss.android.ugc.aweme.feed.model.ad.AsyncAdInfo;
import com.ss.android.ugc.aweme.feed.model.ad.AwemeMarketInfo;
import com.ss.android.ugc.aweme.feed.model.aweme.GroupIdFixForMob;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct;
import com.ss.android.ugc.aweme.feed.model.dongchedi.DCDVideoExtra;
import com.ss.android.ugc.aweme.feed.model.ecom.CommerceLabelType;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutTagInfo;
import com.ss.android.ugc.aweme.feed.model.learning.LearningClientExtra;
import com.ss.android.ugc.aweme.feed.model.live.LiveModelUtil;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.tc.TcBonus;
import com.ss.android.ugc.aweme.feed.model.livesplash.LiveAwesomeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponLargeCard;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.LocalExposureStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyChannelGuideStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyInnerClientExtra;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLocalRecommendCard;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.LifeSpuCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.RecommendCollectStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductCard;
import com.ss.android.ugc.aweme.feed.model.profile.FansToolBarStruct;
import com.ss.android.ugc.aweme.feed.model.relatedvideo.RelatedVideoSmartClientModel;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchVideoPhData;
import com.ss.android.ugc.aweme.feed.model.search.SegmentJump;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullText;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.feed.model.share.ShareLocalData;
import com.ss.android.ugc.aweme.feed.model.utils.EcomPitayaJsonUtil;
import com.ss.android.ugc.aweme.feed.model.utils.ExtraInfoUtil;
import com.ss.android.ugc.aweme.feed.model.xigua.XiGuaTaskStruct;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiOpCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiPatchStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.CreateTimeConfig;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ab.AVUploadMiscStructOptAB;
import com.ss.android.ugc.aweme.shortvideo.ab.EnableFixStickerInfoGsonANR;
import com.ss.android.ugc.aweme.sticker.data.FlashMobAwemeLabel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAnchorInfo;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import com.ss.android.ugc.aweme.teen.TeenGrootBarInfo;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.TeenInteractSticker;
import com.ss.android.ugc.aweme.teen.TeenItemSourceType;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import com.ss.android.ugc.aweme.teen.TeenPublishIconType;
import com.ss.android.ugc.aweme.teen.TeenRelatedSearch;
import com.ss.android.ugc.aweme.teen.TeenSearchBoxInfo;
import com.ss.android.ugc.aweme.utils.AwemeRawAdJsonAdapterFactory;
import com.ss.android.ugc.aweme.utils.BooleanAsIntAdapter;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import com.ss.android.ugc.aweme.utils.LiveStringJsonAdapterFactory;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.android.ugc.aweme.young.SortInfo;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.AddicStruct;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.AiSearchStruct;
import com.ss.ugc.aweme.AncestorInfoStruct;
import com.ss.ugc.aweme.AnimatedImageStruct;
import com.ss.ugc.aweme.ArticleInfoStruct;
import com.ss.ugc.aweme.AuthorAbInfoStruct;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.AwemeAnchorListStruct;
import com.ss.ugc.aweme.AwemeGDAdStruct;
import com.ss.ugc.aweme.AwemeListenStruct;
import com.ss.ugc.aweme.BookBarStruct;
import com.ss.ugc.aweme.BoostInfoStruct;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.ChallengeCardStruct;
import com.ss.ugc.aweme.ChanFeedExtraStruct;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.CircleTipStruct;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.ClipPagingStruct;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.CommentStruct;
import com.ss.ugc.aweme.CommentWordsRecommendStruct;
import com.ss.ugc.aweme.CommerceBtnStruct;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.ComponentControlInfo;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.CoverImprData;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.CrowdPayControllerInfo;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.DebugLabel;
import com.ss.ugc.aweme.DiaryStruct;
import com.ss.ugc.aweme.DiggLottie;
import com.ss.ugc.aweme.DislikeDimensionStruct;
import com.ss.ugc.aweme.DislikeDynamicReasonList;
import com.ss.ugc.aweme.DislikeStructOpt;
import com.ss.ugc.aweme.DistributeCircleStruct;
import com.ss.ugc.aweme.DouyinPCHighlight;
import com.ss.ugc.aweme.DouyinSelectRelatedStruct;
import com.ss.ugc.aweme.EcoSystemSurveyInfo;
import com.ss.ugc.aweme.EcomNonCartComponentStruct;
import com.ss.ugc.aweme.EcomVideoBizInfo;
import com.ss.ugc.aweme.EffectGuideStruct;
import com.ss.ugc.aweme.EntPaidTouchPointInfo;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import com.ss.ugc.aweme.EnterpriseImStruct;
import com.ss.ugc.aweme.EntertainmentLogExtraStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.FamiliarActivityStruct;
import com.ss.ugc.aweme.FastReplyData;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.FeedComponentCtrl;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import com.ss.ugc.aweme.FeedDiversitySurvey;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.FeedFlowControllerInfo;
import com.ss.ugc.aweme.FollowShootClipInfo;
import com.ss.ugc.aweme.FollowUnreadStuct;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendWatchExtraInfo;
import com.ss.ugc.aweme.FromNearbyBarStruct;
import com.ss.ugc.aweme.GalileoPadTextcropStruct;
import com.ss.ugc.aweme.GameTagSetStruct;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.GrootBottomBarInfo;
import com.ss.ugc.aweme.GrouponDualRoomInfoStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.HotCommentStruct;
import com.ss.ugc.aweme.HotsoonInfoAweme;
import com.ss.ugc.aweme.HotspotAnchorStruct;
import com.ss.ugc.aweme.IMShareStruct;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import com.ss.ugc.aweme.ImMsgPost;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageCommentStruct;
import com.ss.ugc.aweme.ImageGearedStruct;
import com.ss.ugc.aweme.ImageInsCreationInfo;
import com.ss.ugc.aweme.ImageRelatedCardStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.ImpressionStruct;
import com.ss.ugc.aweme.InteractBarStruct;
import com.ss.ugc.aweme.InteractCardStruct;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEpisodeInfo;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.ItemProductRelatedInfoStruct;
import com.ss.ugc.aweme.ItemSmartEmojiStruct;
import com.ss.ugc.aweme.ItemWarnNotificationStruct;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import com.ss.ugc.aweme.KnowledgeBar;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LifeAnchorShowExtra;
import com.ss.ugc.aweme.LifeMallFeedInfo;
import com.ss.ugc.aweme.LifePoiCommentTopBarStruct;
import com.ss.ugc.aweme.LifePoiFeedButtonBarStruct;
import com.ss.ugc.aweme.LightWeightSurveyInfo;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import com.ss.ugc.aweme.LiveFeedbackCard;
import com.ss.ugc.aweme.LivePaidRoom;
import com.ss.ugc.aweme.LynxCardStruct;
import com.ss.ugc.aweme.MetaInfoStruct;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicEditButton;
import com.ss.ugc.aweme.MusicPromoteCommentAnchorStruct;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import com.ss.ugc.aweme.NearbyEcomEntranceStruct;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import com.ss.ugc.aweme.NewFaceStickerStruct;
import com.ss.ugc.aweme.NovelCommentBarInfo;
import com.ss.ugc.aweme.NowPostInfo;
import com.ss.ugc.aweme.OpenPlatformStruct;
import com.ss.ugc.aweme.OriginalAudioStruct;
import com.ss.ugc.aweme.PauseModalInfo;
import com.ss.ugc.aweme.PhotoSearchEntrance;
import com.ss.ugc.aweme.PoiDcardStruct;
import com.ss.ugc.aweme.PoiFootprintStruct;
import com.ss.ugc.aweme.PostReachModule;
import com.ss.ugc.aweme.PostReachPatchStruct;
import com.ss.ugc.aweme.PreAggregationStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.PromotionStruct;
import com.ss.ugc.aweme.PublishPlusAlienation;
import com.ss.ugc.aweme.PushPermissionButtonStruct;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.ss.ugc.aweme.RapidRedPacketStruct;
import com.ss.ugc.aweme.ReadingBarStruct;
import com.ss.ugc.aweme.RecWordStruct;
import com.ss.ugc.aweme.RecommendChapterInfo;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import com.ss.ugc.aweme.RedPacketStruct;
import com.ss.ugc.aweme.RelatedCollectsInfoStruct;
import com.ss.ugc.aweme.RelatedInfoStruct;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.ss.ugc.aweme.RelatedRecom;
import com.ss.ugc.aweme.RelatedSearchBarStruct;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import com.ss.ugc.aweme.RelatedVideoInfo;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.RelatedXiguaGuideStruct;
import com.ss.ugc.aweme.RelevantLive;
import com.ss.ugc.aweme.RemindIconStruct;
import com.ss.ugc.aweme.RewardStatisticsStruct;
import com.ss.ugc.aweme.SelectAiBarInfo;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import com.ss.ugc.aweme.SelectModelCoverStruct;
import com.ss.ugc.aweme.SelectUGBarInfo;
import com.ss.ugc.aweme.SeriesBasicInfo;
import com.ss.ugc.aweme.SeriesHighlight;
import com.ss.ugc.aweme.SeriesItemPaidInfoStruct;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUgTaskStruct;
import com.ss.ugc.aweme.SharePostInfo;
import com.ss.ugc.aweme.ShareRiskWarningStruct;
import com.ss.ugc.aweme.ShareTask;
import com.ss.ugc.aweme.ShowFollowButton;
import com.ss.ugc.aweme.SicilyCarouselBarInfoStruct;
import com.ss.ugc.aweme.SicilyCommentBar;
import com.ss.ugc.aweme.SocialTagStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import com.ss.ugc.aweme.SuggestWords;
import com.ss.ugc.aweme.TC21InteractiveVideoStruct;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import com.ss.ugc.aweme.TcrMatchSeriesInfo;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMusicInfo;
import com.ss.ugc.aweme.UgcTrendsGameInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.ss.ugc.aweme.UniversalFeedPopSurveyInfo;
import com.ss.ugc.aweme.VPAInfoStruct;
import com.ss.ugc.aweme.VSBarStruct;
import com.ss.ugc.aweme.VSearchTagStruct;
import com.ss.ugc.aweme.VideoGameDataChannelConfigStruct;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import com.ss.ugc.aweme.VideoInteractInfo;
import com.ss.ugc.aweme.VideoNodeInfoStruct;
import com.ss.ugc.aweme.VideoSafetyControl;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.aweme.VisualSearchStructV3;
import com.ss.ugc.aweme.WannaInterButtonStruct;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import com.ss.ugc.aweme.WatchLaterRecommendTipsStruct;
import com.ss.ugc.aweme.WebSelectInfoStruct;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.ss.ugc.aweme.XiGuaIncomeBarStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import com.ss.ugc.aweme.YummeMixInfo;
import com.ss.ugc.aweme.YummeRecReason;
import com.ss.ugc.aweme.YummeStatisticsStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes2.dex */
public class Aweme implements InterfaceC399540Fen, Serializable, InterfaceC1331780keT, Cloneable, Parcelable, InterfaceC405140Fnp {
    public static final int COMMERCIALIZE_CONST_MAX_LINES = 4;
    public static final String SEARCH_SOURCE_FEED = "detailFeed";
    public static final String SEARCH_SOURCE_MIX = "SearchMixFeed";

    @SerializedName("acl_info")
    public AwemeACLShare aclInfo;

    @SerializedName("action_ability")
    public List<String> actionAbility;

    @SerializedName("activity")
    public AwemeActivity activity;

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_pendant")
    public CommerceActivityStruct activityPendant;

    @SerializedName("activity_video_type")
    public long activityVideoType;

    @SerializedName("ad_aweme_source")
    @CommonModelConstants$AdAwemeSource
    public int adAwemeSource;

    @SerializedName("ad_candidates")
    public List<Aweme> adCandidatesList;

    @SerializedName("ad_charge_config")
    public AdChargeConfig adChargeConfig;

    @SerializedName("ad_charge_passive_unlock_config")
    public AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
    public boolean adDescHandle;
    public int adDescMaxLines;

    @SerializedName("ad_link_type")
    public int adLinkType;
    public AdNearbyCardStruct adNearbyCardStruct;

    @SerializedName("ad_order_id")
    public String adOrderId;
    public AdPlayletExtraInfo adPlayletExtraInfo;

    @SerializedName("ad_schedule")
    public String adSchedule;

    @SerializedName("addic_data")
    public AddicStruct addicData;

    @SerializedName("addic_info")
    public String addicInfo;
    public AddictionInfo addictionInfo;

    @SerializedName("admire_auth")
    public AdmireAuth admireAuth;

    @SerializedName("ai_clone_switch")
    public int aiCloneSwitch;

    @SerializedName("ai_memory_info")
    public String aiMemoryInfo;

    @SerializedName("ai_search_struct")
    public AiSearchStruct aiSearchStruct;

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("aigc_info")
    public AwemeAigcStruct aigcInfo;
    public String alienCardSource;

    @SerializedName("ancestor_info")
    public AncestorInfoStruct ancestorInfo;

    @SerializedName("anchor")
    public Anchor anchor;

    @SerializedName("anchor_info")
    public AnchorInfo anchorInfo;

    @SerializedName("anchor_list")
    public AwemeAnchorListStruct anchorList;

    @SerializedName("anchor_show_distance_tag")
    public int anchorShowDistanceTag;
    public int anchorType;

    @SerializedName("anchors")
    public List<AnchorCommonStruct> anchors;

    @SerializedName("animated_image_info")
    public AnimatedImageStruct animatedImageInfo;
    public AntiAddictionMask antiAddictionMask;

    @SerializedName("article_info")
    public ArticleInfoStruct articleInfo;

    @SerializedName("async_ad_info")
    public AsyncAdInfo asyncAdInfo;

    @SerializedName("authentication_token")
    public String authenticationToken;

    @SerializedName("author")
    public User author;

    @SerializedName("author_ab_info")
    public AuthorAbInfoStruct authorAbInfo;

    @SerializedName("author_mask_tag")
    public long authorMaskTag;

    @SerializedName("author_user_id")
    public Long authorUserId;

    @SerializedName("avatar_info")
    public String avatarInfo;

    @SerializedName("avoid_feed_pendant")
    public boolean avoidFeedPendant;

    @SerializedName("aweme_acl")
    public AwemeACLShare awemeACLShareInfo;

    @SerializedName("aweme_control")
    public AwemeControl awemeControl;

    @SerializedName("aweme_listen_struct")
    public AwemeListenStruct awemeListenStruct;

    @SerializedName("marketing_info")
    public AwemeMarketInfo awemeMarketInfo;

    @SerializedName("national_task_info")
    public AwemeNationalTask awemeNationalTask;
    public int awemePosition;

    @SerializedName("raw_ad_data")
    @JsonAdapter(AwemeRawAdJsonAdapterFactory.class)
    public AwemeRawAd awemeRawAd;

    @SerializedName("risk_infos")
    public AwemeRiskModel awemeRiskModel;

    @SerializedName("aweme_type")
    public int awemeType;

    @SerializedName("aweme_type_tags")
    public String awemeTypeTags;

    @SerializedName("banner_tip")
    public BannerTip bannerTip;
    public boolean blockAwemeUpdateForSplashAd;

    @SerializedName("bodydance_score")
    public Integer bodydanceScore;

    @SerializedName("bonus")
    public TcBonus bonus;

    @SerializedName("book_bar")
    public BookBarStruct bookBar;

    @SerializedName("boost_history_id")
    public String boostHistoryId;

    @SerializedName("boost_info")
    public BoostInfoStruct boostInfo;

    @SerializedName("boost_status")
    public int boostStatus;

    @SerializedName("brief_aweme")
    public String briefAweme;
    public transient AVUploadMiscInfoStruct cacheAvUploadMiscInfoStruct;
    public transient OcrLocation cacheOcrLocation;
    public Integer cacheSocialCameraFollow;

    @SerializedName("camera_filter_id")
    public String cameraFilterId;

    @SerializedName("can_cache_to_local")
    public boolean canCacheToLocal;

    @SerializedName("can_play")
    public boolean canPlay;
    public String candidateSrc;
    public boolean cantDrawLiveStatus;

    @SerializedName("caption")
    public String caption;

    @SerializedName("caption_template_id")
    public long captionTemplateId;

    @SerializedName("category_da")
    public Integer categoryDa;
    public int ceOuterVV;

    @SerializedName("cell_hotsearch_data")
    public HotSearchEntity cellHotSpotData;

    @SerializedName("cert_label_style")
    public int certLabelStyle;

    @SerializedName("cf_assets_type")
    public int cfAssetsType;

    @SerializedName("cf_can_comment")
    public int cfCanComment;

    @SerializedName("cf_group")
    public CFGroupStruct cfGroup;

    @SerializedName("cf_item_type")
    public int cfItemType;

    @SerializedName("cf_recheck_ts")
    public long cfRecheckTs;

    @SerializedName("cf_text_notes")
    public String cfTextNotes;

    @SerializedName("cf_text_ttl")
    public long cfTextTtl;
    public ChallengeCardStruct challengeCardStruct;
    public String challengeId;

    @SerializedName("cha_list")
    public List<Challenge> challengeList;

    @SerializedName("challenge_position")
    public List<Position> challengePosition;

    @SerializedName("chan_feed_extra")
    public ChanFeedExtraStruct chanFeedExtra;

    @SerializedName("chan_feed_live")
    public ChanFeedLiveStruct chanFeedLive;

    @SerializedName("chan_feed_video")
    public ChanFeedVideoStruct chanFeedVideo;

    @SerializedName("channel_guide")
    public NearbyChannelGuideStruct channelGuideStruct;

    @SerializedName("channel_track_param")
    public String channelTrackParam;

    @SerializedName("chapter_abstract")
    public String chapterAbstract;

    @SerializedName("chapter_bar_color")
    public List<ChapterBarColorInfo> chapterBarColor;

    @SerializedName("chapter_data")
    public ChapterData chapterData;

    @SerializedName("chapter_gen_type")
    public int chapterGenType;

    @SerializedName("chapter_list")
    public List<ChapterInfo> chapterList;

    @SerializedName("chapter_review_status")
    public int chapterReviewStatus;

    @SerializedName("chapter_type")
    public int chapterType;

    @SerializedName("charge_info")
    public ContentChargeStruct chargeInfo;

    @SerializedName("chime_info")
    public String chimeInfo;
    public Long chimeVideoShowTime;

    @SerializedName("circle_info")
    public CircleTipStruct circleInfo;

    @SerializedName("city")
    public String city;

    @SerializedName("cla_info")
    public ClaInfo claInfo;

    @SerializedName("clip_paging")
    public ClipPagingStruct clipPaging;

    @SerializedName("close_friend_see")
    public int closeFriendSee;

    @SerializedName("cloud_game")
    public CloudGameStruct cloudGame;
    public boolean cloudGameValidLastTime;

    @SerializedName("cmt_swt")
    public boolean cmtSwt;
    public int collectClicked;

    @SerializedName("collect_stat")
    public int collectStatus;

    @SerializedName("collect_wait2see_btn_text")
    public String collectWait2seeBtnText;

    @SerializedName("collection_corner_mark")
    public int collectionCornerMark;

    @SerializedName("comment_aggregation")
    public int commentAggregation;

    @SerializedName("comment_common_data")
    public String commentCommonData;
    public Aweme commentFeedOuterAweme;
    public Comment commentFeedOuterComment;

    @SerializedName("comment_gid")
    public long commentGid;

    @SerializedName("comment_list")
    public List<CommentStruct> commentList;

    @SerializedName("comment_permission_info")
    public CommentPermissionInfo commentPermissionInfo;

    @SerializedName("comment_protection_mode")
    public int commentProtectionMode;
    public String commentServerCommentData;

    @SerializedName("item_comment_settings")
    public int commentSetting;

    @SerializedName("comment_toutiao_reading_bar")
    public ReadingBarStruct commentToutiaoReadingBar;

    @SerializedName("comment_words_recommend")
    public CommentWordsRecommendStruct commentWordsRecommend;

    @SerializedName("comment_xigua_related_bar")
    public XiguaRelatedBarStruct commentXiguaRelatedBar;

    @SerializedName("commerce_below_label")
    public CommerceLabelStruct commerceBelowLabel;

    @SerializedName("commerce_btn")
    public CommerceBtnStruct commerceBtn;

    @SerializedName("commerce_config_data")
    public List<CommerceConfigData> commerceConfigDataList;
    public Object commerceFeedData;

    @SerializedName("commerce_sticker_info")
    public CommerceStickerInfo commerceStickerInfo;

    @SerializedName("commerce_top_labels")
    public List<CommerceLabelStruct> commerceTopLabels;
    public String commerceTracker;

    @SerializedName("common_anchor")
    public CommonAnchorStruct commonAnchor;

    @SerializedName("common_bar_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public List<BottomBarInfo> commonBarInfo;

    @SerializedName("common_button")
    public CommonBtnStruct commonButton;

    @JsonAdapter(ContainerJsonDeserializer.class)
    public Map<String, Object> commonModel$container;

    @SerializedName("component_control")
    public ComponentControlInfo componentControl;

    @SerializedName("component_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public ComponentInfo componentInfo;

    @SerializedName("component_info_v2")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public ComponentInfo componentInfoV2;
    public transient String configType;

    @SerializedName("convert_aweme")
    public Aweme convertAweme;

    @SerializedName("cooperation_info")
    public CooperationInfoStruct cooperationInfo;

    @SerializedName("cover_impr_data")
    public CoverImprData coverImprData;

    @SerializedName("cover_labels")
    public List<CoverLabelModel> coverLabels;

    @SerializedName("create_scale_type")
    public List<String> createScaleType;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("create_time_config")
    public CreateTimeConfig createTimeConfig;

    @SerializedName("creator_diagnose")
    public CreatorDiagnoseSturct creatorDiagnose;

    @SerializedName("crowd_pay_controller_info")
    public CrowdPayControllerInfo crowdPayControllerInfo;
    public String customizedPropInfo;

    @SerializedName("danmaku_conbtrol")
    public DanmakuControlStruct danmakuConbtrol;

    @SerializedName("danmaku_control")
    public DanmakuControlStruct danmakuControl;

    @SerializedName("dark_watermark_effect")
    public boolean darkWatermarkEffect;
    public long date;

    @SerializedName("dcd_video_extra")
    public DCDVideoExtra dcdVideoExtra;

    @SerializedName("dcm_info")
    public DcmInfo dcmInfo;

    @SerializedName("debug_label")
    public DebugLabel debugLabel;

    @SerializedName("desc")
    public String desc;

    @SerializedName("desc_language")
    public String descLanguage;

    @SerializedName("descendants")
    public DescendantsModel descendantsModel;
    public DetailLivePreviewStatus detailLivePreviewStatus;

    @SerializedName("digg_btn_type")
    public String diggBtnType;
    public int diggClicked;

    @SerializedName("digg_lottie")
    public DiggLottie diggLottie;
    public int diggSelected;

    @SerializedName("disable_collect")
    public boolean disableCollect;

    @SerializedName("disable_comment_chunk")
    public int disableCommentChunk;

    @SerializedName("disable_long_press_dialog")
    public boolean disableLongPressDialog;

    @SerializedName("disable_relation_bar")
    public int disableRelationBar;
    public int dislikeClicked;

    @SerializedName("dislike_dimension_list")
    public List<DislikeDimensionStruct> dislikeDimensionList;

    @SerializedName("dislike_dimension_list_v2")
    public List<DislikeStructOpt> dislikeDimensionListV2;

    @SerializedName("dislike_reason_list")
    public DislikeDynamicReasonList dislikeReasonList;
    public String dislikeType;

    @SerializedName("distance")
    public String distance;

    @SerializedName("distance_raw")
    public String distanceRaw;

    @SerializedName("distance_type")
    public int distanceType;

    @SerializedName("distribute_circle")
    public DistributeCircleStruct distributeCircle;

    @SerializedName("distribute_type")
    public int distributeType;

    @SerializedName("dou_discount_mix_info")
    public HotSearchInfo douDiscountMixInfo;

    @SerializedName("douplus_user_type")
    public int douplusUserType;

    @SerializedName("douyin_p_c_highlight")
    public DouyinPCHighlight douyinPCHighlight;

    @SerializedName("douyin_select_related_struct")
    public DouyinSelectRelatedStruct douyinSelectRelatedStruct;

    @SerializedName("without_watermark")
    public boolean downloadWithoutWatermark;

    @SerializedName("duet_aggregate_in_music_tab")
    public Boolean duetAggregateInMusicTab;
    public long duetCount;

    @SerializedName("duet_origin_item")
    public Aweme duetOriginItem;

    @SerializedName("duet_origin_item_id")
    public String duetOriginItemId;

    @SerializedName("item_duet")
    public int duetSetting;

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("dynamic_template_transition_path")
    public String dynamicTemplateTransitionPath;

    @SerializedName("ecom_video_feed_product")
    public String eComVideoProduct;

    @SerializedName("eco_system_question")
    public String ecoSystemQuestion;

    @SerializedName("eco_system_survey_info")
    public EcoSystemSurveyInfo ecoSystemSurveyInfo;

    @SerializedName("ecom_non_cart_component_struct")
    public EcomNonCartComponentStruct ecomNonCartComponentStruct;
    public String ecomPreviouspage;
    public String ecomSceneID;

    @SerializedName("ecom_video_business_params")
    public String ecomVideoBusinessParams;

    @SerializedName("ecom_video_info")
    public EcomVideoBizInfo ecomVideoInfo;

    @SerializedName("ecom_video_sample_info")
    public String ecomVideoSampleInfo;

    @SerializedName("effect_guide")
    public EffectGuideStruct effectGuide;

    @SerializedName("effect_guide_v2")
    public EffectGuideStruct effectGuideV2;

    @SerializedName("effect_social_data")
    public String effectSocialData;
    public transient WeakReference<CharSequence> ellipsizeDesc;
    public transient CharSequence ellipsizeTransDesc;

    @SerializedName("enable_affinity_fast_comment")
    public boolean enableAffinityFastComment;

    @SerializedName("enable_comment_sticker_rec")
    public boolean enableCommentStickerRec;

    @SerializedName("enable_top_view")
    public boolean enableTopView;

    @SerializedName("ent_log_extra")
    public EntertainmentLogExtraStruct entLogExtra;

    @SerializedName("ent_paid_touch_point_info")
    public EntPaidTouchPointInfo entPaidTouchPointInfo;

    @SerializedName("ent_right_info")
    public ItemEntRightInfo entRightInfo;

    @SerializedName("ent_video_detail")
    public EntVideoDetailStruct entVideoDetail;

    @SerializedName("ent_vip_charge_info")
    public ItemEntVIPChargeInfo entVipChargeInfo;

    @SerializedName("enterprise_im_info")
    public EnterpriseImStruct enterpriseImInfo;

    @SerializedName("enterprise_info")
    public AwemeEnterpriseInfo enterpriseInfo;

    @SerializedName("entertainment_preview_config")
    public PreviewConfig entertainmentPreviewConfig;

    @SerializedName("entertainment_product_info")
    public EntertainmentProductStruct entertainmentProductInfo;

    @SerializedName("entertainment_recommend_info")
    public String entertainmentRecommendInfo;

    @SerializedName("entertainment_ui_config")
    public EntertainmentUIConfig entertainmentUiConfig;

    @SerializedName("entertainment_video_paid_way")
    public EntertainmentVideoPaidWay entertainmentVideoPaidWay;

    @SerializedName("entertainment_video_type")
    public int entertainmentVideoType;

    @SerializedName("variety_video")
    public VSEpisodeStruct episodeStruct;

    @SerializedName("is_collects_selected")
    public int existsInCollectionFolder;
    public ExposeSharer exposeSharer;

    @SerializedName("exposure_cover_text")
    public String exposureCoverText;

    @SerializedName("exposure_detail_text")
    public String exposureDetailText;
    public int exposureStatusForIM;

    @SerializedName("exposure_text_on_cover")
    public String exposureTextOnCover;
    public ExtendTemplateInfo extendTemplateInfo;

    @SerializedName("external_video_type")
    public int externalType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extra_info")
    public String extraInfo;
    public ExtraInfoModel extraInfoJSON;

    @SerializedName("fake_horizontal_info")
    public FakeHorizontalStruct fakeHorizontalInfo;

    @SerializedName("fall_card_struct")
    public FallCardStruct fallCardStruct;

    @SerializedName("familiar_activity")
    public FamiliarActivityStruct familiarActivity;

    @SerializedName("familiar_group")
    public FamiliarGroupStruct familiarGroup;
    public List<User> familiarRecommendUser;

    @SerializedName("fans_group_dig_count")
    public long fansGroupDigCount;

    @SerializedName("fans_tool_bar")
    public FansToolBarStruct fansToolBar;

    @SerializedName("fast_comment")
    public boolean fastComment;

    @SerializedName("fast_reply_data")
    public FastReplyData fastReplyData;

    @SerializedName("favour_rp_no")
    public String favourRpNo;
    public FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo;
    public FeedAdPlayletExtraInfo feedAdPlayletExtraInfo;

    @SerializedName("feed_button_show")
    public int feedButtonShow;

    @SerializedName("feed_comment_config")
    public FeedCommentConfigStruct feedCommentConfig;

    @SerializedName("feed_component_crtl")
    public FeedComponentCtrl feedComponentCrtl;

    @SerializedName("feed_component_hide_ctrl")
    public FeedComponentHideCtrl feedComponentHideCtrl;
    public long feedCount;

    @SerializedName("feed_diversity_survey")
    public FeedDiversitySurvey feedDiversitySurvey;

    @SerializedName("feed_event_card_info")
    public FeedEventCardInfo feedEventCardInfo;
    public int feedFetchCount;

    @SerializedName("feed_flow_controller_info")
    public FeedFlowControllerInfo feedFlowControllerInfo;

    @SerializedName("feed_item_pitaya_param")
    public String feedItemPitayaParam;
    public LabelCandidate feedLabelCandidate;

    @SerializedName("feed_label_show")
    public int feedLabelShow;
    public int feedLiveExtendShowing;
    public transient int feedPosition;

    @SerializedName("feed_relation_label")
    public RelationLabelNew feedRelationLabel;

    @SerializedName("feed_shop_card")
    public FeedShopCardStruct feedShopCardStruct;
    public int feedbackStatus;
    public FilterDetail filterDetail;

    @SerializedName("flash_mob_label")
    public FlashMobAwemeLabel flashMobLabel;

    @SerializedName("flash_mob_speak_id")
    public String flashMobSpeakId;

    @SerializedName("flash_mob_trends")
    public int flashMobTrends;

    @SerializedName("floating_card_content")
    public FloatingCardInfo floatingCardInfo;
    public String folderId;

    @SerializedName("follow_material_info")
    public String followMaterialInfo;

    @SerializedName("follow_shoot_clip_info")
    public FollowShootClipInfo followShootClipInfo;

    @SerializedName("follow_unread_entrance")
    public FollowUnreadStuct followUnreadEntrance;

    @SerializedName("follow_up_type")
    public Integer followUpType;

    @SerializedName("forward_comment_id")
    public String forwardCommentId;

    @SerializedName("forward_item")
    public Aweme forwardItem;

    @SerializedName("forward_item_id")
    public String forwardItemId;

    @SerializedName("fingerprint")
    public String fp;

    @SerializedName("friend_interaction")
    public int friendInteraction;

    @SerializedName("friend_recommend_info")
    public FriendRecommendInfoStruct friendRecommendInfo;

    @SerializedName("friend_watch_extra_info")
    public FriendWatchExtraInfo friendWatchExtraInfo;
    public Aweme fromAweme;

    @SerializedName("from_nearby_bar")
    public FromNearbyBarStruct fromNearbyBar;

    @SerializedName("from_placer_insert")
    public boolean fromPlacerInsert;
    public Challenge fromRawChallenge;

    @SerializedName("fullscreen_strategy")
    public String fullscreenStrategy;

    @SerializedName("galileo_pad_textcrop")
    public GalileoPadTextcropStruct galileoPadTextcrop;

    @SerializedName("game_info")
    public GameInfo gameInfo;

    @SerializedName("game_tag_info")
    public GameTagSetStruct gameTagInfo;

    @SerializedName("gd_ad")
    public AwemeGDAdStruct gdAd;

    @SerializedName("general_label")
    public GeneralLabelStruct generalLabel;

    @SerializedName("geofencing")
    public List<String> geofencing;

    @SerializedName("geofencing_regions")
    public List<String> geofencingRegions;

    @SerializedName("geohash")
    public String geohash;

    @SerializedName("gesture_red_packet")
    public CommerceActivityStruct gestureRedPacket;

    @SerializedName("gofeed_biz_fields")
    public GofeedBizStruct gofeedBizFields;

    @SerializedName("grant_by_strategy_config")
    public GrantByStrategyConfig grantByStrategyConfig;

    @SerializedName("groot_bottom_bar_info")
    public GrootBottomBarInfo grootBottomBarInfo;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("groupon_dual_room_info")
    public GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;

    @SerializedName("groupon_large_card")
    public GrouponLargeCard grouponLargeCard;
    public transient String grouponLatestImpressionTransportInfo;
    public transient String grouponOutRecommendInfo;

    @SerializedName("groupon_trans_json")
    public String grouponTransJson;

    @SerializedName("guide_btn")
    public GuideBtnStruct guideBtn;

    @SerializedName("guide_btn_can_share_to_group")
    public boolean guideBtnCanShareToGroup;

    @SerializedName("guide_btn_config")
    public String guideBtnConfig;

    @SerializedName("guide_btn_dump")
    public GuideBtnStruct guideBtnDump;

    @SerializedName("guide_btn_schema")
    public String guideBtnSchema;
    public boolean guideBtnShowing;

    @SerializedName("guide_btn_text")
    public String guideBtnText;

    @SerializedName("guide_btn_type")
    public int guideBtnType;

    @SerializedName("guide_scene_info")
    public GuideSceneInfo guideSceneInfo;

    @SerializedName("wanna_card")
    public HangoutCardStruct hangoutCardStruct;
    public transient HangoutClientExtra hangoutClientExtra;

    @SerializedName("wanna_tag")
    public HangoutTagInfo hangoutTagInfo;

    @SerializedName("has_business_prop")
    public int hasBusinessProp;
    public transient boolean hasCacheOcrLocation;
    public boolean hasDislike;

    @SerializedName("has_ecom_goods_card")
    public int hasEcomGoodsCard;
    public Boolean hasEcomLiveParsered;

    @SerializedName("has_image_sticker")
    public int hasImageSticker;

    @SerializedName("has_image_template")
    public int hasImageTemplate;

    @SerializedName("has_insert_create_time")
    public String hasInsertCreateTime;
    public Boolean hasMetaInfosParsered;
    public boolean hasPlayFinshed;

    @SerializedName("has_profile_inspiration")
    public boolean hasProfileInspiration;

    @SerializedName("has_related_rec")
    public int hasRelatedRec;
    public Boolean hasScoreInfosParsered;
    public boolean hasSetSourceId;
    public boolean hasSubmitAdFeedback;
    public Boolean hasSubscribe;
    public boolean hasSyncForwardAweme;
    public Boolean hasTagStrParsered;

    @SerializedName("has_trends")
    public int hasTrends;
    public Boolean hasVideoTagsV2Parsered;

    @SerializedName("has_viewed")
    public int hasViewed;

    @SerializedName("has_vs_entry")
    public boolean hasVisionSearchEntry;

    @SerializedName("have_dashboard")
    public boolean haveDashboard;
    public String hiddenVideoInfo;
    public boolean hiddenVideoInfoClicked;

    @SerializedName("hide_mix_entry")
    public boolean hideMixEntry;

    @SerializedName("hide_recommend_reason")
    public boolean hideRecommendReason;

    @SerializedName("highlights_content_id")
    public String highlightsContentId;

    @SerializedName("hit_n1_strategy")
    public boolean hitN1Strategy;
    public transient String holderType;

    @SerializedName("horizontal_type")
    public Integer horizontalType;

    @SerializedName("host_raw_data")
    public String hostRawData;

    @SerializedName("hot_comment")
    public HotCommentStruct hotComment;

    @SerializedName("hot_list")
    public HotListStruct hotListStruct;

    @SerializedName("hot_info")
    public HotSearchInfo hotSearchInfo;

    @SerializedName("hotsearch_info")
    public HotSearchInfoStruct hotSearchInfoStruct;
    public String hotSpot;

    @SerializedName("hotsoon_info_aweme")
    public HotsoonInfoAweme hotsoonInfoAweme;

    @SerializedName("hotspot_comment_entrance")
    public HotspotAnchorStruct hotspotCommentEntrance;

    @SerializedName("hotspot_latest_progress_entrance")
    public HotspotAnchorStruct hotspotLatestProgressEntrance;

    @SerializedName("hybrid_label")
    public List<AwemeHybridLabelModel> hybridLabels;

    @SerializedName("im_msg_post")
    public ImMsgPost imMsgPost;

    @SerializedName("im_share")
    public IMShareStruct imShare;

    @SerializedName("im_shared_uid_list")
    public List<Long> imSharedUidList;

    @SerializedName("im_shortcut_share_info")
    public IMShortcutShareInfo imShortcutShareInfo;

    @SerializedName("image_album_music_info")
    public ImageAlbumMusicInfo imageAlbumMusicInfo;

    @SerializedName("image_comment")
    public ImageCommentStruct imageComment;

    @SerializedName("image_comment_id")
    public String imageCommentId;

    @SerializedName("image_crop_ctrl")
    public int imageCropCtrl;

    @SerializedName("image_infos")
    public List<ImageInfo> imageInfos;

    @SerializedName("image_ins_creation_info")
    public ImageInsCreationInfo imageInsCreationInfo;

    @SerializedName("image_item_quality_level")
    public int imageItemQualityLevel;

    @SerializedName("image_related_card")
    public ImageRelatedCardStruct imageRelatedCard;

    @SerializedName("images")
    public List<ImageUrlStruct> images;

    @SerializedName("img_bitrate")
    public List<ImageGearedStruct> imgBitrate;

    @SerializedName("impression_data")
    public ImpressionStruct impressionData;

    @SerializedName("incentive_item_type")
    public int incentiveItemType;
    public Object innerFeedProductDetailData;

    @SerializedName("insertion_ad_config")
    public VideoInsertionAdConfig insertionAdConfig;

    @SerializedName("interact_bar")
    public InteractBarStruct interactBar;

    @SerializedName("interact_card")
    public InteractCardStruct interactCard;

    @SerializedName("interaction_stickers")
    public List<InteractStickerStruct> interactStickerStructs;

    @SerializedName("interactive_info")
    public FriendInteractionInfoStruct interactiveInfo;

    @SerializedName("interest_points")
    public List<String> interestPoints;

    @SerializedName("ip_attribution")
    public String ipAttribution;

    @SerializedName("is_24_story")
    public int is24Story;

    @SerializedName("is_ads")
    public boolean isAd;
    public final AtomicBoolean isAddictInfoInit;

    @SerializedName("is_auto_play")
    public boolean isAutoPlay;

    @SerializedName("is_avatar_live")
    public int isAvatarLive;

    @SerializedName("is_avoid_gold_pendant")
    public boolean isAvoidGoldPendant;

    @SerializedName("in_system_see_later_collects")
    public boolean isAwemeInSystemSeeLaterCollects;
    public String isBargeInPlaylet;

    @SerializedName("is_brief")
    public boolean isBrief;
    public boolean isC2RecallCard;
    public boolean isCanCache;

    @SerializedName("is_card_mode")
    public Boolean isCardMode;
    public boolean isChapterInfoChanged;

    @SerializedName("is_chime_video")
    public boolean isChimeVideo;
    public boolean isCollectionType;
    public boolean isCompleted;

    @SerializedName("is_creator")
    public Boolean isCreator;
    public boolean isDeleteWhenLoadMoreOnRecommendPage;

    @SerializedName("is_duet_sing")
    public Boolean isDuetSing;

    @SerializedName("is_dynamic_template")
    public int isDynamicTemplate;

    @SerializedName("is_ecom_aweme")
    public int isEcomAweme;
    public Boolean isEcomLive;

    @SerializedName("is_effect_designer")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int isEffectDesigner;
    public boolean isFakeResponse;

    @SerializedName("is_familiar")
    public boolean isFamiliar;

    @SerializedName("is_familiar_group")
    public int isFamiliarGroup;

    @SerializedName("is_fantasy")
    public boolean isFantasy;
    public boolean isFirstInSpot;

    @SerializedName("is_first_video")
    public boolean isFirstVideo;
    public boolean isFirstVideoInSpot;

    @SerializedName("is_force_placed")
    public boolean isForcePlaced;

    @SerializedName("is_friend_panel")
    public int isFriendPanel;

    @SerializedName("is_from_ad_auth")
    public boolean isFromAdAuth;
    public boolean isFromDouPlusBubbleGuide;
    public boolean isFromDouPlusGuideAnimate;
    public transient int isFromFamiliarCache;
    public int isFromSort;

    @SerializedName("is_gov_media_feed_component_ctrl")
    public int isGovMediaFeedComponentCtrl;

    @SerializedName("is_hash_tag")
    public int isHashTag;

    @SerializedName("is_high_share_rate_feed")
    public int isHighShareRateFeed;

    @SerializedName("is_horizontal")
    public boolean isHorizontal;

    @SerializedName("is_host")
    public boolean isHost;

    @SerializedName("is_im_shared_uid_rec")
    public int isImSharedUidRec;

    @SerializedName("is_image_beat")
    public boolean isImageBeat;

    @SerializedName("is_image_beat_loop")
    public boolean isImageBeatLoop;
    public boolean isInPreviewMixRoom;

    @SerializedName("is_in_scope")
    public Boolean isInScope;
    public AtomicBoolean isInitContainer;
    public transient boolean isInnerForwardAweme;
    public int isInteractQuestionnaire;

    @SerializedName("is_item_rounded_corner")
    public boolean isItemRoundedCorner;
    public boolean isJumpDetailVideoErrorType;

    @SerializedName("is_karaoke")
    public Boolean isKaraoke;
    public boolean isLastInSpot;

    @SerializedName("is_life_item")
    public boolean isLifeItem;

    @SerializedName("is_live_photo")
    public int isLivePhoto;

    @SerializedName("is_live_replay")
    public boolean isLiveReplay;

    @SerializedName("is_meteor")
    public int isMeteor;
    public boolean isMobliveAtStatusClick;

    @SerializedName("is_mock_feed_card")
    public boolean isMockFeedCard;

    @SerializedName("is_moment_from_cache")
    public boolean isMomentFromCache;

    @SerializedName("is_moment_history")
    public int isMomentHistory;

    @SerializedName("is_moment_story")
    public int isMomentStory;

    @SerializedName("is_multi_content")
    public Integer isMultiContent;
    public boolean isMultiTabMallCoinFeed;

    @SerializedName("is_music_backup")
    public boolean isMusicBackup;
    public transient boolean isNearbyClientShow;
    public transient boolean isNearbyFirstVideo;
    public transient boolean isNearbyFullFeed;
    public transient boolean isNearbyLiveWindowShow;
    public transient boolean isNearbyPartialClientShow;
    public transient boolean isNearbyPartialTimeMob;
    public transient boolean isNearbyVideoSelect;

    @SerializedName("is_new_share")
    public int isNewShare;

    @SerializedName("is_new_text_mode")
    public int isNewTextMode;

    @SerializedName("is_ogc")
    public boolean isOgcAweme;

    @SerializedName("is_origin_text")
    public boolean isOriginText;

    @SerializedName("is_pgcshow")
    public boolean isPgcShow;
    public boolean isPreloadScroll;

    @SerializedName("is_preview")
    public int isPreview;

    @SerializedName("is_prohibited")
    public boolean isProhibited;
    public boolean isPublishPreview;
    public boolean isRecentCollect;

    @SerializedName("is_recent_friend_item")
    public boolean isRecentFriendItem;
    public boolean isRelatedVideo;

    @SerializedName("is_relieve")
    public boolean isRelieve;
    public transient boolean isReversionForwardAweme;

    @SerializedName("is_set_bff_val")
    public boolean isSetBffVal;

    @SerializedName("is_share_btn_recall")
    public int isShareBtnRecall;

    @SerializedName("is_share_post")
    public boolean isSharePost;

    @SerializedName("is_slides")
    public boolean isSlides;

    @SerializedName("is_slides_beat")
    public int isSlidesBeat;
    public transient boolean isSourcFromNearbyInner;

    @SerializedName("is_story")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int isStory;

    @SerializedName("is_stranger_story")
    public int isStrangerStory;

    @SerializedName("is_study_content")
    public boolean isStudyContent;

    @SerializedName("is_subscribe_viewed")
    public Boolean isSubscribeViewed;
    public boolean isTalentAweme;

    @SerializedName("is_template_author_self")
    public Boolean isTemplateAuthorSelf;

    @SerializedName("is_text_mode")
    public Integer isTextMode;
    public transient int isTitleFold;

    @SerializedName("is_top")
    public int isTop;

    @SerializedName("is_use_music")
    public boolean isUseMusic;
    public boolean isUserInterestedTag;

    @SerializedName("is_vr")
    public boolean isVr;

    @SerializedName("item_episode_info")
    public ItemEpisodeInfo itemEpisodeInfo;

    @SerializedName("item_expand_data")
    public String itemExpandData;

    @SerializedName("item_mask_status")
    public int itemMaskStatus;

    @SerializedName("wanna_item_order")
    public int itemOrder;

    @SerializedName("item_pitaya_param")
    @JsonAdapter(JsonToStringAdapter.class)
    public String itemPitayaParam;
    public transient JSONObject itemPitayaParamJson;

    @SerializedName("item_product_related_info")
    public ItemProductRelatedInfoStruct itemProductRelatedInfo;

    @SerializedName("item_share")
    public Integer itemShare;

    @SerializedName("item_stitch")
    public Integer itemStitch;

    @SerializedName("item_title")
    public String itemTitle;

    @SerializedName("item_warn_notification")
    public ItemWarnNotificationStruct itemWarnNotification;

    @SerializedName("json_extra")
    public String jsonExtra;

    @SerializedName("jump_tab_info_list")
    public List<JumpTabInfoStruct> jumpTabInfoList;

    @SerializedName("key_clip")
    public Music keyClip;

    @SerializedName("knowledge_bar")
    public KnowledgeBar knowledgeBar;

    @SerializedName("knowledge_extra")
    public String knowledgeExtra;

    @SerializedName("label_friend")
    public UrlModel labelFriend;

    @SerializedName("label_large")
    public UrlModel labelLarge;

    @SerializedName("label_private")
    public UrlModel labelPrivate;

    @SerializedName("label_thumb")
    public UrlModel labelThumb;

    @SerializedName("label_top")
    public UrlModel labelTop;

    @SerializedName("landing_page")
    public String landingPage;
    public boolean lastAwemeInFamiliar;

    @SerializedName("law_critical_country")
    public boolean lawCriticalCountry;

    @SerializedName("learning_card_type")
    public int learningCardType;
    public transient LearningClientExtra learningClientExtra;

    @SerializedName("libfinsert_task_id")
    public String libfinsertTaskId;

    @SerializedName("life_anchor_show_extra")
    public LifeAnchorShowExtra lifeAnchorShowExtra;

    @SerializedName("life_comment_top_bar_info")
    public LifePoiCommentTopBarStruct lifeCommentTopBarInfo;
    public transient String lifeGuessLikeSessionId;

    @SerializedName("life_mall_feed_info")
    public LifeMallFeedInfo lifeMallFeedInfo;

    @SerializedName("life_poi_feed_button_bar_info")
    public LifePoiFeedButtonBarStruct lifePoiFeedButtonBarInfo;
    public LifeSpuCardStruct lifeSpuCard;

    @SerializedName("life_video_collect_info")
    public String lifeVideoCollectInfo;

    @SerializedName("life_video_favorite_info")
    public String lifeVideoFavoriteInfo;

    @SerializedName("light_weight_survey_info")
    public LightWeightSurveyInfo lightWeightSurveyInfo;

    @SerializedName("link_ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public LinkData linkAdData;

    @SerializedName("link_digg_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public LinkDiggData linkDiggData;

    @SerializedName("link_match")
    public LinkMatch linkMatch;

    @SerializedName("listen_video_status")
    public long listenVideoStatus;

    @SerializedName("lite_info")
    public AwemeLiteStruct liteInfo;

    @SerializedName("live_appointment_info")
    public LiveAppointmentDetail liveAppointmentInfo;
    public long liveAppointmentReserveNums;
    public Pair<Long, Long> liveAtRoomUserId;
    public int liveAtStatusStart;

    @SerializedName("live_author_label_style")
    public int liveAuthorLabelStyle;
    public boolean liveFeedFilterNoNeed;

    @SerializedName("live_feedback_card")
    public LiveFeedbackCard liveFeedbackCard;

    @SerializedName("live_id")
    public long liveId;

    @SerializedName("live_paid_room")
    public LivePaidRoom livePaidRoom;

    @SerializedName("live_reason")
    public String liveReaSon;

    @SerializedName("rawdata")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public IRoom liveRoom;
    public LiveRoomStruct liveRoomStruct;

    @SerializedName("live_sort_info")
    public String liveSortInfo;

    @SerializedName("live_type")
    public String liveType;
    public Long liveUnSelectTime;

    @SerializedName("live_window_show_time")
    public long liveWindowShowTime;
    public long localCreateTime;

    @SerializedName("local_exposure")
    public LocalExposureStruct localExposure;
    public LogPbBean logPb;
    public String longVideoFromGroupId;

    @SerializedName("long_video")
    public List<LongVideo> longVideos;

    @SerializedName("low_active_recommend_share_score_rate")
    public double lowActiveRecommendShareScoreRate;

    @SerializedName("lvideo_ad_charge_config")
    public LVideoAdChargeInfo lvideoAdChargeConfig;

    @SerializedName("lvideo_brief")
    public LVideoBriefStruct lvideoBrief;

    @SerializedName("lynx_card_struct")
    public LynxCardStruct lynxCardStruct;
    public String mCityId;
    public String mCollectionId;

    @SerializedName("commerce_info")
    public AwemeCommerceStruct mCommerceVideoAuthInfo;
    public int mConcatAndUploadState;
    public String mCurrCityCollectionName;

    @SerializedName("label_music_starter_text")
    public String mLabelMusicStarterText;

    @SerializedName("label_origin_author_text")
    public String mLabelOriginAuthorText;

    @SerializedName("cny_info")
    public LiveAwesomeSplashInfo mLiveAwesomeSplashInfo;
    public HashMap<String, String> mMobParams;

    @SerializedName("new_relation_label")
    public List<RelationLabelNew> mNewRelationLabel;
    public String mNextCityCollectionName;
    public transient RelatedVideoSmartClientModel mRelatedVideoSmartClientModel;

    @SerializedName("cell_room")
    public RoomFeedCellStruct mRoomFeedCellStruct;
    public SearchData mSearchData;
    public volatile List<SimplePromotion> mSimplePromotions;
    public String mTabId;
    public String mVideoSource;

    @SerializedName("main_arch_common")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public MainArchCommon mainArchCommon;

    @SerializedName("mall_live_resource_info")
    public MallLiveResourceInfo mallLiveResourceInfo;
    public Object mallVideoLiveCardData;

    @SerializedName("mark_largely_following")
    public boolean markLargelyFollowing;

    @SerializedName("mate_video_tag")
    public String mateVideoTag;

    @SerializedName("media_simid")
    public Integer mediaSimid;

    @SerializedName("media_similar_id")
    public Long mediaSimilarId;

    @SerializedName("media_type")
    public int mediaType;

    @SerializedName("medium_ai_cover_small")
    public UrlModel mediumAiCoverSmall;

    @SerializedName("mentioned_item_status")
    public int mentionItemStatus;

    @SerializedName("meta_info")
    public MetaInfoStruct metaInfo;
    public transient JSONObject metaJson;

    @SerializedName("micro_app_info")
    public MicroAppInfo microAppInfo;
    public MixFlowParam mixFlowParam;

    @SerializedName("mix_info")
    public MixStruct mixInfo;
    public transient Map<String, String> mlVideoBannerStruct;

    @SerializedName("multi_images_auto_play_state")
    public long multiImagesAutoPlayState;

    @SerializedName("music")
    public Music music;

    @SerializedName("music_card_info")
    public MusicCardInfo musicCardInfo;

    @SerializedName("music_detail_more_item_recall_source")
    public String musicDetailMoreItemRecallSource;

    @SerializedName("music_display_mapping_title")
    public String musicDisplayMappingTitle;

    @SerializedName("music_edit_button")
    public MusicEditButton musicEditButton;

    @SerializedName("music_guidance_tag_list")
    public List<Integer> musicGuidanceTagList;

    @SerializedName("search_music_create_info")
    public SearchMusicPosition musicPos;

    @SerializedName("music_promote_comment_anchor")
    public MusicPromoteCommentAnchorStruct musicPromoteCommentAnchor;

    @SerializedName("label_music_starter")
    public UrlModel musicStarter;

    @SerializedName("mute_switch")
    public int muteSwitch;

    @SerializedName("mv_info")
    public List<MvInfo> mvInfo;

    @SerializedName("nearby_biz_params")
    public String nearbyBizParams;

    @SerializedName("nearby_card")
    public NearbyCardStruct nearbyCardStruct;

    @SerializedName("nearby_circle_tip_info")
    public NearbyCircleTipStruct nearbyCircleTip;

    @SerializedName("comments_list_on_cover")
    public List<CommentStruct> nearbyCoverComments;

    @SerializedName("nearby_ecom_entrance_info")
    public NearbyEcomEntranceStruct nearbyEcomEntranceInfo;

    @SerializedName("nearby_feed_dual_anchor_info")
    public NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfo;
    public transient String nearbyFreshSessionId;

    @SerializedName("nearby_fresh_label")
    public String nearbyHotLabel;
    public transient NearbyInnerClientExtra nearbyInnerClientExtra;
    public transient boolean nearbyIsRight;

    @SerializedName("nearby_item_info")
    public String nearbyItemInfo;

    @SerializedName("nearby_level")
    public int nearbyLevel;
    public NearbyLifeCardStruct nearbyLifeCardStruct;
    public NearbyLocalRecommendCard nearbyLocalRecommendCard;
    public transient String nearbyOuterCardId;
    public transient int nearbyOuterCardOrder;

    @SerializedName("nearby_people_enter")
    public NearbyPeopleEnterInfo nearbyPeopleEnterInfo;
    public transient String nearbySessionId;
    public transient ArrayList<String> nearbySnackBarCheckList;

    @SerializedName("nearby_tab_bubble")
    public NearbyBubbleStruct nearbyTabBubble;

    @SerializedName("nearby_track_param")
    public String nearbyTrackParam;

    @SerializedName("nearby_video_attribute")
    public NearbyVideoAttribute nearbyVideoAttribute;
    public transient Long nearbyVideoFirstSelectTime;
    public transient Long nearbyVideoRequestTime;
    public transient int nearbyVideoType;

    @SerializedName("need_mark_friend")
    public boolean needMarkFriend;

    @SerializedName("need_vs_entry")
    public boolean needVisionSearchEntry;

    @SerializedName("new_label")
    public int newLabel;
    public NewLiveRoomStruct newLiveRoomData;

    @SerializedName("new_source_id")
    public String newSourceId;

    @SerializedName("new_source_type")
    public String newSourceType;

    @SerializedName("nickname_position")
    public List<Position> nicknamePosition;

    @SerializedName("no_selected_music")
    public Integer noSelectedMusic;

    @SerializedName("none_nearby_toast")
    public String noneNearbyToast;

    @SerializedName("novel_comment_bar_info")
    public NovelCommentBarInfo novelCommentBarInfo;

    @SerializedName("now_post_info")
    public NowPostInfo nowPostInfo;

    @SerializedName("now_post_type")
    public int nowPostType;
    public boolean offlineCacheFromDisk;
    public long offlineCacheTime;
    public int offlineType;
    public boolean openGrouponAutoV2;

    @SerializedName("open_platform_info")
    public OpenPlatformStruct openPlatformInfo;

    @SerializedName("open_platform_name")
    public String openPlatformName;
    public String openUrlForPersonPageV2;

    @SerializedName("label_origin_author")
    public UrlModel originAuthor;
    public int originAwemePosition;

    @SerializedName("origin_comment_ids")
    public List<String> originCommentIds;

    @SerializedName("origin_duet_resource_uri")
    public String originDuetResourceUri;
    public int originSearchPosition;

    @SerializedName("origin_text_desc")
    public String originTextDesc;

    @SerializedName("origin_text_extra")
    public List<TextExtraStruct> originTextExtra;

    @SerializedName("original")
    public long original;

    @SerializedName("original_anchor_type")
    public int originalAnchorType;

    @SerializedName("original_audio")
    public OriginalAudioStruct originalAudio;

    @SerializedName("original_images")
    public List<ImageUrlStruct> originalImages;
    public int originalPos;
    public transient Map<String, Object> otherParams;
    public boolean outBlock;
    public String parentHotSpot;

    @SerializedName("past_memory_sub_title")
    public String pastMemorySubTitle;

    @SerializedName("past_memory_sub_type")
    public int pastMemorySubType;

    @SerializedName("past_memory_title")
    public String pastMemoryTitle;

    @SerializedName("pause_modal_info")
    public PauseModalInfo pauseModalInfo;

    @SerializedName("pc_guide_channel_id")
    public int pcGuideChannelId;

    @SerializedName("personal_page_botton_diagnose_style")
    public int personalPageBottonDiagnoseStyle;

    @SerializedName("photo_search_entrance")
    public PhotoSearchEntrance photoSearchEntrance;
    public transient int photosCurPos;

    @SerializedName("play_progress")
    public com.ss.ugc.aweme.PlayProgressStruct playProgress;
    public String playSlideMethod;
    public int playletCardType;
    public String playletFromGroupId;
    public Map<String, String> playletSourceExtraMob;
    public long playletTotalEpisode;
    public PoiAnchorDataWrapper poiAnchorDataWrapper;
    public PoiStruct poiAnchorStruct;
    public PoiStruct poiAnchorStructV2;

    @SerializedName("poi_biz")
    public PoiBizStruct poiBizStruct;

    @SerializedName("poi_dcard_struct")
    public PoiDcardStruct poiDcardStruct;

    @SerializedName("poi_footprint_info")
    public PoiFootprintStruct poiFootprintInfo;

    @SerializedName("poi_mall_card")
    public PoiMallCardStruct poiMallCardStruct;
    public PoiOpCardStruct poiOpCardStruct;
    public Map<String, Object> poiOpenDetailParams;

    @SerializedName("poi_patch_info")
    public PoiPatchStruct poiPatchStruct;

    @SerializedName("poi_info")
    public PoiStruct poiStruct;

    @SerializedName("position")
    public List<Position> position;

    @SerializedName("post_reach_module")
    public PostReachModule postReachModule;
    public PostReachPatchStruct postReachPatch;

    @SerializedName("post_unread_notice_info")
    public PostUnreadNoticeInfo postUnreadNoticeInfo;

    @SerializedName("pre_access_charge_info")
    public ItemPreAccessChargeInfo preAccessChargeInfo;

    @SerializedName("pre_aggregation_info")
    public PreAggregationStruct preAggregationInfo;

    @SerializedName("pre_forward_id")
    public String preForwardId;

    @SerializedName("preload")
    public Preload preload;
    public IHunterPreserveData preserveData;

    @SerializedName("press_panel_info")
    public String pressPanelInfo;

    @SerializedName("prevent_download")
    public boolean preventDownload;
    public Long previewSelectTimes;

    @SerializedName("preview_title")
    public String previewTitle;

    @SerializedName("preview_video_status")
    public int previewVideoStatus;
    public transient WeakReference<CharSequence> processedDesc;

    @SerializedName("commodity_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public ProductCard productCard;
    public Object productPromotionLiveData;
    public String profileSecUid;
    public String profileUid;
    public int progressFrom;
    public String promotePublishType;

    @SerializedName("promotion_raw_data")
    public String promotionData;

    @SerializedName("promotion_other_info")
    public PromotionOtherInfo promotionOtherInfo;

    @SerializedName("promotions")
    public List<PromotionStruct> promotions;

    @SerializedName("publish_plus_alienation")
    public PublishPlusAlienation publishPlusAlienation;

    @SerializedName("publish_way")
    public int publishWay;
    public boolean publishedSuccess;
    public int pullType;

    @SerializedName("push_permission_button")
    public PushPermissionButtonStruct pushPermissionButton;

    @SerializedName("questionnaire")
    public QuestionnaireStruct questionnaire;
    public int questionnaireState;

    @SerializedName("quick_comment_type")
    public String quickCommentType;

    @SerializedName("rapid_red_packet")
    public RapidRedPacketStruct rapidRedPacket;

    @SerializedName("rate")
    public int rate;
    public String rateScore;

    @SerializedName("raw_comment_data")
    public String rawCommentData;

    @SerializedName("react_from")
    public String reactFrom;

    @SerializedName("react_origin")
    public String reactOrigin;

    @SerializedName("item_react")
    public int reactSetting;

    @SerializedName("react_view")
    public String reactView;

    @SerializedName("rec_word_struct")
    public RecWordStruct recWordStruct;

    @SerializedName("recall_type")
    public int recallType;

    @SerializedName("recommend_card_type")
    public int recommendCardType;

    @SerializedName("recommend_chapter_apply_status")
    public int recommendChapterApplyStatus;

    @SerializedName("recommend_chapter_info")
    public RecommendChapterInfo recommendChapterInfo;

    @SerializedName("recommend_collect_feedback")
    public RecommendCollectStruct recommendCollectStruct;
    public List<Aweme> recommendCompilationList;

    @SerializedName("recommend_info")
    public String recommendInfo;

    @SerializedName("recommend_mate")
    public boolean recommendMate;

    @SerializedName("recommend_reason_data")
    public RecommendReasonData recommendReasonData;

    @SerializedName("recommend_template")
    public RecommendTemplateStruct recommendTemplate;

    @SerializedName("red_packet")
    public RedPacketStruct redPacket;

    @SerializedName("ref_tts_id_list")
    public List<String> refTtsIdList;

    @SerializedName("ref_voice_modify_id_list")
    public List<String> refVoiceModifyIdList;

    @SerializedName("region")
    public String region;

    @SerializedName("related_collects_info")
    public RelatedCollectsInfoStruct relatedCollectsInfo;

    @SerializedName("related_rec_info")
    public RelatedInfoStruct relatedInfoStruct;

    @SerializedName("related_live_create_time")
    public long relatedLiveCreateTime;

    @SerializedName("related_music_anchor")
    public RelatedMusicAnchorStruct relatedMusicAnchor;

    @SerializedName("related_rec_label")
    public RelatedRecLabel relatedRecLabel;

    @SerializedName("related_recom")
    public RelatedRecom relatedRecom;

    @SerializedName("recom_info")
    public String relatedRecomFeedback;

    @SerializedName("related_search_bar")
    public RelatedSearchBarStruct relatedSearchBar;

    @SerializedName("related_suggest_word")
    public List<String> relatedSuggestWord;

    @SerializedName("related_video")
    public RelatedVideoStruct relatedVideo;

    @SerializedName("related_video_extra")
    public RelatedVideoExtraStruct relatedVideoExtra;

    @SerializedName("related_video_info")
    public RelatedVideoInfo relatedVideoInfo;

    @SerializedName("related_xigua_guide")
    public RelatedXiguaGuideStruct relatedXiguaGuide;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("relation_labels")
    public List<RelationDynamicLabel> relationLabels;

    @SerializedName("relation_recommend_info")
    public AwemeRelationRecommendModel relationRecommendInfo;

    @SerializedName("relevant_live")
    public RelevantLive relevantLive;

    @SerializedName("remind_icon")
    public RemindIconStruct remindIcon;
    public boolean removedIntroduction;

    @SerializedName("replay_data")
    public String replayData;

    @SerializedName("reply_smart_emojis")
    public List<ItemSmartEmojiStruct> replySmartEmojis;

    @SerializedName("report_action")
    public boolean reportAction;
    public String repostFromGroupId;
    public String repostFromUserId;
    public String repostGroupId;
    public String repostUserId;
    public String requestId;

    @SerializedName("resp_from")
    public String respFrom;

    @SerializedName("reward_statistics")
    public RewardStatisticsStruct rewardStatistics;

    @SerializedName("room")
    public RoomStruct room;
    public boolean routerToDetailFromAnchorCard;
    public String satiParamForPitaya;
    public transient JSONObject satiParamForPitayaJson;

    @SerializedName("scenario")
    public int scenario;
    public Map<Integer, Float> scoreInfos;

    @SerializedName("search_extra")
    public SearchExtraStruct searchExtraStruct;
    public String searchFeedType;

    @SerializedName("search_hashtag_line_breaking")
    public int searchHashtagLineBreaking;

    @SerializedName("search_impr")
    public Map<String, String> searchLogFromServer;
    public transient SearchMergedLogData searchMergedLogData;
    public int searchPosition;
    public int searchPositionToInternal;
    public boolean searchRecalled;
    public SearchVideoPhData searchVideoPhData;

    @SerializedName("segment_jump")
    public SegmentJump segmentJump;

    @SerializedName("segment_latitudes")
    public String segmentLatitudes;

    @SerializedName("segment_longitudes")
    public String segmentLongitudes;

    @SerializedName("select_ai_bar")
    public SelectAiBarInfo selectAiBar;

    @SerializedName("select_anchor_expanded_content")
    public int selectAnchorExpandedContent;

    @SerializedName("select_episode_button")
    public SelectEpisodeButtonStruct selectEpisodeButton;

    @SerializedName("select_model_cover")
    public SelectModelCoverStruct selectModelCover;

    @SerializedName("select_ug_bar")
    public SelectUGBarInfo selectUgBar;

    @SerializedName("is_effect_selected")
    public boolean selectedAsEffectCover;

    @SerializedName("series_basic_info")
    public SeriesBasicInfo seriesBasicInfo;

    @SerializedName("series_highlight")
    public SeriesHighlight seriesHighlight;

    @SerializedName("series_info")
    public SeriesStructV2 seriesInfo;

    @SerializedName("series_material_info")
    public SeriesMaterialInfo seriesMaterialInfo;

    @SerializedName("series_paid_info")
    public SeriesItemPaidInfoStruct seriesPaidInfo;

    @SerializedName("series_play_info")
    public SeriesPlayDetailInfo seriesPlayInfo;
    public int seriesShowFailReasonCategories;
    public int seriesShowFailReasonDetail;

    @SerializedName("series_ug_task")
    public SeriesUgTaskStruct seriesUgTask;

    @SerializedName("share_btn_recall_type")
    public int shareBtnRecallType;

    @SerializedName("share_from")
    public String shareFrom;

    @SerializedName("share_info")
    public ShareInfo shareInfo;
    public ShareLocalData shareLocalData;

    @SerializedName("share_post_info")
    public SharePostInfo sharePostInfo;

    @SerializedName("share_post_origin_comment")
    public CommentStruct sharePostOriginComment;

    @SerializedName("share_post_origin_item")
    public Aweme sharePostOriginItem;

    @SerializedName("share_rank_sec_uid_list")
    public List<String> shareRankSecUidList;

    @SerializedName("share_rec_extra")
    public String shareRecExtra;

    @SerializedName("share_risk_warning")
    public ShareRiskWarningStruct shareRiskWarning;

    @SerializedName("share_task")
    public ShareTask shareTask;
    public String shareUniqueId;

    @SerializedName("share_url")
    public String shareUrl;
    public String shareUserId;
    public String shareUserNickName;

    @SerializedName("shared_item")
    public Aweme sharedItem;

    @SerializedName("shoot_camera_source")
    public int shootCameraSource;

    @SerializedName("shoot_way")
    public String shootWay;
    public transient boolean shouldCacheOcrLocation;

    @SerializedName("should_open_ad_report")
    public boolean shouldOpenAdReport;
    public boolean shouldStopAweme;
    public int shouldVsBarShow;
    public int shouldVsCommentShow;

    @SerializedName("show_add_mate_btn")
    public boolean showAddMateBtn;

    @SerializedName("show_collect_hint")
    public int showCollectHint;
    public int showCommonAnchorType;

    @SerializedName("show_follow_button")
    public ShowFollowButton showFollowButton;

    @SerializedName("show_mix_collect_hint")
    public boolean showMixCollectHint;

    @SerializedName("show_music_collect_button")
    public Boolean showMusicCollectButton;

    @SerializedName("show_social_tag_arraw")
    public Boolean showSocialTagArraw;

    @SerializedName("show_sticker_guide")
    public boolean showStickerGuide;
    public int shownOnOtherPages;

    @SerializedName("sicily_carousel_bar_info")
    public SicilyCarouselBarInfoStruct sicilyCarouselBarInfo;

    @SerializedName("sicily_comment_bar")
    public SicilyCommentBar sicilyCommentBar;
    public SimilarProductEntranceInfo similarProductEntranceInfo;

    @SerializedName("simple_desc")
    public String simpleDesc;
    public SimplePoiInfoStruct simplePoiInfoStruct;

    @SerializedName("simple_promotions")
    public String simplePromotions;

    @SerializedName("simple_shop_seeding")
    public String simpleShopSeeding;

    @SerializedName("single_image")
    public SearchSingleImage singleImage;

    @SerializedName("skii_first")
    public int skiiFirst;

    @SerializedName("skii_visibility_label")
    public String skiiVisibilityLabel;
    public String slideMethod;

    @SerializedName("slides_music_beats")
    public List<Integer> slidesMusicBeats;
    public String slotId;

    @SerializedName("smart_emoji_extra")
    public String smartEmojiExtra;

    @SerializedName("social_tag_list")
    public List<SocialTagStruct> socialTagList;
    public SortInfo sortInfo;

    @SerializedName("sort_label")
    public String sortLabel;
    public transient int source;
    public transient int sourceForTrack;

    @SerializedName("special_image_info")
    public SpecialImageStruct specialImageInfo;

    @SerializedName("sp_sticker")
    public SpecialSticker specialSticker;
    public String spotAid;
    public List<Comment> spotDiscussList;
    public IntervenedItemInfo spotIntervenedItemInfo;
    public int spotType;
    public int standardAnchorType;

    @SerializedName("standard_bar_info_list")
    public List<StandardBarInfoStruct> standardBarInfoList;

    @SerializedName("star_atlas_info")
    public AwemeStarAtlas starAtlasInfo;

    @SerializedName("star_atlas_order_id")
    public long starAtlasOrderId;

    @SerializedName("star_recommend_tag")
    public String starRecommendTag;

    @SerializedName("statistics")
    public AwemeStatistics statistics;

    @SerializedName("status")
    public AwemeStatus status;

    @SerializedName("sticker_detail")
    public NewFaceStickerStruct stickerDetail;
    public NewFaceStickerBean stickerEntranceInfo;

    @SerializedName("stickers")
    public String stickerIDs;

    @SerializedName("story_disable_comment")
    public int storyDisableComment;

    @SerializedName("story_group")
    public StoryGroupStruct storyGroup;

    @SerializedName("story_section_id")
    public String storySectionId;

    @SerializedName("story_source_type")
    public Integer storySourceType;

    @SerializedName("story_ttl")
    public int storyTtl;

    @SerializedName("story_ttl_label")
    public String storyTtlLabel;

    @SerializedName("story_ttl_minute")
    public int storyTtlMinute;

    @SerializedName("story_upload")
    public String storyUpload;
    public String storyWrappedAwemeId;

    @SerializedName("stream_url")
    public StreamUrlModel streamUrlModel;
    public boolean strongGuideAfterPublish;

    @SerializedName("suggest_words")
    public SuggestWords suggestWords;
    public String tagStr;

    @SerializedName("take_down_desc")
    public String takeDownDesc;

    @SerializedName("take_down_reason")
    public int takeDownReason;

    @SerializedName("tc21_light_up")
    public TC21InteractiveVideoStruct tc21LightUp;

    @SerializedName("tcr_match_series_info")
    public TcrMatchSeriesInfo tcrMatchSeriesInfo;

    @SerializedName("minor_album")
    public TeenAlbumInfo teenAlbumInfo;

    @SerializedName("minor_anchor_info")
    public TeenAnchorInfo teenAnchorInfo;

    @SerializedName("minor_boost_history_id")
    public String teenBoostId;

    @SerializedName("minor_bottom_bar")
    public TeenBottomBar teenBottomBar;

    @SerializedName("minor_collect_status")
    public int teenCollectStatus;

    @SerializedName("minor_libfinsert_task_id")
    public String teenForceInsertId;

    @SerializedName("minor_groot_bar_info")
    public TeenGrootBarInfo teenGrootBarInfo;

    @SerializedName("minor_hotspot")
    public TeenHotSpot teenHotSpot;

    @SerializedName("minor_interaction_stickers")
    public List<TeenInteractSticker> teenInteractStickers;

    @SerializedName("minor_source_type")
    @TeenItemSourceType
    public int teenItemSourceType;

    @SerializedName("minor_knowledge")
    public TeenMinorKnowledge teenMinorKonwledge;

    @SerializedName("minor_icon")
    @TeenPublishIconType
    public int teenPublishIconType;

    @SerializedName("minor_related_search")
    public TeenRelatedSearch teenRelatedSearch;

    @SerializedName("minor_search_box_word")
    public TeenSearchBoxInfo teenSearchBoxInfo;

    @SerializedName("minor_search_tag")
    public String teenSearchTag;

    @SerializedName("is_teen_video")
    public int teenVideo;
    public UlikeMergedTemplateStruct templateInfo;

    @SerializedName("test_for_breaker")
    public int testForBreaker;

    @SerializedName("test_for_breaker_str")
    public String testForBreakerStr;

    @SerializedName("copy_write_info")
    public SearchTextCopyParams textCopyParams;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("label_top_text")
    public List<AwemeTextLabelModel> textTopLabels;

    @SerializedName("video_text")
    public List<AwemeTextLabelModel> textVideoLabels;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("toutiao_reading_bar")
    public ReadingBarStruct toutiaoReadingBar;
    public transient CharSequence transDesc;
    public transient int transDescLines;

    @SerializedName("trends_event_track")
    public String trendsEventTrack;

    @SerializedName("trends_infos")
    public List<TrendsInfo> trendsInfos;

    @SerializedName("trends_top_music")
    public TrendsMusicInfo trendsTopMusic;

    @SerializedName("triangle_share_list_rank_map")
    public String triangleShareListRankMap;

    @SerializedName("tts_id_list")
    public List<String> ttsIdList;

    @SerializedName("ugc_trends_game_info")
    public UgcTrendsGameInfo ugcTrendsGameInfo;

    @SerializedName("unified_music_group")
    public UnifiedMusicGroupStruct unifiedMusicGroup;

    @SerializedName("uniqid_position")
    public List<Position> uniqidPosition;

    @SerializedName("universal_feed_pop_survey_info")
    public UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo;

    @SerializedName("misc_info")
    public String uploadMiscInfoStructStr;

    @SerializedName("user_cert_label")
    public int userCertLabel;

    @SerializedName("user_digged")
    public int userDigg;

    @SerializedName("user_digged_emoji")
    public long userDiggedEmoji;

    @SerializedName("user_profile_init_info")
    public UserProfileInitInfo userProfileInitInfo;

    @SerializedName("user_recommend_status")
    public Integer userRecommendStatus;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    @SerializedName("video_abstract")
    public VideoAbstract videoAbstract;

    @SerializedName("video_control")
    public VideoControl videoControl;

    @SerializedName("video_diary_info")
    public DiaryStruct videoDiaryInfo;

    @SerializedName("video_ecom_product_info")
    public String videoEcomProductInfo;

    @SerializedName("video_ecom_search_card_info")
    public String videoEcomSearchCardInfo;

    @SerializedName("video_feed_tag")
    public String videoFeedTag;

    @SerializedName("video_full_text")
    public VideoFullText videoFullText;

    @SerializedName("video_game_data_channel_config")
    public VideoGameDataChannelConfigStruct videoGameDataChannelConfig;

    @SerializedName("video_interact_info")
    public VideoInteractInfo videoInteractInfo;

    @SerializedName("video_labels")
    public List<AwemeLabelModel> videoLabels;

    @SerializedName("mask_info")
    public VideoMaskInfo videoMaskInfo;

    @SerializedName("video_node_info")
    public VideoNodeInfoStruct videoNodeInfo;

    @SerializedName("video_red_packet_info")
    public TCVideoRedPacketStruct videoRedPacketInfo;

    @SerializedName("video_reply_info")
    public VideoReplyStruct videoReplyStruct;

    @SerializedName("video_safety_check_control")
    public VideoSafetyControl videoSafetyCheckControl;

    @SerializedName("video_share_edit_status")
    public int videoShareEditStatus;

    @SerializedName("video_tag")
    public List<VideoTagStruct> videoTag;
    public transient JSONObject videoTagsV2;

    @SerializedName("vs_entry")
    public VisionSearch visionSearch;

    @SerializedName("visual_search_info")
    public VisualSearchStructV3 visualSearchInfo;

    @SerializedName("visual_search")
    public VisualSearch visualSearchSameStyleProduct;

    @SerializedName("voice_modify_id_list")
    public List<String> voiceModifyIdList;

    @SerializedName("vpa_info")
    public VPAInfoStruct vpaInfo;

    @SerializedName("vr_type")
    public Integer vrType;

    @SerializedName("vs_bar")
    public VSBarStruct vsBar;

    @SerializedName("vs_distribute_type")
    public int vsDistributeType;

    @SerializedName("vtag_search")
    public VSearchTagStruct vtagSearch;

    @SerializedName("wanna_inter_button")
    public WannaInterButtonStruct wannaInterButton;

    @SerializedName("watch_later_info")
    public WatchLaterInfoStruct watchLaterInfo;

    @SerializedName("watch_later_recommend_tips")
    public WatchLaterRecommendTipsStruct watchLaterRecommendTips;
    public transient Object weakAwemeManagerReference;

    @SerializedName("web_operation_info")
    public String webOperationInfo;

    @SerializedName("web_raw_data")
    public String webRawData;

    @SerializedName("web_select_info")
    public WebSelectInfoStruct webSelectInfo;

    @SerializedName("with_promotional_music")
    public boolean withPromotionalMusic;

    @SerializedName("with_survey")
    public Boolean withSurvey;

    @SerializedName("xigua_task")
    public XiGuaTaskStruct xiGuaTask;

    @SerializedName("xigua_base_info")
    public XiGuaBaseInfo xiguaBaseInfo;

    @SerializedName("xigua_extra_info")
    public String xiguaExtraInfo;

    @SerializedName("xigua_income_bar")
    public XiGuaIncomeBarStruct xiguaIncomeBar;

    @SerializedName("xigua_related_bar")
    public XiguaRelatedBarStruct xiguaRelatedBar;

    @SerializedName("yumme_mix_info")
    public YummeMixInfo yummeMixInfo;

    @SerializedName("yumme_recreason")
    public List<YummeRecReason> yummeRecreason;

    @SerializedName("yumme_statistics_info")
    public YummeStatisticsStruct yummeStatisticsInfo;
    public static final Parcelable.Creator<Aweme> CREATOR = new C445510HSg(Aweme.class);
    public static final ProtoAdapter<Aweme> ADAPTER = new ProtobufAwemeStructV2Adapter();
    public static Map commonModel$factory = new HashMap();

    public interface ConcatAndUploadState {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // X.InterfaceC405140Fnp
    public Map<String, Object> getCommonModelFactory() {
        return commonModel$factory;
    }

    @Override // X.InterfaceC405140Fnp
    public Map<String, Object> getContainer() {
        return this.commonModel$container;
    }

    @Override // X.InterfaceC405140Fnp
    public boolean isInitContainer() {
        return this.isInitContainer.get();
    }

    @Override // X.InterfaceC405140Fnp
    public void setContainer(Map<String, Object> map) {
        this.commonModel$container = map;
    }

    @Override // X.InterfaceC405140Fnp
    public void setInitContainer() {
        this.isInitContainer.compareAndSet(false, true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hasSetSourceId ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.liteInfo, i);
        parcel.writeParcelable(this.poiStruct, i);
        parcel.writeParcelable(this.poiAnchorStruct, i);
        parcel.writeParcelable(this.poiAnchorStructV2, i);
        parcel.writeByte(this.openGrouponAutoV2 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.openUrlForPersonPageV2);
        parcel.writeInt(this.closeFriendSee);
        parcel.writeParcelable(this.poiBizStruct, i);
        parcel.writeString(this.eComVideoProduct);
        parcel.writeParcelable(this.poiMallCardStruct, i);
        parcel.writeParcelable(this.poiPatchStruct, i);
        parcel.writeString(this.aid);
        parcel.writeString(this.fp);
        parcel.writeByte(this.isBrief ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.commerceConfigDataList);
        parcel.writeString(this.storyUpload);
        parcel.writeStringList(this.actionAbility);
        parcel.writeByte(this.disableLongPressDialog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableCollect ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.starAtlasOrderId);
        parcel.writeParcelable(this.fromRawChallenge, i);
        if (this.followUpType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.followUpType.intValue());
        }
        parcel.writeInt(this.guideBtnType);
        parcel.writeByte(this.guideBtnShowing ? (byte) 1 : (byte) 0);
        parcel.writeString(this.desc);
        parcel.writeString(this.simpleDesc);
        parcel.writeLong(this.createTime);
        parcel.writeParcelable(this.author, i);
        parcel.writeParcelable(this.postUnreadNoticeInfo, i);
        parcel.writeParcelable(this.music, i);
        parcel.writeParcelable(this.musicPos, i);
        parcel.writeTypedList(this.challengeList);
        parcel.writeParcelable(this.video, i);
        parcel.writeTypedList(this.longVideos);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.userDigg);
        parcel.writeInt(this.diggClicked);
        parcel.writeInt(this.diggSelected);
        parcel.writeInt(this.collectClicked);
        parcel.writeInt(this.dislikeClicked);
        parcel.writeByte(this.lastAwemeInFamiliar ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isInteractQuestionnaire);
        parcel.writeString(this.dislikeType);
        parcel.writeByte(this.hasDislike ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecentCollect ? (byte) 1 : (byte) 0);
        if (this.chimeVideoShowTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.chimeVideoShowTime.longValue());
        }
        parcel.writeParcelable(this.statistics, i);
        parcel.writeParcelable(this.status, i);
        parcel.writeString(this.reactFrom);
        parcel.writeString(this.reactOrigin);
        parcel.writeByte(this.showStickerGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.reactView);
        parcel.writeParcelable(this.bonus, i);
        parcel.writeParcelable(this.commerceStickerInfo, i);
        parcel.writeParcelable(this.videoControl, i);
        parcel.writeStringList(this.geofencingRegions);
        parcel.writeByte(this.shouldOpenAdReport ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.muteSwitch);
        parcel.writeInt(this.distributeType);
        parcel.writeByte(this.selectedAsEffectCover ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.collectionCornerMark);
        parcel.writeString(this.cameraFilterId);
        parcel.writeInt(this.liveAtStatusStart);
        parcel.writeByte(this.cantDrawLiveStatus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMobliveAtStatusClick ? (byte) 1 : (byte) 0);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Pair<Long, Long> pair = this.liveAtRoomUserId;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(pair, i, parcel);
        parcel.writeByte(this.hasSubmitAdFeedback ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRelatedVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isUserInterestedTag ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.sortInfo, i);
        parcel.writeByte(this.isC2RecallCard ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.shouldVsCommentShow);
        parcel.writeInt(this.shouldVsBarShow);
        parcel.writeInt(this.isFromSort);
        parcel.writeInt(this.shownOnOtherPages);
        parcel.writeParcelable(this.filterDetail, i);
        parcel.writeParcelable(this.commentFeedOuterComment, i);
        parcel.writeParcelable(this.commentFeedOuterAweme, i);
        parcel.writeInt(this.exposureStatusForIM);
        if (this.cacheSocialCameraFollow == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cacheSocialCameraFollow.intValue());
        }
        parcel.writeParcelable(this.logPb, i);
        parcel.writeString(this.alienCardSource);
        parcel.writeByte(this.blockAwemeUpdateForSplashAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.publishedSuccess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPublishPreview ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isInPreviewMixRoom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mentionItemStatus);
        parcel.writeString(this.extra);
        parcel.writeString(this.jsonExtra);
        parcel.writeInt(this.rate);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeLong(this.commentGid);
        parcel.writeTypedList(this.textVideoLabels);
        parcel.writeTypedList(this.textTopLabels);
        parcel.writeTypedList(this.videoLabels);
        parcel.writeTypedList(this.coverLabels);
        parcel.writeInt(this.isHashTag);
        parcel.writeInt(this.awemeType);
        parcel.writeInt(this.isEcomAweme);
        parcel.writeInt(this.learningCardType);
        parcel.writeInt(this.externalType);
        parcel.writeByte(this.isStudyContent ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adAwemeSource);
        parcel.writeParcelable(this.specialSticker, i);
        parcel.writeParcelable(this.relationLabel, i);
        parcel.writeParcelable(this.feedRelationLabel, i);
        parcel.writeByte(this.cmtSwt ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.streamUrlModel, i);
        parcel.writeString(this.title);
        parcel.writeByte(this.isPgcShow ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.imageInfos);
        parcel.writeParcelable(this.awemeRiskModel, i);
        parcel.writeParcelable(this.descendantsModel, i);
        parcel.writeInt(this.collectStatus);
        parcel.writeInt(this.scenario);
        parcel.writeByte(this.lawCriticalCountry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canPlay ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.commentSetting);
        parcel.writeInt(this.reactSetting);
        parcel.writeInt(this.duetSetting);
        parcel.writeInt(this.disableRelationBar);
        parcel.writeTypedList(this.mSimplePromotions);
        parcel.writeParcelable(this.activityPendant, i);
        parcel.writeParcelable(this.promotionOtherInfo, i);
        parcel.writeTypedList(this.position);
        parcel.writeTypedList(this.uniqidPosition);
        parcel.writeTypedList(this.nicknamePosition);
        parcel.writeParcelable(this.room, i);
        parcel.writeString(this.stickerIDs);
        parcel.writeString(this.uploadMiscInfoStructStr);
        parcel.writeInt(this.takeDownReason);
        parcel.writeString(this.takeDownDesc);
        parcel.writeParcelable(this.activity, i);
        parcel.writeParcelable(this.fromAweme, i);
        parcel.writeParcelable(this.forwardItem, i);
        parcel.writeString(this.forwardItemId);
        parcel.writeString(this.groupId);
        parcel.writeString(this.forwardCommentId);
        parcel.writeString(this.preForwardId);
        parcel.writeByte(this.preventDownload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.region);
        parcel.writeParcelable(this.microAppInfo, i);
        parcel.writeParcelable(this.gameInfo, i);
        parcel.writeByte(this.isProhibited ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mCommerceVideoAuthInfo, i);
        parcel.writeParcelable(this.hotSearchInfo, i);
        parcel.writeParcelable(this.hotListStruct, i);
        parcel.writeParcelable(this.hotSearchInfoStruct, i);
        parcel.writeParcelable(this.bannerTip, i);
        parcel.writeParcelable(this.cellHotSpotData, i);
        parcel.writeByte(this.isOgcAweme ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mLiveAwesomeSplashInfo, i);
        parcel.writeParcelable(this.mRoomFeedCellStruct, i);
        parcel.writeByte(this.isHorizontal ? (byte) 1 : (byte) 0);
        parcel.writeString(this.liveReaSon);
        parcel.writeString(this.imageCommentId);
        parcel.writeString(this.videoFeedTag);
        parcel.writeInt(this.isPreview);
        parcel.writeByte(this.isJumpDetailVideoErrorType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFamiliar ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isFamiliarGroup);
        parcel.writeParcelable(this.familiarGroup, i);
        parcel.writeByte(this.needMarkFriend ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.adCandidatesList);
        parcel.writeString(this.candidateSrc);
        parcel.writeParcelable(this.feedLabelCandidate, i);
        parcel.writeString(this.hotSpot);
        parcel.writeString(this.parentHotSpot);
        parcel.writeString(this.spotAid);
        parcel.writeTypedList(this.spotDiscussList);
        AutoParcelManager autoParcelManager2 = AutoParcelManager.getInstance();
        Object obj = this.productPromotionLiveData;
        autoParcelManager2.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        AutoParcelManager autoParcelManager3 = AutoParcelManager.getInstance();
        Object obj2 = this.mallVideoLiveCardData;
        autoParcelManager3.getClass();
        AutoParcelManager.LIZJ(obj2, i, parcel);
        AutoParcelManager autoParcelManager4 = AutoParcelManager.getInstance();
        Object obj3 = this.commerceFeedData;
        autoParcelManager4.getClass();
        AutoParcelManager.LIZJ(obj3, i, parcel);
        AutoParcelManager autoParcelManager5 = AutoParcelManager.getInstance();
        Object obj4 = this.innerFeedProductDetailData;
        autoParcelManager5.getClass();
        AutoParcelManager.LIZJ(obj4, i, parcel);
        parcel.writeString(this.hiddenVideoInfo);
        parcel.writeByte(this.hiddenVideoInfoClicked ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.spotIntervenedItemInfo, i);
        parcel.writeString(this.nearbyHotLabel);
        parcel.writeString(this.nearbyItemInfo);
        parcel.writeString(this.nearbyBizParams);
        parcel.writeString(this.lifeVideoFavoriteInfo);
        parcel.writeString(this.briefAweme);
        parcel.writeString(this.lifeVideoCollectInfo);
        parcel.writeParcelable(this.grouponLargeCard, i);
        parcel.writeByte(this.hasPlayFinshed ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cloudGame, i);
        parcel.writeByte(this.cloudGameValidLastTime ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.linkMatch, i);
        parcel.writeParcelable(this.suggestWords, i);
        parcel.writeByte(this.isLastInSpot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFirstInSpot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFirstVideoInSpot ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.spotType);
        parcel.writeByte(this.shouldStopAweme ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isTalentAweme ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromDouPlusGuideAnimate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromDouPlusBubbleGuide ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.downloadWithoutWatermark ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mixInfo, i);
        parcel.writeTypedList(this.recommendCompilationList);
        parcel.writeLong(this.relatedLiveCreateTime);
        parcel.writeParcelable(this.nearbyCircleTip, i);
        parcel.writeParcelable(this.mallLiveResourceInfo, i);
        parcel.writeByte(this.hideMixEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.storyGroup, i);
        parcel.writeInt(this.isStory);
        parcel.writeString(this.city);
        parcel.writeInt(this.storyTtl);
        parcel.writeString(this.storyTtlLabel);
        parcel.writeString(this.hasInsertCreateTime);
        parcel.writeParcelable(this.visionSearch, i);
        parcel.writeInt(this.boostStatus);
        parcel.writeString(this.storyWrappedAwemeId);
        parcel.writeString(this.folderId);
        parcel.writeParcelable(this.videoMaskInfo, i);
        parcel.writeParcelable(this.linkAdData, i);
        parcel.writeInt(this.adLinkType);
        parcel.writeByte(this.enableTopView ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFirstVideo ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.visualSearchSameStyleProduct, i);
        parcel.writeParcelable(this.productCard, i);
        parcel.writeString(this.promotionData);
        parcel.writeString(this.replayData);
        parcel.writeParcelable(this.feedShopCardStruct, i);
        parcel.writeParcelable(this.liveRoomStruct, i);
        if (this.liveUnSelectTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.liveUnSelectTime.longValue());
        }
        if (this.previewSelectTimes == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.previewSelectTimes.longValue());
        }
        parcel.writeByte(this.liveFeedFilterNoNeed ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.newLiveRoomData, i);
        parcel.writeByte(this.isCanCache ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPreloadScroll ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.questionnaireState);
        parcel.writeInt(this.adDescMaxLines);
        parcel.writeByte(this.adDescHandle ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFakeResponse ? (byte) 1 : (byte) 0);
        parcel.writeString(this.repostFromGroupId);
        parcel.writeString(this.repostFromUserId);
        parcel.writeString(this.playletFromGroupId);
        parcel.writeInt(this.ceOuterVV);
        parcel.writeByte(this.outBlock ? (byte) 1 : (byte) 0);
        parcel.writeString(this.longVideoFromGroupId);
        parcel.writeParcelable(this.adPlayletExtraInfo, i);
        parcel.writeParcelable(this.feedAdPlayletExtraInfo, i);
        parcel.writeParcelable(this.feedAdForcePlayletExtraInfo, i);
        parcel.writeMap(this.playletSourceExtraMob);
        parcel.writeString(this.isBargeInPlaylet);
        parcel.writeParcelable(this.poiAnchorDataWrapper, i);
        parcel.writeMap(this.poiOpenDetailParams);
        parcel.writeByte(this.routerToDetailFromAnchorCard ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.date);
        parcel.writeLong(this.localCreateTime);
        parcel.writeParcelable(this.labelLarge, i);
        parcel.writeParcelable(this.labelPrivate, i);
        parcel.writeParcelable(this.labelThumb, i);
        parcel.writeTypedList(this.textExtra);
        parcel.writeInt(this.isTop);
        parcel.writeInt(this.liveAuthorLabelStyle);
        parcel.writeParcelable(this.labelTop, i);
        parcel.writeParcelable(this.originAuthor, i);
        parcel.writeParcelable(this.musicStarter, i);
        parcel.writeString(this.mLabelOriginAuthorText);
        parcel.writeString(this.mLabelMusicStarterText);
        parcel.writeInt(this.originalPos);
        parcel.writeString(this.distance);
        parcel.writeString(this.distanceRaw);
        parcel.writeInt(this.distanceType);
        parcel.writeInt(this.anchorShowDistanceTag);
        parcel.writeParcelable(this.nearbyPeopleEnterInfo, i);
        parcel.writeString(this.noneNearbyToast);
        parcel.writeString(this.landingPage);
        parcel.writeByte(this.isAd ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.asyncAdInfo, i);
        parcel.writeParcelable(this.awemeMarketInfo, i);
        parcel.writeByte(this.isVr ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRelieve ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isChimeVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.adSchedule);
        parcel.writeParcelable(this.xiGuaTask, i);
        parcel.writeParcelable(this.preload, i);
        parcel.writeLong(this.feedCount);
        parcel.writeInt(this.pullType);
        parcel.writeInt(this.feedFetchCount);
        parcel.writeInt(this.isEffectDesigner);
        parcel.writeParcelable(this.dcdVideoExtra, i);
        parcel.writeParcelable(this.awemeACLShareInfo, i);
        parcel.writeString(this.promotePublishType);
        parcel.writeByte(this.isFantasy ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withPromotionalMusic ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.stickerEntranceInfo, i);
        parcel.writeParcelable(this.templateInfo, i);
        parcel.writeString(this.starRecommendTag);
        parcel.writeString(this.adOrderId);
        parcel.writeTypedList(this.interactStickerStructs);
        parcel.writeParcelable(this.flashMobLabel, i);
        parcel.writeString(this.activityId);
        parcel.writeString(this.newSourceType);
        parcel.writeString(this.newSourceId);
        parcel.writeParcelable(this.anchor, i);
        parcel.writeTypedList(this.anchors);
        parcel.writeParcelable(this.anchorInfo, i);
        parcel.writeParcelable(this.awemeNationalTask, i);
        parcel.writeParcelable(this.videoReplyStruct, i);
        parcel.writeInt(this.recommendCardType);
        parcel.writeParcelable(this.localExposure, i);
        parcel.writeParcelable(this.recommendCollectStruct, i);
        parcel.writeString(this.exposureTextOnCover);
        parcel.writeByte(this.hasSyncForwardAweme ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.haveDashboard ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.liveWindowShowTime);
        parcel.writeByte(this.isLiveReplay ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.newLabel);
        parcel.writeLong(this.liveId);
        parcel.writeTypedList(this.mNewRelationLabel);
        parcel.writeParcelable(this.detailLivePreviewStatus, i);
        parcel.writeParcelable(this.starAtlasInfo, i);
        parcel.writeTypedList(this.familiarRecommendUser);
        parcel.writeString(this.descLanguage);
        parcel.writeParcelable(this.floatingCardInfo, i);
        parcel.writeStringList(this.originCommentIds);
        parcel.writeByte(this.hasVisionSearchEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.teenMinorKonwledge, i);
        parcel.writeParcelable(this.teenSearchBoxInfo, i);
        parcel.writeParcelable(this.teenGrootBarInfo, i);
        parcel.writeParcelable(this.teenRelatedSearch, i);
        parcel.writeInt(this.teenPublishIconType);
        parcel.writeInt(this.teenItemSourceType);
        if (this.isCardMode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isCardMode.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.teenAnchorInfo, i);
        parcel.writeParcelable(this.teenAlbumInfo, i);
        parcel.writeParcelable(this.teenHotSpot, i);
        parcel.writeInt(this.teenCollectStatus);
        parcel.writeString(this.teenForceInsertId);
        parcel.writeString(this.teenBoostId);
        parcel.writeString(this.teenSearchTag);
        parcel.writeParcelable(this.teenBottomBar, i);
        parcel.writeTypedList(this.teenInteractStickers);
        if (this.isSubscribeViewed == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isSubscribeViewed.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.needVisionSearchEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.userProfileInitInfo, i);
        parcel.writeString(this.exposureCoverText);
        parcel.writeString(this.exposureDetailText);
        parcel.writeByte(this.isForcePlaced ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.searchPosition);
        parcel.writeInt(this.originSearchPosition);
        parcel.writeInt(this.feedLiveExtendShowing);
        parcel.writeInt(this.searchPositionToInternal);
        parcel.writeString(this.slideMethod);
        parcel.writeString(this.playSlideMethod);
        parcel.writeLong(this.playletTotalEpisode);
        parcel.writeInt(this.seriesShowFailReasonCategories);
        parcel.writeInt(this.seriesShowFailReasonDetail);
        parcel.writeInt(this.offlineType);
        parcel.writeLong(this.offlineCacheTime);
        parcel.writeByte(this.offlineCacheFromDisk ? (byte) 1 : (byte) 0);
        parcel.writeString(this.searchFeedType);
        parcel.writeParcelable(this.mSearchData, i);
        parcel.writeString(this.originTextDesc);
        parcel.writeTypedList(this.originTextExtra);
        parcel.writeString(this.customizedPropInfo);
        parcel.writeString(this.requestId);
        parcel.writeInt(this.awemePosition);
        parcel.writeInt(this.originAwemePosition);
        parcel.writeString(this.slotId);
        parcel.writeString(this.mCurrCityCollectionName);
        parcel.writeString(this.mNextCityCollectionName);
        parcel.writeString(this.mCityId);
        parcel.writeString(this.mTabId);
        parcel.writeString(this.mCollectionId);
        parcel.writeByte(this.isCollectionType ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mVideoSource);
        parcel.writeString(this.shareUniqueId);
        parcel.writeInt(this.mConcatAndUploadState);
        parcel.writeParcelable(this.awemeControl, i);
        parcel.writeParcelable(this.poiOpCardStruct, i);
        parcel.writeParcelable(this.adNearbyCardStruct, i);
        parcel.writeParcelable(this.simplePoiInfoStruct, i);
        parcel.writeParcelable(this.challengeCardStruct, i);
        parcel.writeParcelable(this.nearbyCardStruct, i);
        parcel.writeTypedList(this.nearbyCoverComments);
        parcel.writeParcelable(this.nearbyLifeCardStruct, i);
        parcel.writeParcelable(this.nearbyLocalRecommendCard, i);
        parcel.writeParcelable(this.relatedSearchBar, i);
        parcel.writeString(this.rateScore);
        parcel.writeInt(this.nearbyLevel);
        parcel.writeMap(this.mMobParams);
        parcel.writeString(this.challengeId);
        parcel.writeTypedList(this.hybridLabels);
        parcel.writeParcelable(this.relationRecommendInfo, i);
        parcel.writeString(this.repostGroupId);
        parcel.writeString(this.repostUserId);
        parcel.writeParcelable(this.searchExtraStruct, i);
        parcel.writeParcelable(this.exposeSharer, i);
        parcel.writeInt(this.anchorType);
        parcel.writeInt(this.standardAnchorType);
        parcel.writeInt(this.showCommonAnchorType);
        parcel.writeString(this.liveType);
        parcel.writeByte(this.reportAction ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCompleted ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shareUserNickName);
        parcel.writeString(this.shareUserId);
        parcel.writeInt(this.teenVideo);
        parcel.writeByte(this.strongGuideAfterPublish ? (byte) 1 : (byte) 0);
        if (this.duration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.duration.intValue());
        }
        parcel.writeParcelable(this.gdAd, i);
        parcel.writeParcelable(this.redPacket, i);
        parcel.writeParcelable(this.labelFriend, i);
        parcel.writeString(this.sortLabel);
        parcel.writeTypedList(this.commentList);
        if (this.authorUserId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.authorUserId.longValue());
        }
        if (this.bodydanceScore == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bodydanceScore.intValue());
        }
        parcel.writeStringList(this.geofencing);
        if (this.vrType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.vrType.intValue());
        }
        parcel.writeTypedList(this.promotions);
        parcel.writeString(this.segmentLongitudes);
        parcel.writeString(this.segmentLatitudes);
        parcel.writeTypedList(this.challengePosition);
        parcel.writeParcelable(this.gestureRedPacket, i);
        parcel.writeParcelable(this.stickerDetail, i);
        parcel.writeString(this.openPlatformName);
        parcel.writeParcelable(this.openPlatformInfo, i);
        parcel.writeString(this.simplePromotions);
        parcel.writeString(this.simpleShopSeeding);
        parcel.writeParcelable(this.aclInfo, i);
        parcel.writeParcelable(this.vpaInfo, i);
        if (this.withSurvey == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.withSurvey.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.itemStitch == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.itemStitch.intValue());
        }
        parcel.writeParcelable(this.shareTask, i);
        parcel.writeParcelable(this.rapidRedPacket, i);
        if (this.mediaSimid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.mediaSimid.intValue());
        }
        if (this.mediaSimilarId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.mediaSimilarId.longValue());
        }
        if (this.isTextMode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isTextMode.intValue());
        }
        parcel.writeParcelable(this.videoRedPacketInfo, i);
        if (this.isInScope == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isInScope.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.tc21LightUp, i);
        parcel.writeParcelable(this.toutiaoReadingBar, i);
        if (this.isCreator == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isCreator.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.xiguaRelatedBar, i);
        parcel.writeParcelable(this.ancestorInfo, i);
        parcel.writeParcelable(this.videoSafetyCheckControl, i);
        parcel.writeInt(this.vsDistributeType);
        parcel.writeParcelable(this.enterpriseInfo, i);
        parcel.writeParcelable(this.episodeStruct, i);
        parcel.writeParcelable(this.vsBar, i);
        parcel.writeParcelable(this.familiarActivity, i);
        parcel.writeByte(this.searchRecalled ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.searchVideoPhData, i);
        parcel.writeParcelable(this.douDiscountMixInfo, i);
        parcel.writeParcelable(this.effectGuide, i);
        parcel.writeTypedList(this.images);
        parcel.writeTypedList(this.relationLabels);
        parcel.writeTypedList(this.commerceTopLabels);
        parcel.writeParcelable(this.commerceBelowLabel, i);
        if (this.horizontalType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.horizontalType.intValue());
        }
        parcel.writeString(this.duetOriginItemId);
        parcel.writeString(this.guideBtnText);
        parcel.writeParcelable(this.questionnaire, i);
        parcel.writeParcelable(this.fakeHorizontalInfo, i);
        parcel.writeParcelable(this.mixFlowParam, i);
        parcel.writeParcelable(this.rewardStatistics, i);
        parcel.writeString(this.guideBtnConfig);
        parcel.writeString(this.guideBtnSchema);
        parcel.writeParcelable(this.circleInfo, i);
        parcel.writeParcelable(this.seriesInfo, i);
        parcel.writeParcelable(this.seriesPaidInfo, i);
        parcel.writeParcelable(this.xiguaIncomeBar, i);
        parcel.writeParcelable(this.boostInfo, i);
        parcel.writeByte(this.isAwemeInSystemSeeLaterCollects ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isMeteor);
        parcel.writeInt(this.hasViewed);
        parcel.writeString(this.shareFrom);
        if (this.itemShare == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.itemShare.intValue());
        }
        parcel.writeParcelable(this.recommendTemplate, i);
        if (this.storySourceType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.storySourceType.intValue());
        }
        if (this.isKaraoke == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isKaraoke.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.showFollowButton, i);
        parcel.writeParcelable(this.impressionData, i);
        parcel.writeString(this.geohash);
        parcel.writeParcelable(this.poiFootprintInfo, i);
        parcel.writeString(this.diggBtnType);
        parcel.writeString(this.quickCommentType);
        parcel.writeTypedList(this.socialTagList);
        if (this.showSocialTagArraw == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showSocialTagArraw.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.feedDiversitySurvey, i);
        parcel.writeString(this.storySectionId);
        parcel.writeString(this.libfinsertTaskId);
        parcel.writeString(this.boostHistoryId);
        parcel.writeParcelable(this.livePaidRoom, i);
        parcel.writeParcelable(this.relatedRecom, i);
        parcel.writeString(this.relatedRecomFeedback);
        parcel.writeParcelable(this.textCopyParams, i);
        parcel.writeParcelable(this.singleImage, i);
        parcel.writeParcelable(this.nearbyEcomEntranceInfo, i);
        parcel.writeInt(this.commentAggregation);
        parcel.writeParcelable(this.guideBtn, i);
        parcel.writeParcelable(this.commerceBtn, i);
        parcel.writeMap(this.searchLogFromServer);
        parcel.writeLong(this.fansGroupDigCount);
        parcel.writeString(this.recommendInfo);
        parcel.writeParcelable(this.duetOriginItem, i);
        if (this.duetAggregateInMusicTab == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.duetAggregateInMusicTab.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isDuetSing == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isDuetSing.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.liveFeedbackCard, i);
        parcel.writeLong(this.duetCount);
        parcel.writeInt(this.feedbackStatus);
        if (this.isTemplateAuthorSelf == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isTemplateAuthorSelf.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.noSelectedMusic == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.noSelectedMusic.intValue());
        }
        parcel.writeParcelable(this.createTimeConfig, i);
        parcel.writeParcelable(this.segmentJump, i);
        parcel.writeParcelable(this.videoAbstract, i);
        parcel.writeParcelable(this.videoFullText, i);
        parcel.writeParcelable(this.commentPermissionInfo, i);
        parcel.writeString(this.addicInfo);
        parcel.writeParcelable(this.antiAddictionMask, i);
        if (this.isMultiContent == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isMultiContent.intValue());
        }
        if (this.categoryDa == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.categoryDa.intValue());
        }
        parcel.writeParcelable(this.feedEventCardInfo, i);
        parcel.writeParcelable(this.nearbyTabBubble, i);
        parcel.writeTypedList(this.standardBarInfoList);
        parcel.writeTypedList(this.imgBitrate);
        if (this.showMusicCollectButton == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showMusicCollectButton.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.musicDisplayMappingTitle);
        parcel.writeParcelable(this.sharedItem, i);
        parcel.writeString(this.fullscreenStrategy);
        parcel.writeString(this.webRawData);
        parcel.writeTypedList(this.originalImages);
        parcel.writeString(this.extraInfo);
        parcel.writeParcelable(this.admireAuth, i);
        parcel.writeString(this.pressPanelInfo);
        parcel.writeParcelable(this.relevantLive, i);
        parcel.writeParcelable(this.diggLottie, i);
        parcel.writeParcelable(this.relatedMusicAnchor, i);
        parcel.writeParcelable(this.imageAlbumMusicInfo, i);
        parcel.writeTypedList(this.videoTag);
        parcel.writeInt(this.recallType);
        parcel.writeParcelable(this.knowledgeBar, i);
        parcel.writeString(this.knowledgeExtra);
        parcel.writeString(this.itemPitayaParam);
        parcel.writeString(this.feedItemPitayaParam);
        parcel.writeParcelable(this.commentToutiaoReadingBar, i);
        parcel.writeParcelable(this.itemProductRelatedInfo, i);
        parcel.writeParcelable(this.hotComment, i);
        parcel.writeString(this.ecomVideoSampleInfo);
        parcel.writeParcelable(this.similarProductEntranceInfo, i);
        parcel.writeInt(this.existsInCollectionFolder);
        parcel.writeParcelable(this.fansToolBar, i);
        parcel.writeParcelable(this.commentXiguaRelatedBar, i);
        parcel.writeList(this.musicGuidanceTagList);
        parcel.writeInt(this.storyTtlMinute);
        parcel.writeParcelable(this.fromNearbyBar, i);
        parcel.writeParcelable(this.channelGuideStruct, i);
        parcel.writeParcelable(this.friendWatchExtraInfo, i);
        parcel.writeParcelable(this.hangoutCardStruct, i);
        parcel.writeParcelable(this.shareLocalData, i);
        if (this.hasEcomLiveParsered == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasEcomLiveParsered.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isEcomLive == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isEcomLive.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.hasMetaInfosParsered == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasMetaInfosParsered.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.hasVideoTagsV2Parsered == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasVideoTagsV2Parsered.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.hasScoreInfosParsered == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasScoreInfosParsered.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeMap(this.scoreInfos);
        if (this.hasTagStrParsered == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasTagStrParsered.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.tagStr);
        parcel.writeString(this.satiParamForPitaya);
        parcel.writeTypedList(this.chapterList);
        parcel.writeParcelable(this.originalAudio, i);
        parcel.writeLong(this.userDiggedEmoji);
        parcel.writeParcelable(this.feedComponentCrtl, i);
        parcel.writeParcelable(this.feedComponentHideCtrl, i);
        parcel.writeParcelable(this.componentInfo, i);
        parcel.writeParcelable(this.videoDiaryInfo, i);
        parcel.writeString(this.ipAttribution);
        parcel.writeParcelable(this.dislikeReasonList, i);
        parcel.writeParcelable(this.videoNodeInfo, i);
        parcel.writeString(this.xiguaExtraInfo);
        parcel.writeByte(this.isOriginText ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cooperationInfo, i);
        parcel.writeInt(this.showCollectHint);
        parcel.writeParcelable(this.feedCommentConfig, i);
        parcel.writeParcelable(this.recommendReasonData, i);
        parcel.writeParcelable(this.relatedVideo, i);
        parcel.writeByte(this.isImageBeat ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.musicPromoteCommentAnchor, i);
        parcel.writeParcelable(this.addicData, i);
        parcel.writeParcelable(this.addictionInfo, i);
        AutoParcelManager autoParcelManager6 = AutoParcelManager.getInstance();
        AtomicBoolean atomicBoolean = this.isAddictInfoInit;
        autoParcelManager6.getClass();
        AutoParcelManager.LIZJ(atomicBoolean, i, parcel);
        parcel.writeByte(this.isDeleteWhenLoadMoreOnRecommendPage ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cfGroup, i);
        parcel.writeInt(this.cfItemType);
        parcel.writeString(this.skiiVisibilityLabel);
        parcel.writeTypedList(this.dislikeDimensionList);
        parcel.writeParcelable(this.photoSearchEntrance, i);
        parcel.writeLong(this.listenVideoStatus);
        parcel.writeParcelable(this.danmakuConbtrol, i);
        parcel.writeParcelable(this.danmakuControl, i);
        parcel.writeInt(this.itemOrder);
        parcel.writeByte(this.isLifeItem ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commerceTracker);
        parcel.writeParcelable(this.hangoutTagInfo, i);
        parcel.writeParcelable(this.mainArchCommon, i);
        parcel.writeParcelable(this.lvideoBrief, i);
        parcel.writeParcelable(this.followUnreadEntrance, i);
        parcel.writeParcelable(this.componentInfoV2, i);
        parcel.writeTypedList(this.commonBarInfo);
        parcel.writeParcelable(this.itemWarnNotification, i);
        parcel.writeParcelable(this.lifeSpuCard, i);
        parcel.writeParcelable(this.extraInfoJSON, i);
        parcel.writeString(this.previewTitle);
        parcel.writeInt(this.previewVideoStatus);
        parcel.writeParcelable(this.nowPostInfo, i);
        parcel.writeParcelable(this.shareRiskWarning, i);
        parcel.writeInt(this.hasRelatedRec);
        parcel.writeInt(this.nowPostType);
        parcel.writeByte(this.fastComment ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.jumpTabInfoList);
        parcel.writeParcelable(this.relatedRecLabel, i);
        parcel.writeParcelable(this.remindIcon, i);
        parcel.writeParcelable(this.guideSceneInfo, i);
        parcel.writeString(this.profileUid);
        parcel.writeString(this.profileSecUid);
        parcel.writeParcelable(this.clipPaging, i);
        parcel.writeParcelable(this.animatedImageInfo, i);
        parcel.writeParcelable(this.vtagSearch, i);
        parcel.writeParcelable(this.yummeStatisticsInfo, i);
        parcel.writeParcelable(this.pushPermissionButton, i);
        parcel.writeInt(this.itemMaskStatus);
        parcel.writeByte(this.showMixCollectHint ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.authorMaskTag);
        parcel.writeParcelable(this.bookBar, i);
        parcel.writeInt(this.userCertLabel);
        parcel.writeByte(this.fromPlacerInsert ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.lightWeightSurveyInfo, i);
        parcel.writeByte(this.isSharePost ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.relatedCollectsInfo, i);
        parcel.writeInt(this.hasBusinessProp);
        parcel.writeParcelable(this.relatedXiguaGuide, i);
        if (this.userRecommendStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.userRecommendStatus.intValue());
        }
        parcel.writeParcelable(this.imageComment, i);
        parcel.writeParcelable(this.preAggregationInfo, i);
        parcel.writeParcelable(this.visualSearchInfo, i);
        parcel.writeStringList(this.ttsIdList);
        parcel.writeStringList(this.refTtsIdList);
        parcel.writeStringList(this.voiceModifyIdList);
        parcel.writeStringList(this.refVoiceModifyIdList);
        parcel.writeParcelable(this.nearbyFeedDualAnchorInfo, i);
        parcel.writeParcelable(this.nearbyVideoAttribute, i);
        parcel.writeParcelable(this.grouponDualRoomInfoStruct, i);
        parcel.writeParcelable(this.lifeMallFeedInfo, i);
        parcel.writeString(this.grouponTransJson);
        parcel.writeString(this.nearbyTrackParam);
        parcel.writeString(this.authenticationToken);
        parcel.writeParcelable(this.awemeListenStruct, i);
        parcel.writeParcelable(this.articleInfo, i);
        parcel.writeByte(this.isItemRoundedCorner ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.shootCameraSource);
        parcel.writeParcelable(this.relatedVideoExtra, i);
        parcel.writeParcelable(this.videoGameDataChannelConfig, i);
        parcel.writeParcelable(this.poiDcardStruct, i);
        parcel.writeInt(this.hasEcomGoodsCard);
        parcel.writeParcelable(this.fallCardStruct, i);
        parcel.writeTypedList(this.dislikeDimensionListV2);
        parcel.writeByte(this.isMomentFromCache ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.anchorList, i);
        parcel.writeString(this.ecoSystemQuestion);
        parcel.writeParcelable(this.ecoSystemSurveyInfo, i);
        parcel.writeParcelable(this.linkDiggData, i);
        parcel.writeParcelable(this.hotsoonInfoAweme, i);
        parcel.writeParcelable(this.guideBtnDump, i);
        parcel.writeParcelable(this.imageRelatedCard, i);
        parcel.writeParcelable(this.distributeCircle, i);
        parcel.writeParcelable(this.dcmInfo, i);
        parcel.writeInt(this.skiiFirst);
        parcel.writeString(this.videoEcomProductInfo);
        parcel.writeDouble(this.lowActiveRecommendShareScoreRate);
        parcel.writeParcelable(this.authorAbInfo, i);
        parcel.writeParcelable(this.imShare, i);
        parcel.writeString(this.ecomVideoBusinessParams);
        parcel.writeParcelable(this.commentWordsRecommend, i);
        parcel.writeParcelable(this.effectGuideV2, i);
        parcel.writeInt(this.isGovMediaFeedComponentCtrl);
        parcel.writeInt(this.isHighShareRateFeed);
        parcel.writeInt(this.imageCropCtrl);
        parcel.writeTypedList(this.yummeRecreason);
        parcel.writeByte(this.isSlides ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isSlidesBeat);
        parcel.writeList(this.slidesMusicBeats);
        parcel.writeParcelable(this.specialImageInfo, i);
        parcel.writeInt(this.mediaType);
        parcel.writeParcelable(this.yummeMixInfo, i);
        parcel.writeTypedList(this.replySmartEmojis);
        parcel.writeString(this.hostRawData);
        parcel.writeByte(this.isHost ? (byte) 1 : (byte) 0);
        parcel.writeString(this.itemExpandData);
        parcel.writeByte(this.darkWatermarkEffect ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.chanFeedVideo, i);
        parcel.writeLong(this.activityVideoType);
        parcel.writeParcelable(this.liveAppointmentInfo, i);
        parcel.writeLong(this.liveAppointmentReserveNums);
        if (this.hasSubscribe == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasSubscribe.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.hasProfileInspiration ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.creatorDiagnose, i);
        parcel.writeInt(this.personalPageBottonDiagnoseStyle);
        parcel.writeParcelable(this.postReachModule, i);
        parcel.writeParcelable(this.postReachPatch, i);
        parcel.writeParcelable(this.aigcInfo, i);
        parcel.writeStringList(this.createScaleType);
        parcel.writeString(this.collectWait2seeBtnText);
        parcel.writeInt(this.isImSharedUidRec);
        parcel.writeList(this.imSharedUidList);
        parcel.writeString(this.rawCommentData);
        parcel.writeByte(this.isImageBeatLoop ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.feedLabelShow);
        parcel.writeInt(this.feedButtonShow);
        parcel.writeByte(this.enableAffinityFastComment ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.videoInteractInfo, i);
        parcel.writeParcelable(this.ecomVideoInfo, i);
        parcel.writeParcelable(this.watchLaterInfo, i);
        parcel.writeParcelable(this.playProgress, i);
        parcel.writeInt(this.progressFrom);
        parcel.writeString(this.chimeInfo);
        parcel.writeByte(this.guideBtnCanShareToGroup ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoEcomSearchCardInfo);
        parcel.writeParcelable(this.universalFeedPopSurveyInfo, i);
        parcel.writeParcelable(this.enterpriseImInfo, i);
        parcel.writeString(this.favourRpNo);
        parcel.writeParcelable(this.selectEpisodeButton, i);
        parcel.writeByte(this.isSetBffVal ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.chargeInfo, i);
        parcel.writeParcelable(this.entertainmentProductInfo, i);
        parcel.writeString(this.caption);
        parcel.writeString(this.itemTitle);
        parcel.writeParcelable(this.grootBottomBarInfo, i);
        parcel.writeParcelable(this.chanFeedLive, i);
        parcel.writeString(this.flashMobSpeakId);
        parcel.writeByte(this.isUseMusic ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isShareBtnRecall);
        parcel.writeInt(this.shareBtnRecallType);
        parcel.writeString(this.shareRecExtra);
        parcel.writeParcelable(this.crowdPayControllerInfo, i);
        parcel.writeLong(this.original);
        parcel.writeParcelable(this.fastReplyData, i);
        parcel.writeParcelable(this.feedFlowControllerInfo, i);
        parcel.writeParcelable(this.recWordStruct, i);
        parcel.writeInt(this.chapterType);
        parcel.writeParcelable(this.chanFeedExtra, i);
        parcel.writeInt(this.publishWay);
        parcel.writeInt(this.searchHashtagLineBreaking);
        parcel.writeParcelable(this.xiguaBaseInfo, i);
        parcel.writeByte(this.markLargelyFollowing ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cfTextNotes);
        parcel.writeInt(this.isMomentStory);
        parcel.writeParcelable(this.relatedInfoStruct, i);
        parcel.writeLong(this.cfTextTtl);
        parcel.writeByte(this.isAutoPlay ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.musicCardInfo, i);
        parcel.writeLong(this.multiImagesAutoPlayState);
        parcel.writeParcelable(this.generalLabel, i);
        parcel.writeInt(this.chapterGenType);
        parcel.writeParcelable(this.wannaInterButton, i);
        parcel.writeString(this.commentCommonData);
        parcel.writeString(this.commentServerCommentData);
        parcel.writeString(this.musicDetailMoreItemRecallSource);
        parcel.writeByte(this.isFromAdAuth ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.friendRecommendInfo, i);
        parcel.writeByte(this.isRecentFriendItem ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAvoidGoldPendant ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.adChargeConfig, i);
        parcel.writeInt(this.pastMemorySubType);
        parcel.writeString(this.pastMemoryTitle);
        parcel.writeString(this.pastMemorySubTitle);
        parcel.writeParcelable(this.extendTemplateInfo, i);
        parcel.writeInt(this.incentiveItemType);
        parcel.writeString(this.respFrom);
        parcel.writeParcelable(this.imageInsCreationInfo, i);
        parcel.writeByte(this.enableCommentStickerRec ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.hasImageSticker);
        parcel.writeParcelable(this.watchLaterRecommendTips, i);
        parcel.writeParcelable(this.interactBar, i);
        parcel.writeParcelable(this.recommendChapterInfo, i);
        parcel.writeInt(this.recommendChapterApplyStatus);
        parcel.writeString(this.chapterAbstract);
        parcel.writeInt(this.chapterReviewStatus);
        parcel.writeByte(this.isChapterInfoChanged ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.removedIntroduction ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.convertAweme, i);
        parcel.writeInt(this.videoShareEditStatus);
        parcel.writeInt(this.is24Story);
        parcel.writeLong(this.cfRecheckTs);
        parcel.writeParcelable(this.imShortcutShareInfo, i);
        parcel.writeStringList(this.shareRankSecUidList);
        parcel.writeParcelable(this.lvideoAdChargeConfig, i);
        parcel.writeParcelable(this.adChargePassiveUnlockConfig, i);
        parcel.writeParcelable(this.lifeAnchorShowExtra, i);
        parcel.writeInt(this.hasImageTemplate);
        parcel.writeParcelable(this.commonButton, i);
        parcel.writeInt(this.isFriendPanel);
        parcel.writeParcelable(this.hotspotCommentEntrance, i);
        parcel.writeInt(this.friendInteraction);
        parcel.writeInt(this.aiCloneSwitch);
        parcel.writeInt(this.imageItemQualityLevel);
        parcel.writeTypedList(this.trendsInfos);
        parcel.writeParcelable(this.unifiedMusicGroup, i);
        parcel.writeParcelable(this.novelCommentBarInfo, i);
        parcel.writeString(this.smartEmojiExtra);
        parcel.writeParcelable(this.itemEpisodeInfo, i);
        parcel.writeParcelable(this.interactCard, i);
        parcel.writeParcelable(this.entertainmentUiConfig, i);
        parcel.writeParcelable(this.entVipChargeInfo, i);
        parcel.writeParcelable(this.entRightInfo, i);
        parcel.writeInt(this.certLabelStyle);
        parcel.writeParcelable(this.mediumAiCoverSmall, i);
        parcel.writeByte(this.hitN1Strategy ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.pcGuideChannelId);
        parcel.writeTypedList(this.chapterBarColor);
        parcel.writeParcelable(this.sharePostInfo, i);
        parcel.writeParcelable(this.lifeCommentTopBarInfo, i);
        parcel.writeParcelable(this.sharePostOriginItem, i);
        parcel.writeParcelable(this.sharePostOriginComment, i);
        parcel.writeParcelable(this.preAccessChargeInfo, i);
        parcel.writeParcelable(this.entLogExtra, i);
        parcel.writeByte(this.hideRecommendReason ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.flashMobTrends);
        parcel.writeInt(this.hasTrends);
        parcel.writeParcelable(this.commonAnchor, i);
        parcel.writeString(this.awemeTypeTags);
        parcel.writeString(this.originDuetResourceUri);
        parcel.writeString(this.triangleShareListRankMap);
        parcel.writeParcelable(this.seriesHighlight, i);
        parcel.writeParcelable(this.grantByStrategyConfig, i);
        parcel.writeByte(this.canCacheToLocal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showAddMateBtn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.recommendMate ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.musicEditButton, i);
        parcel.writeString(this.mateVideoTag);
        parcel.writeParcelable(this.hotspotLatestProgressEntrance, i);
        parcel.writeParcelable(this.douyinSelectRelatedStruct, i);
        parcel.writeParcelable(this.sicilyCommentBar, i);
        parcel.writeInt(this.commentProtectionMode);
        parcel.writeParcelable(this.trendsTopMusic, i);
        parcel.writeTypedList(this.mvInfo);
        parcel.writeParcelable(this.publishPlusAlienation, i);
        parcel.writeByte(this.isMultiTabMallCoinFeed ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ecomSceneID);
        parcel.writeString(this.ecomPreviouspage);
        parcel.writeString(this.effectSocialData);
        parcel.writeParcelable(this.lynxCardStruct, i);
        parcel.writeInt(this.originalAnchorType);
        parcel.writeParcelable(this.gofeedBizFields, i);
        parcel.writeParcelable(this.gameTagInfo, i);
        parcel.writeParcelable(this.componentControl, i);
        parcel.writeString(this.channelTrackParam);
        parcel.writeInt(this.disableCommentChunk);
        parcel.writeInt(this.testForBreaker);
        parcel.writeString(this.testForBreakerStr);
        parcel.writeParcelable(this.interactiveInfo, i);
        parcel.writeParcelable(this.seriesMaterialInfo, i);
        parcel.writeParcelable(this.seriesPlayInfo, i);
        parcel.writeByte(this.avoidFeedPendant ? (byte) 1 : (byte) 0);
        parcel.writeString(this.trendsEventTrack);
        parcel.writeInt(this.cfCanComment);
        parcel.writeInt(this.isNewShare);
        parcel.writeString(this.shootWay);
        parcel.writeParcelable(this.relatedVideoInfo, i);
        parcel.writeParcelable(this.lifePoiFeedButtonBarInfo, i);
        parcel.writeParcelable(this.entPaidTouchPointInfo, i);
        parcel.writeParcelable(this.selectModelCover, i);
        parcel.writeString(this.liveSortInfo);
        parcel.writeInt(this.isStrangerStory);
        parcel.writeParcelable(this.chapterData, i);
        parcel.writeParcelable(this.tcrMatchSeriesInfo, i);
        parcel.writeParcelable(this.aiSearchStruct, i);
        parcel.writeString(this.followMaterialInfo);
        parcel.writeParcelable(this.selectUgBar, i);
        parcel.writeInt(this.isAvatarLive);
        parcel.writeString(this.avatarInfo);
        parcel.writeParcelable(this.sicilyCarouselBarInfo, i);
        parcel.writeParcelable(this.entertainmentVideoPaidWay, i);
        parcel.writeParcelable(this.debugLabel, i);
        parcel.writeInt(this.entertainmentVideoType);
        parcel.writeParcelable(this.entertainmentPreviewConfig, i);
        parcel.writeParcelable(this.ecomNonCartComponentStruct, i);
        parcel.writeParcelable(this.galileoPadTextcrop, i);
        parcel.writeParcelable(this.metaInfo, i);
        parcel.writeParcelable(this.claInfo, i);
        parcel.writeInt(this.isLivePhoto);
        parcel.writeParcelable(this.ugcTrendsGameInfo, i);
        parcel.writeParcelable(this.seriesUgTask, i);
        parcel.writeString(this.entertainmentRecommendInfo);
        parcel.writeParcelable(this.entVideoDetail, i);
        parcel.writeInt(this.isMomentHistory);
        parcel.writeInt(this.cfAssetsType);
        parcel.writeInt(this.storyDisableComment);
        parcel.writeParcelable(this.pauseModalInfo, i);
        parcel.writeParcelable(this.keyClip, i);
        parcel.writeParcelable(this.seriesBasicInfo, i);
        parcel.writeByte(this.isMockFeedCard ? (byte) 1 : (byte) 0);
        parcel.writeString(this.highlightsContentId);
        parcel.writeInt(this.playletCardType);
        parcel.writeParcelable(this.imMsgPost, i);
        parcel.writeInt(this.isNewTextMode);
        parcel.writeParcelable(this.coverImprData, i);
        parcel.writeStringList(this.relatedSuggestWord);
        parcel.writeParcelable(this.selectAiBar, i);
        parcel.writeInt(this.selectAnchorExpandedContent);
        parcel.writeParcelable(this.douyinPCHighlight, i);
        parcel.writeInt(this.isDynamicTemplate);
        parcel.writeString(this.dynamicTemplateTransitionPath);
        parcel.writeByte(this.isMusicBackup ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.insertionAdConfig, i);
        parcel.writeInt(this.douplusUserType);
        parcel.writeStringList(this.interestPoints);
        parcel.writeString(this.webOperationInfo);
        parcel.writeLong(this.captionTemplateId);
        parcel.writeParcelable(this.followShootClipInfo, i);
        parcel.writeString(this.aiMemoryInfo);
        parcel.writeParcelable(this.webSelectInfo, i);
    }

    public List<String> getActionAbility() {
        return this.actionAbility;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public CommerceActivityStruct getActivityPendant() {
        return this.activityPendant;
    }

    @CommonModelConstants$AdAwemeSource
    public int getAdAwemeSource() {
        return this.adAwemeSource;
    }

    public List<Aweme> getAdCandidatesList() {
        return this.adCandidatesList;
    }

    public int getAdDescMaxLines() {
        return this.adDescMaxLines;
    }

    public AdNearbyCardStruct getAdNearbyCardStruct() {
        return this.adNearbyCardStruct;
    }

    public String getAdOrderId() {
        return this.adOrderId;
    }

    public AdPlayletExtraInfo getAdPlayletExtraInfo() {
        return this.adPlayletExtraInfo;
    }

    public String getAdSchedule() {
        return this.adSchedule;
    }

    public String getAid() {
        return this.aid;
    }

    public Anchor getAnchor() {
        return this.anchor;
    }

    public AnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public int getAnchorShowDistanceTag() {
        return this.anchorShowDistanceTag;
    }

    public int getAnchorType() {
        return this.anchorType;
    }

    public List<AnchorCommonStruct> getAnchors() {
        return this.anchors;
    }

    public AntiAddictionMask getAntiAddictionMask() {
        return this.antiAddictionMask;
    }

    public User getAuthor() {
        return this.author;
    }

    public AwemeACLShare getAwemeACLShareInfo() {
        return this.awemeACLShareInfo;
    }

    public AwemeActivity getAwemeActivity() {
        return this.activity;
    }

    public AwemeNationalTask getAwemeNationalTask() {
        return this.awemeNationalTask;
    }

    public int getAwemePosition() {
        return this.awemePosition;
    }

    public AwemeRiskModel getAwemeRiskModel() {
        return this.awemeRiskModel;
    }

    public int getAwemeType() {
        return this.awemeType;
    }

    public BannerTip getBannerTip() {
        return this.bannerTip;
    }

    public int getBoostStatus() {
        return this.boostStatus;
    }

    public boolean getCanCache() {
        return this.isCanCache;
    }

    public String getCandidateSrc() {
        return this.candidateSrc;
    }

    public String getCaption() {
        return this.caption;
    }

    public int getCeOuterVV() {
        return this.ceOuterVV;
    }

    public HotSearchEntity getCellHotSpotData() {
        return this.cellHotSpotData;
    }

    public ChallengeCardStruct getChallengeCardStruct() {
        return this.challengeCardStruct;
    }

    public String getChallengeId() {
        return this.challengeId;
    }

    public List<Challenge> getChallengeList() {
        return this.challengeList;
    }

    public String getCity() {
        return this.city;
    }

    public String getCityId() {
        return this.mCityId;
    }

    public int getCloseFriendSee() {
        return this.closeFriendSee;
    }

    public CloudGameStruct getCloudGame() {
        return this.cloudGame;
    }

    public int getCollectClicked() {
        return this.collectClicked;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public String getCollectWait2seeBtnText() {
        return this.collectWait2seeBtnText;
    }

    public int getCollectionCornerMark() {
        return this.collectionCornerMark;
    }

    public String getCollectionId() {
        return this.mCollectionId;
    }

    public int getCommentSetting() {
        return this.commentSetting;
    }

    public List<CommerceConfigData> getCommerceConfigDataList() {
        return this.commerceConfigDataList;
    }

    public CommerceStickerInfo getCommerceStickerInfo() {
        return this.commerceStickerInfo;
    }

    public String getCommerceTracker() {
        return this.commerceTracker;
    }

    public AwemeCommerceStruct getCommerceVideoAuthInfo() {
        return this.mCommerceVideoAuthInfo;
    }

    public List<CoverLabelModel> getCoverLabels() {
        return this.coverLabels;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public CreateTimeConfig getCreateTimeConfig() {
        return this.createTimeConfig;
    }

    public String getCurrCityCollectionName() {
        return this.mCurrCityCollectionName;
    }

    public long getDate() {
        return this.date;
    }

    public DCDVideoExtra getDcdVideoExtra() {
        return this.dcdVideoExtra;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getDescLanguage() {
        return this.descLanguage;
    }

    public DescendantsModel getDescendantsModel() {
        return this.descendantsModel;
    }

    public int getDiggClicked() {
        return this.diggClicked;
    }

    public int getDiggSelected() {
        return this.diggSelected;
    }

    public int getDisableRelationBar() {
        return this.disableRelationBar;
    }

    public int getDislikeClicked() {
        return this.dislikeClicked;
    }

    public String getDislikeType() {
        return this.dislikeType;
    }

    public String getDistance() {
        return this.distance;
    }

    public String getDistanceRaw() {
        return this.distanceRaw;
    }

    public int getDistanceType() {
        return this.distanceType;
    }

    public int getDistributeType() {
        return this.distributeType;
    }

    public long getDuetCount() {
        return this.duetCount;
    }

    public int getDuetSetting() {
        return this.duetSetting;
    }

    public String getEffectSocialData() {
        return this.effectSocialData;
    }

    public AwemeEnterpriseInfo getEnterpriseInfo() {
        return this.enterpriseInfo;
    }

    public VSEpisodeStruct getEpisodeStruct() {
        return this.episodeStruct;
    }

    public ExposeSharer getExposeSharer() {
        return this.exposeSharer;
    }

    public String getExposureCoverText() {
        return this.exposureCoverText;
    }

    public String getExposureDetailText() {
        return this.exposureDetailText;
    }

    public int getExposureStatusForIM() {
        return this.exposureStatusForIM;
    }

    public String getExposureTextOnCover() {
        return this.exposureTextOnCover;
    }

    public int getExternalType() {
        return this.externalType;
    }

    public String getExtra() {
        return this.extra;
    }

    public FamiliarGroupStruct getFamiliarGroup() {
        return this.familiarGroup;
    }

    public List<User> getFamiliarRecommendUser() {
        return this.familiarRecommendUser;
    }

    public FansToolBarStruct getFansToolBar() {
        return this.fansToolBar;
    }

    public FeedAdForcePlayletExtraInfo getFeedAdForcePlayletExtraInfo() {
        return this.feedAdForcePlayletExtraInfo;
    }

    public FeedAdPlayletExtraInfo getFeedAdPlayletExtraInfo() {
        return this.feedAdPlayletExtraInfo;
    }

    public long getFeedCount() {
        return this.feedCount;
    }

    public int getFeedFetchCount() {
        return this.feedFetchCount;
    }

    public LabelCandidate getFeedLabelCandidate() {
        return this.feedLabelCandidate;
    }

    public RelationLabelNew getFeedRelationLabel() {
        return this.feedRelationLabel;
    }

    public FeedShopCardStruct getFeedShopCardStruct() {
        return this.feedShopCardStruct;
    }

    public int getFeedbackStatus() {
        return this.feedbackStatus;
    }

    public Video getFieldVideo() {
        return this.video;
    }

    public FlashMobAwemeLabel getFlashMobLabel() {
        return this.flashMobLabel;
    }

    public FloatingCardInfo getFloatingCardInfo() {
        return this.floatingCardInfo;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public Integer getFollowUpType() {
        return this.followUpType;
    }

    public String getForwardCommentId() {
        return this.forwardCommentId;
    }

    public Aweme getForwardItem() {
        return this.forwardItem;
    }

    public String getForwardItemId() {
        return this.forwardItemId;
    }

    public int getFriendInteraction() {
        return this.friendInteraction;
    }

    public Aweme getFromAweme() {
        return this.fromAweme;
    }

    public Challenge getFromRawChallenge() {
        return this.fromRawChallenge;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public List<String> getGeofencingRegions() {
        return this.geofencingRegions;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public GrouponLargeCard getGrouponLargeCard() {
        return this.grouponLargeCard;
    }

    public int getGuideBtnType() {
        return this.guideBtnType;
    }

    public HangoutClientExtra getHangoutClientExtra() {
        return this.hangoutClientExtra;
    }

    public boolean getHasDislike() {
        return this.hasDislike;
    }

    public String getHasInsertCreateTime() {
        return this.hasInsertCreateTime;
    }

    public String getHiddenVideoInfo() {
        return this.hiddenVideoInfo;
    }

    public boolean getHideMixEntry() {
        return this.hideMixEntry;
    }

    public HotListStruct getHotListStruct() {
        return this.hotListStruct;
    }

    public HotSearchInfo getHotSearchInfo() {
        return this.hotSearchInfo;
    }

    public HotSearchInfoStruct getHotSearchInfoStruct() {
        return this.hotSearchInfoStruct;
    }

    public String getHotSpot() {
        return this.hotSpot;
    }

    public List<AwemeHybridLabelModel> getHybridLabels() {
        return this.hybridLabels;
    }

    public ImageCommentStruct getImageComemntStruct() {
        return this.imageComment;
    }

    public String getImageCommentId() {
        return this.imageCommentId;
    }

    public List<ImageInfo> getImageInfos() {
        return this.imageInfos;
    }

    public int getIncentiveItemType() {
        return this.incentiveItemType;
    }

    public List<InteractStickerStruct> getInteractStickerStructs() {
        return this.interactStickerStructs;
    }

    public String getIsBargeInPlaylet() {
        return this.isBargeInPlaylet;
    }

    public Boolean getIsCardMode() {
        return this.isCardMode;
    }

    public boolean getIsForcePlaced() {
        return this.isForcePlaced;
    }

    public boolean getIsFromDouPlusBubbleGuide() {
        return this.isFromDouPlusBubbleGuide;
    }

    public boolean getIsFromDouPlusGuideAnimate() {
        return this.isFromDouPlusGuideAnimate;
    }

    public int getIsInteractQuestionnaire() {
        return this.isInteractQuestionnaire;
    }

    public boolean getIsPreloadScroll() {
        return this.isPreloadScroll;
    }

    public int getIsTitleFold() {
        return this.isTitleFold;
    }

    public int getIsTop() {
        return this.isTop;
    }

    public String getItemTitle() {
        return this.itemTitle;
    }

    public String getJsonExtra() {
        return this.jsonExtra;
    }

    public UrlModel getLabelLarge() {
        return this.labelLarge;
    }

    public String getLabelMusicStarterText() {
        return this.mLabelMusicStarterText;
    }

    public String getLabelOriginAuthorText() {
        return this.mLabelOriginAuthorText;
    }

    public UrlModel getLabelPrivate() {
        return this.labelPrivate;
    }

    public UrlModel getLabelThumb() {
        return this.labelThumb;
    }

    public UrlModel getLabelTop() {
        return this.labelTop;
    }

    public String getLandingPage() {
        return this.landingPage;
    }

    public LearningClientExtra getLearningClientExtra() {
        return this.learningClientExtra;
    }

    public String getLifeVideoCollectInfo() {
        return this.lifeVideoCollectInfo;
    }

    public String getLifeVideoFavoriteInfo() {
        return this.lifeVideoFavoriteInfo;
    }

    public LinkData getLinkAdData() {
        return this.linkAdData;
    }

    public LinkDiggData getLinkDiggData() {
        return this.linkDiggData;
    }

    public LinkMatch getLinkMatch() {
        return this.linkMatch;
    }

    public AwemeLiteStruct getLiteInfoV2() {
        return this.liteInfo;
    }

    public int getLiveAuthorLabelStyle() {
        return this.liveAuthorLabelStyle;
    }

    public LiveAwesomeSplashInfo getLiveAwesomeSplashInfo() {
        return this.mLiveAwesomeSplashInfo;
    }

    public long getLiveId() {
        return this.liveId;
    }

    public String getLiveReaSon() {
        return this.liveReaSon;
    }

    public String getLiveType() {
        return this.liveType;
    }

    public long getLiveWindowShowTime() {
        return this.liveWindowShowTime;
    }

    public long getLocalCreateTime() {
        return this.localCreateTime;
    }

    public LocalExposureStruct getLocalExposure() {
        return this.localExposure;
    }

    public String getLongVideoFromGroupId() {
        return this.longVideoFromGroupId;
    }

    public List<LongVideo> getLongVideos() {
        return this.longVideos;
    }

    public MallLiveResourceInfo getMallLiveResourceInfo() {
        return this.mallLiveResourceInfo;
    }

    public int getMentionItemStatus() {
        return this.mentionItemStatus;
    }

    public MicroAppInfo getMicroAppInfo() {
        return this.microAppInfo;
    }

    public MixStruct getMixInfo() {
        return this.mixInfo;
    }

    public HashMap<String, String> getMobParams() {
        return this.mMobParams;
    }

    public Music getMusic() {
        return this.music;
    }

    public UrlModel getMusicStarter() {
        return this.musicStarter;
    }

    public int getMuteSwitch() {
        return this.muteSwitch;
    }

    public String getNearbyBizParams() {
        return this.nearbyBizParams;
    }

    public NearbyCardStruct getNearbyCardStruct() {
        return this.nearbyCardStruct;
    }

    public NearbyCircleTipStruct getNearbyCircleTip() {
        return this.nearbyCircleTip;
    }

    public List<CommentStruct> getNearbyCoverComments() {
        return this.nearbyCoverComments;
    }

    public String getNearbyHotLabel() {
        return this.nearbyHotLabel;
    }

    public NearbyInnerClientExtra getNearbyInnerClientExtra() {
        return this.nearbyInnerClientExtra;
    }

    public String getNearbyItemInfo() {
        return this.nearbyItemInfo;
    }

    public int getNearbyLevel() {
        return this.nearbyLevel;
    }

    public NearbyLifeCardStruct getNearbyLifeCardStruct() {
        return this.nearbyLifeCardStruct;
    }

    public NearbyLocalRecommendCard getNearbyLocalRecommendCard() {
        return this.nearbyLocalRecommendCard;
    }

    public NearbyPeopleEnterInfo getNearbyPeopleEnterInfo() {
        return this.nearbyPeopleEnterInfo;
    }

    public int getNewLabel() {
        return this.newLabel;
    }

    public List<RelationLabelNew> getNewRelationLabel() {
        return this.mNewRelationLabel;
    }

    public String getNewSourceId() {
        return this.newSourceId;
    }

    public String getNewSourceType() {
        return this.newSourceType;
    }

    public String getNextCityCollectionName() {
        return this.mNextCityCollectionName;
    }

    public List<Position> getNicknamePosition() {
        return this.nicknamePosition;
    }

    public String getNoneNearbyToast() {
        return this.noneNearbyToast;
    }

    public long getOfflineCacheTime() {
        return this.offlineCacheTime;
    }

    public int getOfflineType() {
        return this.offlineType;
    }

    public UrlModel getOriginAuthor() {
        return this.originAuthor;
    }

    public List<String> getOriginCommentIds() {
        return this.originCommentIds;
    }

    public String getOriginTextDesc() {
        return this.originTextDesc;
    }

    public List<TextExtraStruct> getOriginTextExtra() {
        return this.originTextExtra;
    }

    public int getOriginalPos() {
        return this.originalPos;
    }

    public String getParentHotSpot() {
        return this.parentHotSpot;
    }

    public String getPlaySlideMethod() {
        return this.playSlideMethod;
    }

    public String getPlayletFromGroupId() {
        return this.playletFromGroupId;
    }

    public Map<String, String> getPlayletSourceExtraMob() {
        return this.playletSourceExtraMob;
    }

    public long getPlayletTotalEpisode() {
        return this.playletTotalEpisode;
    }

    public PoiBizStruct getPoiBizStruct() {
        return this.poiBizStruct;
    }

    public PoiMallCardStruct getPoiMallCardStruct() {
        return this.poiMallCardStruct;
    }

    public PoiOpCardStruct getPoiOpCardStruct() {
        return this.poiOpCardStruct;
    }

    public Map<String, Object> getPoiOpenDetailParams() {
        return this.poiOpenDetailParams;
    }

    public List<Position> getPosition() {
        return this.position;
    }

    public Preload getPreload() {
        return this.preload;
    }

    public IHunterPreserveData getPreserveData() {
        return this.preserveData;
    }

    public ProductCard getProductCard() {
        return this.productCard;
    }

    public String getProfileSecUid() {
        return this.profileSecUid;
    }

    public String getProfileUid() {
        return this.profileUid;
    }

    public String getPromotePublishType() {
        return this.promotePublishType;
    }

    public String getPromotionData() {
        return this.promotionData;
    }

    public PromotionOtherInfo getPromotionOtherInfo() {
        return this.promotionOtherInfo;
    }

    public int getPullType() {
        return this.pullType;
    }

    public int getQuestionnaireState() {
        return this.questionnaireState;
    }

    public int getRate() {
        return this.rate;
    }

    public String getRateScore() {
        return this.rateScore;
    }

    public String getReactFrom() {
        return this.reactFrom;
    }

    public String getReactOrigin() {
        return this.reactOrigin;
    }

    public int getReactSetting() {
        return this.reactSetting;
    }

    public String getReactView() {
        return this.reactView;
    }

    public int getRecommendCardType() {
        return this.recommendCardType;
    }

    public RecommendCollectStruct getRecommendCollectStruct() {
        return this.recommendCollectStruct;
    }

    public String getRegion() {
        return this.region;
    }

    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public AwemeRelationRecommendModel getRelationRecommendInfo() {
        return this.relationRecommendInfo;
    }

    public String getReplayData() {
        return this.replayData;
    }

    public String getRepostGroupId() {
        return this.repostGroupId;
    }

    public String getRepostUserId() {
        return this.repostUserId;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public RoomStruct getRoom() {
        return this.room;
    }

    public RoomFeedCellStruct getRoomFeedCellStruct() {
        return this.mRoomFeedCellStruct;
    }

    public int getScenario() {
        return this.scenario;
    }

    public SearchData getSearchData() {
        return this.mSearchData;
    }

    public SearchExtraStruct getSearchExtraStruct() {
        return this.searchExtraStruct;
    }

    public String getSearchFeedType() {
        return this.searchFeedType;
    }

    public SearchMergedLogData getSearchLogData() {
        return this.searchMergedLogData;
    }

    public int getSearchPosition() {
        return this.searchPosition;
    }

    public boolean getSearchRecalled() {
        return this.searchRecalled;
    }

    public SearchVideoPhData getSearchVideoPhData() {
        return this.searchVideoPhData;
    }

    public SegmentJump getSegmentJump() {
        return this.segmentJump;
    }

    public SeriesItemPaidInfoStruct getSeriesPaidInfo() {
        return this.seriesPaidInfo;
    }

    public int getSeriesShowFailReasonCategories() {
        return this.seriesShowFailReasonCategories;
    }

    public int getSeriesShowFailReasonDetail() {
        return this.seriesShowFailReasonDetail;
    }

    public String getShareUniqueId() {
        return this.shareUniqueId;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getShareUserId() {
        return this.shareUserId;
    }

    public String getShareUserNickName() {
        return this.shareUserNickName;
    }

    public int getShowCommonAnchorType() {
        return this.showCommonAnchorType;
    }

    public SimplePoiInfoStruct getSimplePoiInfoStruct() {
        return this.simplePoiInfoStruct;
    }

    public int getSkiiFirst() {
        return this.skiiFirst;
    }

    public String getSlideMethod() {
        return this.slideMethod;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public SortInfo getSortInfo() {
        return this.sortInfo;
    }

    public int getSource() {
        return this.source;
    }

    public int getSourceForTrack() {
        return this.sourceForTrack;
    }

    public SpecialSticker getSpecialSticker() {
        return this.specialSticker;
    }

    public List<Comment> getSpotDiscussList() {
        return this.spotDiscussList;
    }

    public IntervenedItemInfo getSpotIntervenedItemInfo() {
        return this.spotIntervenedItemInfo;
    }

    public int getSpotType() {
        return this.spotType;
    }

    public int getStandardAnchorType() {
        return this.standardAnchorType;
    }

    public AwemeStarAtlas getStarAtlasInfo() {
        return this.starAtlasInfo;
    }

    public long getStarAtlasOrderId() {
        return this.starAtlasOrderId;
    }

    public String getStarRecommendTag() {
        return this.starRecommendTag;
    }

    public AwemeStatus getStatus() {
        return this.status;
    }

    public String getStickerIDs() {
        return this.stickerIDs;
    }

    public StoryGroupStruct getStoryGroup() {
        return this.storyGroup;
    }

    public int getStoryTtl() {
        return this.storyTtl;
    }

    public String getStoryTtlLabel() {
        return this.storyTtlLabel;
    }

    public String getStoryUpload() {
        return this.storyUpload;
    }

    public String getStoryWrappedAwemeId() {
        return this.storyWrappedAwemeId;
    }

    public StreamUrlModel getStreamUrlModel() {
        return this.streamUrlModel;
    }

    public SuggestWords getSuggestWords() {
        return this.suggestWords;
    }

    public String getTabId() {
        return this.mTabId;
    }

    public String getTakeDownDesc() {
        return this.takeDownDesc;
    }

    public int getTakeDownReason() {
        return this.takeDownReason;
    }

    public TeenAnchorInfo getTeenAnchorInfo() {
        return this.teenAnchorInfo;
    }

    public List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public List<AwemeTextLabelModel> getTextTopLabels() {
        return this.textTopLabels;
    }

    public List<AwemeTextLabelModel> getTextVideoLabels() {
        return this.textVideoLabels;
    }

    public String getTitle() {
        return this.title;
    }

    public CharSequence getTransDesc() {
        return this.transDesc;
    }

    public int getTransDescLines() {
        return this.transDescLines;
    }

    public List<String> getTtsVoiceIDs() {
        return this.ttsIdList;
    }

    public List<String> getTtsVoiceRefIDs() {
        return this.refTtsIdList;
    }

    public List<Position> getUniqidPosition() {
        return this.uniqidPosition;
    }

    public AVUploadMiscInfoStruct getUploadMiscInfoStructFromCache() {
        return this.cacheAvUploadMiscInfoStruct;
    }

    public String getUploadMiscInfoStructStr() {
        return this.uploadMiscInfoStructStr;
    }

    public int getUserDigg() {
        return this.userDigg;
    }

    public UserProfileInitInfo getUserProfileInitInfo() {
        return this.userProfileInitInfo;
    }

    public List<String> getVcVoiceIDs() {
        return this.voiceModifyIdList;
    }

    public List<String> getVcVoiceRefIDs() {
        return this.refVoiceModifyIdList;
    }

    public VideoAbstract getVideoAbstract() {
        return this.videoAbstract;
    }

    public VideoControl getVideoControl() {
        return this.videoControl;
    }

    public DiaryStruct getVideoDiaryInfo() {
        return this.videoDiaryInfo;
    }

    public String getVideoFeedTag() {
        return this.videoFeedTag;
    }

    public VideoFullText getVideoFullText() {
        return this.videoFullText;
    }

    public VideoGameDataChannelConfigStruct getVideoGameDataChannelConfig() {
        return this.videoGameDataChannelConfig;
    }

    public List<AwemeLabelModel> getVideoLabels() {
        return this.videoLabels;
    }

    public VideoMaskInfo getVideoMaskInfo() {
        return this.videoMaskInfo;
    }

    public VideoReplyStruct getVideoReplyStruct() {
        return this.videoReplyStruct;
    }

    public String getVideoSource() {
        return this.mVideoSource;
    }

    public VisionSearch getVisionSearch() {
        return this.visionSearch;
    }

    public VSBarStruct getVsBar() {
        return this.vsBar;
    }

    public int getVsDistributeType() {
        return this.vsDistributeType;
    }

    public XiGuaTaskStruct getXiGuaTask() {
        return this.xiGuaTask;
    }

    public boolean hasVisionSearchEntry() {
        return this.hasVisionSearchEntry;
    }

    public boolean isAdDescHandle() {
        return this.adDescHandle;
    }

    public boolean isAwemeInSystemSeeLaterCollects() {
        return this.isAwemeInSystemSeeLaterCollects;
    }

    public boolean isBlockAwemeUpdateForSplashAd() {
        return this.blockAwemeUpdateForSplashAd;
    }

    public boolean isCanPlay() {
        return this.canPlay;
    }

    public boolean isCloudGameValidLastTime() {
        return this.cloudGameValidLastTime;
    }

    public boolean isCmtSwt() {
        return this.cmtSwt;
    }

    public boolean isCollectionType() {
        return this.isCollectionType;
    }

    public boolean isDeleteWhenLoadMoreOnRecommendPage() {
        return this.isDeleteWhenLoadMoreOnRecommendPage;
    }

    public boolean isDisableCollect() {
        return this.disableCollect;
    }

    public boolean isDisableLongPressDialog() {
        return this.disableLongPressDialog;
    }

    public boolean isEnableTopView() {
        return this.enableTopView;
    }

    public boolean isFakeResponse() {
        return this.isFakeResponse;
    }

    public boolean isFamiliar() {
        return this.isFamiliar;
    }

    public boolean isFantasy() {
        return this.isFantasy;
    }

    public boolean isFirstInSpot() {
        return this.isFirstInSpot;
    }

    public boolean isFirstVideo() {
        return this.isFirstVideo;
    }

    public boolean isFirstVideoInSpot() {
        return this.isFirstVideoInSpot;
    }

    public int isFromFamiliarCache() {
        return this.isFromFamiliarCache;
    }

    public boolean isHasPlayFinshed() {
        return this.hasPlayFinshed;
    }

    public boolean isHasSyncForwardAweme() {
        return this.hasSyncForwardAweme;
    }

    public boolean isHaveDashboard() {
        return this.haveDashboard;
    }

    public boolean isHiddenVideoInfoClicked() {
        return this.hiddenVideoInfoClicked;
    }

    public boolean isHorizontal() {
        return this.isHorizontal;
    }

    public boolean isInnerForwardAweme() {
        return this.isInnerForwardAweme;
    }

    public boolean isJumpDetailVideoErrorType() {
        return this.isJumpDetailVideoErrorType;
    }

    public boolean isLastAwemeInFamiliar() {
        return this.lastAwemeInFamiliar;
    }

    public boolean isLastInSpot() {
        return this.isLastInSpot;
    }

    public boolean isLawCriticalCountry() {
        return this.lawCriticalCountry;
    }

    public boolean isLiveReplay() {
        return this.isLiveReplay;
    }

    public boolean isNeedMarkFriend() {
        return this.needMarkFriend;
    }

    public boolean isOfflineCacheFromDisk() {
        return this.offlineCacheFromDisk;
    }

    public boolean isOgcAweme() {
        return this.isOgcAweme;
    }

    public boolean isOnTimeVideo() {
        return this.isChimeVideo;
    }

    public boolean isOutBlock() {
        return this.outBlock;
    }

    public boolean isPgcShow() {
        return this.isPgcShow;
    }

    public boolean isPreventDownload() {
        return this.preventDownload;
    }

    public boolean isRecentCollect() {
        return this.isRecentCollect;
    }

    public boolean isRelieve() {
        return this.isRelieve;
    }

    public boolean isReportAction() {
        return this.reportAction;
    }

    public boolean isReversionForwardAweme() {
        return this.isReversionForwardAweme;
    }

    public boolean isRouterToDetailFromAnchorCard() {
        return this.routerToDetailFromAnchorCard;
    }

    public boolean isShouldOpenAdReport() {
        return this.shouldOpenAdReport;
    }

    public boolean isShouldStopAweme() {
        return this.shouldStopAweme;
    }

    public boolean isTalentAweme() {
        return this.isTalentAweme;
    }

    public boolean isVr() {
        return this.isVr;
    }

    public boolean isWithPromotionalMusic() {
        return this.withPromotionalMusic;
    }

    public boolean needVisionSearchEntry() {
        return this.needVisionSearchEntry;
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x04b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void update(com.ss.android.ugc.aweme.feed.model.Aweme r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 3561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.Aweme.update(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    public Aweme(Parcel parcel) {
        this.storyUpload = "";
        this.dislikeType = "";
        this.liveAtRoomUserId = new Pair<>(0L, 0L);
        this.isRelatedVideo = false;
        this.isUserInterestedTag = false;
        this.isC2RecallCard = false;
        this.isFromSort = -1;
        this.shownOnOtherPages = -1;
        this.filterDetail = null;
        this.commentFeedOuterComment = null;
        this.commentFeedOuterAweme = null;
        this.exposureStatusForIM = 0;
        this.cacheSocialCameraFollow = null;
        this.alienCardSource = null;
        this.blockAwemeUpdateForSplashAd = false;
        this.publishedSuccess = false;
        this.isPublishPreview = false;
        this.isInPreviewMixRoom = false;
        this.preserveData = null;
        this.mentionItemStatus = 0;
        this.rate = -1;
        this.awemeType = 0;
        this.isEcomAweme = 0;
        this.learningCardType = 0;
        this.externalType = 0;
        this.isStudyContent = false;
        this.adAwemeSource = 0;
        this.canPlay = true;
        this.reactSetting = 0;
        this.duetSetting = 0;
        this.disableRelationBar = -1;
        this.isHorizontal = false;
        this.isJumpDetailVideoErrorType = false;
        this.isFamiliar = false;
        this.isFamiliarGroup = 0;
        this.needMarkFriend = false;
        this.adCandidatesList = null;
        this.candidateSrc = "reg_req";
        this.feedLabelCandidate = null;
        this.hasPlayFinshed = false;
        this.isLastInSpot = false;
        this.isFirstInSpot = false;
        this.isFirstVideoInSpot = false;
        this.spotType = 0;
        this.shouldStopAweme = false;
        this.isTalentAweme = false;
        this.isFromDouPlusGuideAnimate = false;
        this.isFromDouPlusBubbleGuide = false;
        this.boostStatus = 0;
        this.enableTopView = true;
        this.liveUnSelectTime = 0L;
        this.previewSelectTimes = 0L;
        this.liveFeedFilterNoNeed = false;
        this.isCanCache = true;
        this.questionnaireState = 0;
        this.adDescMaxLines = 4;
        this.adDescHandle = true;
        this.ceOuterVV = -1;
        this.outBlock = false;
        this.poiAnchorDataWrapper = null;
        this.poiOpenDetailParams = null;
        this.routerToDetailFromAnchorCard = false;
        this.localCreateTime = System.currentTimeMillis();
        this.distanceType = -1;
        this.anchorShowDistanceTag = 0;
        this.pullType = -1;
        this.feedFetchCount = -1;
        this.promotePublishType = "";
        this.withPromotionalMusic = false;
        this.haveDashboard = false;
        this.isLiveReplay = false;
        this.newLabel = 0;
        this.source = -1;
        this.detailLivePreviewStatus = DetailLivePreviewStatus.INITIAL;
        this.sourceForTrack = -1;
        this.teenPublishIconType = 0;
        this.teenItemSourceType = 1;
        this.searchPosition = -1;
        this.originSearchPosition = -1;
        this.feedLiveExtendShowing = 0;
        this.searchPositionToInternal = -1;
        this.playSlideMethod = "";
        this.playletTotalEpisode = -1L;
        this.seriesShowFailReasonCategories = 0;
        this.seriesShowFailReasonDetail = 0;
        this.offlineType = 0;
        this.offlineCacheTime = 0L;
        this.offlineCacheFromDisk = false;
        this.awemePosition = -1;
        this.originAwemePosition = -1;
        this.isCollectionType = false;
        this.awemeControl = new AwemeControl();
        this.isReversionForwardAweme = true;
        this.isInnerForwardAweme = true;
        this.isFromFamiliarCache = 0;
        this.anchorType = -1;
        this.standardAnchorType = -1;
        this.showCommonAnchorType = -1;
        this.isCompleted = true;
        this.searchRecalled = false;
        this.photosCurPos = -1;
        this.mixFlowParam = null;
        Boolean bool = Boolean.FALSE;
        this.isKaraoke = bool;
        this.fansGroupDigCount = -1L;
        this.isDuetSing = bool;
        this.duetCount = 0L;
        this.feedbackStatus = 0;
        this.isTemplateAuthorSelf = bool;
        this.antiAddictionMask = null;
        this.itemPitayaParamJson = null;
        this.hasEcomLiveParsered = bool;
        this.isEcomLive = bool;
        this.hasMetaInfosParsered = bool;
        this.metaJson = null;
        this.hasVideoTagsV2Parsered = bool;
        this.videoTagsV2 = null;
        this.hasScoreInfosParsered = bool;
        this.scoreInfos = null;
        this.hasTagStrParsered = bool;
        this.tagStr = null;
        this.nearbyVideoType = 0;
        this.isNearbyVideoSelect = false;
        this.nearbySnackBarCheckList = new ArrayList<>();
        this.nearbyVideoFirstSelectTime = 0L;
        this.nearbyVideoRequestTime = 0L;
        this.isNearbyFirstVideo = false;
        this.isNearbyClientShow = false;
        this.isNearbyPartialClientShow = false;
        this.isNearbyPartialTimeMob = false;
        this.isNearbyLiveWindowShow = false;
        this.nearbyIsRight = false;
        this.nearbyOuterCardId = "";
        this.nearbyOuterCardOrder = 0;
        this.isNearbyFullFeed = false;
        this.nearbySessionId = "";
        this.nearbyFreshSessionId = "";
        this.lifeGuessLikeSessionId = "";
        this.feedPosition = 0;
        this.satiParamForPitayaJson = null;
        this.isSourcFromNearbyInner = false;
        this.isAddictInfoInit = new AtomicBoolean(false);
        this.isDeleteWhenLoadMoreOnRecommendPage = false;
        this.cfItemType = 0;
        this.extraInfoJSON = null;
        this.configType = null;
        this.holderType = null;
        this.mRelatedVideoSmartClientModel = new RelatedVideoSmartClientModel();
        this.hasSubscribe = null;
        this.hasProfileInspiration = false;
        this.personalPageBottonDiagnoseStyle = -1;
        this.postReachPatch = new PostReachPatchStruct();
        this.progressFrom = 1;
        this.isChapterInfoChanged = false;
        this.removedIntroduction = false;
        this.mlVideoBannerStruct = null;
        this.showAddMateBtn = false;
        this.recommendMate = false;
        this.isMockFeedCard = false;
        this.playletCardType = 0;
        this.hasSetSourceId = parcel.readByte() != 0;
        this.liteInfo = (AwemeLiteStruct) parcel.readParcelable(AwemeLiteStruct.class.getClassLoader());
        this.poiStruct = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
        this.poiAnchorStruct = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
        this.poiAnchorStructV2 = (PoiStruct) parcel.readParcelable(PoiStruct.class.getClassLoader());
        this.openGrouponAutoV2 = parcel.readByte() != 0;
        this.openUrlForPersonPageV2 = parcel.readString();
        this.closeFriendSee = parcel.readInt();
        this.poiBizStruct = (PoiBizStruct) parcel.readParcelable(PoiBizStruct.class.getClassLoader());
        this.eComVideoProduct = parcel.readString();
        this.poiMallCardStruct = (PoiMallCardStruct) parcel.readParcelable(PoiMallCardStruct.class.getClassLoader());
        this.poiPatchStruct = (PoiPatchStruct) parcel.readParcelable(PoiPatchStruct.class.getClassLoader());
        this.aid = parcel.readString();
        this.fp = parcel.readString();
        this.isBrief = parcel.readByte() != 0;
        this.commerceConfigDataList = parcel.createTypedArrayList(CommerceConfigData.CREATOR);
        this.storyUpload = parcel.readString();
        this.actionAbility = parcel.createStringArrayList();
        this.disableLongPressDialog = parcel.readByte() != 0;
        this.disableCollect = parcel.readByte() != 0;
        this.starAtlasOrderId = parcel.readLong();
        this.fromRawChallenge = (Challenge) parcel.readParcelable(Challenge.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.followUpType = null;
        } else {
            this.followUpType = Integer.valueOf(parcel.readInt());
        }
        this.guideBtnType = parcel.readInt();
        this.guideBtnShowing = parcel.readByte() != 0;
        this.desc = parcel.readString();
        this.simpleDesc = parcel.readString();
        this.createTime = parcel.readLong();
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
        this.postUnreadNoticeInfo = (PostUnreadNoticeInfo) parcel.readParcelable(PostUnreadNoticeInfo.class.getClassLoader());
        this.music = (Music) parcel.readParcelable(Music.class.getClassLoader());
        this.musicPos = (SearchMusicPosition) parcel.readParcelable(SearchMusicPosition.class.getClassLoader());
        this.challengeList = parcel.createTypedArrayList(Challenge.CREATOR);
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.longVideos = parcel.createTypedArrayList(LongVideo.CREATOR);
        this.shareUrl = parcel.readString();
        this.userDigg = parcel.readInt();
        this.diggClicked = parcel.readInt();
        this.diggSelected = parcel.readInt();
        this.collectClicked = parcel.readInt();
        this.dislikeClicked = parcel.readInt();
        this.lastAwemeInFamiliar = parcel.readByte() != 0;
        this.isInteractQuestionnaire = parcel.readInt();
        this.dislikeType = parcel.readString();
        this.hasDislike = parcel.readByte() != 0;
        this.isRecentCollect = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.chimeVideoShowTime = null;
        } else {
            this.chimeVideoShowTime = Long.valueOf(parcel.readLong());
        }
        this.statistics = (AwemeStatistics) parcel.readParcelable(AwemeStatistics.class.getClassLoader());
        this.status = (AwemeStatus) parcel.readParcelable(AwemeStatus.class.getClassLoader());
        this.reactFrom = parcel.readString();
        this.reactOrigin = parcel.readString();
        this.showStickerGuide = parcel.readByte() != 0;
        this.reactView = parcel.readString();
        this.bonus = (TcBonus) parcel.readParcelable(TcBonus.class.getClassLoader());
        this.commerceStickerInfo = (CommerceStickerInfo) parcel.readParcelable(CommerceStickerInfo.class.getClassLoader());
        this.videoControl = (VideoControl) parcel.readParcelable(VideoControl.class.getClassLoader());
        this.geofencingRegions = parcel.createStringArrayList();
        this.shouldOpenAdReport = parcel.readByte() != 0;
        this.muteSwitch = parcel.readInt();
        this.distributeType = parcel.readInt();
        this.selectedAsEffectCover = parcel.readByte() != 0;
        this.collectionCornerMark = parcel.readInt();
        this.cameraFilterId = parcel.readString();
        this.liveAtStatusStart = parcel.readInt();
        this.cantDrawLiveStatus = parcel.readByte() != 0;
        this.isMobliveAtStatusClick = parcel.readByte() != 0;
        this.liveAtRoomUserId = (Pair) AutoParcelManager.getInstance().LIZIZ(parcel);
        this.hasSubmitAdFeedback = parcel.readByte() != 0;
        this.isRelatedVideo = parcel.readByte() != 0;
        this.isUserInterestedTag = parcel.readByte() != 0;
        this.sortInfo = (SortInfo) parcel.readParcelable(SortInfo.class.getClassLoader());
        this.isC2RecallCard = parcel.readByte() != 0;
        this.shouldVsCommentShow = parcel.readInt();
        this.shouldVsBarShow = parcel.readInt();
        this.isFromSort = parcel.readInt();
        this.shownOnOtherPages = parcel.readInt();
        this.filterDetail = (FilterDetail) parcel.readParcelable(FilterDetail.class.getClassLoader());
        this.commentFeedOuterComment = (Comment) parcel.readParcelable(Comment.class.getClassLoader());
        this.commentFeedOuterAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.exposureStatusForIM = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.cacheSocialCameraFollow = null;
        } else {
            this.cacheSocialCameraFollow = Integer.valueOf(parcel.readInt());
        }
        this.logPb = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
        this.alienCardSource = parcel.readString();
        this.blockAwemeUpdateForSplashAd = parcel.readByte() != 0;
        this.publishedSuccess = parcel.readByte() != 0;
        this.isPublishPreview = parcel.readByte() != 0;
        this.isInPreviewMixRoom = parcel.readByte() != 0;
        this.mentionItemStatus = parcel.readInt();
        this.extra = parcel.readString();
        this.jsonExtra = parcel.readString();
        this.rate = parcel.readInt();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.commentGid = parcel.readLong();
        Parcelable.Creator<AwemeTextLabelModel> creator = AwemeTextLabelModel.CREATOR;
        this.textVideoLabels = parcel.createTypedArrayList(creator);
        this.textTopLabels = parcel.createTypedArrayList(creator);
        this.videoLabels = parcel.createTypedArrayList(AwemeLabelModel.CREATOR);
        this.coverLabels = parcel.createTypedArrayList(CoverLabelModel.CREATOR);
        this.isHashTag = parcel.readInt();
        this.awemeType = parcel.readInt();
        this.isEcomAweme = parcel.readInt();
        this.learningCardType = parcel.readInt();
        this.externalType = parcel.readInt();
        this.isStudyContent = parcel.readByte() != 0;
        this.adAwemeSource = parcel.readInt();
        this.specialSticker = (SpecialSticker) parcel.readParcelable(SpecialSticker.class.getClassLoader());
        this.relationLabel = (RelationDynamicLabel) parcel.readParcelable(RelationDynamicLabel.class.getClassLoader());
        this.feedRelationLabel = (RelationLabelNew) parcel.readParcelable(RelationLabelNew.class.getClassLoader());
        this.cmtSwt = parcel.readByte() != 0;
        this.streamUrlModel = (StreamUrlModel) parcel.readParcelable(StreamUrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.isPgcShow = parcel.readByte() != 0;
        this.imageInfos = parcel.createTypedArrayList(ImageInfo.CREATOR);
        this.awemeRiskModel = (AwemeRiskModel) parcel.readParcelable(AwemeRiskModel.class.getClassLoader());
        this.descendantsModel = (DescendantsModel) parcel.readParcelable(DescendantsModel.class.getClassLoader());
        this.collectStatus = parcel.readInt();
        this.scenario = parcel.readInt();
        this.lawCriticalCountry = parcel.readByte() != 0;
        this.canPlay = parcel.readByte() != 0;
        this.commentSetting = parcel.readInt();
        this.reactSetting = parcel.readInt();
        this.duetSetting = parcel.readInt();
        this.disableRelationBar = parcel.readInt();
        this.mSimplePromotions = parcel.createTypedArrayList(SimplePromotion.CREATOR);
        this.activityPendant = (CommerceActivityStruct) parcel.readParcelable(CommerceActivityStruct.class.getClassLoader());
        this.promotionOtherInfo = (PromotionOtherInfo) parcel.readParcelable(PromotionOtherInfo.class.getClassLoader());
        Parcelable.Creator<Position> creator2 = Position.CREATOR;
        this.position = parcel.createTypedArrayList(creator2);
        this.uniqidPosition = parcel.createTypedArrayList(creator2);
        this.nicknamePosition = parcel.createTypedArrayList(creator2);
        this.room = (RoomStruct) parcel.readParcelable(RoomStruct.class.getClassLoader());
        this.stickerIDs = parcel.readString();
        this.uploadMiscInfoStructStr = parcel.readString();
        this.takeDownReason = parcel.readInt();
        this.takeDownDesc = parcel.readString();
        this.activity = (AwemeActivity) parcel.readParcelable(AwemeActivity.class.getClassLoader());
        this.fromAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.forwardItem = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.forwardItemId = parcel.readString();
        this.groupId = parcel.readString();
        this.forwardCommentId = parcel.readString();
        this.preForwardId = parcel.readString();
        this.preventDownload = parcel.readByte() != 0;
        this.region = parcel.readString();
        this.microAppInfo = (MicroAppInfo) parcel.readParcelable(MicroAppInfo.class.getClassLoader());
        this.gameInfo = (GameInfo) parcel.readParcelable(GameInfo.class.getClassLoader());
        this.isProhibited = parcel.readByte() != 0;
        this.mCommerceVideoAuthInfo = (AwemeCommerceStruct) parcel.readParcelable(AwemeCommerceStruct.class.getClassLoader());
        this.hotSearchInfo = (HotSearchInfo) parcel.readParcelable(HotSearchInfo.class.getClassLoader());
        this.hotListStruct = (HotListStruct) parcel.readParcelable(HotListStruct.class.getClassLoader());
        this.hotSearchInfoStruct = (HotSearchInfoStruct) parcel.readParcelable(HotSearchInfoStruct.class.getClassLoader());
        this.bannerTip = (BannerTip) parcel.readParcelable(BannerTip.class.getClassLoader());
        this.cellHotSpotData = (HotSearchEntity) parcel.readParcelable(HotSearchEntity.class.getClassLoader());
        this.isOgcAweme = parcel.readByte() != 0;
        this.mLiveAwesomeSplashInfo = (LiveAwesomeSplashInfo) parcel.readParcelable(LiveAwesomeSplashInfo.class.getClassLoader());
        this.mRoomFeedCellStruct = (RoomFeedCellStruct) parcel.readParcelable(RoomFeedCellStruct.class.getClassLoader());
        this.isHorizontal = parcel.readByte() != 0;
        this.liveReaSon = parcel.readString();
        this.imageCommentId = parcel.readString();
        this.videoFeedTag = parcel.readString();
        this.isPreview = parcel.readInt();
        this.isJumpDetailVideoErrorType = parcel.readByte() != 0;
        this.isFamiliar = parcel.readByte() != 0;
        this.isFamiliarGroup = parcel.readInt();
        this.familiarGroup = (FamiliarGroupStruct) parcel.readParcelable(FamiliarGroupStruct.class.getClassLoader());
        this.needMarkFriend = parcel.readByte() != 0;
        Parcelable.Creator<Aweme> creator3 = CREATOR;
        this.adCandidatesList = parcel.createTypedArrayList(creator3);
        this.candidateSrc = parcel.readString();
        this.feedLabelCandidate = (LabelCandidate) parcel.readParcelable(LabelCandidate.class.getClassLoader());
        this.hotSpot = parcel.readString();
        this.parentHotSpot = parcel.readString();
        this.spotAid = parcel.readString();
        this.spotDiscussList = parcel.createTypedArrayList(Comment.CREATOR);
        this.productPromotionLiveData = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.mallVideoLiveCardData = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.commerceFeedData = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.innerFeedProductDetailData = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.hiddenVideoInfo = parcel.readString();
        this.hiddenVideoInfoClicked = parcel.readByte() != 0;
        this.spotIntervenedItemInfo = (IntervenedItemInfo) parcel.readParcelable(IntervenedItemInfo.class.getClassLoader());
        this.nearbyHotLabel = parcel.readString();
        this.nearbyItemInfo = parcel.readString();
        this.nearbyBizParams = parcel.readString();
        this.lifeVideoFavoriteInfo = parcel.readString();
        this.briefAweme = parcel.readString();
        this.lifeVideoCollectInfo = parcel.readString();
        this.grouponLargeCard = (GrouponLargeCard) parcel.readParcelable(GrouponLargeCard.class.getClassLoader());
        this.hasPlayFinshed = parcel.readByte() != 0;
        this.cloudGame = (CloudGameStruct) parcel.readParcelable(CloudGameStruct.class.getClassLoader());
        this.cloudGameValidLastTime = parcel.readByte() != 0;
        this.linkMatch = (LinkMatch) parcel.readParcelable(LinkMatch.class.getClassLoader());
        this.suggestWords = (SuggestWords) parcel.readParcelable(SuggestWords.class.getClassLoader());
        this.isLastInSpot = parcel.readByte() != 0;
        this.isFirstInSpot = parcel.readByte() != 0;
        this.isFirstVideoInSpot = parcel.readByte() != 0;
        this.spotType = parcel.readInt();
        this.shouldStopAweme = parcel.readByte() != 0;
        this.isTalentAweme = parcel.readByte() != 0;
        this.isFromDouPlusGuideAnimate = parcel.readByte() != 0;
        this.isFromDouPlusBubbleGuide = parcel.readByte() != 0;
        this.downloadWithoutWatermark = parcel.readByte() != 0;
        this.mixInfo = (MixStruct) parcel.readParcelable(MixStruct.class.getClassLoader());
        this.recommendCompilationList = parcel.createTypedArrayList(creator3);
        this.relatedLiveCreateTime = parcel.readLong();
        this.nearbyCircleTip = (NearbyCircleTipStruct) parcel.readParcelable(NearbyCircleTipStruct.class.getClassLoader());
        this.mallLiveResourceInfo = (MallLiveResourceInfo) parcel.readParcelable(MallLiveResourceInfo.class.getClassLoader());
        this.hideMixEntry = parcel.readByte() != 0;
        this.storyGroup = (StoryGroupStruct) parcel.readParcelable(StoryGroupStruct.class.getClassLoader());
        this.isStory = parcel.readInt();
        this.city = parcel.readString();
        this.storyTtl = parcel.readInt();
        this.storyTtlLabel = parcel.readString();
        this.hasInsertCreateTime = parcel.readString();
        this.visionSearch = (VisionSearch) parcel.readParcelable(VisionSearch.class.getClassLoader());
        this.boostStatus = parcel.readInt();
        this.storyWrappedAwemeId = parcel.readString();
        this.folderId = parcel.readString();
        this.videoMaskInfo = (VideoMaskInfo) parcel.readParcelable(VideoMaskInfo.class.getClassLoader());
        this.linkAdData = (LinkData) parcel.readParcelable(LinkData.class.getClassLoader());
        this.adLinkType = parcel.readInt();
        this.enableTopView = parcel.readByte() != 0;
        this.isFirstVideo = parcel.readByte() != 0;
        this.visualSearchSameStyleProduct = (VisualSearch) parcel.readParcelable(VisualSearch.class.getClassLoader());
        this.productCard = (ProductCard) parcel.readParcelable(ProductCard.class.getClassLoader());
        this.promotionData = parcel.readString();
        this.replayData = parcel.readString();
        this.feedShopCardStruct = (FeedShopCardStruct) parcel.readParcelable(FeedShopCardStruct.class.getClassLoader());
        this.liveRoomStruct = (LiveRoomStruct) parcel.readParcelable(LiveRoomStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.liveUnSelectTime = null;
        } else {
            this.liveUnSelectTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.previewSelectTimes = null;
        } else {
            this.previewSelectTimes = Long.valueOf(parcel.readLong());
        }
        this.liveFeedFilterNoNeed = parcel.readByte() != 0;
        this.newLiveRoomData = (NewLiveRoomStruct) parcel.readParcelable(NewLiveRoomStruct.class.getClassLoader());
        this.isCanCache = parcel.readByte() != 0;
        this.isPreloadScroll = parcel.readByte() != 0;
        this.questionnaireState = parcel.readInt();
        this.adDescMaxLines = parcel.readInt();
        this.adDescHandle = parcel.readByte() != 0;
        this.isFakeResponse = parcel.readByte() != 0;
        this.repostFromGroupId = parcel.readString();
        this.repostFromUserId = parcel.readString();
        this.playletFromGroupId = parcel.readString();
        this.ceOuterVV = parcel.readInt();
        this.outBlock = parcel.readByte() != 0;
        this.longVideoFromGroupId = parcel.readString();
        this.adPlayletExtraInfo = (AdPlayletExtraInfo) parcel.readParcelable(AdPlayletExtraInfo.class.getClassLoader());
        this.feedAdPlayletExtraInfo = (FeedAdPlayletExtraInfo) parcel.readParcelable(FeedAdPlayletExtraInfo.class.getClassLoader());
        this.feedAdForcePlayletExtraInfo = (FeedAdForcePlayletExtraInfo) parcel.readParcelable(FeedAdForcePlayletExtraInfo.class.getClassLoader());
        this.playletSourceExtraMob = parcel.readHashMap(Aweme.class.getClassLoader());
        this.isBargeInPlaylet = parcel.readString();
        this.poiAnchorDataWrapper = (PoiAnchorDataWrapper) parcel.readParcelable(PoiAnchorDataWrapper.class.getClassLoader());
        this.poiOpenDetailParams = parcel.readHashMap(Aweme.class.getClassLoader());
        this.routerToDetailFromAnchorCard = parcel.readByte() != 0;
        this.date = parcel.readLong();
        this.localCreateTime = parcel.readLong();
        this.labelLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelPrivate = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        Parcelable.Creator<TextExtraStruct> creator4 = TextExtraStruct.CREATOR;
        this.textExtra = parcel.createTypedArrayList(creator4);
        this.isTop = parcel.readInt();
        this.liveAuthorLabelStyle = parcel.readInt();
        this.labelTop = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.originAuthor = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.musicStarter = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mLabelOriginAuthorText = parcel.readString();
        this.mLabelMusicStarterText = parcel.readString();
        this.originalPos = parcel.readInt();
        this.distance = parcel.readString();
        this.distanceRaw = parcel.readString();
        this.distanceType = parcel.readInt();
        this.anchorShowDistanceTag = parcel.readInt();
        this.nearbyPeopleEnterInfo = (NearbyPeopleEnterInfo) parcel.readParcelable(NearbyPeopleEnterInfo.class.getClassLoader());
        this.noneNearbyToast = parcel.readString();
        this.landingPage = parcel.readString();
        this.isAd = parcel.readByte() != 0;
        this.asyncAdInfo = (AsyncAdInfo) parcel.readParcelable(AsyncAdInfo.class.getClassLoader());
        this.awemeMarketInfo = (AwemeMarketInfo) parcel.readParcelable(AwemeMarketInfo.class.getClassLoader());
        this.isVr = parcel.readByte() != 0;
        this.isRelieve = parcel.readByte() != 0;
        this.isChimeVideo = parcel.readByte() != 0;
        this.adSchedule = parcel.readString();
        this.xiGuaTask = (XiGuaTaskStruct) parcel.readParcelable(XiGuaTaskStruct.class.getClassLoader());
        this.preload = (Preload) parcel.readParcelable(Preload.class.getClassLoader());
        this.feedCount = parcel.readLong();
        this.pullType = parcel.readInt();
        this.feedFetchCount = parcel.readInt();
        this.isEffectDesigner = parcel.readInt();
        this.dcdVideoExtra = (DCDVideoExtra) parcel.readParcelable(DCDVideoExtra.class.getClassLoader());
        this.awemeACLShareInfo = (AwemeACLShare) parcel.readParcelable(AwemeACLShare.class.getClassLoader());
        this.promotePublishType = parcel.readString();
        this.isFantasy = parcel.readByte() != 0;
        this.withPromotionalMusic = parcel.readByte() != 0;
        this.stickerEntranceInfo = (NewFaceStickerBean) parcel.readParcelable(NewFaceStickerBean.class.getClassLoader());
        this.templateInfo = (UlikeMergedTemplateStruct) parcel.readParcelable(UlikeMergedTemplateStruct.class.getClassLoader());
        this.starRecommendTag = parcel.readString();
        this.adOrderId = parcel.readString();
        this.interactStickerStructs = parcel.createTypedArrayList(InteractStickerStruct.CREATOR);
        this.flashMobLabel = (FlashMobAwemeLabel) parcel.readParcelable(FlashMobAwemeLabel.class.getClassLoader());
        this.activityId = parcel.readString();
        this.newSourceType = parcel.readString();
        this.newSourceId = parcel.readString();
        this.anchor = (Anchor) parcel.readParcelable(Anchor.class.getClassLoader());
        this.anchors = parcel.createTypedArrayList(AnchorCommonStruct.CREATOR);
        this.anchorInfo = (AnchorInfo) parcel.readParcelable(AnchorInfo.class.getClassLoader());
        this.awemeNationalTask = (AwemeNationalTask) parcel.readParcelable(AwemeNationalTask.class.getClassLoader());
        this.videoReplyStruct = (VideoReplyStruct) parcel.readParcelable(VideoReplyStruct.class.getClassLoader());
        this.recommendCardType = parcel.readInt();
        this.localExposure = (LocalExposureStruct) parcel.readParcelable(LocalExposureStruct.class.getClassLoader());
        this.recommendCollectStruct = (RecommendCollectStruct) parcel.readParcelable(RecommendCollectStruct.class.getClassLoader());
        this.exposureTextOnCover = parcel.readString();
        this.hasSyncForwardAweme = parcel.readByte() != 0;
        this.haveDashboard = parcel.readByte() != 0;
        this.liveWindowShowTime = parcel.readLong();
        this.isLiveReplay = parcel.readByte() != 0;
        this.newLabel = parcel.readInt();
        this.liveId = parcel.readLong();
        this.mNewRelationLabel = parcel.createTypedArrayList(RelationLabelNew.CREATOR);
        this.detailLivePreviewStatus = (DetailLivePreviewStatus) parcel.readParcelable(DetailLivePreviewStatus.class.getClassLoader());
        this.starAtlasInfo = (AwemeStarAtlas) parcel.readParcelable(AwemeStarAtlas.class.getClassLoader());
        this.familiarRecommendUser = parcel.createTypedArrayList(User.CREATOR);
        this.descLanguage = parcel.readString();
        this.floatingCardInfo = (FloatingCardInfo) parcel.readParcelable(FloatingCardInfo.class.getClassLoader());
        this.originCommentIds = parcel.createStringArrayList();
        this.hasVisionSearchEntry = parcel.readByte() != 0;
        this.teenMinorKonwledge = (TeenMinorKnowledge) parcel.readParcelable(TeenMinorKnowledge.class.getClassLoader());
        this.teenSearchBoxInfo = (TeenSearchBoxInfo) parcel.readParcelable(TeenSearchBoxInfo.class.getClassLoader());
        this.teenGrootBarInfo = (TeenGrootBarInfo) parcel.readParcelable(TeenGrootBarInfo.class.getClassLoader());
        this.teenRelatedSearch = (TeenRelatedSearch) parcel.readParcelable(TeenRelatedSearch.class.getClassLoader());
        this.teenPublishIconType = parcel.readInt();
        this.teenItemSourceType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.isCardMode = null;
        } else {
            this.isCardMode = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.teenAnchorInfo = (TeenAnchorInfo) parcel.readParcelable(TeenAnchorInfo.class.getClassLoader());
        this.teenAlbumInfo = (TeenAlbumInfo) parcel.readParcelable(TeenAlbumInfo.class.getClassLoader());
        this.teenHotSpot = (TeenHotSpot) parcel.readParcelable(TeenHotSpot.class.getClassLoader());
        this.teenCollectStatus = parcel.readInt();
        this.teenForceInsertId = parcel.readString();
        this.teenBoostId = parcel.readString();
        this.teenSearchTag = parcel.readString();
        this.teenBottomBar = (TeenBottomBar) parcel.readParcelable(TeenBottomBar.class.getClassLoader());
        this.teenInteractStickers = parcel.createTypedArrayList(TeenInteractSticker.CREATOR);
        if (parcel.readByte() == 0) {
            this.isSubscribeViewed = null;
        } else {
            this.isSubscribeViewed = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.needVisionSearchEntry = parcel.readByte() != 0;
        this.userProfileInitInfo = (UserProfileInitInfo) parcel.readParcelable(UserProfileInitInfo.class.getClassLoader());
        this.exposureCoverText = parcel.readString();
        this.exposureDetailText = parcel.readString();
        this.isForcePlaced = parcel.readByte() != 0;
        this.searchPosition = parcel.readInt();
        this.originSearchPosition = parcel.readInt();
        this.feedLiveExtendShowing = parcel.readInt();
        this.searchPositionToInternal = parcel.readInt();
        this.slideMethod = parcel.readString();
        this.playSlideMethod = parcel.readString();
        this.playletTotalEpisode = parcel.readLong();
        this.seriesShowFailReasonCategories = parcel.readInt();
        this.seriesShowFailReasonDetail = parcel.readInt();
        this.offlineType = parcel.readInt();
        this.offlineCacheTime = parcel.readLong();
        this.offlineCacheFromDisk = parcel.readByte() != 0;
        this.searchFeedType = parcel.readString();
        this.mSearchData = (SearchData) parcel.readParcelable(SearchData.class.getClassLoader());
        this.originTextDesc = parcel.readString();
        this.originTextExtra = parcel.createTypedArrayList(creator4);
        this.customizedPropInfo = parcel.readString();
        this.requestId = parcel.readString();
        this.awemePosition = parcel.readInt();
        this.originAwemePosition = parcel.readInt();
        this.slotId = parcel.readString();
        this.mCurrCityCollectionName = parcel.readString();
        this.mNextCityCollectionName = parcel.readString();
        this.mCityId = parcel.readString();
        this.mTabId = parcel.readString();
        this.mCollectionId = parcel.readString();
        this.isCollectionType = parcel.readByte() != 0;
        this.mVideoSource = parcel.readString();
        this.shareUniqueId = parcel.readString();
        this.mConcatAndUploadState = parcel.readInt();
        this.awemeControl = (AwemeControl) parcel.readParcelable(AwemeControl.class.getClassLoader());
        this.poiOpCardStruct = (PoiOpCardStruct) parcel.readParcelable(PoiOpCardStruct.class.getClassLoader());
        this.adNearbyCardStruct = (AdNearbyCardStruct) parcel.readParcelable(AdNearbyCardStruct.class.getClassLoader());
        this.simplePoiInfoStruct = (SimplePoiInfoStruct) parcel.readParcelable(SimplePoiInfoStruct.class.getClassLoader());
        this.challengeCardStruct = (ChallengeCardStruct) parcel.readParcelable(ChallengeCardStruct.class.getClassLoader());
        this.nearbyCardStruct = (NearbyCardStruct) parcel.readParcelable(NearbyCardStruct.class.getClassLoader());
        Parcelable.Creator<CommentStruct> creator5 = CommentStruct.CREATOR;
        this.nearbyCoverComments = parcel.createTypedArrayList(creator5);
        this.nearbyLifeCardStruct = (NearbyLifeCardStruct) parcel.readParcelable(NearbyLifeCardStruct.class.getClassLoader());
        this.nearbyLocalRecommendCard = (NearbyLocalRecommendCard) parcel.readParcelable(NearbyLocalRecommendCard.class.getClassLoader());
        this.relatedSearchBar = (RelatedSearchBarStruct) parcel.readParcelable(RelatedSearchBarStruct.class.getClassLoader());
        this.rateScore = parcel.readString();
        this.nearbyLevel = parcel.readInt();
        this.mMobParams = parcel.readHashMap(Aweme.class.getClassLoader());
        this.challengeId = parcel.readString();
        this.hybridLabels = parcel.createTypedArrayList(AwemeHybridLabelModel.CREATOR);
        this.relationRecommendInfo = (AwemeRelationRecommendModel) parcel.readParcelable(AwemeRelationRecommendModel.class.getClassLoader());
        this.repostGroupId = parcel.readString();
        this.repostUserId = parcel.readString();
        this.searchExtraStruct = (SearchExtraStruct) parcel.readParcelable(SearchExtraStruct.class.getClassLoader());
        this.exposeSharer = (ExposeSharer) parcel.readParcelable(ExposeSharer.class.getClassLoader());
        this.anchorType = parcel.readInt();
        this.standardAnchorType = parcel.readInt();
        this.showCommonAnchorType = parcel.readInt();
        this.liveType = parcel.readString();
        this.reportAction = parcel.readByte() != 0;
        this.isCompleted = parcel.readByte() != 0;
        this.shareUserNickName = parcel.readString();
        this.shareUserId = parcel.readString();
        this.teenVideo = parcel.readInt();
        this.strongGuideAfterPublish = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.duration = null;
        } else {
            this.duration = Integer.valueOf(parcel.readInt());
        }
        this.gdAd = (AwemeGDAdStruct) parcel.readParcelable(AwemeGDAdStruct.class.getClassLoader());
        this.redPacket = (RedPacketStruct) parcel.readParcelable(RedPacketStruct.class.getClassLoader());
        this.labelFriend = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.sortLabel = parcel.readString();
        this.commentList = parcel.createTypedArrayList(creator5);
        if (parcel.readByte() == 0) {
            this.authorUserId = null;
        } else {
            this.authorUserId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.bodydanceScore = null;
        } else {
            this.bodydanceScore = Integer.valueOf(parcel.readInt());
        }
        this.geofencing = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.vrType = null;
        } else {
            this.vrType = Integer.valueOf(parcel.readInt());
        }
        this.promotions = parcel.createTypedArrayList(PromotionStruct.CREATOR);
        this.segmentLongitudes = parcel.readString();
        this.segmentLatitudes = parcel.readString();
        this.challengePosition = parcel.createTypedArrayList(creator2);
        this.gestureRedPacket = (CommerceActivityStruct) parcel.readParcelable(CommerceActivityStruct.class.getClassLoader());
        this.stickerDetail = (NewFaceStickerStruct) parcel.readParcelable(NewFaceStickerStruct.class.getClassLoader());
        this.openPlatformName = parcel.readString();
        this.openPlatformInfo = (OpenPlatformStruct) parcel.readParcelable(OpenPlatformStruct.class.getClassLoader());
        this.simplePromotions = parcel.readString();
        this.simpleShopSeeding = parcel.readString();
        this.aclInfo = (AwemeACLShare) parcel.readParcelable(AwemeACLShare.class.getClassLoader());
        this.vpaInfo = (VPAInfoStruct) parcel.readParcelable(VPAInfoStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.withSurvey = null;
        } else {
            this.withSurvey = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.itemStitch = null;
        } else {
            this.itemStitch = Integer.valueOf(parcel.readInt());
        }
        this.shareTask = (ShareTask) parcel.readParcelable(ShareTask.class.getClassLoader());
        this.rapidRedPacket = (RapidRedPacketStruct) parcel.readParcelable(RapidRedPacketStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.mediaSimid = null;
        } else {
            this.mediaSimid = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.mediaSimilarId = null;
        } else {
            this.mediaSimilarId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.isTextMode = null;
        } else {
            this.isTextMode = Integer.valueOf(parcel.readInt());
        }
        this.videoRedPacketInfo = (TCVideoRedPacketStruct) parcel.readParcelable(TCVideoRedPacketStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isInScope = null;
        } else {
            this.isInScope = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.tc21LightUp = (TC21InteractiveVideoStruct) parcel.readParcelable(TC21InteractiveVideoStruct.class.getClassLoader());
        this.toutiaoReadingBar = (ReadingBarStruct) parcel.readParcelable(ReadingBarStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isCreator = null;
        } else {
            this.isCreator = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.xiguaRelatedBar = (XiguaRelatedBarStruct) parcel.readParcelable(XiguaRelatedBarStruct.class.getClassLoader());
        this.ancestorInfo = (AncestorInfoStruct) parcel.readParcelable(AncestorInfoStruct.class.getClassLoader());
        this.videoSafetyCheckControl = (VideoSafetyControl) parcel.readParcelable(VideoSafetyControl.class.getClassLoader());
        this.vsDistributeType = parcel.readInt();
        this.enterpriseInfo = (AwemeEnterpriseInfo) parcel.readParcelable(AwemeEnterpriseInfo.class.getClassLoader());
        this.episodeStruct = (VSEpisodeStruct) parcel.readParcelable(VSEpisodeStruct.class.getClassLoader());
        this.vsBar = (VSBarStruct) parcel.readParcelable(VSBarStruct.class.getClassLoader());
        this.familiarActivity = (FamiliarActivityStruct) parcel.readParcelable(FamiliarActivityStruct.class.getClassLoader());
        this.searchRecalled = parcel.readByte() != 0;
        this.searchVideoPhData = (SearchVideoPhData) parcel.readParcelable(SearchVideoPhData.class.getClassLoader());
        this.douDiscountMixInfo = (HotSearchInfo) parcel.readParcelable(HotSearchInfo.class.getClassLoader());
        this.effectGuide = (EffectGuideStruct) parcel.readParcelable(EffectGuideStruct.class.getClassLoader());
        Parcelable.Creator<ImageUrlStruct> creator6 = ImageUrlStruct.CREATOR;
        this.images = parcel.createTypedArrayList(creator6);
        this.relationLabels = parcel.createTypedArrayList(RelationDynamicLabel.CREATOR);
        this.commerceTopLabels = parcel.createTypedArrayList(CommerceLabelStruct.CREATOR);
        this.commerceBelowLabel = (CommerceLabelStruct) parcel.readParcelable(CommerceLabelStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.horizontalType = null;
        } else {
            this.horizontalType = Integer.valueOf(parcel.readInt());
        }
        this.duetOriginItemId = parcel.readString();
        this.guideBtnText = parcel.readString();
        this.questionnaire = (QuestionnaireStruct) parcel.readParcelable(QuestionnaireStruct.class.getClassLoader());
        this.fakeHorizontalInfo = (FakeHorizontalStruct) parcel.readParcelable(FakeHorizontalStruct.class.getClassLoader());
        this.mixFlowParam = (MixFlowParam) parcel.readParcelable(MixFlowParam.class.getClassLoader());
        this.rewardStatistics = (RewardStatisticsStruct) parcel.readParcelable(RewardStatisticsStruct.class.getClassLoader());
        this.guideBtnConfig = parcel.readString();
        this.guideBtnSchema = parcel.readString();
        this.circleInfo = (CircleTipStruct) parcel.readParcelable(CircleTipStruct.class.getClassLoader());
        this.seriesInfo = (SeriesStructV2) parcel.readParcelable(SeriesStructV2.class.getClassLoader());
        this.seriesPaidInfo = (SeriesItemPaidInfoStruct) parcel.readParcelable(SeriesItemPaidInfoStruct.class.getClassLoader());
        this.xiguaIncomeBar = (XiGuaIncomeBarStruct) parcel.readParcelable(XiGuaIncomeBarStruct.class.getClassLoader());
        this.boostInfo = (BoostInfoStruct) parcel.readParcelable(BoostInfoStruct.class.getClassLoader());
        this.isAwemeInSystemSeeLaterCollects = parcel.readByte() != 0;
        this.isMeteor = parcel.readInt();
        this.hasViewed = parcel.readInt();
        this.shareFrom = parcel.readString();
        if (parcel.readByte() == 0) {
            this.itemShare = null;
        } else {
            this.itemShare = Integer.valueOf(parcel.readInt());
        }
        this.recommendTemplate = (RecommendTemplateStruct) parcel.readParcelable(RecommendTemplateStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.storySourceType = null;
        } else {
            this.storySourceType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.isKaraoke = null;
        } else {
            this.isKaraoke = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.showFollowButton = (ShowFollowButton) parcel.readParcelable(ShowFollowButton.class.getClassLoader());
        this.impressionData = (ImpressionStruct) parcel.readParcelable(ImpressionStruct.class.getClassLoader());
        this.geohash = parcel.readString();
        this.poiFootprintInfo = (PoiFootprintStruct) parcel.readParcelable(PoiFootprintStruct.class.getClassLoader());
        this.diggBtnType = parcel.readString();
        this.quickCommentType = parcel.readString();
        this.socialTagList = parcel.createTypedArrayList(SocialTagStruct.CREATOR);
        if (parcel.readByte() == 0) {
            this.showSocialTagArraw = null;
        } else {
            this.showSocialTagArraw = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.feedDiversitySurvey = (FeedDiversitySurvey) parcel.readParcelable(FeedDiversitySurvey.class.getClassLoader());
        this.storySectionId = parcel.readString();
        this.libfinsertTaskId = parcel.readString();
        this.boostHistoryId = parcel.readString();
        this.livePaidRoom = (LivePaidRoom) parcel.readParcelable(LivePaidRoom.class.getClassLoader());
        this.relatedRecom = (RelatedRecom) parcel.readParcelable(RelatedRecom.class.getClassLoader());
        this.relatedRecomFeedback = parcel.readString();
        this.textCopyParams = (SearchTextCopyParams) parcel.readParcelable(SearchTextCopyParams.class.getClassLoader());
        this.singleImage = (SearchSingleImage) parcel.readParcelable(SearchSingleImage.class.getClassLoader());
        this.nearbyEcomEntranceInfo = (NearbyEcomEntranceStruct) parcel.readParcelable(NearbyEcomEntranceStruct.class.getClassLoader());
        this.commentAggregation = parcel.readInt();
        this.guideBtn = (GuideBtnStruct) parcel.readParcelable(GuideBtnStruct.class.getClassLoader());
        this.commerceBtn = (CommerceBtnStruct) parcel.readParcelable(CommerceBtnStruct.class.getClassLoader());
        this.searchLogFromServer = parcel.readHashMap(Aweme.class.getClassLoader());
        this.fansGroupDigCount = parcel.readLong();
        this.recommendInfo = parcel.readString();
        this.duetOriginItem = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.duetAggregateInMusicTab = null;
        } else {
            this.duetAggregateInMusicTab = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.isDuetSing = null;
        } else {
            this.isDuetSing = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.liveFeedbackCard = (LiveFeedbackCard) parcel.readParcelable(LiveFeedbackCard.class.getClassLoader());
        this.duetCount = parcel.readLong();
        this.feedbackStatus = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.isTemplateAuthorSelf = null;
        } else {
            this.isTemplateAuthorSelf = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.noSelectedMusic = null;
        } else {
            this.noSelectedMusic = Integer.valueOf(parcel.readInt());
        }
        this.createTimeConfig = (CreateTimeConfig) parcel.readParcelable(CreateTimeConfig.class.getClassLoader());
        this.segmentJump = (SegmentJump) parcel.readParcelable(SegmentJump.class.getClassLoader());
        this.videoAbstract = (VideoAbstract) parcel.readParcelable(VideoAbstract.class.getClassLoader());
        this.videoFullText = (VideoFullText) parcel.readParcelable(VideoFullText.class.getClassLoader());
        this.commentPermissionInfo = (CommentPermissionInfo) parcel.readParcelable(CommentPermissionInfo.class.getClassLoader());
        this.addicInfo = parcel.readString();
        this.antiAddictionMask = (AntiAddictionMask) parcel.readParcelable(AntiAddictionMask.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isMultiContent = null;
        } else {
            this.isMultiContent = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.categoryDa = null;
        } else {
            this.categoryDa = Integer.valueOf(parcel.readInt());
        }
        this.feedEventCardInfo = (FeedEventCardInfo) parcel.readParcelable(FeedEventCardInfo.class.getClassLoader());
        this.nearbyTabBubble = (NearbyBubbleStruct) parcel.readParcelable(NearbyBubbleStruct.class.getClassLoader());
        this.standardBarInfoList = parcel.createTypedArrayList(StandardBarInfoStruct.CREATOR);
        this.imgBitrate = parcel.createTypedArrayList(ImageGearedStruct.CREATOR);
        if (parcel.readByte() == 0) {
            this.showMusicCollectButton = null;
        } else {
            this.showMusicCollectButton = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.musicDisplayMappingTitle = parcel.readString();
        this.sharedItem = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.fullscreenStrategy = parcel.readString();
        this.webRawData = parcel.readString();
        this.originalImages = parcel.createTypedArrayList(creator6);
        this.extraInfo = parcel.readString();
        this.admireAuth = (AdmireAuth) parcel.readParcelable(AdmireAuth.class.getClassLoader());
        this.pressPanelInfo = parcel.readString();
        this.relevantLive = (RelevantLive) parcel.readParcelable(RelevantLive.class.getClassLoader());
        this.diggLottie = (DiggLottie) parcel.readParcelable(DiggLottie.class.getClassLoader());
        this.relatedMusicAnchor = (RelatedMusicAnchorStruct) parcel.readParcelable(RelatedMusicAnchorStruct.class.getClassLoader());
        this.imageAlbumMusicInfo = (ImageAlbumMusicInfo) parcel.readParcelable(ImageAlbumMusicInfo.class.getClassLoader());
        this.videoTag = parcel.createTypedArrayList(VideoTagStruct.CREATOR);
        this.recallType = parcel.readInt();
        this.knowledgeBar = (KnowledgeBar) parcel.readParcelable(KnowledgeBar.class.getClassLoader());
        this.knowledgeExtra = parcel.readString();
        this.itemPitayaParam = parcel.readString();
        this.feedItemPitayaParam = parcel.readString();
        this.commentToutiaoReadingBar = (ReadingBarStruct) parcel.readParcelable(ReadingBarStruct.class.getClassLoader());
        this.itemProductRelatedInfo = (ItemProductRelatedInfoStruct) parcel.readParcelable(ItemProductRelatedInfoStruct.class.getClassLoader());
        this.hotComment = (HotCommentStruct) parcel.readParcelable(HotCommentStruct.class.getClassLoader());
        this.ecomVideoSampleInfo = parcel.readString();
        this.similarProductEntranceInfo = (SimilarProductEntranceInfo) parcel.readParcelable(SimilarProductEntranceInfo.class.getClassLoader());
        this.existsInCollectionFolder = parcel.readInt();
        this.fansToolBar = (FansToolBarStruct) parcel.readParcelable(FansToolBarStruct.class.getClassLoader());
        this.commentXiguaRelatedBar = (XiguaRelatedBarStruct) parcel.readParcelable(XiguaRelatedBarStruct.class.getClassLoader());
        this.musicGuidanceTagList = parcel.readArrayList(Aweme.class.getClassLoader());
        this.storyTtlMinute = parcel.readInt();
        this.fromNearbyBar = (FromNearbyBarStruct) parcel.readParcelable(FromNearbyBarStruct.class.getClassLoader());
        this.channelGuideStruct = (NearbyChannelGuideStruct) parcel.readParcelable(NearbyChannelGuideStruct.class.getClassLoader());
        this.friendWatchExtraInfo = (FriendWatchExtraInfo) parcel.readParcelable(FriendWatchExtraInfo.class.getClassLoader());
        this.hangoutCardStruct = (HangoutCardStruct) parcel.readParcelable(HangoutCardStruct.class.getClassLoader());
        this.shareLocalData = (ShareLocalData) parcel.readParcelable(ShareLocalData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.hasEcomLiveParsered = null;
        } else {
            this.hasEcomLiveParsered = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.isEcomLive = null;
        } else {
            this.isEcomLive = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.hasMetaInfosParsered = null;
        } else {
            this.hasMetaInfosParsered = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.hasVideoTagsV2Parsered = null;
        } else {
            this.hasVideoTagsV2Parsered = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.hasScoreInfosParsered = null;
        } else {
            this.hasScoreInfosParsered = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.scoreInfos = parcel.readHashMap(Aweme.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.hasTagStrParsered = null;
        } else {
            this.hasTagStrParsered = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.tagStr = parcel.readString();
        this.satiParamForPitaya = parcel.readString();
        this.chapterList = parcel.createTypedArrayList(ChapterInfo.CREATOR);
        this.originalAudio = (OriginalAudioStruct) parcel.readParcelable(OriginalAudioStruct.class.getClassLoader());
        this.userDiggedEmoji = parcel.readLong();
        this.feedComponentCrtl = (FeedComponentCtrl) parcel.readParcelable(FeedComponentCtrl.class.getClassLoader());
        this.feedComponentHideCtrl = (FeedComponentHideCtrl) parcel.readParcelable(FeedComponentHideCtrl.class.getClassLoader());
        this.componentInfo = (ComponentInfo) parcel.readParcelable(ComponentInfo.class.getClassLoader());
        this.videoDiaryInfo = (DiaryStruct) parcel.readParcelable(DiaryStruct.class.getClassLoader());
        this.ipAttribution = parcel.readString();
        this.dislikeReasonList = (DislikeDynamicReasonList) parcel.readParcelable(DislikeDynamicReasonList.class.getClassLoader());
        this.videoNodeInfo = (VideoNodeInfoStruct) parcel.readParcelable(VideoNodeInfoStruct.class.getClassLoader());
        this.xiguaExtraInfo = parcel.readString();
        this.isOriginText = parcel.readByte() != 0;
        this.cooperationInfo = (CooperationInfoStruct) parcel.readParcelable(CooperationInfoStruct.class.getClassLoader());
        this.showCollectHint = parcel.readInt();
        this.feedCommentConfig = (FeedCommentConfigStruct) parcel.readParcelable(FeedCommentConfigStruct.class.getClassLoader());
        this.recommendReasonData = (RecommendReasonData) parcel.readParcelable(RecommendReasonData.class.getClassLoader());
        this.relatedVideo = (RelatedVideoStruct) parcel.readParcelable(RelatedVideoStruct.class.getClassLoader());
        this.isImageBeat = parcel.readByte() != 0;
        this.musicPromoteCommentAnchor = (MusicPromoteCommentAnchorStruct) parcel.readParcelable(MusicPromoteCommentAnchorStruct.class.getClassLoader());
        this.addicData = (AddicStruct) parcel.readParcelable(AddicStruct.class.getClassLoader());
        this.addictionInfo = (AddictionInfo) parcel.readParcelable(AddictionInfo.class.getClassLoader());
        this.isAddictInfoInit = (AtomicBoolean) AutoParcelManager.getInstance().LIZIZ(parcel);
        this.isDeleteWhenLoadMoreOnRecommendPage = parcel.readByte() != 0;
        this.cfGroup = (CFGroupStruct) parcel.readParcelable(CFGroupStruct.class.getClassLoader());
        this.cfItemType = parcel.readInt();
        this.skiiVisibilityLabel = parcel.readString();
        this.dislikeDimensionList = parcel.createTypedArrayList(DislikeDimensionStruct.CREATOR);
        this.photoSearchEntrance = (PhotoSearchEntrance) parcel.readParcelable(PhotoSearchEntrance.class.getClassLoader());
        this.listenVideoStatus = parcel.readLong();
        this.danmakuConbtrol = (DanmakuControlStruct) parcel.readParcelable(DanmakuControlStruct.class.getClassLoader());
        this.danmakuControl = (DanmakuControlStruct) parcel.readParcelable(DanmakuControlStruct.class.getClassLoader());
        this.itemOrder = parcel.readInt();
        this.isLifeItem = parcel.readByte() != 0;
        this.commerceTracker = parcel.readString();
        this.hangoutTagInfo = (HangoutTagInfo) parcel.readParcelable(HangoutTagInfo.class.getClassLoader());
        this.mainArchCommon = (MainArchCommon) parcel.readParcelable(MainArchCommon.class.getClassLoader());
        this.lvideoBrief = (LVideoBriefStruct) parcel.readParcelable(LVideoBriefStruct.class.getClassLoader());
        this.followUnreadEntrance = (FollowUnreadStuct) parcel.readParcelable(FollowUnreadStuct.class.getClassLoader());
        this.componentInfoV2 = (ComponentInfo) parcel.readParcelable(ComponentInfo.class.getClassLoader());
        this.commonBarInfo = parcel.createTypedArrayList(BottomBarInfo.CREATOR);
        this.itemWarnNotification = (ItemWarnNotificationStruct) parcel.readParcelable(ItemWarnNotificationStruct.class.getClassLoader());
        this.lifeSpuCard = (LifeSpuCardStruct) parcel.readParcelable(LifeSpuCardStruct.class.getClassLoader());
        this.extraInfoJSON = (ExtraInfoModel) parcel.readParcelable(ExtraInfoModel.class.getClassLoader());
        this.previewTitle = parcel.readString();
        this.previewVideoStatus = parcel.readInt();
        this.nowPostInfo = (NowPostInfo) parcel.readParcelable(NowPostInfo.class.getClassLoader());
        this.shareRiskWarning = (ShareRiskWarningStruct) parcel.readParcelable(ShareRiskWarningStruct.class.getClassLoader());
        this.hasRelatedRec = parcel.readInt();
        this.nowPostType = parcel.readInt();
        this.fastComment = parcel.readByte() != 0;
        this.jumpTabInfoList = parcel.createTypedArrayList(JumpTabInfoStruct.CREATOR);
        this.relatedRecLabel = (RelatedRecLabel) parcel.readParcelable(RelatedRecLabel.class.getClassLoader());
        this.remindIcon = (RemindIconStruct) parcel.readParcelable(RemindIconStruct.class.getClassLoader());
        this.guideSceneInfo = (GuideSceneInfo) parcel.readParcelable(GuideSceneInfo.class.getClassLoader());
        this.profileUid = parcel.readString();
        this.profileSecUid = parcel.readString();
        this.clipPaging = (ClipPagingStruct) parcel.readParcelable(ClipPagingStruct.class.getClassLoader());
        this.animatedImageInfo = (AnimatedImageStruct) parcel.readParcelable(AnimatedImageStruct.class.getClassLoader());
        this.vtagSearch = (VSearchTagStruct) parcel.readParcelable(VSearchTagStruct.class.getClassLoader());
        this.yummeStatisticsInfo = (YummeStatisticsStruct) parcel.readParcelable(YummeStatisticsStruct.class.getClassLoader());
        this.pushPermissionButton = (PushPermissionButtonStruct) parcel.readParcelable(PushPermissionButtonStruct.class.getClassLoader());
        this.itemMaskStatus = parcel.readInt();
        this.showMixCollectHint = parcel.readByte() != 0;
        this.authorMaskTag = parcel.readLong();
        this.bookBar = (BookBarStruct) parcel.readParcelable(BookBarStruct.class.getClassLoader());
        this.userCertLabel = parcel.readInt();
        this.fromPlacerInsert = parcel.readByte() != 0;
        this.lightWeightSurveyInfo = (LightWeightSurveyInfo) parcel.readParcelable(LightWeightSurveyInfo.class.getClassLoader());
        this.isSharePost = parcel.readByte() != 0;
        this.relatedCollectsInfo = (RelatedCollectsInfoStruct) parcel.readParcelable(RelatedCollectsInfoStruct.class.getClassLoader());
        this.hasBusinessProp = parcel.readInt();
        this.relatedXiguaGuide = (RelatedXiguaGuideStruct) parcel.readParcelable(RelatedXiguaGuideStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.userRecommendStatus = null;
        } else {
            this.userRecommendStatus = Integer.valueOf(parcel.readInt());
        }
        this.imageComment = (ImageCommentStruct) parcel.readParcelable(ImageCommentStruct.class.getClassLoader());
        this.preAggregationInfo = (PreAggregationStruct) parcel.readParcelable(PreAggregationStruct.class.getClassLoader());
        this.visualSearchInfo = (VisualSearchStructV3) parcel.readParcelable(VisualSearchStructV3.class.getClassLoader());
        this.ttsIdList = parcel.createStringArrayList();
        this.refTtsIdList = parcel.createStringArrayList();
        this.voiceModifyIdList = parcel.createStringArrayList();
        this.refVoiceModifyIdList = parcel.createStringArrayList();
        this.nearbyFeedDualAnchorInfo = (NearbyFeedDualAnchorInfoStruct) parcel.readParcelable(NearbyFeedDualAnchorInfoStruct.class.getClassLoader());
        this.nearbyVideoAttribute = (NearbyVideoAttribute) parcel.readParcelable(NearbyVideoAttribute.class.getClassLoader());
        this.grouponDualRoomInfoStruct = (GrouponDualRoomInfoStruct) parcel.readParcelable(GrouponDualRoomInfoStruct.class.getClassLoader());
        this.lifeMallFeedInfo = (LifeMallFeedInfo) parcel.readParcelable(LifeMallFeedInfo.class.getClassLoader());
        this.grouponTransJson = parcel.readString();
        this.nearbyTrackParam = parcel.readString();
        this.authenticationToken = parcel.readString();
        this.awemeListenStruct = (AwemeListenStruct) parcel.readParcelable(AwemeListenStruct.class.getClassLoader());
        this.articleInfo = (ArticleInfoStruct) parcel.readParcelable(ArticleInfoStruct.class.getClassLoader());
        this.isItemRoundedCorner = parcel.readByte() != 0;
        this.shootCameraSource = parcel.readInt();
        this.relatedVideoExtra = (RelatedVideoExtraStruct) parcel.readParcelable(RelatedVideoExtraStruct.class.getClassLoader());
        this.videoGameDataChannelConfig = (VideoGameDataChannelConfigStruct) parcel.readParcelable(VideoGameDataChannelConfigStruct.class.getClassLoader());
        this.poiDcardStruct = (PoiDcardStruct) parcel.readParcelable(PoiDcardStruct.class.getClassLoader());
        this.hasEcomGoodsCard = parcel.readInt();
        this.fallCardStruct = (FallCardStruct) parcel.readParcelable(FallCardStruct.class.getClassLoader());
        this.dislikeDimensionListV2 = parcel.createTypedArrayList(DislikeStructOpt.CREATOR);
        this.isMomentFromCache = parcel.readByte() != 0;
        this.anchorList = (AwemeAnchorListStruct) parcel.readParcelable(AwemeAnchorListStruct.class.getClassLoader());
        this.ecoSystemQuestion = parcel.readString();
        this.ecoSystemSurveyInfo = (EcoSystemSurveyInfo) parcel.readParcelable(EcoSystemSurveyInfo.class.getClassLoader());
        this.linkDiggData = (LinkDiggData) parcel.readParcelable(LinkDiggData.class.getClassLoader());
        this.hotsoonInfoAweme = (HotsoonInfoAweme) parcel.readParcelable(HotsoonInfoAweme.class.getClassLoader());
        this.guideBtnDump = (GuideBtnStruct) parcel.readParcelable(GuideBtnStruct.class.getClassLoader());
        this.imageRelatedCard = (ImageRelatedCardStruct) parcel.readParcelable(ImageRelatedCardStruct.class.getClassLoader());
        this.distributeCircle = (DistributeCircleStruct) parcel.readParcelable(DistributeCircleStruct.class.getClassLoader());
        this.dcmInfo = (DcmInfo) parcel.readParcelable(DcmInfo.class.getClassLoader());
        this.skiiFirst = parcel.readInt();
        this.videoEcomProductInfo = parcel.readString();
        this.lowActiveRecommendShareScoreRate = parcel.readDouble();
        this.authorAbInfo = (AuthorAbInfoStruct) parcel.readParcelable(AuthorAbInfoStruct.class.getClassLoader());
        this.imShare = (IMShareStruct) parcel.readParcelable(IMShareStruct.class.getClassLoader());
        this.ecomVideoBusinessParams = parcel.readString();
        this.commentWordsRecommend = (CommentWordsRecommendStruct) parcel.readParcelable(CommentWordsRecommendStruct.class.getClassLoader());
        this.effectGuideV2 = (EffectGuideStruct) parcel.readParcelable(EffectGuideStruct.class.getClassLoader());
        this.isGovMediaFeedComponentCtrl = parcel.readInt();
        this.isHighShareRateFeed = parcel.readInt();
        this.imageCropCtrl = parcel.readInt();
        this.yummeRecreason = parcel.createTypedArrayList(YummeRecReason.CREATOR);
        this.isSlides = parcel.readByte() != 0;
        this.isSlidesBeat = parcel.readInt();
        this.slidesMusicBeats = parcel.readArrayList(Aweme.class.getClassLoader());
        this.specialImageInfo = (SpecialImageStruct) parcel.readParcelable(SpecialImageStruct.class.getClassLoader());
        this.mediaType = parcel.readInt();
        this.yummeMixInfo = (YummeMixInfo) parcel.readParcelable(YummeMixInfo.class.getClassLoader());
        this.replySmartEmojis = parcel.createTypedArrayList(ItemSmartEmojiStruct.CREATOR);
        this.hostRawData = parcel.readString();
        this.isHost = parcel.readByte() != 0;
        this.itemExpandData = parcel.readString();
        this.darkWatermarkEffect = parcel.readByte() != 0;
        this.chanFeedVideo = (ChanFeedVideoStruct) parcel.readParcelable(ChanFeedVideoStruct.class.getClassLoader());
        this.activityVideoType = parcel.readLong();
        this.liveAppointmentInfo = (LiveAppointmentDetail) parcel.readParcelable(LiveAppointmentDetail.class.getClassLoader());
        this.liveAppointmentReserveNums = parcel.readLong();
        if (parcel.readByte() == 0) {
            this.hasSubscribe = null;
        } else {
            this.hasSubscribe = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.hasProfileInspiration = parcel.readByte() != 0;
        this.creatorDiagnose = (CreatorDiagnoseSturct) parcel.readParcelable(CreatorDiagnoseSturct.class.getClassLoader());
        this.personalPageBottonDiagnoseStyle = parcel.readInt();
        this.postReachModule = (PostReachModule) parcel.readParcelable(PostReachModule.class.getClassLoader());
        this.postReachPatch = (PostReachPatchStruct) parcel.readParcelable(PostReachPatchStruct.class.getClassLoader());
        this.aigcInfo = (AwemeAigcStruct) parcel.readParcelable(AwemeAigcStruct.class.getClassLoader());
        this.createScaleType = parcel.createStringArrayList();
        this.collectWait2seeBtnText = parcel.readString();
        this.isImSharedUidRec = parcel.readInt();
        this.imSharedUidList = parcel.readArrayList(Aweme.class.getClassLoader());
        this.rawCommentData = parcel.readString();
        this.isImageBeatLoop = parcel.readByte() != 0;
        this.feedLabelShow = parcel.readInt();
        this.feedButtonShow = parcel.readInt();
        this.enableAffinityFastComment = parcel.readByte() != 0;
        this.videoInteractInfo = (VideoInteractInfo) parcel.readParcelable(VideoInteractInfo.class.getClassLoader());
        this.ecomVideoInfo = (EcomVideoBizInfo) parcel.readParcelable(EcomVideoBizInfo.class.getClassLoader());
        this.watchLaterInfo = (WatchLaterInfoStruct) parcel.readParcelable(WatchLaterInfoStruct.class.getClassLoader());
        this.playProgress = (com.ss.ugc.aweme.PlayProgressStruct) parcel.readParcelable(com.ss.ugc.aweme.PlayProgressStruct.class.getClassLoader());
        this.progressFrom = parcel.readInt();
        this.chimeInfo = parcel.readString();
        this.guideBtnCanShareToGroup = parcel.readByte() != 0;
        this.videoEcomSearchCardInfo = parcel.readString();
        this.universalFeedPopSurveyInfo = (UniversalFeedPopSurveyInfo) parcel.readParcelable(UniversalFeedPopSurveyInfo.class.getClassLoader());
        this.enterpriseImInfo = (EnterpriseImStruct) parcel.readParcelable(EnterpriseImStruct.class.getClassLoader());
        this.favourRpNo = parcel.readString();
        this.selectEpisodeButton = (SelectEpisodeButtonStruct) parcel.readParcelable(SelectEpisodeButtonStruct.class.getClassLoader());
        this.isSetBffVal = parcel.readByte() != 0;
        this.chargeInfo = (ContentChargeStruct) parcel.readParcelable(ContentChargeStruct.class.getClassLoader());
        this.entertainmentProductInfo = (EntertainmentProductStruct) parcel.readParcelable(EntertainmentProductStruct.class.getClassLoader());
        this.caption = parcel.readString();
        this.itemTitle = parcel.readString();
        this.grootBottomBarInfo = (GrootBottomBarInfo) parcel.readParcelable(GrootBottomBarInfo.class.getClassLoader());
        this.chanFeedLive = (ChanFeedLiveStruct) parcel.readParcelable(ChanFeedLiveStruct.class.getClassLoader());
        this.flashMobSpeakId = parcel.readString();
        this.isUseMusic = parcel.readByte() != 0;
        this.isShareBtnRecall = parcel.readInt();
        this.shareBtnRecallType = parcel.readInt();
        this.shareRecExtra = parcel.readString();
        this.crowdPayControllerInfo = (CrowdPayControllerInfo) parcel.readParcelable(CrowdPayControllerInfo.class.getClassLoader());
        this.original = parcel.readLong();
        this.fastReplyData = (FastReplyData) parcel.readParcelable(FastReplyData.class.getClassLoader());
        this.feedFlowControllerInfo = (FeedFlowControllerInfo) parcel.readParcelable(FeedFlowControllerInfo.class.getClassLoader());
        this.recWordStruct = (RecWordStruct) parcel.readParcelable(RecWordStruct.class.getClassLoader());
        this.chapterType = parcel.readInt();
        this.chanFeedExtra = (ChanFeedExtraStruct) parcel.readParcelable(ChanFeedExtraStruct.class.getClassLoader());
        this.publishWay = parcel.readInt();
        this.searchHashtagLineBreaking = parcel.readInt();
        this.xiguaBaseInfo = (XiGuaBaseInfo) parcel.readParcelable(XiGuaBaseInfo.class.getClassLoader());
        this.markLargelyFollowing = parcel.readByte() != 0;
        this.cfTextNotes = parcel.readString();
        this.isMomentStory = parcel.readInt();
        this.relatedInfoStruct = (RelatedInfoStruct) parcel.readParcelable(RelatedInfoStruct.class.getClassLoader());
        this.cfTextTtl = parcel.readLong();
        this.isAutoPlay = parcel.readByte() != 0;
        this.musicCardInfo = (MusicCardInfo) parcel.readParcelable(MusicCardInfo.class.getClassLoader());
        this.multiImagesAutoPlayState = parcel.readLong();
        this.generalLabel = (GeneralLabelStruct) parcel.readParcelable(GeneralLabelStruct.class.getClassLoader());
        this.chapterGenType = parcel.readInt();
        this.wannaInterButton = (WannaInterButtonStruct) parcel.readParcelable(WannaInterButtonStruct.class.getClassLoader());
        this.commentCommonData = parcel.readString();
        this.commentServerCommentData = parcel.readString();
        this.musicDetailMoreItemRecallSource = parcel.readString();
        this.isFromAdAuth = parcel.readByte() != 0;
        this.friendRecommendInfo = (FriendRecommendInfoStruct) parcel.readParcelable(FriendRecommendInfoStruct.class.getClassLoader());
        this.isRecentFriendItem = parcel.readByte() != 0;
        this.isAvoidGoldPendant = parcel.readByte() != 0;
        this.adChargeConfig = (AdChargeConfig) parcel.readParcelable(AdChargeConfig.class.getClassLoader());
        this.pastMemorySubType = parcel.readInt();
        this.pastMemoryTitle = parcel.readString();
        this.pastMemorySubTitle = parcel.readString();
        this.extendTemplateInfo = (ExtendTemplateInfo) parcel.readParcelable(ExtendTemplateInfo.class.getClassLoader());
        this.incentiveItemType = parcel.readInt();
        this.respFrom = parcel.readString();
        this.imageInsCreationInfo = (ImageInsCreationInfo) parcel.readParcelable(ImageInsCreationInfo.class.getClassLoader());
        this.enableCommentStickerRec = parcel.readByte() != 0;
        this.hasImageSticker = parcel.readInt();
        this.watchLaterRecommendTips = (WatchLaterRecommendTipsStruct) parcel.readParcelable(WatchLaterRecommendTipsStruct.class.getClassLoader());
        this.interactBar = (InteractBarStruct) parcel.readParcelable(InteractBarStruct.class.getClassLoader());
        this.recommendChapterInfo = (RecommendChapterInfo) parcel.readParcelable(RecommendChapterInfo.class.getClassLoader());
        this.recommendChapterApplyStatus = parcel.readInt();
        this.chapterAbstract = parcel.readString();
        this.chapterReviewStatus = parcel.readInt();
        this.isChapterInfoChanged = parcel.readByte() != 0;
        this.removedIntroduction = parcel.readByte() != 0;
        this.convertAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.videoShareEditStatus = parcel.readInt();
        this.is24Story = parcel.readInt();
        this.cfRecheckTs = parcel.readLong();
        this.imShortcutShareInfo = (IMShortcutShareInfo) parcel.readParcelable(IMShortcutShareInfo.class.getClassLoader());
        this.shareRankSecUidList = parcel.createStringArrayList();
        this.lvideoAdChargeConfig = (LVideoAdChargeInfo) parcel.readParcelable(LVideoAdChargeInfo.class.getClassLoader());
        this.adChargePassiveUnlockConfig = (AdChargePassiveUnlockConfig) parcel.readParcelable(AdChargePassiveUnlockConfig.class.getClassLoader());
        this.lifeAnchorShowExtra = (LifeAnchorShowExtra) parcel.readParcelable(LifeAnchorShowExtra.class.getClassLoader());
        this.hasImageTemplate = parcel.readInt();
        this.commonButton = (CommonBtnStruct) parcel.readParcelable(CommonBtnStruct.class.getClassLoader());
        this.isFriendPanel = parcel.readInt();
        this.hotspotCommentEntrance = (HotspotAnchorStruct) parcel.readParcelable(HotspotAnchorStruct.class.getClassLoader());
        this.friendInteraction = parcel.readInt();
        this.aiCloneSwitch = parcel.readInt();
        this.imageItemQualityLevel = parcel.readInt();
        this.trendsInfos = parcel.createTypedArrayList(TrendsInfo.CREATOR);
        this.unifiedMusicGroup = (UnifiedMusicGroupStruct) parcel.readParcelable(UnifiedMusicGroupStruct.class.getClassLoader());
        this.novelCommentBarInfo = (NovelCommentBarInfo) parcel.readParcelable(NovelCommentBarInfo.class.getClassLoader());
        this.smartEmojiExtra = parcel.readString();
        this.itemEpisodeInfo = (ItemEpisodeInfo) parcel.readParcelable(ItemEpisodeInfo.class.getClassLoader());
        this.interactCard = (InteractCardStruct) parcel.readParcelable(InteractCardStruct.class.getClassLoader());
        this.entertainmentUiConfig = (EntertainmentUIConfig) parcel.readParcelable(EntertainmentUIConfig.class.getClassLoader());
        this.entVipChargeInfo = (ItemEntVIPChargeInfo) parcel.readParcelable(ItemEntVIPChargeInfo.class.getClassLoader());
        this.entRightInfo = (ItemEntRightInfo) parcel.readParcelable(ItemEntRightInfo.class.getClassLoader());
        this.certLabelStyle = parcel.readInt();
        this.mediumAiCoverSmall = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.hitN1Strategy = parcel.readByte() != 0;
        this.pcGuideChannelId = parcel.readInt();
        this.chapterBarColor = parcel.createTypedArrayList(ChapterBarColorInfo.CREATOR);
        this.sharePostInfo = (SharePostInfo) parcel.readParcelable(SharePostInfo.class.getClassLoader());
        this.lifeCommentTopBarInfo = (LifePoiCommentTopBarStruct) parcel.readParcelable(LifePoiCommentTopBarStruct.class.getClassLoader());
        this.sharePostOriginItem = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.sharePostOriginComment = (CommentStruct) parcel.readParcelable(CommentStruct.class.getClassLoader());
        this.preAccessChargeInfo = (ItemPreAccessChargeInfo) parcel.readParcelable(ItemPreAccessChargeInfo.class.getClassLoader());
        this.entLogExtra = (EntertainmentLogExtraStruct) parcel.readParcelable(EntertainmentLogExtraStruct.class.getClassLoader());
        this.hideRecommendReason = parcel.readByte() != 0;
        this.flashMobTrends = parcel.readInt();
        this.hasTrends = parcel.readInt();
        this.commonAnchor = (CommonAnchorStruct) parcel.readParcelable(CommonAnchorStruct.class.getClassLoader());
        this.awemeTypeTags = parcel.readString();
        this.originDuetResourceUri = parcel.readString();
        this.triangleShareListRankMap = parcel.readString();
        this.seriesHighlight = (SeriesHighlight) parcel.readParcelable(SeriesHighlight.class.getClassLoader());
        this.grantByStrategyConfig = (GrantByStrategyConfig) parcel.readParcelable(GrantByStrategyConfig.class.getClassLoader());
        this.canCacheToLocal = parcel.readByte() != 0;
        this.showAddMateBtn = parcel.readByte() != 0;
        this.recommendMate = parcel.readByte() != 0;
        this.musicEditButton = (MusicEditButton) parcel.readParcelable(MusicEditButton.class.getClassLoader());
        this.mateVideoTag = parcel.readString();
        this.hotspotLatestProgressEntrance = (HotspotAnchorStruct) parcel.readParcelable(HotspotAnchorStruct.class.getClassLoader());
        this.douyinSelectRelatedStruct = (DouyinSelectRelatedStruct) parcel.readParcelable(DouyinSelectRelatedStruct.class.getClassLoader());
        this.sicilyCommentBar = (SicilyCommentBar) parcel.readParcelable(SicilyCommentBar.class.getClassLoader());
        this.commentProtectionMode = parcel.readInt();
        this.trendsTopMusic = (TrendsMusicInfo) parcel.readParcelable(TrendsMusicInfo.class.getClassLoader());
        this.mvInfo = parcel.createTypedArrayList(MvInfo.CREATOR);
        this.publishPlusAlienation = (PublishPlusAlienation) parcel.readParcelable(PublishPlusAlienation.class.getClassLoader());
        this.isMultiTabMallCoinFeed = parcel.readByte() != 0;
        this.ecomSceneID = parcel.readString();
        this.ecomPreviouspage = parcel.readString();
        this.effectSocialData = parcel.readString();
        this.lynxCardStruct = (LynxCardStruct) parcel.readParcelable(LynxCardStruct.class.getClassLoader());
        this.originalAnchorType = parcel.readInt();
        this.gofeedBizFields = (GofeedBizStruct) parcel.readParcelable(GofeedBizStruct.class.getClassLoader());
        this.gameTagInfo = (GameTagSetStruct) parcel.readParcelable(GameTagSetStruct.class.getClassLoader());
        this.componentControl = (ComponentControlInfo) parcel.readParcelable(ComponentControlInfo.class.getClassLoader());
        this.channelTrackParam = parcel.readString();
        this.disableCommentChunk = parcel.readInt();
        this.testForBreaker = parcel.readInt();
        this.testForBreakerStr = parcel.readString();
        this.interactiveInfo = (FriendInteractionInfoStruct) parcel.readParcelable(FriendInteractionInfoStruct.class.getClassLoader());
        this.seriesMaterialInfo = (SeriesMaterialInfo) parcel.readParcelable(SeriesMaterialInfo.class.getClassLoader());
        this.seriesPlayInfo = (SeriesPlayDetailInfo) parcel.readParcelable(SeriesPlayDetailInfo.class.getClassLoader());
        this.avoidFeedPendant = parcel.readByte() != 0;
        this.trendsEventTrack = parcel.readString();
        this.cfCanComment = parcel.readInt();
        this.isNewShare = parcel.readInt();
        this.shootWay = parcel.readString();
        this.relatedVideoInfo = (RelatedVideoInfo) parcel.readParcelable(RelatedVideoInfo.class.getClassLoader());
        this.lifePoiFeedButtonBarInfo = (LifePoiFeedButtonBarStruct) parcel.readParcelable(LifePoiFeedButtonBarStruct.class.getClassLoader());
        this.entPaidTouchPointInfo = (EntPaidTouchPointInfo) parcel.readParcelable(EntPaidTouchPointInfo.class.getClassLoader());
        this.selectModelCover = (SelectModelCoverStruct) parcel.readParcelable(SelectModelCoverStruct.class.getClassLoader());
        this.liveSortInfo = parcel.readString();
        this.isStrangerStory = parcel.readInt();
        this.chapterData = (ChapterData) parcel.readParcelable(ChapterData.class.getClassLoader());
        this.tcrMatchSeriesInfo = (TcrMatchSeriesInfo) parcel.readParcelable(TcrMatchSeriesInfo.class.getClassLoader());
        this.aiSearchStruct = (AiSearchStruct) parcel.readParcelable(AiSearchStruct.class.getClassLoader());
        this.followMaterialInfo = parcel.readString();
        this.selectUgBar = (SelectUGBarInfo) parcel.readParcelable(SelectUGBarInfo.class.getClassLoader());
        this.isAvatarLive = parcel.readInt();
        this.avatarInfo = parcel.readString();
        this.sicilyCarouselBarInfo = (SicilyCarouselBarInfoStruct) parcel.readParcelable(SicilyCarouselBarInfoStruct.class.getClassLoader());
        this.entertainmentVideoPaidWay = (EntertainmentVideoPaidWay) parcel.readParcelable(EntertainmentVideoPaidWay.class.getClassLoader());
        this.debugLabel = (DebugLabel) parcel.readParcelable(DebugLabel.class.getClassLoader());
        this.entertainmentVideoType = parcel.readInt();
        this.entertainmentPreviewConfig = (PreviewConfig) parcel.readParcelable(PreviewConfig.class.getClassLoader());
        this.ecomNonCartComponentStruct = (EcomNonCartComponentStruct) parcel.readParcelable(EcomNonCartComponentStruct.class.getClassLoader());
        this.galileoPadTextcrop = (GalileoPadTextcropStruct) parcel.readParcelable(GalileoPadTextcropStruct.class.getClassLoader());
        this.metaInfo = (MetaInfoStruct) parcel.readParcelable(MetaInfoStruct.class.getClassLoader());
        this.claInfo = (ClaInfo) parcel.readParcelable(ClaInfo.class.getClassLoader());
        this.isLivePhoto = parcel.readInt();
        this.ugcTrendsGameInfo = (UgcTrendsGameInfo) parcel.readParcelable(UgcTrendsGameInfo.class.getClassLoader());
        this.seriesUgTask = (SeriesUgTaskStruct) parcel.readParcelable(SeriesUgTaskStruct.class.getClassLoader());
        this.entertainmentRecommendInfo = parcel.readString();
        this.entVideoDetail = (EntVideoDetailStruct) parcel.readParcelable(EntVideoDetailStruct.class.getClassLoader());
        this.isMomentHistory = parcel.readInt();
        this.cfAssetsType = parcel.readInt();
        this.storyDisableComment = parcel.readInt();
        this.pauseModalInfo = (PauseModalInfo) parcel.readParcelable(PauseModalInfo.class.getClassLoader());
        this.keyClip = (Music) parcel.readParcelable(Music.class.getClassLoader());
        this.seriesBasicInfo = (SeriesBasicInfo) parcel.readParcelable(SeriesBasicInfo.class.getClassLoader());
        this.isMockFeedCard = parcel.readByte() != 0;
        this.highlightsContentId = parcel.readString();
        this.playletCardType = parcel.readInt();
        this.imMsgPost = (ImMsgPost) parcel.readParcelable(ImMsgPost.class.getClassLoader());
        this.isNewTextMode = parcel.readInt();
        this.coverImprData = (CoverImprData) parcel.readParcelable(CoverImprData.class.getClassLoader());
        this.relatedSuggestWord = parcel.createStringArrayList();
        this.selectAiBar = (SelectAiBarInfo) parcel.readParcelable(SelectAiBarInfo.class.getClassLoader());
        this.selectAnchorExpandedContent = parcel.readInt();
        this.douyinPCHighlight = (DouyinPCHighlight) parcel.readParcelable(DouyinPCHighlight.class.getClassLoader());
        this.isDynamicTemplate = parcel.readInt();
        this.dynamicTemplateTransitionPath = parcel.readString();
        this.isMusicBackup = parcel.readByte() != 0;
        this.insertionAdConfig = (VideoInsertionAdConfig) parcel.readParcelable(VideoInsertionAdConfig.class.getClassLoader());
        this.douplusUserType = parcel.readInt();
        this.interestPoints = parcel.createStringArrayList();
        this.webOperationInfo = parcel.readString();
        this.captionTemplateId = parcel.readLong();
        this.followShootClipInfo = (FollowShootClipInfo) parcel.readParcelable(FollowShootClipInfo.class.getClassLoader());
        this.aiMemoryInfo = parcel.readString();
        this.webSelectInfo = (WebSelectInfoStruct) parcel.readParcelable(WebSelectInfoStruct.class.getClassLoader());
        this.commonModel$container = new ConcurrentHashMap();
        this.isInitContainer = new AtomicBoolean();
    }

    private Object getAwemeRawAd() {
        return C399650Fey.LIZ(this);
    }

    public long cfRecheckTsInMills() {
        return this.cfRecheckTs * 1000;
    }

    public boolean existsInCollectionFolder() {
        if (this.existsInCollectionFolder == 1) {
            return true;
        }
        return false;
    }

    public long getCreatedTimeInMillSec() {
        return this.createTime * 1000;
    }

    public DcmInfo getDcmInfo() {
        DcmInfo dcmInfo = this.dcmInfo;
        if (dcmInfo != null) {
            return dcmInfo;
        }
        return null;
    }

    public int getItemShare() {
        return this.itemShare.intValue();
    }

    public Music getKeyClipOrMusic() {
        Music music = this.keyClip;
        if (music != null) {
            return music;
        }
        return this.music;
    }

    public AwemeLiteStruct getLiteInfo() {
        return getLiteInfoV2();
    }

    public boolean hasCloudGame() {
        if (this.cloudGame != null) {
            return true;
        }
        return false;
    }

    public boolean hasStickerID() {
        if (this.stickerIDs != null) {
            return true;
        }
        return false;
    }

    public boolean hasViewed() {
        if (this.hasViewed == 1) {
            return true;
        }
        return false;
    }

    public boolean isAdNearbyCard() {
        if (this.adNearbyCardStruct != null) {
            return true;
        }
        return false;
    }

    public boolean isCollected() {
        if (this.collectStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isConcating() {
        if (this.mConcatAndUploadState == 1) {
            return true;
        }
        return false;
    }

    public boolean isEcomAweme() {
        if (this.isEcomAweme == 1) {
            return true;
        }
        return false;
    }

    public boolean isEffectDesigner() {
        if (this.isEffectDesigner == 1) {
            return true;
        }
        return false;
    }

    public boolean isFamiliarGroup() {
        if (this.isFamiliarGroup == 1) {
            return true;
        }
        return false;
    }

    public boolean isHashTag() {
        if (this.isHashTag == 1) {
            return true;
        }
        return false;
    }

    public boolean isHotListAweme() {
        if (this.hotListStruct != null) {
            return true;
        }
        return false;
    }

    public boolean isLike() {
        if (this.userDigg == 1) {
            return true;
        }
        return false;
    }

    public boolean isMeteor() {
        if (this.isMeteor == 1) {
            return true;
        }
        return false;
    }

    public boolean isPoiRegion() {
        if (this.nearbyCardStruct != null) {
            return true;
        }
        return false;
    }

    public boolean isPreview() {
        if (this.isPreview == 1) {
            return true;
        }
        return false;
    }

    public boolean isStory() {
        if (this.isStory == 1) {
            return true;
        }
        return false;
    }

    public boolean isSupportGameChallenge() {
        if (this.gameInfo != null) {
            return true;
        }
        return false;
    }

    public boolean isTop() {
        if (this.isTop == 1) {
            return true;
        }
        return false;
    }

    public Object moveWeakAwemeManagerReference() {
        Object obj = this.weakAwemeManagerReference;
        this.weakAwemeManagerReference = null;
        return obj;
    }

    public boolean needPreloadAdLink() {
        if (this.adLinkType == 1) {
            return true;
        }
        return false;
    }

    public AsyncAdInfo getAsyncAdInfo() {
        if (this.asyncAdInfo == null) {
            this.asyncAdInfo = new AsyncAdInfo();
        }
        return this.asyncAdInfo;
    }

    public String getAuthorUid() {
        User user = this.author;
        if (user != null) {
            return user.getUid();
        }
        return "";
    }

    public AwemeControl getAwemeControl() {
        if (this.awemeControl == null) {
            this.awemeControl = new AwemeControl();
        }
        return this.awemeControl;
    }

    public AwemeMarketInfo getAwemeMarketInfo() {
        if (this.awemeMarketInfo == null) {
            this.awemeMarketInfo = new AwemeMarketInfo();
        }
        return this.awemeMarketInfo;
    }

    public String getCompassId() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.getCompassId();
        }
        return "";
    }

    public int getDownloadStatus() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return 0;
        }
        return awemeStatus.getDownloadStatus();
    }

    public CharSequence getEllipsizeTransDesc() {
        if (TextUtils.isEmpty(this.ellipsizeTransDesc)) {
            return getTransDesc();
        }
        return this.ellipsizeTransDesc;
    }

    public int getEnterpriseType() {
        User user = this.author;
        if (user == null) {
            return 0;
        }
        return user.getCommerceUserLevel();
    }

    public JSONObject getExtraInfoJson() {
        return ExtraInfoUtil.LIZIZ().LIZ(this);
    }

    public double getFakeHorizontalInfoBottom() {
        FakeHorizontalStruct fakeHorizontalStruct = this.fakeHorizontalInfo;
        if (fakeHorizontalStruct != null) {
            return fakeHorizontalStruct.bottom;
        }
        return 1.0d;
    }

    public double getFakeHorizontalInfoTop() {
        FakeHorizontalStruct fakeHorizontalStruct = this.fakeHorizontalInfo;
        if (fakeHorizontalStruct != null) {
            return fakeHorizontalStruct.top;
        }
        return 0.0d;
    }

    public int getFollowStatus() {
        User user = this.author;
        if (user == null) {
            return 0;
        }
        return user.getFollowStatus();
    }

    public String getForwardGroupId() {
        if (isMultiForwardAweme()) {
            return this.preForwardId;
        }
        return "";
    }

    public String getMixId() {
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null) {
            return mixStruct.mixId;
        }
        return "";
    }

    public int getMusicEditStatus() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return 0;
        }
        return awemeStatus.musicEditStatus;
    }

    public PoiAnchorDataWrapper getPoiAnchorDataWrapper() {
        if (this.poiAnchorDataWrapper == null) {
            this.poiAnchorDataWrapper = new PoiAnchorDataWrapper();
        }
        return this.poiAnchorDataWrapper;
    }

    public String getRecallType() {
        PromotionOtherInfo promotionOtherInfo = this.promotionOtherInfo;
        if (promotionOtherInfo == null) {
            return "";
        }
        return promotionOtherInfo.getRecallReason();
    }

    public String getReviewDetailUrl() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return "";
        }
        return awemeStatus.getReviewDetailUrl();
    }

    public String getSecAuthorUid() {
        User user = this.author;
        if (user != null) {
            return user.getSecUid();
        }
        return "";
    }

    public long getSeriesCurrentEpisode() {
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.currentEpisode;
        }
        return -1L;
    }

    public String getSeriesId() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.seriesId;
        }
        return "";
    }

    public String getSeriesTabInsertType() {
        ExtraInfoModel extraInfoModel = getExtraInfoModel();
        if (extraInfoModel != null) {
            return extraInfoModel.getSeriesTabInsertType();
        }
        return null;
    }

    public long getSeriesUpdatedToEpisode() {
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.updatedToEpisode;
        }
        return -1L;
    }

    public ShareInfo getShareInfo() {
        if (isHotSpotRankCard()) {
            return this.cellHotSpotData.getShareInfo();
        }
        return this.shareInfo;
    }

    public ShareLocalData getShareLocalData() {
        if (this.shareLocalData == null) {
            this.shareLocalData = new ShareLocalData(-1);
        }
        return this.shareLocalData;
    }

    public TVStationRoomStruct getTvRoomStruct() {
        RoomStruct roomStruct = this.room;
        if (roomStruct != null) {
            return roomStruct.tvStationRoomStruct;
        }
        return null;
    }

    public AVUploadMiscInfoStruct getUploadMiscInfoStruct() {
        if (this.cacheAvUploadMiscInfoStruct == null) {
            this.cacheAvUploadMiscInfoStruct = AVUploadMiscInfoStruct.createStruct(this.uploadMiscInfoStructStr);
        }
        return this.cacheAvUploadMiscInfoStruct;
    }

    public String getVSBarContent() {
        VSBarStruct vSBarStruct = this.vsBar;
        if (vSBarStruct != null) {
            return vSBarStruct.content;
        }
        return "";
    }

    public VideoMuteStruct getVideoMuteStatus() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return null;
        }
        return awemeStatus.videoMuteStatus;
    }

    public String getvideoGameDataChannelConfigGameId() {
        VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct = this.videoGameDataChannelConfig;
        if (videoGameDataChannelConfigStruct != null) {
            return videoGameDataChannelConfigStruct.gameId;
        }
        return "";
    }

    public String getvideoGameDataChannelConfigGumId() {
        VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct = this.videoGameDataChannelConfig;
        if (videoGameDataChannelConfigStruct != null) {
            return videoGameDataChannelConfigStruct.gumId;
        }
        return "";
    }

    public boolean hasPromotion() {
        if (getPromotion() != null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.aid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public boolean isAd() {
        if (this.isAd && getAwemeRawAd() != null) {
            return true;
        }
        return false;
    }

    public boolean isAllowMusic() {
        VideoControl videoControl = this.videoControl;
        if (videoControl != null) {
            return videoControl.isAllowMusic;
        }
        return true;
    }

    public boolean isAwemeFromDongCheDi() {
        if (this.externalType == 2) {
            return true;
        }
        return false;
    }

    public boolean isAwemeFromXiGua() {
        if (this.externalType == 1 || this.awemeType == 107) {
            return true;
        }
        return false;
    }

    public boolean isCloseMoment() {
        if (this.awemeType == 122) {
            return true;
        }
        return false;
    }

    public boolean isCopyRightLongVideo() {
        int i = this.awemeType;
        if (i != 127 && i != 128) {
            return false;
        }
        return true;
    }

    public boolean isDCardWithAudio() {
        if (this.awemeType == 140 && this.music != null) {
            return true;
        }
        return false;
    }

    public boolean isDelete() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isDelete()) {
            return true;
        }
        return false;
    }

    public Boolean isEcomVideo() {
        boolean z;
        if (this.anchorType == 15) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isExplainReplay() {
        if (this.awemeType == 115) {
            return true;
        }
        return false;
    }

    public boolean isForwardAweme() {
        if (this.awemeType == 13) {
            return true;
        }
        return false;
    }

    public boolean isGreenScreenSticker() {
        if (getUploadMiscInfoStruct().greenScreen == 1) {
            return true;
        }
        return false;
    }

    public boolean isHotSpotRankCard() {
        if (this.awemeType == 104) {
            return true;
        }
        return false;
    }

    public boolean isImage() {
        if (this.awemeType == 2) {
            return true;
        }
        return false;
    }

    public boolean isInReviewing() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isInReviewing()) {
            return true;
        }
        return false;
    }

    public boolean isInReviewingAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isReviewStatusInReviewing()) {
            return true;
        }
        return false;
    }

    public boolean isKaraoke() {
        Boolean bool = this.isKaraoke;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isLimitedFreeSeries() {
        if (getSeriesPaidStatus() == 3) {
            return true;
        }
        return false;
    }

    public boolean isLive() {
        if (this.awemeType == 101) {
            return true;
        }
        return false;
    }

    public boolean isMixAweme() {
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null && !TextUtils.isEmpty(mixStruct.mixId)) {
            return true;
        }
        return false;
    }

    public boolean isMultiImage() {
        if (this.awemeType == 68) {
            return true;
        }
        return false;
    }

    public boolean isMusicInvalidAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isMusicInvalidAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isMusicVideo() {
        if (this.awemeType == 117) {
            return true;
        }
        return false;
    }

    public boolean isNoRightAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isNoRightAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isNormalVideo() {
        int i = this.awemeType;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public boolean isNotPaidSeries() {
        if (getSeriesPaidStatus() == 1) {
            return true;
        }
        return false;
    }

    public boolean isNotRecommendAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isNotRecommendAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isOrderShareRecommend() {
        PromotionOtherInfo promotionOtherInfo = this.promotionOtherInfo;
        if (promotionOtherInfo == null) {
            return false;
        }
        return promotionOtherInfo.isOrderShareRecommend();
    }

    public boolean isPaidSeries() {
        if (getSeriesPaidStatus() == 2) {
            return true;
        }
        return false;
    }

    public boolean isPanoramicVideo() {
        if (this.awemeType == 135) {
            return true;
        }
        return false;
    }

    public boolean isPoiOperate() {
        if (this.awemeType == 3002) {
            return true;
        }
        return false;
    }

    public boolean isProductCard() {
        if (this.awemeType == 112) {
            return true;
        }
        return false;
    }

    public boolean isProhibited() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isProhibited()) {
            return true;
        }
        return false;
    }

    public boolean isProhibitedAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isProhibitedAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isReviewed() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isReviewed()) {
            return true;
        }
        return false;
    }

    public boolean isScopeLimitedAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isScopeLimitedAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isSelfSee() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isSelfSee()) {
            return true;
        }
        return false;
    }

    public boolean isSelfSeeAndShouldTell() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.isSelfSeeAndShouldTell()) {
            return true;
        }
        return false;
    }

    public boolean isSeriesAweme() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && !TextUtils.isEmpty(seriesStructV2.seriesId)) {
            return true;
        }
        return false;
    }

    public boolean isSeriesContinueAdAweme() {
        if (this.isAd && this.feedAdPlayletExtraInfo != null) {
            return true;
        }
        return false;
    }

    public boolean isShoppingCardAweme() {
        if (this.awemeType == 9001) {
            return true;
        }
        return false;
    }

    public boolean isSoftDelete() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.deleteStatus == 26) {
            return true;
        }
        return false;
    }

    public boolean isUploadFailure() {
        if (this.mConcatAndUploadState == 3) {
            return true;
        }
        return false;
    }

    public boolean isUploading() {
        if (this.mConcatAndUploadState == 2) {
            return true;
        }
        return false;
    }

    public boolean isUserPost() {
        if (this.awemeType == 33 || this.adAwemeSource == 1) {
            return true;
        }
        return false;
    }

    public boolean isVS() {
        if (this.awemeType == 105) {
            return true;
        }
        return false;
    }

    public boolean isVideoHorizontal() {
        Video video = this.video;
        if (video == null || video.height > video.width) {
            return false;
        }
        return true;
    }

    public void preloadGson() {
        getUploadMiscInfoStruct();
        getOcrLocation();
        getStickerEntranceInfo();
        getPoiStruct();
        getPoiAnchorStructV2();
    }

    public long seriesTotalPrice() {
        Long l;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (l = seriesStructV2.seriesPrice) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public boolean shouldShowReviewStatus() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.shouldShowReviewStatus()) {
            return true;
        }
        return false;
    }

    public boolean withFakeUser() {
        User user = this.author;
        if (user != null && !user.isAdFake()) {
            return false;
        }
        return true;
    }

    public boolean commerceVideoTypeAllowDuetReact() {
        int i = this.awemeType;
        if (i == 1 || i == 29 || i == 30 || i == 32 || i == 33 || i == 201) {
            return true;
        }
        return false;
    }

    public BottomToolBar getBottomToolbarInfo() {
        PostReachModule postReachModule = this.postReachModule;
        if (postReachModule != null && postReachModule.getBottomToolBar() != null) {
            return this.postReachModule.getBottomToolBar();
        }
        CreatorDiagnoseSturct creatorDiagnoseSturct = this.creatorDiagnose;
        if (creatorDiagnoseSturct != null) {
            return creatorDiagnoseSturct.toBottomToolbarInfo();
        }
        return null;
    }

    public String getCoverNotice() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.getReviewResult() != null) {
            return this.status.getReviewResult().getCoverNotice();
        }
        return "";
    }

    public String[] getCustomizedPropIds() {
        if (this.customizedPropInfo == null) {
            this.customizedPropInfo = getCustomizedPropInfo();
        }
        String str = this.customizedPropInfo;
        if (str == null) {
            return null;
        }
        return str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    public CommerceLabelStruct getEcomBelowStoreLabel() {
        CommerceLabelStruct commerceLabelStruct = this.commerceBelowLabel;
        if (commerceLabelStruct != null && commerceLabelStruct.labelType == CommerceLabelType.LABEL_SHOP_ENTRY_BELOW.getType()) {
            return this.commerceBelowLabel;
        }
        return null;
    }

    public String getEcomBelowStoreLabelExtra() {
        String str;
        CommerceLabelStruct commerceLabelStruct = this.commerceBelowLabel;
        if (commerceLabelStruct != null && (str = commerceLabelStruct.extra) != null && !TextUtils.isEmpty(str)) {
            return this.commerceBelowLabel.extra;
        }
        return "";
    }

    public String getFromRequestId() {
        if (getAwemeType() == 13) {
            if (getForwardItem() != null) {
                return getForwardItem().getRequestId();
            }
            return "";
        }
        return getRequestId();
    }

    public String getFromUserId() {
        if (getAwemeType() == 13) {
            if (getForwardItem() != null) {
                return getForwardItem().getAuthorUid();
            }
            return "";
        }
        return getAuthorUid();
    }

    public String getGroupIdForMob() {
        GroupIdFixForMob.INSTANCE.getClass();
        if (GroupIdFixForMob.LIZ()) {
            return getAid();
        }
        return getGroupId();
    }

    public String getLiveLinkerFunctionType() {
        Room room;
        ILinkerDetail linkerDetail;
        IRoom liveRoom = getLiveRoom();
        if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (linkerDetail = room.getLinkerDetail()) != null) {
            return linkerDetail.getFunctionType2();
        }
        return null;
    }

    public IRoom getLiveRoom() {
        RoomFeedCellStruct roomFeedCellStruct = this.mRoomFeedCellStruct;
        if (roomFeedCellStruct != null && roomFeedCellStruct.getRoom() != null) {
            return this.mRoomFeedCellStruct.getRoom();
        }
        IRoom iRoom = this.liveRoom;
        if (iRoom != null) {
            return iRoom;
        }
        return null;
    }

    public List<ChapterInfo> getMoreChapterList() {
        RecommendChapterInfo recommendChapterInfo = this.recommendChapterInfo;
        if (recommendChapterInfo != null && recommendChapterInfo.chapterRecommendType == 1 && recommendChapterInfo.chapterRecommendSource == 2) {
            return recommendChapterInfo.recommendChapterList;
        }
        return this.chapterList;
    }

    public SimplePromotion getPromotion() {
        List<SimplePromotion> simplePromotions = getSimplePromotions();
        if (simplePromotions.isEmpty()) {
            return null;
        }
        return simplePromotions.get(0);
    }

    public String getRepostFromGroupId() {
        Aweme aweme;
        if (!TextUtils.isEmpty(this.repostFromGroupId)) {
            return this.repostFromGroupId;
        }
        if (isForwardAweme() && (aweme = this.forwardItem) != null) {
            return aweme.getAid();
        }
        return null;
    }

    public String getRepostFromUserId() {
        Aweme aweme;
        User user;
        if (!TextUtils.isEmpty(this.repostFromUserId)) {
            return this.repostFromUserId;
        }
        if (isForwardAweme() && (aweme = this.forwardItem) != null && (user = aweme.author) != null) {
            return user.getUid();
        }
        return null;
    }

    public String getSpotAid() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.aid);
        sb.append(this.parentHotSpot);
        return StringBuilderCache.release(sb);
    }

    public AwemeStatistics getStatistics() {
        AwemeStatistics awemeStatistics;
        int i = this.friendInteraction;
        if ((i == 1 || i == 2) && (awemeStatistics = this.statistics) != null) {
            awemeStatistics.tryOverWriteMutualCount();
        }
        return this.statistics;
    }

    public String getStoryCursor() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.createTime);
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public String getVideoDetailNotice() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.getReviewResult() != null) {
            return this.status.getReviewResult().getVideoDetailNotice();
        }
        return "";
    }

    public String getVideoDetailNoticeBottom() {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null && awemeStatus.getReviewResult() != null) {
            return this.status.getReviewResult().getVideoDetailNoticeBottom();
        }
        return "";
    }

    public boolean hasValidPoi() {
        if (getPoiStruct() != null && !TextUtils.isEmpty(getPoiStruct().poiId)) {
            return true;
        }
        return false;
    }

    public boolean isAlreadyDelivery() {
        LivePaidRoom livePaidRoom = this.livePaidRoom;
        if (livePaidRoom == null || livePaidRoom.delivery.intValue() != 1) {
            return false;
        }
        return true;
    }

    public boolean isAlreadyPayLiveVideo() {
        LivePaidRoom livePaidRoom = this.livePaidRoom;
        if (livePaidRoom == null || livePaidRoom.viewRight.intValue() == 0) {
            return false;
        }
        return true;
    }

    public boolean isDownloadIgnoreVisibility() {
        Boolean bool;
        VideoControl videoControl = this.videoControl;
        if (videoControl != null && (bool = videoControl.downloadIgnoreVisibility) != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isDuetIgnoreVisibility() {
        Boolean bool;
        VideoControl videoControl = this.videoControl;
        if (videoControl != null && (bool = videoControl.duetIgnoreVisibility) != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isHotSearchAweme() {
        HotSearchInfo hotSearchInfo = this.hotSearchInfo;
        if (hotSearchInfo != null && !TextUtils.isEmpty(hotSearchInfo.getSentence())) {
            return true;
        }
        return false;
    }

    public boolean isHotVideoAweme() {
        HotSearchInfo hotSearchInfo = this.hotSearchInfo;
        if (hotSearchInfo != null && hotSearchInfo.getVideoRank() > 0 && this.hotSearchInfo.getVideoRankVV() > 0) {
            return true;
        }
        return false;
    }

    public boolean isLifeSpuCard() {
        PoiDcardStruct poiDcardStruct;
        if (this.awemeType == 140 && (poiDcardStruct = this.poiDcardStruct) != null && "FeedConcern_LifeGoodsSpu".equals(poiDcardStruct.scene)) {
            return true;
        }
        return false;
    }

    public boolean isNorFreeAweme() {
        if (this.seriesPaidInfo != null) {
            if (isNotPaidSeries() || isPaidSeries() || isLimitedFreeSeries()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Boolean isNormalSeries() {
        Integer num;
        boolean z;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (num = seriesStructV2.seriesType) != null) {
            if (num.intValue() == 10) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public boolean isNotFreeSeriesAweme() {
        if (isSeriesAweme()) {
            if (isNotPaidSeries() || isPaidSeries() || isLimitedFreeSeries()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isPaidLiveVideo() {
        LivePaidRoom livePaidRoom = this.livePaidRoom;
        if (livePaidRoom == null || livePaidRoom.paidLiveType.intValue() != 1) {
            return false;
        }
        return true;
    }

    public boolean isPaidLiveWhiteList() {
        LivePaidRoom livePaidRoom = this.livePaidRoom;
        if (livePaidRoom == null || livePaidRoom.viewRight.intValue() != 2) {
            return false;
        }
        return true;
    }

    public boolean isPureText() {
        Integer num = this.isTextMode;
        if ((num != null && num.intValue() == 1) || this.isOriginText) {
            return true;
        }
        return false;
    }

    public boolean isShareIgnoreVisibility() {
        Boolean bool;
        VideoControl videoControl = this.videoControl;
        if (videoControl != null && (bool = videoControl.shareIgnoreVisibility) != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isShowStickerGuide() {
        if (AwemeExtension.LJFF(this)) {
            return this.showStickerGuide;
        }
        EffectGuideStruct effectGuideStruct = this.effectGuide;
        if (effectGuideStruct != null) {
            return effectGuideStruct.showGuide;
        }
        return false;
    }

    static {
        commonModel$factory.put("awemeRawAd", new InterfaceC405160Fnr<Aweme>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAd$Aweme$Field$Dispatcher
            @Override // X.InterfaceC405160Fnr
            public final AwemeRawAd LIZ(Object obj, String str) {
                Aweme aweme = (Aweme) obj;
                if (str.equals("awemeRawAd")) {
                    return aweme.awemeRawAd;
                }
                return null;
            }
        });
    }

    private Boolean checkJumpTabToMall() {
        boolean z = false;
        if (this.jumpTabInfoList != null) {
            int i = 0;
            while (true) {
                if (i >= this.jumpTabInfoList.size()) {
                    break;
                }
                if ("homepage_mall".equals(this.jumpTabInfoList.get(i).id)) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    private String getProducts() {
        try {
            String str = this.videoEcomProductInfo;
            if (str != null && !str.isEmpty()) {
                return new JSONObject(this.videoEcomProductInfo).optString("products");
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gpro54", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    private boolean hasPlayletGuidanceButton() {
        List<CommonBtnInfoStruct> list;
        CommonBtnStruct commonBtnStruct = this.commonButton;
        if (commonBtnStruct != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<CommonBtnInfoStruct> it = list.iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = it.next().basicInfo;
                if (commonBtnBasicInfoStruct != null && TextUtils.equals(commonBtnBasicInfoStruct.btnName, "playlet_guidance")) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean canStitchVideoType() {
        int i = this.awemeType;
        if (i != 0 && i != 51 && i != 52 && i != 54 && i != 53 && i != 61 && i != 109 && i != 55 && i != 56 && i != 62 && i != 66 && i != 67 && !commerceVideoTypeAllowDuetReact() && this.awemeType != 110) {
            return false;
        }
        return true;
    }

    public String geRefKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme(");
        sb.append(super.hashCode());
        sb.append(")@");
        sb.append(getAid());
        return StringBuilderCache.release(sb);
    }

    public int getAnchorStyleType() {
        if (getSimplePromotions() == null || getSimplePromotions().size() <= 0 || getSimplePromotions().get(0) == null) {
            return 0;
        }
        return getSimplePromotions().get(0).getStyleType();
    }

    public ItemCommentEggGroup getCommentEggGroup() {
        List<CommerceConfigData> list = this.commerceConfigDataList;
        if (list != null && !list.isEmpty()) {
            for (CommerceConfigData commerceConfigData : this.commerceConfigDataList) {
                if (commerceConfigData.type == 4) {
                    return commerceConfigData.getItemCommentEggGroup();
                }
            }
            return null;
        }
        return null;
    }

    public ItemLikeEggData getCommerceAdLikeDigg() {
        ItemLikeEggData itemLikeEggData;
        List<CommerceConfigData> list = this.commerceConfigDataList;
        if (list != null && !list.isEmpty()) {
            for (CommerceConfigData commerceConfigData : this.commerceConfigDataList) {
                if (commerceConfigData.type == 1 && (itemLikeEggData = commerceConfigData.itemLikeEggData) != null) {
                    return itemLikeEggData;
                }
            }
            return null;
        }
        return null;
    }

    public CoverTopLeftCorner getCoverTopLeftCornerInfo() {
        PostReachModule postReachModule = this.postReachModule;
        if (postReachModule != null && postReachModule.getCoverTopLeftCorner() != null) {
            return this.postReachModule.getCoverTopLeftCorner();
        }
        CreatorDiagnoseSturct creatorDiagnoseSturct = this.creatorDiagnose;
        if (creatorDiagnoseSturct != null && !TextUtils.isEmpty(creatorDiagnoseSturct.getOutsideDesc())) {
            return this.creatorDiagnose.toCoverTopLeftCornerInfo();
        }
        return null;
    }

    public UrlModel getDynamicPreferredCover() {
        Video video = this.video;
        if (video == null) {
            List<ImageInfo> list = this.imageInfos;
            if (list == null || list.isEmpty()) {
                return null;
            }
            return this.imageInfos.get(0).labelThumb;
        }
        UrlModel urlModel = video.dynamicCover;
        if (urlModel != null) {
            return urlModel;
        }
        UrlModel urlModel2 = video.cover;
        if (urlModel2 == null) {
            return null;
        }
        return urlModel2;
    }

    public CommerceLabelStruct getEcomFriendBoughtLabel() {
        List<CommerceLabelStruct> list = this.commerceTopLabels;
        if (list != null && !list.isEmpty()) {
            for (CommerceLabelStruct commerceLabelStruct : this.commerceTopLabels) {
                if (commerceLabelStruct != null && commerceLabelStruct.labelType == CommerceLabelType.LABEL_FRIEND_BOUGHT_TOP.getType()) {
                    return commerceLabelStruct;
                }
            }
            return null;
        }
        return null;
    }

    public CommerceLabelStruct getEcomTopStoreLabel() {
        List<CommerceLabelStruct> list = this.commerceTopLabels;
        if (list != null && !list.isEmpty()) {
            for (CommerceLabelStruct commerceLabelStruct : this.commerceTopLabels) {
                if (commerceLabelStruct != null && commerceLabelStruct.labelType == CommerceLabelType.LABEL_SHOP_ENTRY_TOP.getType()) {
                    return commerceLabelStruct;
                }
            }
            return null;
        }
        return null;
    }

    public EffectGuideStruct getEffectGuide() {
        NewFaceStickerBean stickerEntranceInfo = getStickerEntranceInfo();
        if (AwemeExtension.LJFF(this) && stickerEntranceInfo != null && this.effectGuide == null) {
            this.effectGuide = new EffectGuideStruct(Boolean.valueOf(this.showStickerGuide), stickerEntranceInfo.iconUrl, stickerEntranceInfo.id, stickerEntranceInfo.name);
        }
        return this.effectGuide;
    }

    public ExtraInfoModel getExtraInfoModel() {
        if (this.extraInfoJSON == null) {
            try {
                this.extraInfoJSON = (ExtraInfoModel) C09E0.LIZ().fromJson(this.extraInfo, ExtraInfoModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "geximod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.extraInfoJSON;
    }

    public User getFirstArtist() {
        if (getMusic() != null && getMusic().artistUserInfos != null && getMusic().artistUserInfos.size() > 0) {
            return getMusic().artistUserInfos.get(0);
        }
        return null;
    }

    public String getFirstPlayAddr() {
        VideoUrlModel properPlayAddr;
        Video video = this.video;
        if (video != null && (properPlayAddr = video.getProperPlayAddr()) != null && !C404380Fmb.LIZLLL(properPlayAddr.getUrlList())) {
            return properPlayAddr.getUrlList().get(0);
        }
        return null;
    }

    public String getFromGroupId() {
        if (getAwemeType() == 13) {
            if (getForwardItem() != null) {
                return getForwardItem().getAid();
            }
            return getForwardItemId();
        }
        return getAid();
    }

    public GrouponTransStruct getGrouponTransStruct() {
        String str = this.grouponTransJson;
        if (str == null) {
            return null;
        }
        try {
            return (GrouponTransStruct) C09E0.LIZ().fromJson(str, GrouponTransStruct.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "ggro1tra5str5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public LifeSpuCardStruct getLifeSpuCard() {
        PoiDcardStruct poiDcardStruct;
        try {
            if (this.awemeType != 140 || (poiDcardStruct = this.poiDcardStruct) == null || !"FeedConcern_LifeGoodsSpu".equals(poiDcardStruct.scene)) {
                return null;
            }
            return (LifeSpuCardStruct) new Gson().fromJson(this.poiDcardStruct.commonBizData, LifeSpuCardStruct.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "glifspucar", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public Long getNativeCreativeId() {
        JSONObject jSONObject = this.itemPitayaParamJson;
        if (jSONObject != null) {
            try {
                return Long.valueOf(jSONObject.optLong("cid"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "getNativeCreativeId", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 0L;
    }

    public HashMap<String, String> getNearbyTrackParam() {
        String str = this.nearbyTrackParam;
        if (str == null) {
            return null;
        }
        try {
            return (HashMap) C09E0.LIZ().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: com.ss.android.ugc.aweme.feed.model.Aweme.1
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gneatrapar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public LiveRoomStruct getNewLiveRoomData() {
        try {
            LiveRoomStruct liveRoomStruct = this.liveRoomStruct;
            if (liveRoomStruct != null) {
                return liveRoomStruct;
            }
            RoomFeedCellStruct roomFeedCellStruct = this.mRoomFeedCellStruct;
            if (roomFeedCellStruct != null && roomFeedCellStruct.getNewLiveRoomData() != null) {
                LiveRoomStruct newLiveRoomData = this.mRoomFeedCellStruct.getNewLiveRoomData();
                this.liveRoomStruct = newLiveRoomData;
                return newLiveRoomData;
            }
            IRoom iRoom = this.liveRoom;
            if (iRoom != null) {
                LiveModelUtil.INSTANCE.getClass();
                LiveRoomStruct liveRoomStructLIZIZ = LiveModelUtil.LIZIZ(iRoom);
                this.liveRoomStruct = liveRoomStructLIZIZ;
                return liveRoomStructLIZIZ;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gnelivrod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public NewLiveRoomStruct getNewRoomStruct() {
        NewLiveRoomStruct newLiveRoomStruct = this.newLiveRoomData;
        if (newLiveRoomStruct != null) {
            return newLiveRoomStruct;
        }
        RoomFeedCellStruct roomFeedCellStruct = this.mRoomFeedCellStruct;
        if (roomFeedCellStruct != null && roomFeedCellStruct.getNewRoomStruct() != null) {
            NewLiveRoomStruct newRoomStruct = this.mRoomFeedCellStruct.getNewRoomStruct();
            this.newLiveRoomData = newRoomStruct;
            return newRoomStruct;
        }
        IRoom iRoom = this.liveRoom;
        if (iRoom != null) {
            LiveModelUtil.INSTANCE.getClass();
            NewLiveRoomStruct newLiveRoomStructLIZJ = LiveModelUtil.LIZJ(iRoom);
            this.newLiveRoomData = newLiveRoomStructLIZJ;
            return newLiveRoomStructLIZJ;
        }
        return null;
    }

    public OcrLocation getOcrLocation() {
        if (this.shouldCacheOcrLocation) {
            if (!this.hasCacheOcrLocation) {
                this.cacheOcrLocation = getUploadMiscInfoStruct().getOcrLocation();
                this.hasCacheOcrLocation = true;
            }
            return this.cacheOcrLocation;
        }
        return getUploadMiscInfoStruct().getOcrLocation();
    }

    public PoiStruct getPoiAnchorStructV2() {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        PoiStruct poiStruct = this.poiAnchorStructV2;
        if (poiStruct != null) {
            return poiStruct;
        }
        CommonAnchorStruct commonAnchorStruct = this.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.type == 2 && !TextUtils.isEmpty(commonAnchorBasicInfoStruct.extra)) {
            try {
                PoiStruct poiStruct2 = (PoiStruct) C09E0.LIZ().fromJson(this.commonAnchor.basicInfo.extra, PoiStruct.class);
                this.poiAnchorStructV2 = poiStruct2;
                return poiStruct2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gpoiancstr5v2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public PoiStruct getPoiStruct() {
        PoiStruct poiStruct = this.poiAnchorStruct;
        if (poiStruct != null) {
            return poiStruct;
        }
        Lazy lazy = AwemePoiExp.LIZ;
        if (((Boolean) AwemePoiExp.LIZ.getValue()).booleanValue()) {
            AnchorInfo anchorInfo = this.anchorInfo;
            if (anchorInfo == null) {
                return null;
            }
            return doGetPoiStruct(anchorInfo);
        }
        return doGetPoiStruct(this.anchorInfo);
    }

    public String getRecommendCreativeId() {
        EntertainmentLogExtraStruct entertainmentLogExtraStruct = this.entLogExtra;
        String strOptString = "";
        if (entertainmentLogExtraStruct != null && !TextUtils.isEmpty(entertainmentLogExtraStruct.logExtra)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(this.entLogExtra.logExtra).optJSONObject("aweme_log_extra");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("recommend_playlet_trigger_cid", "");
                    return strOptString;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "getRecommendCreativeId", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strOptString;
    }

    public Map<Integer, Float> getScoreInfos() {
        try {
            if (this.hasScoreInfosParsered.booleanValue()) {
                return this.scoreInfos;
            }
            try {
                JSONObject extraInfoJson = getExtraInfoJson();
                if (extraInfoJson != null) {
                    String strOptString = extraInfoJson.optString("score_infos");
                    if (!TextUtils.isEmpty(strOptString)) {
                        this.scoreInfos = C440401gl.LIZ(strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gscoinf1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.hasScoreInfosParsered = Boolean.TRUE;
            return this.scoreInfos;
        } catch (Throwable th) {
            this.hasScoreInfosParsered = Boolean.TRUE;
            throw th;
        }
    }

    public int getSeriesPaidStatus() {
        if (getAwemeType() == 13) {
            if (getForwardItem() == null || getForwardItem().seriesPaidInfo == null) {
                return 0;
            }
            return getForwardItem().seriesPaidInfo.getSeriesPaidStatus();
        }
        SeriesItemPaidInfoStruct seriesItemPaidInfoStruct = this.seriesPaidInfo;
        if (seriesItemPaidInfoStruct == null) {
            return 0;
        }
        return seriesItemPaidInfoStruct.getSeriesPaidStatus();
    }

    public SimilarProductEntranceInfo getSimilarProductEntranceInfo() {
        SimilarProductEntranceInfo similarProductEntranceInfo = this.similarProductEntranceInfo;
        if (similarProductEntranceInfo != null) {
            return similarProductEntranceInfo;
        }
        ItemProductRelatedInfoStruct itemProductRelatedInfoStruct = this.itemProductRelatedInfo;
        if (itemProductRelatedInfoStruct != null && itemProductRelatedInfoStruct.type == 1 && !TextUtils.isEmpty(itemProductRelatedInfoStruct.rawData)) {
            try {
                SimilarProductEntranceInfo similarProductEntranceInfo2 = (SimilarProductEntranceInfo) new Gson().fromJson(this.itemProductRelatedInfo.rawData, SimilarProductEntranceInfo.class);
                this.similarProductEntranceInfo = similarProductEntranceInfo2;
                return similarProductEntranceInfo2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gsim2pro5enti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public String getTagStr() {
        try {
            if (this.hasTagStrParsered.booleanValue()) {
                return this.tagStr;
            }
            try {
                JSONObject extraInfoJson = getExtraInfoJson();
                if (extraInfoJson != null) {
                    this.tagStr = extraInfoJson.optString("tag_str");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gtagstr2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.hasTagStrParsered = Boolean.TRUE;
            return this.tagStr;
        } catch (Throwable th) {
            this.hasTagStrParsered = Boolean.TRUE;
            throw th;
        }
    }

    public Video getVideo() {
        if (InterfaceC156900c8.LIZ && this.video != null && !TextUtils.isEmpty(getAid()) && !this.hasSetSourceId) {
            this.video.setSourceId(getAid());
            this.hasSetSourceId = true;
        }
        if (this.video != null) {
            this.video.setOwnerAweme(this);
        }
        return this.video;
    }

    public JSONObject getVideoTagsV2Json() {
        String str;
        try {
            if (this.hasVideoTagsV2Parsered.booleanValue()) {
                return this.videoTagsV2;
            }
            try {
                RelatedVideoExtraStruct relatedVideoExtraStruct = this.relatedVideoExtra;
                if (relatedVideoExtraStruct != null && (str = relatedVideoExtraStruct.tags) != null && !TextUtils.isEmpty(str)) {
                    this.videoTagsV2 = new JSONObject(this.relatedVideoExtra.tags);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gvitag1v2j", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.hasVideoTagsV2Parsered = Boolean.TRUE;
            return this.videoTagsV2;
        } catch (Throwable th) {
            this.hasVideoTagsV2Parsered = Boolean.TRUE;
            throw th;
        }
    }

    public String getXiguaAuthorUid() {
        String string;
        if (!TextUtils.isEmpty(this.xiguaExtraInfo)) {
            try {
                string = JSONObjectProtectorUtils.getString(new JSONObject(this.xiguaExtraInfo), "xigua_uid");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gxigaut2uid", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return getAuthorUid();
    }

    public boolean hasLifeSpuPoi() {
        AnchorInfo anchorInfo = this.anchorInfo;
        if (anchorInfo != null && anchorInfo.getType() != null) {
            if (this.anchorInfo.getType().intValue() == 2 || this.anchorInfo.getType().intValue() == 13010) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Boolean isEcomLive() {
        try {
            if (!this.hasEcomLiveParsered.booleanValue()) {
                try {
                    JSONObject extraInfoJson = getExtraInfoJson();
                    if (extraInfoJson != null) {
                        this.isEcomLive = Boolean.valueOf(extraInfoJson.optString("g_is_ecom_live", "0").equals(ProfileManager.VERSION));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "isecliv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return this.isEcomLive;
        } finally {
            this.hasEcomLiveParsered = Boolean.TRUE;
        }
    }

    public boolean isTeenVideo() {
        if (((Boolean) AVUploadMiscStructOptAB.LIZ.getValue()).booleanValue()) {
            return getUploadMiscInfoStruct().isTeenModeVideo();
        }
        return AVUploadMiscInfoStruct.createStruct(this.uploadMiscInfoStructStr).isTeenModeVideo();
    }

    private boolean isMultiForwardAweme() {
        if (!isPureText()) {
            if (C404380Fmb.LIZLLL(this.textExtra)) {
                return false;
            }
            for (TextExtraStruct textExtraStruct : this.textExtra) {
                if (textExtraStruct != null && textExtraStruct.getType() == 2) {
                    return true;
                }
            }
        } else {
            if (C404380Fmb.LIZLLL(this.originTextExtra)) {
                return false;
            }
            for (TextExtraStruct textExtraStruct2 : this.originTextExtra) {
                if (textExtraStruct2 != null && textExtraStruct2.getType() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean canDuetVideoType() {
        int i;
        int i2 = this.awemeType;
        if (i2 != 0 && i2 != 51 && i2 != 52 && i2 != 58 && i2 != 54 && i2 != 53 && i2 != 61 && i2 != 109 && i2 != 55 && i2 != 56 && i2 != 62 && i2 != 66 && i2 != 67 && !commerceVideoTypeAllowDuetReact() && (i = this.awemeType) != 110 && i != 117 && i != 118 && i != 68 && i != 122) {
            return false;
        }
        return true;
    }

    public boolean canReactVideoType() {
        int i;
        int i2 = this.awemeType;
        if (i2 != 52 && i2 != 0 && i2 != 51 && i2 != 58 && i2 != 54 && i2 != 53 && i2 != 61 && i2 != 109 && i2 != 55 && i2 != 56 && i2 != 62 && i2 != 66 && i2 != 67 && !commerceVideoTypeAllowDuetReact() && (i = this.awemeType) != 110 && i != 118) {
            return false;
        }
        return true;
    }

    public AddictionInfo getAddictionInfo() {
        AddicStruct addicStruct = this.addicData;
        if (addicStruct != null && addicStruct.info != null && !this.isAddictInfoInit.get()) {
            synchronized (this.isAddictInfoInit) {
                if (!this.isAddictInfoInit.get()) {
                    try {
                        this.addictionInfo = (AddictionInfo) C09E0.LIZ().fromJson(this.addicData.info, AddictionInfo.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gadd1i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.isAddictInfoInit.set(true);
                }
            }
            return this.addictionInfo;
        }
        return this.addictionInfo;
    }

    public String getCustomizedPropInfo() {
        AnchorInfo anchorInfo;
        if (this.customizedPropInfo == null && (anchorInfo = this.anchorInfo) != null && !TextUtils.isEmpty(anchorInfo.getExtra())) {
            try {
                String extra = this.anchorInfo.getExtra();
                if (!(new JSONTokener(extra).nextValue() instanceof JSONObject)) {
                    return null;
                }
                String strOptString = new JSONObject(extra).optString("first_custom_sticker");
                if (TextUtils.isEmpty(strOptString) || !(new JSONTokener(strOptString).nextValue() instanceof JSONObject)) {
                    return null;
                }
                new StringBuilder();
                JSONObject jSONObject = new JSONObject(strOptString);
                this.customizedPropInfo = O.C(jSONObject.optString("template_id"), Constants.ACCEPT_TIME_SEPARATOR_SP, jSONObject.optString("custom_id"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gcus3pro4i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.customizedPropInfo;
    }

    public CharSequence getEllipsizeDesc() {
        if (!isPureText()) {
            WeakReference<CharSequence> weakReference = this.ellipsizeDesc;
            if (weakReference != null && !TextUtils.isEmpty(weakReference.get())) {
                return this.ellipsizeDesc.get();
            }
            return getDesc();
        }
        WeakReference<CharSequence> weakReference2 = this.ellipsizeDesc;
        if (weakReference2 != null && !TextUtils.isEmpty(weakReference2.get())) {
            return this.ellipsizeDesc.get();
        }
        return getOriginTextDesc();
    }

    public ExtendTemplateInfo getExtendTemplateInfoFromExtra() {
        try {
            if (TextUtils.isEmpty(this.extra)) {
                return null;
            }
            ExtendTemplateInfo extendTemplateInfo = this.extendTemplateInfo;
            if (extendTemplateInfo != null) {
                return extendTemplateInfo;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(this.extra).optJSONObject("jianying_feature");
            ExtendTemplateInfo extendTemplateInfo2 = new ExtendTemplateInfo(jSONObjectOptJSONObject.optString("extend_template_id"), jSONObjectOptJSONObject.optString("music_id"), Long.valueOf(jSONObjectOptJSONObject.optLong("music_begin_time")), jSONObjectOptJSONObject.optString("extend_template_title"), jSONObjectOptJSONObject.optString("extend_template_cover"));
            this.extendTemplateInfo = extendTemplateInfo2;
            return extendTemplateInfo2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gext3temifex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public String getForwardUserId() {
        if (!isPureText()) {
            if (C404380Fmb.LIZLLL(this.textExtra)) {
                return "";
            }
            for (TextExtraStruct textExtraStruct : this.textExtra) {
                if (textExtraStruct != null && textExtraStruct.getType() == 2) {
                    return textExtraStruct.getUserId();
                }
            }
            return "";
        }
        if (C404380Fmb.LIZLLL(this.originTextExtra)) {
            return "";
        }
        for (TextExtraStruct textExtraStruct2 : this.originTextExtra) {
            if (textExtraStruct2 != null && textExtraStruct2.getType() == 2) {
                return textExtraStruct2.getUserId();
            }
        }
        return "";
    }

    public JSONObject getMetaJson() {
        if (this.hasMetaInfosParsered.booleanValue()) {
            return this.metaJson;
        }
        try {
            try {
                Video video = this.video;
                if (video != null && video.getMeta() != null && !TextUtils.isEmpty(this.video.getMeta())) {
                    this.metaJson = new JSONObject(this.video.getMeta());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gmet1j", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.hasMetaInfosParsered = Boolean.TRUE;
            return this.metaJson;
        } catch (Throwable th) {
            this.hasMetaInfosParsered = Boolean.TRUE;
            throw th;
        }
    }

    public CharSequence getProcessedDesc() {
        if (!isPureText()) {
            WeakReference<CharSequence> weakReference = this.processedDesc;
            if (weakReference != null && !TextUtils.isEmpty(weakReference.get())) {
                return this.processedDesc.get();
            }
            return getDesc();
        }
        WeakReference<CharSequence> weakReference2 = this.processedDesc;
        if (weakReference2 != null && !TextUtils.isEmpty(weakReference2.get())) {
            return this.processedDesc.get();
        }
        return getOriginTextDesc();
    }

    public List<SimplePromotion> getSimplePromotions() {
        ArrayList arrayList;
        if (this.mSimplePromotions != null) {
            return this.mSimplePromotions;
        }
        AnchorInfo anchorInfo = this.anchorInfo;
        if (anchorInfo != null && anchorInfo.getType() != null && ((this.anchorInfo.getType().intValue() == 3 || this.anchorInfo.getType().intValue() == 20002) && !TextUtils.isEmpty(this.anchorInfo.getExtra()))) {
            try {
                SimplePromotion[] simplePromotionArr = (SimplePromotion[]) new Gson().fromJson(this.anchorInfo.getExtra(), SimplePromotion[].class);
                if (simplePromotionArr == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(Arrays.asList(simplePromotionArr));
                }
                this.mSimplePromotions = arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gsimpro53", "java/lang/Exception", ProfileManager.VERSION);
                this.mSimplePromotions = new ArrayList();
            }
        } else {
            this.mSimplePromotions = new ArrayList();
        }
        return this.mSimplePromotions;
    }

    public String getSourceId() {
        if (InterfaceC156900c8.LIZ && this.video != null && !TextUtils.isEmpty(getAid()) && !this.hasSetSourceId) {
            this.video.setSourceId(getAid());
            this.hasSetSourceId = true;
        }
        Video video = this.video;
        if (video != null && video.getPlayAddr() != null && this.video.getPlayAddr().getSourceId() != null) {
            return this.video.getPlayAddr().getSourceId();
        }
        return "";
    }

    public NewFaceStickerBean getStickerEntranceInfo() {
        AnchorInfo anchorInfo;
        if (this.stickerEntranceInfo == null && (anchorInfo = this.anchorInfo) != null && !TextUtils.isEmpty(anchorInfo.getExtra())) {
            try {
                String extra = this.anchorInfo.getExtra();
                Lazy lazy = EnableFixStickerInfoGsonANR.LIZ;
                if ((((Boolean) EnableFixStickerInfoGsonANR.LIZ.getValue()).booleanValue() || (new JSONTokener(extra).nextValue() instanceof JSONObject)) && !TextUtils.isEmpty(extra)) {
                    this.stickerEntranceInfo = (NewFaceStickerBean) GsonProvider.CC.get().getGson().fromJson(new JSONObject(extra).optString("sticker_detail"), NewFaceStickerBean.class);
                } else {
                    return null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gstienti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.stickerEntranceInfo;
    }

    public String getEcomJsonStr() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            JSONObject extraInfoJson = getExtraInfoJson();
            if (extraInfoJson != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = extraInfoJson.optString("ecom_json_str");
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gecjstr2", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
        }
        try {
            if (checkJumpTabToMall().booleanValue()) {
                if (!strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.isEmpty()) {
                    jSONObject2 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } else {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.put("jump_tab_homepage_mall", 1);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            String str = this.videoEcomProductInfo;
            if (str != null && !str.isEmpty()) {
                if (!strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.isEmpty()) {
                    jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("products", getProducts());
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mo.awe3", "gecjstr2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public Long getTemplateInfoId() {
        AnchorInfo anchorInfo;
        String str;
        try {
            anchorInfo = this.anchorInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "gtemiid", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (anchorInfo != null && (str = anchorInfo.extra) != null && !TextUtils.isEmpty(str) && (new JSONTokener(this.anchorInfo.extra).nextValue() instanceof JSONObject)) {
            String strOptString = new JSONObject(this.anchorInfo.extra).optString("anchor");
            if (!TextUtils.isEmpty(strOptString) && (new JSONTokener(strOptString).nextValue() instanceof JSONObject)) {
                String strOptString2 = new JSONObject(strOptString).optString("new_url");
                if (!TextUtils.isEmpty(strOptString2)) {
                    String queryParameter = Uri.parse(strOptString2).getQueryParameter("template_id");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        return Long.valueOf(Long.parseLong(queryParameter));
                    }
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    public Aweme() {
        this.storyUpload = "";
        this.dislikeType = "";
        this.liveAtRoomUserId = new Pair<>(0L, 0L);
        this.isRelatedVideo = false;
        this.isUserInterestedTag = false;
        this.isC2RecallCard = false;
        this.isFromSort = -1;
        this.shownOnOtherPages = -1;
        this.filterDetail = null;
        this.commentFeedOuterComment = null;
        this.commentFeedOuterAweme = null;
        this.exposureStatusForIM = 0;
        this.cacheSocialCameraFollow = null;
        this.alienCardSource = null;
        this.blockAwemeUpdateForSplashAd = false;
        this.publishedSuccess = false;
        this.isPublishPreview = false;
        this.isInPreviewMixRoom = false;
        this.preserveData = null;
        this.mentionItemStatus = 0;
        this.rate = -1;
        this.awemeType = 0;
        this.isEcomAweme = 0;
        this.learningCardType = 0;
        this.externalType = 0;
        this.isStudyContent = false;
        this.adAwemeSource = 0;
        this.canPlay = true;
        this.reactSetting = 0;
        this.duetSetting = 0;
        this.disableRelationBar = -1;
        this.isHorizontal = false;
        this.isJumpDetailVideoErrorType = false;
        this.isFamiliar = false;
        this.isFamiliarGroup = 0;
        this.needMarkFriend = false;
        this.adCandidatesList = null;
        this.candidateSrc = "reg_req";
        this.feedLabelCandidate = null;
        this.hasPlayFinshed = false;
        this.isLastInSpot = false;
        this.isFirstInSpot = false;
        this.isFirstVideoInSpot = false;
        this.spotType = 0;
        this.shouldStopAweme = false;
        this.isTalentAweme = false;
        this.isFromDouPlusGuideAnimate = false;
        this.isFromDouPlusBubbleGuide = false;
        this.boostStatus = 0;
        this.enableTopView = true;
        this.liveUnSelectTime = 0L;
        this.previewSelectTimes = 0L;
        this.liveFeedFilterNoNeed = false;
        this.isCanCache = true;
        this.questionnaireState = 0;
        this.adDescMaxLines = 4;
        this.adDescHandle = true;
        this.ceOuterVV = -1;
        this.outBlock = false;
        this.poiAnchorDataWrapper = null;
        this.poiOpenDetailParams = null;
        this.routerToDetailFromAnchorCard = false;
        this.localCreateTime = System.currentTimeMillis();
        this.distanceType = -1;
        this.anchorShowDistanceTag = 0;
        this.pullType = -1;
        this.feedFetchCount = -1;
        this.promotePublishType = "";
        this.withPromotionalMusic = false;
        this.haveDashboard = false;
        this.isLiveReplay = false;
        this.newLabel = 0;
        this.source = -1;
        this.detailLivePreviewStatus = DetailLivePreviewStatus.INITIAL;
        this.sourceForTrack = -1;
        this.teenPublishIconType = 0;
        this.teenItemSourceType = 1;
        this.searchPosition = -1;
        this.originSearchPosition = -1;
        this.feedLiveExtendShowing = 0;
        this.searchPositionToInternal = -1;
        this.playSlideMethod = "";
        this.playletTotalEpisode = -1L;
        this.seriesShowFailReasonCategories = 0;
        this.seriesShowFailReasonDetail = 0;
        this.offlineType = 0;
        this.offlineCacheTime = 0L;
        this.offlineCacheFromDisk = false;
        this.awemePosition = -1;
        this.originAwemePosition = -1;
        this.isCollectionType = false;
        this.awemeControl = new AwemeControl();
        this.isReversionForwardAweme = true;
        this.isInnerForwardAweme = true;
        this.isFromFamiliarCache = 0;
        this.anchorType = -1;
        this.standardAnchorType = -1;
        this.showCommonAnchorType = -1;
        this.isCompleted = true;
        this.searchRecalled = false;
        this.photosCurPos = -1;
        this.mixFlowParam = null;
        Boolean bool = Boolean.FALSE;
        this.isKaraoke = bool;
        this.fansGroupDigCount = -1L;
        this.isDuetSing = bool;
        this.duetCount = 0L;
        this.feedbackStatus = 0;
        this.isTemplateAuthorSelf = bool;
        this.antiAddictionMask = null;
        this.itemPitayaParamJson = null;
        this.hasEcomLiveParsered = bool;
        this.isEcomLive = bool;
        this.hasMetaInfosParsered = bool;
        this.metaJson = null;
        this.hasVideoTagsV2Parsered = bool;
        this.videoTagsV2 = null;
        this.hasScoreInfosParsered = bool;
        this.scoreInfos = null;
        this.hasTagStrParsered = bool;
        this.tagStr = null;
        this.nearbyVideoType = 0;
        this.isNearbyVideoSelect = false;
        this.nearbySnackBarCheckList = new ArrayList<>();
        this.nearbyVideoFirstSelectTime = 0L;
        this.nearbyVideoRequestTime = 0L;
        this.isNearbyFirstVideo = false;
        this.isNearbyClientShow = false;
        this.isNearbyPartialClientShow = false;
        this.isNearbyPartialTimeMob = false;
        this.isNearbyLiveWindowShow = false;
        this.nearbyIsRight = false;
        this.nearbyOuterCardId = "";
        this.nearbyOuterCardOrder = 0;
        this.isNearbyFullFeed = false;
        this.nearbySessionId = "";
        this.nearbyFreshSessionId = "";
        this.lifeGuessLikeSessionId = "";
        this.feedPosition = 0;
        this.satiParamForPitayaJson = null;
        this.isSourcFromNearbyInner = false;
        this.isAddictInfoInit = new AtomicBoolean(false);
        this.isDeleteWhenLoadMoreOnRecommendPage = false;
        this.cfItemType = 0;
        this.extraInfoJSON = null;
        this.configType = null;
        this.holderType = null;
        this.mRelatedVideoSmartClientModel = new RelatedVideoSmartClientModel();
        this.hasSubscribe = null;
        this.hasProfileInspiration = false;
        this.personalPageBottonDiagnoseStyle = -1;
        this.postReachPatch = new PostReachPatchStruct();
        this.progressFrom = 1;
        this.isChapterInfoChanged = false;
        this.removedIntroduction = false;
        this.mlVideoBannerStruct = null;
        this.showAddMateBtn = false;
        this.recommendMate = false;
        this.isMockFeedCard = false;
        this.playletCardType = 0;
        this.commonModel$container = new ConcurrentHashMap();
        this.isInitContainer = new AtomicBoolean();
    }

    public void convertChallengeToHashTag() {
        Challenge challenge;
        List<Challenge> challengeList = getChallengeList();
        if (challengeList != null && !challengeList.isEmpty() && (challenge = challengeList.get(0)) != null && !TextUtils.isEmpty(challenge.getChallengeName())) {
            StringBuilder sb = new StringBuilder("#");
            sb.append(challenge.getChallengeName());
            sb.append(" ");
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setType(1);
            textExtraStruct.setHashTagName(challenge.getChallengeName());
            textExtraStruct.setStart(0);
            textExtraStruct.setCid(challenge.getCid());
            textExtraStruct.setEnd(sb.length());
            String originTextDesc = "";
            if (!isPureText()) {
                if (getDesc() != null) {
                    originTextDesc = getDesc();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#");
                sb2.append(challenge.getChallengeName());
                if (!originTextDesc.contains(StringBuilderCache.release(sb2))) {
                    sb.append(getDesc());
                    setDesc(sb.toString());
                    int end = textExtraStruct.getEnd() - textExtraStruct.getStart();
                    List<TextExtraStruct> textExtra = getTextExtra();
                    if (textExtra != null) {
                        for (TextExtraStruct textExtraStruct2 : getTextExtra()) {
                            textExtraStruct2.setStart(textExtraStruct2.getStart() + end);
                            textExtraStruct2.setEnd(textExtraStruct2.getEnd() + end);
                        }
                    } else {
                        textExtra = new ArrayList<>();
                        setTextExtra(textExtra);
                    }
                    textExtra.add(textExtraStruct);
                    return;
                }
                return;
            }
            if (getOriginTextDesc() != null) {
                originTextDesc = getOriginTextDesc();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#");
            sb3.append(challenge.getChallengeName());
            if (!originTextDesc.contains(StringBuilderCache.release(sb3))) {
                sb.append(getOriginTextDesc());
                setOriginTextDesc(sb.toString());
                int end2 = textExtraStruct.getEnd() - textExtraStruct.getStart();
                List<TextExtraStruct> originTextExtra = getOriginTextExtra();
                if (originTextExtra != null) {
                    for (TextExtraStruct textExtraStruct3 : getOriginTextExtra()) {
                        textExtraStruct3.setStart(textExtraStruct3.getStart() + end2);
                        textExtraStruct3.setEnd(textExtraStruct3.getEnd() + end2);
                    }
                } else {
                    originTextExtra = new ArrayList<>();
                    setOriginTextExtra(originTextExtra);
                }
                originTextExtra.add(textExtraStruct);
            }
        }
    }

    public JSONObject getEcomPitayaJSONObject() throws JSONException {
        JumpTabInfoStruct jumpTabInfoStruct;
        String strLIZIZ;
        boolean z;
        boolean z2;
        String strOptString;
        String strOptString2;
        String str;
        String strOptString3;
        String anchorContent;
        String anchorContent2;
        boolean z3;
        boolean z4;
        Object next;
        EcomPitayaJsonUtil ecomPitayaJsonUtil = EcomPitayaJsonUtil.INSTANCE;
        String str2 = this.videoEcomSearchCardInfo;
        ecomPitayaJsonUtil.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            List<JumpTabInfoStruct> list = this.jumpTabInfoList;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((JumpTabInfoStruct) next).id, "homepage_mall")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                jumpTabInfoStruct = (JumpTabInfoStruct) next;
            } else {
                jumpTabInfoStruct = null;
            }
            if (jumpTabInfoStruct == null || (strLIZIZ = jumpTabInfoStruct.clientExtra) == null) {
                strLIZIZ = EcomPitayaJsonUtil.LIZIZ(this);
            }
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                jSONObject2 = new JSONObject(strLIZIZ);
                jSONArray = jSONObject2.optJSONArray("product_category_map");
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONObject2.optJSONArray("SameGoods");
                if (jSONArray2 == null) {
                    jSONArray2 = new JSONArray();
                }
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString4 = jSONObjectOptJSONObject.optString("product_id");
                        Intrinsics.checkNotNull(strOptString4);
                        if (strOptString4.length() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            strOptString4 = null;
                        }
                        if (strOptString4 != null) {
                            linkedHashMap.put(strOptString4, Boolean.TRUE);
                        }
                    }
                }
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    Long lValueOf = Long.valueOf(jSONArray2.optLong(i2));
                    if (lValueOf.longValue() != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        linkedHashMap2.put(String.valueOf(lValueOf.longValue()), Boolean.TRUE);
                    }
                }
            }
            if (str2 != null && str2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                strOptString = "";
                strOptString2 = "";
            } else {
                JSONObject jSONObject3 = new JSONObject(str2);
                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("video_cart_products");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                strOptString = jSONObject3.optString("video_cart_product_tag");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                EcomPitayaJsonUtil.LIZ(jSONArrayOptJSONArray, jSONArray2, jSONArray, linkedHashMap, linkedHashMap2);
                JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("video_non_cart_products");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                strOptString2 = jSONObject3.optString("video_non_cart_product_tag");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                EcomPitayaJsonUtil.LIZ(jSONArrayOptJSONArray2, jSONArray2, jSONArray, linkedHashMap, linkedHashMap2);
            }
            jSONObject.put("products", jSONArray2);
            boolean z5 = C157800cH.LIZ;
            if (z5 && jSONArray.length() <= 0) {
                SimplePromotion promotion = getPromotion();
                if (promotion != null) {
                    anchorContent2 = promotion.getAnchorContent();
                } else {
                    anchorContent2 = null;
                }
                JSONObject jSONObjectLIZ = C399680Ff1.LIZ(anchorContent2);
                if (jSONObjectLIZ == null || (jSONArray = jSONObjectLIZ.optJSONArray("product_category_map")) == null) {
                    jSONArray = new JSONArray();
                }
            }
            jSONObject.put("product_categories", jSONArray);
            if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                str = "cart_video";
            } else if (Intrinsics.areEqual(strOptString2, ProfileManager.VERSION)) {
                str = "intention_video";
            } else {
                str = "other_video";
            }
            jSONObject.put("search_video_type", str);
            if (!z5) {
                strOptString3 = jSONObject2.optString("Pitaya");
            } else {
                strOptString3 = jSONObject2.optString("Pitaya");
                if (TextUtils.isEmpty(strOptString3)) {
                    SimplePromotion promotion2 = getPromotion();
                    if (promotion2 != null) {
                        anchorContent = promotion2.getAnchorContent();
                    } else {
                        anchorContent = null;
                    }
                    JSONObject jSONObjectLIZ2 = C399680Ff1.LIZ(anchorContent);
                    if (jSONObjectLIZ2 != null) {
                        strOptString3 = jSONObjectLIZ2.optString("pitaya");
                    } else {
                        strOptString3 = null;
                    }
                }
            }
            jSONObject.put("server_pitaya_info", strOptString3);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.ut.eco15", "gecpijstr2", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Aweme{aid='");
        sb.append(this.aid);
        sb.append('\'');
        sb.append("publishPreview ='");
        sb.append(this.isPublishPreview);
        sb.append('\'');
        sb.append(", desc='");
        sb.append(this.desc);
        sb.append('\'');
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(", music=");
        sb.append(this.music);
        sb.append(", challengeList=");
        sb.append(this.challengeList);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", shareUrl='");
        sb.append(this.shareUrl);
        sb.append('\'');
        sb.append(", userDigg=");
        sb.append(this.userDigg);
        sb.append(", statistics=");
        sb.append(this.statistics);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append(", rate=");
        sb.append(this.rate);
        sb.append(", shareInfo=");
        sb.append(this.shareInfo);
        sb.append(", labelLarge=");
        sb.append(this.labelLarge);
        sb.append(", labelThumb=");
        sb.append(this.labelThumb);
        sb.append(", textExtra=");
        sb.append(this.textExtra);
        sb.append(", isTop=");
        sb.append(this.isTop);
        sb.append(", labelTop=");
        sb.append(this.labelTop);
        sb.append(", originalPos=");
        sb.append(this.originalPos);
        sb.append(", isAd=");
        sb.append(this.isAd);
        sb.append(", awemeType=");
        sb.append(this.awemeType);
        sb.append(", awemeRawAd=");
        sb.append(getAwemeRawAd());
        sb.append(", specialSticker=");
        sb.append(this.specialSticker);
        sb.append(", videoLabels=");
        sb.append(this.videoLabels);
        sb.append(", cmtSwt=");
        sb.append(this.cmtSwt);
        sb.append(", adSchedule=");
        sb.append(this.adSchedule);
        sb.append(", mSimplePromotions=");
        sb.append(this.mSimplePromotions);
        sb.append(", region=");
        sb.append(this.region);
        sb.append(", recommendCardType=");
        sb.append(this.recommendCardType);
        sb.append(", isFamiliar=");
        sb.append(this.isFamiliar);
        sb.append(", needMarkFriend=");
        sb.append(this.needMarkFriend);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Aweme m838clone() {
        AwemeStatistics awemeStatisticsClone;
        Aweme aweme = new Aweme();
        aweme.aid = this.aid;
        aweme.commerceConfigDataList = this.commerceConfigDataList;
        aweme.starAtlasOrderId = this.starAtlasOrderId;
        aweme.desc = this.desc;
        aweme.isLifeItem = this.isLifeItem;
        aweme.createTime = this.createTime;
        aweme.author = this.author;
        aweme.music = this.music;
        aweme.commentCommonData = this.commentCommonData;
        aweme.commentServerCommentData = this.commentServerCommentData;
        aweme.challengeList = this.challengeList;
        aweme.video = this.video;
        aweme.duration = this.duration;
        aweme.longVideos = this.longVideos;
        aweme.shareUrl = this.shareUrl;
        aweme.userDigg = this.userDigg;
        aweme.diggClicked = this.diggClicked;
        aweme.diggSelected = this.diggSelected;
        aweme.collectClicked = this.collectClicked;
        aweme.dislikeClicked = this.dislikeClicked;
        aweme.hasDislike = this.hasDislike;
        aweme.dislikeType = this.dislikeType;
        aweme.userDiggedEmoji = this.userDiggedEmoji;
        aweme.originalAudio = this.originalAudio;
        AwemeStatistics awemeStatistics = this.statistics;
        AwemeStatus awemeStatusClone = null;
        if (awemeStatistics == null) {
            awemeStatisticsClone = null;
        } else {
            awemeStatisticsClone = awemeStatistics.m839clone();
        }
        aweme.statistics = awemeStatisticsClone;
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus != null) {
            awemeStatusClone = awemeStatus.m840clone();
        }
        aweme.status = awemeStatusClone;
        aweme.reactFrom = this.reactFrom;
        aweme.reactOrigin = this.reactOrigin;
        aweme.reactView = this.reactView;
        aweme.commerceStickerInfo = this.commerceStickerInfo;
        aweme.videoRedPacketInfo = this.videoRedPacketInfo;
        aweme.videoControl = this.videoControl;
        aweme.disableRelationBar = this.disableRelationBar;
        aweme.distributeType = this.distributeType;
        aweme.extra = this.extra;
        aweme.jsonExtra = this.jsonExtra;
        aweme.rate = this.rate;
        aweme.mMobParams = this.mMobParams;
        aweme.shareInfo = this.shareInfo;
        aweme.interactiveInfo = this.interactiveInfo;
        aweme.textVideoLabels = this.textVideoLabels;
        aweme.textTopLabels = this.textTopLabels;
        aweme.ecomVideoSampleInfo = this.ecomVideoSampleInfo;
        aweme.videoLabels = this.videoLabels;
        aweme.coverLabels = this.coverLabels;
        aweme.isHashTag = this.isHashTag;
        aweme.awemeType = this.awemeType;
        aweme.adAwemeSource = this.adAwemeSource;
        C405150Fnq.LIZJ(aweme, "awemeRawAd", getAwemeRawAd());
        aweme.specialSticker = this.specialSticker;
        aweme.relationLabel = this.relationLabel;
        aweme.feedRelationLabel = this.feedRelationLabel;
        aweme.cmtSwt = this.cmtSwt;
        aweme.streamUrlModel = this.streamUrlModel;
        aweme.title = this.title;
        aweme.isPgcShow = this.isPgcShow;
        aweme.imageInfos = this.imageInfos;
        aweme.awemeRiskModel = this.awemeRiskModel;
        aweme.descendantsModel = this.descendantsModel;
        aweme.collectStatus = this.collectStatus;
        aweme.questionnaireState = this.questionnaireState;
        aweme.scenario = this.scenario;
        aweme.lawCriticalCountry = this.lawCriticalCountry;
        aweme.canPlay = this.canPlay;
        aweme.commentSetting = this.commentSetting;
        aweme.reactSetting = this.reactSetting;
        aweme.duetSetting = this.duetSetting;
        aweme.isStrangerStory = this.isStrangerStory;
        aweme.mSimplePromotions = this.mSimplePromotions;
        aweme.activityPendant = this.activityPendant;
        aweme.promotionOtherInfo = this.promotionOtherInfo;
        aweme.isOgcAweme = this.isOgcAweme;
        aweme.position = this.position;
        aweme.uniqidPosition = this.uniqidPosition;
        aweme.nicknamePosition = this.nicknamePosition;
        aweme.room = this.room;
        aweme.stickerIDs = this.stickerIDs;
        aweme.uploadMiscInfoStructStr = this.uploadMiscInfoStructStr;
        aweme.takeDownReason = this.takeDownReason;
        aweme.takeDownDesc = this.takeDownDesc;
        aweme.forwardItem = this.forwardItem;
        aweme.forwardItemId = this.forwardItemId;
        aweme.forwardCommentId = this.forwardCommentId;
        aweme.preForwardId = this.preForwardId;
        aweme.preventDownload = this.preventDownload;
        aweme.region = this.region;
        aweme.microAppInfo = this.microAppInfo;
        aweme.gameInfo = this.gameInfo;
        aweme.isProhibited = this.isProhibited;
        aweme.hotSearchInfo = this.hotSearchInfo;
        aweme.hotListStruct = this.hotListStruct;
        aweme.downloadWithoutWatermark = this.downloadWithoutWatermark;
        aweme.linkAdData = this.linkAdData;
        aweme.linkDiggData = this.linkDiggData;
        aweme.adLinkType = this.adLinkType;
        aweme.awemeNationalTask = this.awemeNationalTask;
        aweme.enableTopView = this.enableTopView;
        aweme.isCanCache = this.isCanCache;
        aweme.isPreloadScroll = this.isPreloadScroll;
        aweme.isFakeResponse = this.isFakeResponse;
        aweme.repostFromGroupId = this.repostFromGroupId;
        aweme.repostFromUserId = this.repostFromUserId;
        aweme.isDynamicTemplate = this.isDynamicTemplate;
        aweme.dynamicTemplateTransitionPath = this.dynamicTemplateTransitionPath;
        aweme.date = this.date;
        aweme.labelLarge = this.labelLarge;
        aweme.labelPrivate = this.labelPrivate;
        aweme.labelThumb = this.labelThumb;
        aweme.textExtra = this.textExtra;
        aweme.isTop = this.isTop;
        aweme.labelTop = this.labelTop;
        aweme.originAuthor = this.originAuthor;
        aweme.musicStarter = this.musicStarter;
        aweme.mLabelOriginAuthorText = this.mLabelOriginAuthorText;
        aweme.mLabelMusicStarterText = this.mLabelMusicStarterText;
        aweme.originalPos = this.originalPos;
        aweme.distance = this.distance;
        aweme.landingPage = this.landingPage;
        aweme.isAd = this.isAd;
        aweme.isVr = this.isVr;
        aweme.isRelieve = this.isRelieve;
        aweme.addicInfo = this.addicInfo;
        aweme.adSchedule = this.adSchedule;
        aweme.xiGuaTask = this.xiGuaTask;
        aweme.preload = this.preload;
        aweme.feedCount = this.feedCount;
        aweme.feedFetchCount = this.feedFetchCount;
        aweme.isEffectDesigner = this.isEffectDesigner;
        aweme.withPromotionalMusic = this.withPromotionalMusic;
        aweme.stickerEntranceInfo = this.stickerEntranceInfo;
        aweme.anchors = this.anchors;
        aweme.starRecommendTag = this.starRecommendTag;
        aweme.adOrderId = this.adOrderId;
        aweme.interactStickerStructs = this.interactStickerStructs;
        aweme.starAtlasInfo = this.starAtlasInfo;
        aweme.descLanguage = this.descLanguage;
        aweme.floatingCardInfo = this.floatingCardInfo;
        aweme.originCommentIds = this.originCommentIds;
        aweme.requestId = this.requestId;
        aweme.awemePosition = this.awemePosition;
        aweme.mConcatAndUploadState = this.mConcatAndUploadState;
        aweme.awemeControl = this.awemeControl;
        aweme.hasVisionSearchEntry = this.hasVisionSearchEntry;
        aweme.anchor = this.anchor;
        aweme.mCommerceVideoAuthInfo = this.mCommerceVideoAuthInfo;
        aweme.isPreview = this.isPreview;
        aweme.nearbyHotLabel = this.nearbyHotLabel;
        aweme.nearbyBizParams = this.nearbyBizParams;
        aweme.grouponLargeCard = this.grouponLargeCard;
        aweme.lifeVideoFavoriteInfo = this.lifeVideoFavoriteInfo;
        aweme.lifeVideoCollectInfo = this.lifeVideoCollectInfo;
        aweme.mallLiveResourceInfo = this.mallLiveResourceInfo;
        aweme.videoReplyStruct = this.videoReplyStruct;
        aweme.linkMatch = this.linkMatch;
        aweme.liveWindowShowTime = this.liveWindowShowTime;
        aweme.hideRecommendReason = this.hideRecommendReason;
        aweme.hybridLabels = this.hybridLabels;
        aweme.liveRoom = this.liveRoom;
        aweme.relationRecommendInfo = this.relationRecommendInfo;
        aweme.recommendCardType = this.recommendCardType;
        aweme.boostStatus = this.boostStatus;
        aweme.isLiveReplay = this.isLiveReplay;
        aweme.geofencingRegions = this.geofencingRegions;
        aweme.haveDashboard = this.haveDashboard;
        aweme.groupId = this.groupId;
        aweme.lifeMallFeedInfo = this.lifeMallFeedInfo;
        aweme.grouponDualRoomInfoStruct = this.grouponDualRoomInfoStruct;
        aweme.grouponTransJson = this.grouponTransJson;
        aweme.nearbyTrackParam = this.nearbyTrackParam;
        aweme.storyGroup = this.storyGroup;
        aweme.isStory = this.isStory;
        aweme.is24Story = this.is24Story;
        aweme.isFriendPanel = this.isFriendPanel;
        aweme.videoDiaryInfo = this.videoDiaryInfo;
        aweme.anchorInfo = this.anchorInfo;
        aweme.commonAnchor = this.commonAnchor;
        aweme.isHorizontal = this.isHorizontal;
        aweme.city = this.city;
        aweme.storyTtl = this.storyTtl;
        aweme.storyTtlLabel = this.storyTtlLabel;
        aweme.storySectionId = this.storySectionId;
        aweme.mateVideoTag = this.mateVideoTag;
        aweme.isFamiliar = this.isFamiliar;
        aweme.needMarkFriend = this.needMarkFriend;
        aweme.strongGuideAfterPublish = this.strongGuideAfterPublish;
        aweme.toutiaoReadingBar = this.toutiaoReadingBar;
        aweme.teenVideo = this.teenVideo;
        aweme.teenAlbumInfo = this.teenAlbumInfo;
        aweme.images = this.images;
        aweme.imgBitrate = this.imgBitrate;
        aweme.isImageBeat = this.isImageBeat;
        aweme.isImageBeatLoop = this.isImageBeatLoop;
        aweme.isSlides = this.isSlides;
        aweme.isLivePhoto = this.isLivePhoto;
        aweme.isNewTextMode = this.isNewTextMode;
        aweme.isSlidesBeat = this.isSlidesBeat;
        aweme.slidesMusicBeats = this.slidesMusicBeats;
        aweme.mediaType = this.mediaType;
        aweme.specialImageInfo = this.specialImageInfo;
        aweme.relationLabels = this.relationLabels;
        aweme.commerceTopLabels = this.commerceTopLabels;
        aweme.commerceBelowLabel = this.commerceBelowLabel;
        aweme.horizontalType = this.horizontalType;
        aweme.questionnaire = this.questionnaire;
        aweme.guideBtnText = this.guideBtnText;
        aweme.guideBtnType = this.guideBtnType;
        aweme.guideBtn = this.guideBtn;
        aweme.duetOriginItemId = this.duetOriginItemId;
        aweme.duetOriginItem = this.duetOriginItem;
        aweme.shootCameraSource = this.shootCameraSource;
        aweme.duetAggregateInMusicTab = this.duetAggregateInMusicTab;
        aweme.exposureTextOnCover = this.exposureTextOnCover;
        aweme.isForcePlaced = this.isForcePlaced;
        aweme.shareFrom = this.shareFrom;
        aweme.storySourceType = this.storySourceType;
        aweme.teenCollectStatus = this.teenCollectStatus;
        aweme.teenForceInsertId = this.teenForceInsertId;
        aweme.teenBoostId = this.teenBoostId;
        aweme.teenSearchTag = this.teenSearchTag;
        aweme.isSubscribeViewed = this.isSubscribeViewed;
        aweme.itemShare = this.itemShare;
        aweme.diggBtnType = this.diggBtnType;
        aweme.quickCommentType = this.quickCommentType;
        aweme.geohash = this.geohash;
        aweme.poiFootprintInfo = this.poiFootprintInfo;
        aweme.socialTagList = this.socialTagList;
        aweme.showSocialTagArraw = this.showSocialTagArraw;
        aweme.isRelatedVideo = this.isRelatedVideo;
        aweme.isC2RecallCard = this.isC2RecallCard;
        aweme.searchPosition = this.searchPosition;
        aweme.searchMergedLogData = this.searchMergedLogData;
        aweme.libfinsertTaskId = this.libfinsertTaskId;
        aweme.boostHistoryId = this.boostHistoryId;
        aweme.textCopyParams = this.textCopyParams;
        aweme.singleImage = this.singleImage;
        aweme.nearbyEcomEntranceInfo = this.nearbyEcomEntranceInfo;
        aweme.commentPermissionInfo = this.commentPermissionInfo;
        aweme.admireAuth = this.admireAuth;
        aweme.promotionData = this.promotionData;
        aweme.replayData = this.replayData;
        aweme.antiAddictionMask = this.antiAddictionMask;
        aweme.selectedAsEffectCover = this.selectedAsEffectCover;
        aweme.imageAlbumMusicInfo = this.imageAlbumMusicInfo;
        aweme.existsInCollectionFolder = this.existsInCollectionFolder;
        aweme.itemProductRelatedInfo = this.itemProductRelatedInfo;
        aweme.storyTtlMinute = this.storyTtlMinute;
        aweme.fansToolBar = this.fansToolBar;
        aweme.relatedRecomFeedback = this.relatedRecomFeedback;
        aweme.ipAttribution = this.ipAttribution;
        aweme.recommendReasonData = this.recommendReasonData;
        aweme.isOriginText = this.isOriginText;
        aweme.cooperationInfo = this.cooperationInfo;
        aweme.liveAuthorLabelStyle = this.liveAuthorLabelStyle;
        aweme.adCandidatesList = getAdCandidatesList();
        aweme.candidateSrc = this.candidateSrc;
        aweme.slotId = this.slotId;
        aweme.mainArchCommon = this.mainArchCommon;
        aweme.originTextDesc = this.originTextDesc;
        aweme.originTextExtra = this.originTextExtra;
        aweme.danmakuControl = this.danmakuControl;
        aweme.commentProtectionMode = this.commentProtectionMode;
        aweme.sicilyCarouselBarInfo = this.sicilyCarouselBarInfo;
        aweme.itemWarnNotification = this.itemWarnNotification;
        aweme.nowPostType = this.nowPostType;
        aweme.nowPostInfo = this.nowPostInfo;
        aweme.isItemRoundedCorner = this.isItemRoundedCorner;
        aweme.itemMaskStatus = this.itemMaskStatus;
        aweme.authorMaskTag = this.authorMaskTag;
        aweme.cfItemType = this.cfItemType;
        aweme.enableCommentStickerRec = this.enableCommentStickerRec;
        aweme.skiiVisibilityLabel = this.skiiVisibilityLabel;
        aweme.cfGroup = this.cfGroup;
        aweme.extraInfo = this.extraInfo;
        aweme.extraInfoJSON = this.extraInfoJSON;
        aweme.componentInfoV2 = this.componentInfoV2;
        aweme.commonBarInfo = this.commonBarInfo;
        aweme.commonButton = this.commonButton;
        aweme.otherParams = this.otherParams;
        aweme.clipPaging = this.clipPaging;
        aweme.poiDcardStruct = this.poiDcardStruct;
        aweme.preAggregationInfo = this.preAggregationInfo;
        aweme.showStickerGuide = this.showStickerGuide;
        aweme.chapterList = this.chapterList;
        aweme.chapterData = this.chapterData;
        aweme.chapterType = this.chapterType;
        aweme.chapterBarColor = this.chapterBarColor;
        aweme.imageCommentId = this.imageCommentId;
        aweme.imageComment = this.imageComment;
        aweme.videoGameDataChannelConfig = this.videoGameDataChannelConfig;
        aweme.feedCommentConfig = this.feedCommentConfig;
        aweme.visualSearchInfo = this.visualSearchInfo;
        aweme.articleInfo = this.articleInfo;
        aweme.categoryDa = this.categoryDa;
        aweme.dcmInfo = this.dcmInfo;
        aweme.feedEventCardInfo = this.feedEventCardInfo;
        aweme.anchorList = this.anchorList;
        aweme.authorAbInfo = this.authorAbInfo;
        aweme.animatedImageInfo = this.animatedImageInfo;
        aweme.distributeCircle = this.distributeCircle;
        aweme.innerFeedProductDetailData = this.innerFeedProductDetailData;
        aweme.commentWordsRecommend = this.commentWordsRecommend;
        aweme.replySmartEmojis = this.replySmartEmojis;
        aweme.nearbyVideoAttribute = this.nearbyVideoAttribute;
        aweme.rawCommentData = this.rawCommentData;
        aweme.chimeInfo = this.chimeInfo;
        aweme.isChimeVideo = this.isChimeVideo;
        aweme.caption = this.caption;
        aweme.itemTitle = this.itemTitle;
        aweme.xiguaBaseInfo = this.xiguaBaseInfo;
        aweme.cameraFilterId = this.cameraFilterId;
        aweme.activityVideoType = this.activityVideoType;
        aweme.publishWay = this.publishWay;
        aweme.cfTextNotes = this.cfTextNotes;
        aweme.cfTextTtl = this.cfTextTtl;
        aweme.aigcInfo = this.aigcInfo;
        aweme.isRecentFriendItem = this.isRecentFriendItem;
        aweme.pastMemorySubType = this.pastMemorySubType;
        aweme.pastMemoryTitle = this.pastMemoryTitle;
        aweme.pastMemorySubTitle = this.pastMemorySubTitle;
        aweme.hasImageSticker = this.hasImageSticker;
        aweme.videoShareEditStatus = this.videoShareEditStatus;
        aweme.aiCloneSwitch = this.aiCloneSwitch;
        aweme.canCacheToLocal = this.canCacheToLocal;
        aweme.grantByStrategyConfig = this.grantByStrategyConfig;
        aweme.seriesInfo = this.seriesInfo;
        aweme.seriesPaidInfo = this.seriesPaidInfo;
        aweme.entertainmentProductInfo = this.entertainmentProductInfo;
        aweme.entLogExtra = this.entLogExtra;
        aweme.entertainmentUiConfig = this.entertainmentUiConfig;
        aweme.entRightInfo = this.entRightInfo;
        aweme.entVipChargeInfo = this.entVipChargeInfo;
        aweme.chargeInfo = this.chargeInfo;
        aweme.effectSocialData = this.effectSocialData;
        aweme.followMaterialInfo = this.followMaterialInfo;
        aweme.convertAweme = this.convertAweme;
        aweme.chapterReviewStatus = this.chapterReviewStatus;
        aweme.recommendChapterInfo = this.recommendChapterInfo;
        aweme.recommendChapterApplyStatus = this.recommendChapterApplyStatus;
        aweme.chapterAbstract = this.chapterAbstract;
        aweme.authenticationToken = this.authenticationToken;
        aweme.imageItemQualityLevel = this.imageItemQualityLevel;
        aweme.trendsInfos = this.trendsInfos;
        aweme.trendsEventTrack = this.trendsEventTrack;
        aweme.unifiedMusicGroup = this.unifiedMusicGroup;
        aweme.sharePostOriginComment = this.sharePostOriginComment;
        aweme.novelCommentBarInfo = this.novelCommentBarInfo;
        aweme.flashMobTrends = this.flashMobTrends;
        aweme.hasTrends = this.hasTrends;
        aweme.originDuetResourceUri = this.originDuetResourceUri;
        aweme.awemeTypeTags = this.awemeTypeTags;
        aweme.creatorDiagnose = this.creatorDiagnose;
        aweme.personalPageBottonDiagnoseStyle = this.personalPageBottonDiagnoseStyle;
        aweme.sharePostOriginItem = this.sharePostOriginItem;
        aweme.lynxCardStruct = this.lynxCardStruct;
        aweme.isSharePost = this.isSharePost;
        aweme.postReachModule = this.postReachModule;
        aweme.postReachPatch = this.postReachPatch;
        aweme.musicEditButton = this.musicEditButton;
        aweme.shootWay = this.shootWay;
        aweme.seriesPaidInfo = this.seriesPaidInfo;
        aweme.seriesPlayInfo = this.seriesPlayInfo;
        aweme.seriesMaterialInfo = this.seriesMaterialInfo;
        aweme.briefAweme = this.briefAweme;
        aweme.ugcTrendsGameInfo = this.ugcTrendsGameInfo;
        aweme.debugLabel = this.debugLabel;
        aweme.imMsgPost = this.imMsgPost;
        return aweme;
    }

    public void setActionAbility(List<String> list) {
        this.actionAbility = list;
    }

    public void setActivityId(String str) {
        this.activityId = str;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public void setAdAwemeSource(@CommonModelConstants$AdAwemeSource int i) {
        this.adAwemeSource = i;
    }

    public void setAdDescHandle(boolean z) {
        this.adDescHandle = z;
    }

    public void setAdDescMaxLines(int i) {
        this.adDescMaxLines = i;
    }

    public void setAdNearbyCardStruct(AdNearbyCardStruct adNearbyCardStruct) {
        this.adNearbyCardStruct = adNearbyCardStruct;
    }

    public void setAdOrderId(String str) {
        this.adOrderId = str;
    }

    public void setAdPlayletExtraInfo(AdPlayletExtraInfo adPlayletExtraInfo) {
        this.adPlayletExtraInfo = adPlayletExtraInfo;
    }

    public void setAdSchedule(String str) {
        this.adSchedule = str;
    }

    public void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public void setAnchorInfo(AnchorInfo anchorInfo) {
        this.anchorInfo = anchorInfo;
    }

    public void setAnchorType(int i) {
        this.anchorType = i;
    }

    public void setAnchors(List<AnchorCommonStruct> list) {
        this.anchors = list;
    }

    public void setAntiAddictionMask(AntiAddictionMask antiAddictionMask) {
        this.antiAddictionMask = antiAddictionMask;
    }

    public void setAsyncAdInfo(AsyncAdInfo asyncAdInfo) {
        this.asyncAdInfo = asyncAdInfo;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    public void setAwemeACLShareInfo(AwemeACLShare awemeACLShare) {
        this.awemeACLShareInfo = awemeACLShare;
    }

    public void setAwemeControl(AwemeControl awemeControl) {
        this.awemeControl = awemeControl;
    }

    public void setAwemeInSystemSeeLaterCollects(boolean z) {
        this.isAwemeInSystemSeeLaterCollects = z;
    }

    public void setAwemeNationalTask(AwemeNationalTask awemeNationalTask) {
        this.awemeNationalTask = awemeNationalTask;
    }

    public void setAwemePosition(int i) {
        this.awemePosition = i;
    }

    public void setAwemeRiskModel(AwemeRiskModel awemeRiskModel) {
        this.awemeRiskModel = awemeRiskModel;
    }

    public void setAwemeType(int i) {
        this.awemeType = i;
    }

    public void setBannerTip(BannerTip bannerTip) {
        this.bannerTip = bannerTip;
    }

    public void setBlockAwemeUpdateForSplashAd(boolean z) {
        this.blockAwemeUpdateForSplashAd = z;
    }

    public void setBoostStatus(int i) {
        this.boostStatus = i;
    }

    public void setCanCache(boolean z) {
        this.isCanCache = z;
    }

    public void setCanPlay(boolean z) {
        this.canPlay = z;
    }

    public void setCandidateSrc(String str) {
        this.candidateSrc = str;
    }

    public void setCeOuterVV(int i) {
        this.ceOuterVV = i;
    }

    public void setCellHotSpotData(HotSearchEntity hotSearchEntity) {
        this.cellHotSpotData = hotSearchEntity;
    }

    public void setChallengeCardStruct(ChallengeCardStruct challengeCardStruct) {
        this.challengeCardStruct = challengeCardStruct;
    }

    public void setChallengeId(String str) {
        this.challengeId = str;
    }

    public void setChallengeList(List<Challenge> list) {
        this.challengeList = list;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCityId(String str) {
        this.mCityId = str;
    }

    public void setCloseFriendSee(int i) {
        this.closeFriendSee = i;
    }

    public void setCloudGame(CloudGameStruct cloudGameStruct) {
        this.cloudGame = cloudGameStruct;
    }

    public void setCloudGameValidLastTime(boolean z) {
        this.cloudGameValidLastTime = z;
    }

    public void setCmtSwt(boolean z) {
        this.cmtSwt = z;
    }

    public void setCollectClicked(int i) {
        this.collectClicked = i;
    }

    public void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public void setCollectWait2seeBtnText(String str) {
        this.collectWait2seeBtnText = str;
    }

    public void setCollectionCornerMark(int i) {
        this.collectionCornerMark = i;
    }

    public void setCollectionId(String str) {
        this.mCollectionId = str;
    }

    public void setCollectionType(boolean z) {
        this.isCollectionType = z;
    }

    public void setCommentSetting(int i) {
        this.commentSetting = i;
    }

    public void setCommerceConfigDataList(List<CommerceConfigData> list) {
        this.commerceConfigDataList = list;
    }

    public void setCommerceStickerInfo(CommerceStickerInfo commerceStickerInfo) {
        this.commerceStickerInfo = commerceStickerInfo;
    }

    public void setCommerceTracker(String str) {
        this.commerceTracker = str;
    }

    public void setCommerceVideoAuthInfo(AwemeCommerceStruct awemeCommerceStruct) {
        this.mCommerceVideoAuthInfo = awemeCommerceStruct;
    }

    public void setConcatAndUploadState(int i) {
        this.mConcatAndUploadState = i;
    }

    public void setCoverLabels(List<CoverLabelModel> list) {
        this.coverLabels = list;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setCreateTimeConfig(CreateTimeConfig createTimeConfig) {
        this.createTimeConfig = createTimeConfig;
    }

    public void setCurrCityCollectionName(String str) {
        this.mCurrCityCollectionName = str;
    }

    public void setDate(long j) {
        this.date = j;
    }

    public void setDcdVideoExtra(DCDVideoExtra dCDVideoExtra) {
        this.dcdVideoExtra = dCDVideoExtra;
    }

    public void setDcmInfo(DcmInfo dcmInfo) {
        this.dcmInfo = dcmInfo;
    }

    public void setDeleteWhenLoadMoreOnRecommendPage(boolean z) {
        this.isDeleteWhenLoadMoreOnRecommendPage = z;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDescLanguage(String str) {
        this.descLanguage = str;
    }

    public void setDescendantsModel(DescendantsModel descendantsModel) {
        this.descendantsModel = descendantsModel;
    }

    public void setDiggClicked(int i) {
        this.diggClicked = i;
    }

    public void setDiggSelected(int i) {
        this.diggSelected = i;
    }

    public void setDisableRelationBar(int i) {
        this.disableRelationBar = i;
    }

    public void setDislikeClicked(int i) {
        this.dislikeClicked = i;
    }

    public void setDislikeType(String str) {
        this.dislikeType = str;
    }

    public void setDistance(String str) {
        this.distance = str;
    }

    public void setDistanceType(int i) {
        this.distanceType = i;
    }

    public void setDistributeType(int i) {
        this.distributeType = i;
    }

    public void setDuetCount(long j) {
        this.duetCount = j;
    }

    public void setDuetSetting(int i) {
        this.duetSetting = i;
    }

    public void setEffectDesigner(boolean z) {
        this.isEffectDesigner = z ? 1 : 0;
    }

    public void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public void setEllipsizeTransDesc(CharSequence charSequence) {
        this.ellipsizeTransDesc = charSequence;
    }

    public void setEnableTopView(boolean z) {
        this.enableTopView = z;
    }

    public void setExposeSharer(ExposeSharer exposeSharer) {
        this.exposeSharer = exposeSharer;
    }

    public void setExposureCoverText(String str) {
        this.exposureCoverText = str;
    }

    public void setExposureDetailText(String str) {
        this.exposureDetailText = str;
    }

    public void setExposureStatusForIM(int i) {
        this.exposureStatusForIM = i;
    }

    public void setExposureTextOnCover(String str) {
        this.exposureTextOnCover = str;
    }

    public void setExternalType(int i) {
        this.externalType = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setExtraInfoModel(ExtraInfoModel extraInfoModel) {
        this.extraInfoJSON = extraInfoModel;
    }

    public void setFakeResponse(boolean z) {
        this.isFakeResponse = z;
    }

    public void setFamiliar(boolean z) {
        this.isFamiliar = z;
    }

    public void setFamiliarGroup(int i) {
        this.isFamiliarGroup = i;
    }

    public void setFamiliarGroupStruct(FamiliarGroupStruct familiarGroupStruct) {
        this.familiarGroup = familiarGroupStruct;
    }

    public void setFamiliarRecommendUser(List<User> list) {
        this.familiarRecommendUser = list;
    }

    public void setFansToolBarStruct(FansToolBarStruct fansToolBarStruct) {
        this.fansToolBar = fansToolBarStruct;
    }

    public Aweme setFantasy(boolean z) {
        this.isFantasy = z;
        return this;
    }

    public void setFeedAdForcePlayletExtraInfo(FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo) {
        this.feedAdForcePlayletExtraInfo = feedAdForcePlayletExtraInfo;
    }

    public void setFeedAdPlayletExtraInfo(FeedAdPlayletExtraInfo feedAdPlayletExtraInfo) {
        this.feedAdPlayletExtraInfo = feedAdPlayletExtraInfo;
    }

    public void setFeedCount(long j) {
        this.feedCount = j;
    }

    public void setFeedFetchCount(int i) {
        this.feedFetchCount = i;
    }

    public void setFeedLabelCandidate(LabelCandidate labelCandidate) {
        this.feedLabelCandidate = labelCandidate;
    }

    public void setFeedRelationLabel(RelationLabelNew relationLabelNew) {
        this.feedRelationLabel = relationLabelNew;
    }

    public void setFeedShopCardStruct(FeedShopCardStruct feedShopCardStruct) {
        this.feedShopCardStruct = feedShopCardStruct;
    }

    public void setFeedbackStatus(int i) {
        this.feedbackStatus = i;
    }

    public void setFirstInSpot(boolean z) {
        this.isFirstInSpot = z;
    }

    public void setFirstVideoInSpot(boolean z) {
        this.isFirstVideoInSpot = z;
    }

    public void setFlashMobLabel(FlashMobAwemeLabel flashMobAwemeLabel) {
        this.flashMobLabel = flashMobAwemeLabel;
    }

    public void setFloatingCardInfo(FloatingCardInfo floatingCardInfo) {
        this.floatingCardInfo = floatingCardInfo;
    }

    public void setFolderId(String str) {
        this.folderId = str;
    }

    public void setFollowUpType(Integer num) {
        this.followUpType = num;
    }

    public void setForwardCommentId(String str) {
        this.forwardCommentId = str;
    }

    public void setForwardItem(Aweme aweme) {
        this.forwardItem = aweme;
    }

    public void setForwardItemId(String str) {
        this.forwardItemId = str;
    }

    public void setFriendInteraction(int i) {
        this.friendInteraction = i;
    }

    public Aweme setFromAweme(Aweme aweme) {
        this.fromAweme = aweme;
        return this;
    }

    public void setFromFamiliarCache(int i) {
        this.isFromFamiliarCache = i;
    }

    public void setFromRawChallenge(Challenge challenge) {
        this.fromRawChallenge = challenge;
    }

    public void setGameInfo(GameInfo gameInfo) {
        this.gameInfo = gameInfo;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGuideBtnType(int i) {
        this.guideBtnType = i;
    }

    public void setHangoutClientExtra(HangoutClientExtra hangoutClientExtra) {
        this.hangoutClientExtra = hangoutClientExtra;
    }

    public void setHasDislike(boolean z) {
        this.hasDislike = z;
    }

    public void setHasInsertCreateTime(String str) {
        this.hasInsertCreateTime = str;
    }

    public void setHasPlayFinshed(boolean z) {
        this.hasPlayFinshed = z;
    }

    public void setHasSyncForwardAweme(boolean z) {
        this.hasSyncForwardAweme = z;
    }

    public void setHasVisionSearchEntry(boolean z) {
        this.hasVisionSearchEntry = z;
    }

    public void setHashTag(int i) {
        this.isHashTag = i;
    }

    public void setHaveDashboard(boolean z) {
        this.haveDashboard = z;
    }

    public void setHiddenVideoInfo(String str) {
        this.hiddenVideoInfo = str;
    }

    public Aweme setHiddenVideoInfoClicked(boolean z) {
        this.hiddenVideoInfoClicked = z;
        return this;
    }

    public void setHideMixEntry(boolean z) {
        this.hideMixEntry = z;
    }

    public void setHorizontal(boolean z) {
        this.isHorizontal = z;
    }

    public Aweme setHotListStruct(HotListStruct hotListStruct) {
        this.hotListStruct = hotListStruct;
        return this;
    }

    public void setHotSearchInfo(HotSearchInfo hotSearchInfo) {
        this.hotSearchInfo = hotSearchInfo;
    }

    public Aweme setHotSearchInfoStruct(HotSearchInfoStruct hotSearchInfoStruct) {
        this.hotSearchInfoStruct = hotSearchInfoStruct;
        return this;
    }

    public Aweme setHotSpot(String str) {
        this.hotSpot = str;
        return this;
    }

    public void setHybridLabels(List<AwemeHybridLabelModel> list) {
        this.hybridLabels = list;
    }

    public void setImageCommentId(String str) {
        this.imageCommentId = str;
    }

    public void setImageCommentStruct(ImageCommentStruct imageCommentStruct) {
        this.imageComment = imageCommentStruct;
    }

    public void setImageInfos(List<ImageInfo> list) {
        this.imageInfos = list;
    }

    public void setIncentiveItemType(int i) {
        this.incentiveItemType = i;
    }

    public void setInnerForwardAweme(boolean z) {
        this.isInnerForwardAweme = z;
    }

    public void setInteractStickerStructs(List<InteractStickerStruct> list) {
        this.interactStickerStructs = list;
    }

    public void setIsBargeInPlaylet(String str) {
        this.isBargeInPlaylet = str;
    }

    public void setIsFromDouPlusBubbleGuide(boolean z) {
        this.isFromDouPlusBubbleGuide = z;
    }

    public void setIsFromDouPlusGuideAnimate(boolean z) {
        this.isFromDouPlusGuideAnimate = z;
    }

    public void setIsInteractQuestionnaire(int i) {
        this.isInteractQuestionnaire = i;
    }

    public void setIsPreloadScroll(boolean z) {
        this.isPreloadScroll = z;
    }

    public void setIsTalentAweme(boolean z) {
        this.isTalentAweme = z;
    }

    public void setIsTitleFold(int i) {
        this.isTitleFold = i;
    }

    public void setIsTop(int i) {
        this.isTop = i;
    }

    public void setJsonExtra(String str) {
        this.jsonExtra = str;
    }

    public void setJumpDetailVideoErrorType(boolean z) {
        this.isJumpDetailVideoErrorType = z;
    }

    public void setLabelLarge(UrlModel urlModel) {
        this.labelLarge = urlModel;
    }

    public void setLabelMusicStarterText(String str) {
        this.mLabelMusicStarterText = str;
    }

    public void setLabelOriginAuthorText(String str) {
        this.mLabelOriginAuthorText = str;
    }

    public void setLabelPrivate(UrlModel urlModel) {
        this.labelPrivate = urlModel;
    }

    public void setLabelThumb(UrlModel urlModel) {
        this.labelThumb = urlModel;
    }

    public void setLabelTop(UrlModel urlModel) {
        this.labelTop = urlModel;
    }

    public void setLandingPage(String str) {
        this.landingPage = str;
    }

    public void setLastAwemeInFamiliar(boolean z) {
        this.lastAwemeInFamiliar = z;
    }

    public void setLastInSpot(boolean z) {
        this.isLastInSpot = z;
    }

    public void setLawCriticalCountry(boolean z) {
        this.lawCriticalCountry = z;
    }

    public void setLearningClientExtra(LearningClientExtra learningClientExtra) {
        this.learningClientExtra = learningClientExtra;
    }

    public void setLike(boolean z) {
        this.userDigg = z ? 1 : 0;
    }

    public void setLinkAdData(LinkData linkData) {
        this.linkAdData = linkData;
    }

    public void setLinkMatch(LinkMatch linkMatch) {
        this.linkMatch = linkMatch;
    }

    public void setLiteInfo(AwemeLiteStruct awemeLiteStruct) {
        setLiteInfoV2(awemeLiteStruct);
    }

    public void setLiteInfoV2(AwemeLiteStruct awemeLiteStruct) {
        this.liteInfo = awemeLiteStruct;
    }

    public void setLiveAuthorLabelStyle(int i) {
        this.liveAuthorLabelStyle = i;
    }

    public void setLiveId(long j) {
        this.liveId = j;
    }

    public void setLiveReaSon(String str) {
        this.liveReaSon = str;
    }

    public void setLiveReplay(boolean z) {
        this.isLiveReplay = z;
    }

    public void setLiveType(String str) {
        this.liveType = str;
    }

    public void setLiveWindowShowTime(long j) {
        this.liveWindowShowTime = j;
    }

    public void setLocalExposure(LocalExposureStruct localExposureStruct) {
        this.localExposure = localExposureStruct;
    }

    public void setLongVideoFromGroupId(String str) {
        this.longVideoFromGroupId = str;
    }

    public void setLongVideos(List<LongVideo> list) {
        this.longVideos = list;
    }

    public void setMallLiveResourceInfo(MallLiveResourceInfo mallLiveResourceInfo) {
        this.mallLiveResourceInfo = mallLiveResourceInfo;
    }

    public void setMentionItemStatus(int i) {
        this.mentionItemStatus = i;
    }

    public void setMicroAppInfo(MicroAppInfo microAppInfo) {
        this.microAppInfo = microAppInfo;
    }

    public void setMixInfo(MixStruct mixStruct) {
        this.mixInfo = mixStruct;
    }

    public void setMusic(Music music) {
        this.music = music;
    }

    public void setMusicStarter(UrlModel urlModel) {
        this.musicStarter = urlModel;
    }

    public void setMuteSwitch(int i) {
        this.muteSwitch = i;
    }

    public void setNearbyBizParams(String str) {
        this.nearbyBizParams = str;
    }

    public void setNearbyCardStruct(NearbyCardStruct nearbyCardStruct) {
        this.nearbyCardStruct = nearbyCardStruct;
    }

    public void setNearbyCircleTip(NearbyCircleTipStruct nearbyCircleTipStruct) {
        this.nearbyCircleTip = nearbyCircleTipStruct;
    }

    public void setNearbyCoverComments(List<CommentStruct> list) {
        this.nearbyCoverComments = list;
    }

    public void setNearbyHotLabel(String str) {
        this.nearbyHotLabel = str;
    }

    public void setNearbyInnerClientExtra(NearbyInnerClientExtra nearbyInnerClientExtra) {
        this.nearbyInnerClientExtra = nearbyInnerClientExtra;
    }

    public void setNearbyItemInfo(String str) {
        this.nearbyItemInfo = str;
    }

    public void setNearbyLevel(int i) {
        this.nearbyLevel = i;
    }

    public void setNearbyLifeCardStruct(NearbyLifeCardStruct nearbyLifeCardStruct) {
        this.nearbyLifeCardStruct = nearbyLifeCardStruct;
    }

    public void setNearbyLocalRecommendCard(NearbyLocalRecommendCard nearbyLocalRecommendCard) {
        this.nearbyLocalRecommendCard = nearbyLocalRecommendCard;
    }

    public void setNearbyPeopleEnterInfo(NearbyPeopleEnterInfo nearbyPeopleEnterInfo) {
        this.nearbyPeopleEnterInfo = nearbyPeopleEnterInfo;
    }

    public void setNeedMarkFriend(boolean z) {
        this.needMarkFriend = z;
    }

    public void setNeedVisionSearchEntry(boolean z) {
        this.needVisionSearchEntry = z;
    }

    public void setNewRelationLabel(List<RelationLabelNew> list) {
        this.mNewRelationLabel = list;
    }

    public void setNewSourceId(String str) {
        this.newSourceId = str;
    }

    public void setNewSourceType(String str) {
        this.newSourceType = str;
    }

    public void setNextCityCollectionName(String str) {
        this.mNextCityCollectionName = str;
    }

    public void setNicknamePosition(List<Position> list) {
        this.nicknamePosition = list;
    }

    public void setNoneNearbyToast(String str) {
        this.noneNearbyToast = str;
    }

    public void setOfflineCacheFromDisk(boolean z) {
        this.offlineCacheFromDisk = z;
    }

    public void setOfflineCacheTime(long j) {
        this.offlineCacheTime = j;
    }

    public void setOfflineType(int i) {
        this.offlineType = i;
    }

    public void setOgcAweme(boolean z) {
        this.isOgcAweme = z;
    }

    public void setOnTimeVideo(boolean z) {
        this.isChimeVideo = z;
    }

    public void setOptOcrLocation(boolean z) {
        this.shouldCacheOcrLocation = z;
    }

    public void setOriginAuthor(UrlModel urlModel) {
        this.originAuthor = urlModel;
    }

    public void setOriginCommentIds(List<String> list) {
        this.originCommentIds = list;
    }

    public void setOriginTextDesc(String str) {
        this.originTextDesc = str;
    }

    public void setOriginTextExtra(List<TextExtraStruct> list) {
        this.originTextExtra = list;
    }

    public void setOriginalPos(int i) {
        this.originalPos = i;
    }

    public void setOutBlock(boolean z) {
        this.outBlock = z;
    }

    public void setParentHotSpot(String str) {
        this.parentHotSpot = str;
    }

    public void setPgcShow(boolean z) {
        this.isPgcShow = z;
    }

    public void setPlaySlideMethod(String str) {
        this.playSlideMethod = str;
    }

    public void setPlayletFromGroupId(String str) {
        this.playletFromGroupId = str;
    }

    public void setPlayletSourceExtraMob(Map<String, String> map) {
        this.playletSourceExtraMob = map;
    }

    public void setPlayletTotalEpisode(long j) {
        this.playletTotalEpisode = j;
    }

    public void setPoiAnchorDataWrapper(PoiAnchorDataWrapper poiAnchorDataWrapper) {
        this.poiAnchorDataWrapper = poiAnchorDataWrapper;
    }

    public void setPoiBizStruct(PoiBizStruct poiBizStruct) {
        this.poiBizStruct = poiBizStruct;
    }

    public void setPoiMallCardStruct(PoiMallCardStruct poiMallCardStruct) {
        this.poiMallCardStruct = poiMallCardStruct;
    }

    public void setPoiOpCardStruct(PoiOpCardStruct poiOpCardStruct) {
        this.poiOpCardStruct = poiOpCardStruct;
    }

    public void setPoiOpenDetailParams(Map<String, Object> map) {
        this.poiOpenDetailParams = map;
    }

    public void setPoiStruct(PoiStruct poiStruct) {
        this.poiAnchorStruct = poiStruct;
    }

    public void setPosition(List<Position> list) {
        this.position = list;
    }

    public void setPreload(Preload preload) {
        this.preload = preload;
    }

    public void setPreserveData(IHunterPreserveData iHunterPreserveData) {
        this.preserveData = iHunterPreserveData;
    }

    public void setPreventDownload(boolean z) {
        this.preventDownload = z;
    }

    public void setProfileSecUid(String str) {
        this.profileSecUid = str;
    }

    public void setProfileUid(String str) {
        this.profileUid = str;
    }

    public void setPromotePublishType(String str) {
        this.promotePublishType = str;
    }

    public void setPromotionData(String str) {
        this.promotionData = str;
    }

    public void setPromotionOtherInfo(PromotionOtherInfo promotionOtherInfo) {
        this.promotionOtherInfo = promotionOtherInfo;
    }

    public void setPullType(int i) {
        this.pullType = i;
    }

    public void setQuestionnaireState(int i) {
        this.questionnaireState = i;
    }

    public void setRate(int i) {
        this.rate = i;
    }

    public void setRateScore(String str) {
        this.rateScore = str;
    }

    public void setReactFrom(String str) {
        this.reactFrom = str;
    }

    public void setReactOrigin(String str) {
        this.reactOrigin = str;
    }

    public void setReactSetting(int i) {
        this.reactSetting = i;
    }

    public void setReactView(String str) {
        this.reactView = str;
    }

    public void setRecentCollect(boolean z) {
        this.isRecentCollect = z;
    }

    public void setRecommendCardType(int i) {
        this.recommendCardType = i;
    }

    public void setRecommendCollectStruct(RecommendCollectStruct recommendCollectStruct) {
        this.recommendCollectStruct = recommendCollectStruct;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public void setRelationRecommendInfo(AwemeRelationRecommendModel awemeRelationRecommendModel) {
        this.relationRecommendInfo = awemeRelationRecommendModel;
    }

    public void setRelieve(boolean z) {
        this.isRelieve = z;
    }

    public void setReplayData(String str) {
        this.replayData = str;
    }

    public void setReportAction(boolean z) {
        this.reportAction = z;
    }

    public void setRepostFromGroupId(String str) {
        this.repostFromGroupId = str;
    }

    public void setRepostFromUserId(String str) {
        this.repostFromUserId = str;
    }

    public void setRepostGroupId(String str) {
        this.repostGroupId = str;
    }

    public void setRepostUserId(String str) {
        this.repostUserId = str;
    }

    public void setReversionForwardAweme(boolean z) {
        this.isReversionForwardAweme = z;
    }

    public void setRoom(RoomStruct roomStruct) {
        this.room = roomStruct;
    }

    public void setRoomFeedCellStruct(RoomFeedCellStruct roomFeedCellStruct) {
        this.mRoomFeedCellStruct = roomFeedCellStruct;
    }

    public void setRouterToDetailFromAnchorCard(boolean z) {
        this.routerToDetailFromAnchorCard = z;
    }

    public void setScenario(int i) {
        this.scenario = i;
    }

    public void setSearchData(SearchData searchData) {
        this.mSearchData = searchData;
    }

    public void setSearchExtraStruct(SearchExtraStruct searchExtraStruct) {
        this.searchExtraStruct = searchExtraStruct;
    }

    public void setSearchFeedType(String str) {
        this.searchFeedType = str;
    }

    public void setSearchLogData(SearchMergedLogData searchMergedLogData) {
        this.searchMergedLogData = searchMergedLogData;
    }

    public void setSearchPosition(int i) {
        this.searchPosition = i;
    }

    public void setSearchRecalled(boolean z) {
        this.searchRecalled = z;
    }

    public void setSearchVideoPhData(SearchVideoPhData searchVideoPhData) {
        this.searchVideoPhData = searchVideoPhData;
    }

    public void setSegmentJump(SegmentJump segmentJump) {
        this.segmentJump = segmentJump;
    }

    public Aweme setSeriesPaidInfo(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        this.seriesPaidInfo = seriesItemPaidInfoStruct;
        return this;
    }

    public void setSeriesShowFailReasonCategories(int i) {
        this.seriesShowFailReasonCategories = i;
    }

    public void setSeriesShowFailReasonDetail(int i) {
        this.seriesShowFailReasonDetail = i;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setShareUniqueId(String str) {
        this.shareUniqueId = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setShareUserId(String str) {
        this.shareUserId = str;
    }

    public void setShareUserNickName(String str) {
        this.shareUserNickName = str;
    }

    public void setShouldOpenAdReport(boolean z) {
        this.shouldOpenAdReport = z;
    }

    public void setShouldStopAweme(boolean z) {
        this.shouldStopAweme = z;
    }

    public void setShowCommonAnchorType(int i) {
        this.showCommonAnchorType = i;
    }

    public void setSimplePoiInfoStruct(SimplePoiInfoStruct simplePoiInfoStruct) {
        this.simplePoiInfoStruct = simplePoiInfoStruct;
    }

    public void setSkiiFirst(int i) {
        this.skiiFirst = i;
    }

    public void setSlideMethod(String str) {
        this.slideMethod = str;
    }

    public void setSlotId(String str) {
        this.slotId = str;
    }

    public void setSortInfo(SortInfo sortInfo) {
        this.sortInfo = sortInfo;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setSourceForTrack(int i) {
        this.sourceForTrack = i;
    }

    public void setSpecialSticker(SpecialSticker specialSticker) {
        this.specialSticker = specialSticker;
    }

    public void setSpotAid(String str) {
        this.spotAid = str;
    }

    public void setSpotDiscussList(List<Comment> list) {
        this.spotDiscussList = list;
    }

    public void setSpotIntervenedItemInfo(IntervenedItemInfo intervenedItemInfo) {
        this.spotIntervenedItemInfo = intervenedItemInfo;
    }

    public Aweme setSpotType(int i) {
        this.spotType = i;
        return this;
    }

    public void setStandardAnchorType(int i) {
        this.standardAnchorType = i;
    }

    public void setStarAtlasInfo(AwemeStarAtlas awemeStarAtlas) {
        this.starAtlasInfo = awemeStarAtlas;
    }

    public void setStarAtlasOrderId(long j) {
        this.starAtlasOrderId = j;
    }

    public void setStarRecommendTag(String str) {
        this.starRecommendTag = str;
    }

    public void setStatistics(AwemeStatistics awemeStatistics) {
        this.statistics = awemeStatistics;
    }

    public void setStatus(AwemeStatus awemeStatus) {
        this.status = awemeStatus;
    }

    public void setStickerEntranceInfo(NewFaceStickerBean newFaceStickerBean) {
        this.stickerEntranceInfo = newFaceStickerBean;
    }

    public void setStickerIDs(String str) {
        this.stickerIDs = str;
    }

    public void setStory(boolean z) {
        this.isStory = z ? 1 : 0;
    }

    public void setStoryGroup(StoryGroupStruct storyGroupStruct) {
        this.storyGroup = storyGroupStruct;
    }

    public void setStoryTtl(int i) {
        this.storyTtl = i;
    }

    public void setStoryTtlLabel(String str) {
        this.storyTtlLabel = str;
    }

    public void setStoryWrappedAwemeId(String str) {
        this.storyWrappedAwemeId = str;
    }

    public void setStreamUrlModel(StreamUrlModel streamUrlModel) {
        this.streamUrlModel = streamUrlModel;
    }

    public void setSuggestWords(SuggestWords suggestWords) {
        this.suggestWords = suggestWords;
    }

    public void setTabId(String str) {
        this.mTabId = str;
    }

    public void setTakeDownDesc(String str) {
        this.takeDownDesc = str;
    }

    public void setTakeDownReason(int i) {
        this.takeDownReason = i;
    }

    public void setTeenAnchorInfo(TeenAnchorInfo teenAnchorInfo) {
        this.teenAnchorInfo = teenAnchorInfo;
    }

    public void setTextExtra(List<TextExtraStruct> list) {
        this.textExtra = list;
    }

    public void setTextTopLabels(List<AwemeTextLabelModel> list) {
        this.textTopLabels = list;
    }

    public void setTextVideoLabels(List<AwemeTextLabelModel> list) {
        this.textVideoLabels = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTransDesc(CharSequence charSequence) {
        this.transDesc = charSequence;
    }

    public void setTransDescLines(int i) {
        this.transDescLines = i;
    }

    public void setTtsVoiceIDs(List<String> list) {
        this.ttsIdList = list;
    }

    public void setTtsVoiceRefIDs(List<String> list) {
        this.refTtsIdList = list;
    }

    public void setUniqidPosition(List<Position> list) {
        this.uniqidPosition = list;
    }

    public void setUploadMiscInfoStructStr(String str) {
        this.uploadMiscInfoStructStr = str;
    }

    public void setUserDigg(int i) {
        this.userDigg = i;
    }

    public void setUserProfileInitInfo(UserProfileInitInfo userProfileInitInfo) {
        this.userProfileInitInfo = userProfileInitInfo;
    }

    public void setVSEpisodeStruct(VSEpisodeStruct vSEpisodeStruct) {
        this.episodeStruct = vSEpisodeStruct;
    }

    public void setVcVoiceIDs(List<String> list) {
        this.voiceModifyIdList = list;
    }

    public void setVcVoiceRefIDs(List<String> list) {
        this.refVoiceModifyIdList = list;
    }

    public void setVideoAbstract(VideoAbstract videoAbstract) {
        this.videoAbstract = videoAbstract;
    }

    public void setVideoControl(VideoControl videoControl) {
        this.videoControl = videoControl;
    }

    public void setVideoFeedTag(String str) {
        this.videoFeedTag = str;
    }

    public void setVideoFullText(VideoFullText videoFullText) {
        this.videoFullText = videoFullText;
    }

    public void setVideoGameDataChannelConfig(VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct) {
        this.videoGameDataChannelConfig = videoGameDataChannelConfigStruct;
    }

    public void setVideoLabels(List<AwemeLabelModel> list) {
        this.videoLabels = list;
    }

    public void setVideoMaskInfo(VideoMaskInfo videoMaskInfo) {
        this.videoMaskInfo = videoMaskInfo;
    }

    public void setVideoReplyStruct(VideoReplyStruct videoReplyStruct) {
        this.videoReplyStruct = videoReplyStruct;
    }

    public void setVideoSource(String str) {
        this.mVideoSource = str;
    }

    public void setVisionSearch(VisionSearch visionSearch) {
        this.visionSearch = visionSearch;
    }

    public void setXiGuaTask(XiGuaTaskStruct xiGuaTaskStruct) {
        this.xiGuaTask = xiGuaTaskStruct;
    }

    public void removeOtherParam(String str) {
        Map<String, Object> map = this.otherParams;
        if (map != null) {
            map.remove(str);
        }
    }

    public void setItemShare(int i) {
        this.itemShare = Integer.valueOf(i);
    }

    public void setKaraoke(boolean z) {
        this.isKaraoke = Boolean.valueOf(z);
    }

    public void update(Aweme aweme) {
        update(aweme, true);
    }

    public static Aweme newDateSection(long j) {
        Aweme aweme = new Aweme();
        aweme.setAid("");
        aweme.setDate(j);
        return aweme;
    }

    public void setAid(String str) {
        this.aid = str;
        Video video = getVideo();
        if (InterfaceC156900c8.LIZ && video != null) {
            video.setSourceId(str);
        }
    }

    public void setDownloadIgnoreVisibility(boolean z) {
        VideoControl videoControl = this.videoControl;
        if (videoControl != null) {
            videoControl.downloadIgnoreVisibility = Boolean.valueOf(z);
        }
    }

    public void setDuetIgnoreVisibility(boolean z) {
        VideoControl videoControl = this.videoControl;
        if (videoControl != null) {
            videoControl.duetIgnoreVisibility = Boolean.valueOf(z);
        }
    }

    public void setEllipsizeDesc(CharSequence charSequence) {
        if (charSequence == null) {
            this.ellipsizeDesc = null;
        } else {
            this.ellipsizeDesc = new WeakReference<>(charSequence);
        }
    }

    public void setLiveRoom(IRoom iRoom) {
        this.liveRoom = iRoom;
        RoomFeedCellStruct roomFeedCellStruct = this.mRoomFeedCellStruct;
        if (roomFeedCellStruct != null) {
            roomFeedCellStruct.rawRoom = iRoom;
        }
    }

    public void setMusicEditStatus(int i) {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return;
        }
        awemeStatus.setMusicEditStatus(i);
    }

    public void setProcessedDesc(CharSequence charSequence) {
        if (this.ellipsizeDesc == null) {
            this.processedDesc = null;
        } else {
            this.processedDesc = new WeakReference<>(charSequence);
        }
    }

    public void setShareIgnoreVisibility(boolean z) {
        VideoControl videoControl = this.videoControl;
        if (videoControl != null) {
            videoControl.shareIgnoreVisibility = Boolean.valueOf(z);
        }
    }

    public void setVideoMuteStatus(VideoMuteStruct videoMuteStruct) {
        AwemeStatus awemeStatus = this.status;
        if (awemeStatus == null) {
            return;
        }
        awemeStatus.setVideoMuteStatus(videoMuteStruct);
    }

    private boolean isDynamicClip(ImageUrlStruct imageUrlStruct) {
        int i = imageUrlStruct.clipType;
        if ((i == 1 || i == 3 || i == 4 || i == 5) && imageUrlStruct.video == null) {
            return true;
        }
        return false;
    }

    public <T> T getAndRemoveOtherParam(String str) {
        Map<String, Object> map = this.otherParams;
        if (map == null) {
            return null;
        }
        try {
            return (T) map.remove(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe3", "gandremotpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public <T> T getOtherParam(String str) {
        Map<String, Object> map = this.otherParams;
        if (map == null) {
            return null;
        }
        try {
            return (T) map.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe3", "gotpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public void setMoreChapterList(List<ChapterInfo> list) {
        RecommendChapterInfo recommendChapterInfo = this.recommendChapterInfo;
        if (recommendChapterInfo != null && recommendChapterInfo.chapterRecommendType == 1 && recommendChapterInfo.chapterRecommendSource == 2) {
            recommendChapterInfo.recommendChapterList = list;
        } else {
            this.chapterList = list;
        }
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        Aweme aweme;
        this.requestId = str;
        if (isForwardAweme() && (aweme = this.forwardItem) != null) {
            aweme.setRequestId(str);
        }
        User user = this.author;
        if (user != null) {
            user.setRequestId(str);
        }
    }

    public void setVideo(Video video) {
        this.video = video;
        if (InterfaceC156900c8.LIZ && video != null && !TextUtils.isEmpty(getAid())) {
            video.setSourceId(getAid());
        }
    }

    public void setVr(boolean z) {
        this.isVr = z;
        Video video = this.video;
        if (video != null) {
            setVr(video.getPlayAddrH264(), z);
            setVr(this.video.getPlayAddrH265(), z);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Aweme)) {
            return false;
        }
        Aweme aweme = (Aweme) obj;
        if (TextUtils.equals(this.aid, aweme.aid) && this.userDigg == aweme.userDigg && C709902j8.LIZ(this.status, aweme.status) && C709902j8.LIZ(this.statistics, aweme.statistics)) {
            return true;
        }
        return false;
    }

    public void updateSameAweme(Aweme aweme) {
        if (aweme != null) {
            String str = aweme.aid;
            String s2 = this.aid;
            Intrinsics.checkNotNullParameter(s2, "s2");
            if ((C404380Fmb.LIZJ(str) && C404380Fmb.LIZJ(s2)) || (str != null && Intrinsics.areEqual(str, s2))) {
                update(aweme);
            }
        }
    }

    private void checkCommonAnchor(Aweme aweme) {
        if (FeedCommonAnchorNullUpdateEnable.LIZ()) {
            try {
                if (this.commonAnchor != null && aweme.commonAnchor == null) {
                    throw new RuntimeException("commonAnchor is null,old groupId= " + this.groupId + "new group = " + aweme.groupId + this.commonAnchor);
                }
                if (this.anchorInfo != null && aweme.anchorInfo == null) {
                    throw new RuntimeException("anchor is null,old groupId= " + this.groupId + "new group = " + aweme.groupId + this.anchorInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "checkCommonAnchor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private PoiStruct doGetPoiStruct(AnchorInfo anchorInfo) {
        if (anchorInfo != null && anchorInfo.getType() != null && anchorInfo.getType().intValue() == 2 && !TextUtils.isEmpty(anchorInfo.getExtra())) {
            try {
                PoiStruct poiStruct = (PoiStruct) C09E0.LIZ().fromJson(anchorInfo.getExtra(), PoiStruct.class);
                this.poiAnchorStruct = poiStruct;
                return poiStruct;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe3", "doGetPoiStruct", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public void setNewLiveRoomData(NewLiveRoomStruct newLiveRoomStruct) {
        IRoom iRoom;
        LiveModelUtil.INSTANCE.getClass();
        LiveRoomStruct liveRoomStructRoomStructConstructor = null;
        if (newLiveRoomStruct != null) {
            try {
                iRoom = (IRoom) C09E0.LIZ().fromJson(C09E0.LIZ().toJson(newLiveRoomStruct), IRoom.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.liv86", "tra2livrostr5tro", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iRoom = null;
        }
        this.liveRoom = iRoom;
        this.newLiveRoomData = newLiveRoomStruct;
        if (newLiveRoomStruct != null) {
            liveRoomStructRoomStructConstructor = newLiveRoomStruct.roomStructConstructor();
        }
        this.liveRoomStruct = liveRoomStructRoomStructConstructor;
        RoomFeedCellStruct roomFeedCellStruct = this.mRoomFeedCellStruct;
        if (roomFeedCellStruct != null) {
            roomFeedCellStruct.rawRoom = this.liveRoom;
            roomFeedCellStruct.room = liveRoomStructRoomStructConstructor;
        }
    }

    public void setNewLiveRoomDataStr(String str) {
        IRoom iRoom;
        RoomFeedCellStruct roomFeedCellStruct;
        LiveModelUtil.INSTANCE.getClass();
        if (str != null) {
            try {
                iRoom = (IRoom) C09E0.LIZ().fromJson(str, IRoom.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.liv86", "tra2str2tro", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iRoom = null;
        }
        this.liveRoom = iRoom;
        LiveModelUtil.INSTANCE.getClass();
        this.newLiveRoomData = LiveModelUtil.LIZJ(iRoom);
        this.liveRoomStruct = LiveModelUtil.LIZIZ(this.liveRoom);
        if (!TextUtils.isEmpty(str) && (roomFeedCellStruct = this.mRoomFeedCellStruct) != null) {
            roomFeedCellStruct.rawRoom = this.liveRoom;
            roomFeedCellStruct.room = this.liveRoomStruct;
        }
    }

    private void updatePoiBizStruct(Aweme aweme) {
        ImageInsCreationInfo imageInsCreationInfo;
        if (aweme.poiBizStruct == null) {
            return;
        }
        if (this.poiBizStruct == null) {
            this.poiBizStruct = new PoiBizStruct();
        }
        if (aweme.poiBizStruct.getPoiServiceButtonStruct() != null) {
            this.poiBizStruct.setPoiServiceButtonStruct(aweme.poiBizStruct.getPoiServiceButtonStruct());
        }
        if (aweme.poiBizStruct.getPoiSpuStruct() != null) {
            this.poiBizStruct.setPoiSpuStruct(aweme.poiBizStruct.getPoiSpuStruct());
        }
        if (aweme.poiBizStruct.getPoiLynxStruct() != null) {
            this.poiBizStruct.setPoiLynxStruct(aweme.poiBizStruct.getPoiLynxStruct());
        }
        if (aweme.poiBizStruct.getPoiBubbleInItemDetail() != null) {
            this.poiBizStruct.setPoiBubbleInItemDetail(aweme.poiBizStruct.getPoiBubbleInItemDetail());
        }
        if (aweme.poiBizStruct.getNearbyTradingDecisionInfo() != null) {
            this.poiBizStruct.setNearbyTradingDecisionInfo(aweme.poiBizStruct.getNearbyTradingDecisionInfo());
        }
        if (aweme.poiBizStruct.getNearbyPoiMapStruct() != null) {
            this.poiBizStruct.setNearbyPoiMapStruct(aweme.poiBizStruct.getNearbyPoiMapStruct());
        }
        if (aweme.poiBizStruct.getNearbyHotRankInfo() != null) {
            this.poiBizStruct.setNearbyHotRankInfo(aweme.poiBizStruct.getNearbyHotRankInfo());
        }
        if (!aweme.poiBizStruct.isEmpty()) {
            this.poiBizStruct.setPoiAwemeTagRateCardStruct(aweme.poiBizStruct.getPoiAwemeTagRateCardStruct());
        }
        if (aweme.poiBizStruct.getKeyuserFeedGuide() != null) {
            this.poiBizStruct.setKeyuserFeedGuide(aweme.poiBizStruct.getKeyuserFeedGuide());
        }
        int i = aweme.friendInteraction;
        if (i != 0) {
            this.friendInteraction = i;
        }
        if (((Boolean) AwemeUpdateImageInsCreationExp.LIZ.getValue()).booleanValue() && (imageInsCreationInfo = aweme.imageInsCreationInfo) != null) {
            this.imageInsCreationInfo = imageInsCreationInfo;
        }
    }

    public void updateImages(Aweme aweme) {
        List<InteractStickerStruct> list;
        this.imgBitrate = aweme.imgBitrate;
        List<ImageUrlStruct> list2 = aweme.images;
        if (list2 != null && list2.size() > 0) {
            List<ImageUrlStruct> list3 = this.images;
            if (list3 != null && list3.size() != 0 && this.images.size() == list2.size()) {
                for (int i = 0; i < list2.size(); i++) {
                    try {
                        ImageUrlStruct imageUrlStruct = list2.get(i);
                        String str = this.images.get(i).imageStickerId;
                        if (str != null && !str.isEmpty() && imageUrlStruct.imageStickerId == null) {
                            imageUrlStruct.imageStickerId = str;
                        }
                        List<InteractStickerStruct> list4 = this.images.get(i).interactionStickers;
                        if (list4 != null && !list4.isEmpty() && ((list = imageUrlStruct.interactionStickers) == null || list.isEmpty())) {
                            imageUrlStruct.interactionStickers = list4;
                        }
                        imageUrlStruct.isNewTextMode = this.images.get(i).isNewTextMode;
                        if (!isDynamicClip(imageUrlStruct)) {
                            this.images.set(i, imageUrlStruct);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe3", "uima", "java/lang/Throwable", ProfileManager.VERSION);
                        this.images = list2;
                        return;
                    }
                }
                return;
            }
            this.images = list2;
        }
    }

    private void setVr(VideoUrlModel videoUrlModel, boolean z) {
        if (videoUrlModel != null) {
            videoUrlModel.setVr(z);
        }
    }

    public void appendMobParam(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (this.mMobParams == null) {
                this.mMobParams = new HashMap<>();
            }
            this.mMobParams.put(str, str2);
        }
    }

    public void putOtherParams(String str, Object obj) {
        if (this.otherParams == null) {
            this.otherParams = new ConcurrentHashMap();
        }
        this.otherParams.put(str, obj);
    }
}
