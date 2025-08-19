package kotlin.jvm.internal;

import X.C09H3;
import X.C0CX8;
import X.C1032810csG;
import X.C1033340ct7;
import X.C1034750cvO;
import X.C1034760cvP;
import X.C1034770cvQ;
import X.C1034790cvS;
import X.C1034800cvT;
import X.C1034810cvU;
import X.C1036270cxq;
import X.C1036900cyr;
import X.C1040070d3y;
import X.C1040240d4F;
import X.C1041280d5v;
import X.C1041290d5w;
import X.C1043490d9U;
import X.C1044640dBL;
import X.C1046980dF7;
import X.C1046990dF8;
import X.C1047000dF9;
import X.C1047010dFA;
import X.C1047910dGc;
import X.C1048270dHC;
import X.C1049860dJl;
import X.C1050770dLE;
import X.C1051530dMS;
import X.C1052420dNt;
import X.C1052440dNv;
import X.C1052850dOa;
import X.C1053990dQQ;
import X.C1055370dSe;
import X.C1058100dX3;
import X.C1059240dYt;
import X.C1059470dZG;
import X.C1061630dck;
import X.C1064340dh7;
import X.C1064620dhZ;
import X.C1064660dhd;
import X.C1066930dlI;
import X.C1067820dmj;
import X.C1068910doU;
import X.C1069920dq7;
import X.C1070130dqS;
import X.C1070410dqu;
import X.C1079590e5i;
import X.C1079630e5m;
import X.C1079660e5p;
import X.C1081040e83;
import X.C1081390e8c;
import X.C1082540eAT;
import X.C1083890eCe;
import X.C1084680eDv;
import X.C1084690eDw;
import X.C1084700eDx;
import X.C1084720eDz;
import X.C1084760eE3;
import X.C1084790eE6;
import X.C1084820eE9;
import X.C1084860eED;
import X.C1084880eEF;
import X.C1085110eEc;
import X.C1085130eEe;
import X.C1085150eEg;
import X.C1085220eEn;
import X.C1085240eEp;
import X.C1085370eF2;
import X.C1085740eFd;
import X.C1085870eFq;
import X.C1085890eFs;
import X.C1085940eFx;
import X.C1086070eGA;
import X.C1086110eGE;
import X.C1086140eGH;
import X.C1086710eHC;
import X.C1086940eHZ;
import X.C1087110eHq;
import X.C1087120eHr;
import X.C1087130eHs;
import X.C1087140eHt;
import X.C1087150eHu;
import X.C1087160eHv;
import X.C1087280eI7;
import X.C1087310eIA;
import X.C1087370eIG;
import X.C1087380eIH;
import X.C1087440eIN;
import X.C1087460eIP;
import X.C1087760eIt;
import X.C1087790eIw;
import X.C1087840eJ1;
import X.C1087930eJA;
import X.C1087950eJC;
import X.C1088020eJJ;
import X.C1088430eJy;
import X.C1088470eK2;
import X.C1088480eK3;
import X.C1088490eK4;
import X.C1088530eK8;
import X.C1088640eKJ;
import X.C1089980eMT;
import X.C1090340eN3;
import X.C1090590eNS;
import X.C1091130eOK;
import X.C1091200eOR;
import X.C1091340eOf;
import X.C1091350eOg;
import X.C1091360eOh;
import X.C1091760ePL;
import X.C1092970eRI;
import X.C1093170eRc;
import X.C1094290eTQ;
import X.C1123400fEN;
import X.C1214030haY;
import X.C1338390kp8;
import X.C1341280ktn;
import X.C1384690m1o;
import X.C19448610wD;
import X.C19452010wl;
import X.C19L0;
import X.C1BKR;
import X.C215293197g;
import X.C21565019Kz;
import X.C21615119bm;
import X.C2241911CiA;
import X.C23593096e;
import X.C405910Fp4;
import X.C407150Fr4;
import X.C564380Ly5;
import X.C907803Zx;
import X.C964050b5M;
import X.InterfaceC1034840cvX;
import X.InterfaceC1065270dic;
import X.InterfaceC1073100dvF;
import X.InterfaceC1671390tUE;
import X.InterfaceC2137908Ja;
import X.InterfaceC860803Hv;
import X.InterpolatorC836940Wld;
import Y.AComparatorS77S0000000_24;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_impl.service.commentlynx.FeedGamePromoteCommentModule;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.reply.CommentTrackNodeForSearch;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.reply.CustomTrackNode;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.creation.IPhotosCreationBarFactory;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.ab.PhotoFlowDisableAnchorTypeConfig;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.ContainerSizeCalculator;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwPositionConfig;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelWeChatFriendConfigSettings;
import com.ss.android.ugc.aweme.cmtmanager.ab.CmtManagerSelectConfig;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.experiment.CommentFoldText;
import com.ss.android.ugc.aweme.comment.experiment.CommentFoldTipsSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyEarlyRequestConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyTouchPreloadExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentScreenshotSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentSinglePushGuideExperiment;
import com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyExperiment;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLoginGuideSettings;
import com.ss.android.ugc.aweme.comment.experiment.ScreenshotGuideConfig;
import com.ss.android.ugc.aweme.comment.lottery.LotteryApi;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidget;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ABSDKSettingHelper;
import com.ss.android.ugc.aweme.commerce.sdk.feed.followstore.FollowStoreVideosApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.video.CommerceInnerVideoApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.ConvertGrassCenter;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net.ECVideoMallApi;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl.MarkAnchorServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.net.ICommentListApi;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareEventDataService;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.service.ECShareExperimentService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.ab.AdFeedMaskDisableExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerConditionSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBottomInstallInfoSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchInnerXiGuaVideoShowListenAweme;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCardCommentOptimize;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.discover.api.SearchTextCopyApi;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.EcomSearchDocDuplicateEmoval;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.EcomSearchDocDuplicateEmovalConfig;
import com.ss.android.ugc.aweme.dsp.settings.MiniLunaShareUrlSettings;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelHeightSetting;
import com.ss.android.ugc.aweme.experiment.CommentAddGroupOptExp;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.experiment.CommentImagePublishAwemeConfig;
import com.ss.android.ugc.aweme.experiment.CommentLongPressItemBlackListSettings;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageDragGuideSetting;
import com.ss.android.ugc.aweme.experiment.CommentOptSettingsForTitleHeight;
import com.ss.android.ugc.aweme.experiment.CommentPreviewEditSettings;
import com.ss.android.ugc.aweme.experiment.CommentReplyAnimationConfig;
import com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.CommentServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.comment.OfflineCommentKeva;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService;
import com.ss.android.ugc.aweme.feed.llm.assist.RecommendAssistantService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPBlurBackgroundExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPNewStyleHeightConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelModuleConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelPhotoSearchOrderAB;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.MusicCardLPPSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPInteractiveSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionReverseConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigBaseRepo;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeLongPressPanelEntranceExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.ButtonRequestAPI;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressForPicCommentInner;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressForPicCommentOuter;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchPureModeEntranceExpForImg;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchLongPressForPicComment;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosOptByReviewAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupEnableEnterFromListSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedFastChatPermanentExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedInteractionEmojiBarSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedLightInteractionExp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeAddWeChatFriendsContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.utils.UgSharePanelSettings;
import com.ss.android.ugc.aweme.im.security.privicy.IMSendMessageLinkService;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSharePanelEnableBigEmoji;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSmallEmojiRecentUseOpt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalSettings;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelV2EnableSceneSetting;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ab.JxSharePanelQrExp;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.RecommendFriendFunction;
import com.ss.android.ugc.aweme.im.share.group.api.ShareCreateGroupApi;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsPresenter;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.waterfall.exp.StoryFeedClickableNameSettings;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusEcpService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationSetting;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.SearchResultDisableVideoPreload;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppShareToDailyChannel;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager;
import com.ss.android.ugc.aweme.search.videoabstract.AutoOpenAbstractUseNewParam;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.share.AwemeACLStruct;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.view.delegate.CmtFastReplyOptDelegate;
import com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionStableHelper;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.api.ImageFilterAnchorApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FastReplyComment;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.VisionSearchFlowDetailBlackSceneExp;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class AFLambdaS322S0000000_24 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(642);
    public final int $t;

    public static AFLambdaS322S0000000_24 get$arr$(int i) {
        AFLambdaS322S0000000_24 aFLambdaS322S0000000_24 = (AFLambdaS322S0000000_24) arr$.get(i);
        if (aFLambdaS322S0000000_24 != null) {
            return aFLambdaS322S0000000_24;
        }
        arr$.compareAndSet(i, null, new AFLambdaS322S0000000_24(i));
        return (AFLambdaS322S0000000_24) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this);
            case 512:
                return invoke$512(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this);
            case 515:
                return invoke$515(this);
            case 516:
                return invoke$516(this);
            case 517:
                return invoke$517(this);
            case 518:
                return invoke$518(this);
            case 519:
                return invoke$519(this);
            case 520:
                return invoke$520(this);
            case 521:
                return invoke$521(this);
            case 522:
                return invoke$522(this);
            case 523:
                return invoke$523(this);
            case 524:
                return invoke$524(this);
            case 525:
                return invoke$525(this);
            case 526:
                return invoke$526(this);
            case 527:
                return invoke$527(this);
            case 528:
                return invoke$528(this);
            case 529:
                return invoke$529(this);
            case 530:
                return invoke$530(this);
            case 531:
                return invoke$531(this);
            case 532:
                return invoke$532(this);
            case 533:
                return invoke$533(this);
            case 534:
                return invoke$534(this);
            case 535:
                return invoke$535(this);
            case 536:
                return invoke$536(this);
            case 537:
                return invoke$537(this);
            case 538:
                return invoke$538(this);
            case 539:
                return invoke$539(this);
            case 540:
                return invoke$540(this);
            case 541:
                return invoke$541(this);
            case 542:
                return invoke$542(this);
            case 543:
                return invoke$543(this);
            case 544:
                return invoke$544(this);
            case 545:
                return invoke$545(this);
            case 546:
                return invoke$546(this);
            case 547:
                return invoke$547(this);
            case 548:
                return invoke$548(this);
            case 549:
                return invoke$549(this);
            case 550:
                return invoke$550(this);
            case 551:
                return invoke$551(this);
            case 552:
                return invoke$552(this);
            case 553:
                return invoke$553(this);
            case 554:
                return invoke$554(this);
            case 555:
                return invoke$555(this);
            case 556:
                return invoke$556(this);
            case 557:
                return invoke$557(this);
            case 558:
                return invoke$558(this);
            case 559:
                return invoke$559(this);
            case 560:
                return invoke$560(this);
            case 561:
                return invoke$561(this);
            case 562:
                return invoke$562(this);
            case 563:
                return invoke$563(this);
            case 564:
                return invoke$564(this);
            case 565:
                return invoke$565(this);
            case 566:
                return invoke$566(this);
            case 567:
                return invoke$567(this);
            case 568:
                return invoke$568(this);
            case 569:
                return invoke$569(this);
            case 570:
                return invoke$570(this);
            case 571:
                return invoke$571(this);
            case 572:
                return invoke$572(this);
            case 573:
                return invoke$573(this);
            case 574:
                return invoke$574(this);
            case 575:
                return invoke$575(this);
            case 576:
                return invoke$576(this);
            case 577:
                return invoke$577(this);
            case 578:
                return invoke$578(this);
            case 579:
                return invoke$579(this);
            case 580:
                return invoke$580(this);
            case 581:
                return invoke$581(this);
            case 582:
                return invoke$582(this);
            case 583:
                return invoke$583(this);
            case 584:
                return invoke$584(this);
            case 585:
                return invoke$585(this);
            case 586:
                return invoke$586(this);
            case 587:
                return invoke$587(this);
            case 588:
                return invoke$588(this);
            case 589:
                return invoke$589(this);
            case 590:
                return invoke$590(this);
            case 591:
                return invoke$591(this);
            case 592:
                return invoke$592(this);
            case 593:
                return invoke$593(this);
            case 594:
                return invoke$594(this);
            case 595:
                return invoke$595(this);
            case 596:
                return invoke$596(this);
            case 597:
                return invoke$597(this);
            case 598:
                return invoke$598(this);
            case 599:
                return invoke$599(this);
            case 600:
                return invoke$600(this);
            case 601:
                return invoke$601(this);
            case 602:
                return invoke$602(this);
            case 603:
                return invoke$603(this);
            case 604:
                return invoke$604(this);
            case 605:
                return invoke$605(this);
            case 606:
                return invoke$606(this);
            case 607:
                return invoke$607(this);
            case 608:
                return invoke$608(this);
            case 609:
                return invoke$609(this);
            case 610:
                return invoke$610(this);
            case 611:
                return invoke$611(this);
            case 612:
                return invoke$612(this);
            case 613:
                return invoke$613(this);
            case 614:
                return invoke$614(this);
            case 615:
                return invoke$615(this);
            case 616:
                return invoke$616(this);
            case 617:
                return invoke$617(this);
            case 618:
                return invoke$618(this);
            case 619:
                return invoke$619(this);
            case 620:
                return invoke$620(this);
            case 621:
                return invoke$621(this);
            case 622:
                return invoke$622(this);
            case 623:
                return invoke$623(this);
            case 624:
                return invoke$624(this);
            case 625:
                return invoke$625(this);
            case 626:
                return invoke$626(this);
            case 627:
                return invoke$627(this);
            case 628:
                return invoke$628(this);
            case 629:
                return invoke$629(this);
            case 630:
                return invoke$630(this);
            case 631:
                return invoke$631(this);
            case 632:
                return invoke$632(this);
            case 633:
                return invoke$633(this);
            case 634:
                return invoke$634(this);
            case 635:
                return invoke$635(this);
            case 636:
                return invoke$636(this);
            case 637:
                return invoke$637(this);
            case 638:
                return invoke$638(this);
            case 639:
                return invoke$639(this);
            case 640:
                return invoke$640(this);
            case 641:
                return invoke$641(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C405910Fp4.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C405910Fp4.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C405910Fp4.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterfaceC2137908Ja() { // from class: X.0dr9
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                String aid;
                boolean z = CommentPreloadHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwemeChange(): aid=");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                Aweme aweme2 = CommentPreloadHelper.LIZIZ;
                if (aweme2 == null || !Intrinsics.areEqual(aweme2, aweme)) {
                    Aweme aweme3 = CommentPreloadHelper.LIZIZ;
                    if (aweme3 != null) {
                        SmartCommentPreloadService.Companion.getClass();
                        C1067430dm6.LIZ.notifyCommentPanelInfo(aweme3, CommentPreloadHelper.LJIIJ);
                    }
                    CommentPreloadHelper.LIZIZ();
                    CommentPreloadHelper.LIZIZ = aweme;
                }
                CommentPreloadHelper.LJIIJ = false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Runnable() { // from class: X.0dr7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme = CommentPreloadHelper.LIZIZ;
                if (aweme != null && Intrinsics.areEqual(aweme, CommentPreloadHelper.LJ)) {
                    CommentPreloadHelper.LJIIJJI = 0;
                    CommentPreloadHelper.LJIIIIZZ(CommentPreloadHelper.LIZJ, aweme, CommentPreloadHelper.LIZLLL);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Runnable() { // from class: X.0dr8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme = CommentPreloadHelper.LIZIZ;
                if (CommentPreloadHelper.LIZ && aweme != null && Intrinsics.areEqual(aweme, CommentPreloadHelper.LJ)) {
                    CommentPreloadHelper.LJIIIIZZ(CommentPreloadHelper.LIZJ, aweme, CommentPreloadHelper.LIZLLL);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "trending_topic";
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "trending_topic";
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1052440dNv.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "赞";
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS322S0000000_24(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1BKR.LIZIZ.getEventType();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Regex("[：:]");
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new DecelerateInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C564380Ly5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C564380Ly5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1041290d5w.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("lottery_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new FeedGamePromoteCommentModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1058100dX3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CommentTrackNodeForSearch(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C564380Ly5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1050770dLE(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("CommentKeyboardKeva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("right_swipe_guide_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("comment_video_comment_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CustomTrackNode(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("comment_video_reply_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new AccelerateDecelerateInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Lazy<C19L0> lazy = CommentHeaderWidget.q;
        return C21565019Kz.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new IAccountService.ILoginOrLogoutListener() { // from class: X.0j3n
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "ABSDKSettingHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                String uid;
                if (!z) {
                    return;
                }
                if (user == null) {
                    uid = null;
                } else {
                    try {
                        uid = user.getUid();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ab.ABSDKSettingHelper$accountStatusChangedListener$2$1", "oacc1res", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (ExperimentManager.LJFF) {
                    ExperimentManager.LIZIZ.LJFF(uid);
                } else {
                    ExperimentManager.LJI = uid;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ABSDKSettingHelper.LIZ.getClass();
                            return;
                        }
                        return;
                    } else {
                        ABSDKSettingHelper.LIZ.getClass();
                        try {
                            ExperimentManager.LJ();
                            return;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ab.abs54", "olin", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return;
                        }
                    }
                }
                ABSDKSettingHelper.LIZ.getClass();
                try {
                    ExperimentManager.LJ();
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ab.abs54", "olin", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ContainerSizeCalculator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ConvertGrassCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ContainerSizeCalculator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MarkAnchorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MarkAnchorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MarkAnchorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MarkAnchorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1033340ct7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1067820dmj();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("shopping_parcel_local_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ECShareService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034800cvT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034750cvO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterfaceC1034840cvX() { // from class: X.0cvR
            @Override // X.InterfaceC1034840cvX
            public final JSONObject LIZJ(String str) {
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJ() {
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJI() {
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJIIIZ(Map<String, String> ecParams) {
                Intrinsics.checkNotNullParameter(ecParams, "ecParams");
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LIZIZ(Uri uri) {
                JSONObject jSONObjectLJ;
                String strOptString;
                JSONObject jSONObjectLJ2;
                String strOptString2;
                String strLIZ;
                Intrinsics.checkNotNullParameter(uri, "uri");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String queryParameter = uri.getQueryParameter("activity_info");
                if (queryParameter != null && (jSONObjectLJ = C1027390cjW.LJ(queryParameter)) != null && (strOptString = jSONObjectLJ.optString("ecom_share_track_params")) != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString)) != null && (strOptString2 = jSONObjectLJ2.optString("enter_from")) != null && (strLIZ = C550160Lb9.LIZ(strOptString2)) != null) {
                    linkedHashMap.put("share_previous_page", strLIZ);
                }
                return linkedHashMap;
            }

            @Override // X.InterfaceC1034840cvX
            public final JSONObject LJFF(Object obj) throws JSONException {
                String strOptString;
                JSONObject jSONObjectLJ;
                if (obj == null) {
                    return null;
                }
                try {
                    if (!(obj instanceof JSONObject) || (strOptString = ((JSONObject) obj).optString("ecomShareTrackParams")) == null || (jSONObjectLJ = C1027390cjW.LJ(strOptString)) == null) {
                        return null;
                    }
                    jSONObjectLJ.put("is_ec_shopping", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((JSONObject) obj).optString("bcm_share_id"));
                    sb.append('_');
                    sb.append(ECUserService.INSTANCE.getCurrentSecUserId());
                    sb.append("_request_page_");
                    sb.append(((JSONObject) obj).optInt("requestPage"));
                    jSONObjectLJ.put("share_id", ((JSONObject) obj).optString("share_id", StringBuilderCache.release(sb)));
                    return jSONObjectLJ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.se.eco58", "geshpost", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("json error");
                }
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJII(Object data) {
                JSONObject jSONObjectLJ;
                Map<String, String> mapLIZIZ;
                Intrinsics.checkNotNullParameter(data, "data");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (data instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) data;
                    String strOptString = jSONObject.optString("ecomShareTrackParams");
                    if (strOptString != null && (jSONObjectLJ = C1027390cjW.LJ(strOptString)) != null && (mapLIZIZ = C03DA.LIZIZ(jSONObjectLJ)) != null) {
                        for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    int iOptInt = jSONObject.optInt("requestPage");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ECUserService.INSTANCE.getCurrentSecUserId());
                    sb.append("_request_page_");
                    sb.append(iOptInt);
                    linkedHashMap.put("share_id", StringBuilderCache.release(sb));
                }
                return linkedHashMap;
            }

            @Override // X.InterfaceC1034840cvX
            public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(ecParams, "ecParams");
                return new JSONObject();
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
            @Override // X.InterfaceC1034840cvX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZ(java.lang.String r4, java.lang.String r5) {
                /*
                    r3 = this;
                    java.lang.String r0 = "itemType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>()
                    if (r4 == 0) goto L29
                    org.json.JSONObject r0 = X.C1027390cjW.LJ(r4)
                    if (r0 == 0) goto L1b
                    java.util.Map r0 = X.C03DA.LIZIZ(r0)
                    if (r0 == 0) goto L1b
                    r2.putAll(r0)
                L1b:
                    org.json.JSONObject r1 = X.C1027390cjW.LJ(r4)
                    if (r1 == 0) goto L29
                    java.lang.String r0 = "enter_from"
                    java.lang.String r1 = r1.optString(r0)
                    if (r1 != 0) goto L2b
                L29:
                    java.lang.String r1 = ""
                L2b:
                    java.lang.String r0 = "share_previous_page"
                    r2.put(r0, r1)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1034780cvR.LIZ(java.lang.String, java.lang.String):java.util.Map");
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
                JSONObject jSONObjectLJ;
                String strOptString;
                JSONObject jSONObjectLJ2;
                String strOptString2;
                String strLIZ;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String queryParameter = uri.getQueryParameter("activity_info");
                if (queryParameter != null && (jSONObjectLJ = C1027390cjW.LJ(queryParameter)) != null && (strOptString = jSONObjectLJ.optString("ecom_share_track_params")) != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString)) != null && (strOptString2 = jSONObjectLJ2.optString("enter_from")) != null && (strLIZ = C550160Lb9.LIZ(strOptString2)) != null) {
                    linkedHashMap.put("share_previous_page", strLIZ);
                }
                return linkedHashMap;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034770cvQ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034760cvP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034810cvU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ShareExtServiceImpl.LJJIJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1034790cvS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterfaceC1034840cvX() { // from class: X.0cvV
            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJ() {
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJI() {
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJII(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schema, "schema");
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LJIIIZ(Map<String, String> ecParams) {
                Intrinsics.checkNotNullParameter(ecParams, "ecParams");
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final JSONObject LIZJ(String str) {
                JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
                if (jSONObjectLJ == null || jSONObjectLJ.length() <= 0 || !Intrinsics.areEqual(jSONObjectLJ.optString("is_ec_shopping"), ProfileManager.VERSION)) {
                    return null;
                }
                return jSONObjectLJ;
            }

            @Override // X.InterfaceC1034840cvX
            public final JSONObject LJFF(Object obj) throws JSONException {
                JSONObject jSONObject = null;
                if (obj == null) {
                    return null;
                }
                if (obj instanceof LiveWebShareParams) {
                    jSONObject = new JSONObject();
                    Map<String, String> mapLJII = ((LiveWebShareParams) obj).LJII();
                    if (mapLJII != null) {
                        jSONObject.put("is_ec_shopping", ProfileManager.VERSION);
                        C617090O2e.LIZIZ(jSONObject, mapLJII);
                    }
                }
                return jSONObject;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LIZIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (Intrinsics.areEqual(uri.getQueryParameter("page"), "ecommerce_subsidy")) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", "channel"));
                }
                if (uri.getQueryParameter("rank_id") != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", "rank_list"));
                }
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final Map<String, String> LIZ(String str, String itemType) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                return null;
            }

            @Override // X.InterfaceC1034840cvX
            public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(ecParams, "ecParams");
                if (Intrinsics.areEqual(uri.getQueryParameter("page"), "ecommerce_subsidy")) {
                    ecParams.put("share_content", "channel");
                } else if (uri.getQueryParameter("rank_id") != null) {
                    ecParams.put("share_content", "rank_list");
                    return ecParams;
                }
                return ecParams;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ECShareEventDataService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ECShareExperimentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return AnchorsServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return AnchorsServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("visual_search_guide_pure_mode_", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CommentJumpUtils.CommentTrackNode(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("game_comment_limit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("photo_netflow_incentive_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PhotosService.LIZIZ.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("PinchGuideManager", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CommentServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterfaceC1671390tUE() { // from class: X.0dxR
            @Override // X.InterfaceC1671390tUE
            public final void LIZ() {
            }

            @Override // X.InterfaceC1671390tUE
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1671390tUE
            public final /* synthetic */ void LIZJ(MotionEvent motionEvent, MotionEvent motionEvent2) {
            }

            @Override // X.InterfaceC1671390tUE
            public final void LIZLLL(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return FeedAdServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C215293197g.LIZIZ.LJJJJIZL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PadPIPServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PadPIPServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new TakeMessageServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ShareUtilImpl.LJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("TabGuideLandStrategyRepo", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CommerceService.createICommerceServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jump_tab_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return AdLogService.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C21615119bm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1069920dq7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1079630e5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1079590e5i();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new FakeAddWeChatFriendsContact();
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new FakeAddWeChatFriendsContact();
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("share_Panel_with_bubble_social_finish_v2", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new IMShareContactsPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("mention_feed_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new DecelerateInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new LiveDouPlusEcpService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1064340dh7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PadPIPServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterfaceC860803Hv() { // from class: X.0die
            @Override // X.InterfaceC860803Hv
            public final void LJIIJ(Aweme aweme, Map<String, String> map) {
                boolean z;
                Intrinsics.checkNotNullParameter(map, "map");
                if (aweme != null && aweme.isSeriesAweme()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (aweme != null) {
                        if (Intrinsics.areEqual(aweme.isNormalSeries(), Boolean.TRUE)) {
                            HashMap map2 = (HashMap) map;
                            map2.put("TPSA_version", ProfileManager.VERSION);
                            map2.put("tpsa_biz_scene", "series_landing_tab");
                        }
                    } else {
                        return;
                    }
                }
                if (aweme != null && aweme.isCopyRightLongVideo()) {
                    HashMap map3 = (HashMap) map;
                    map3.put("TPSA_version", ProfileManager.VERSION);
                    map3.put("tpsa_biz_scene", "lvideo_landing");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Keva.getRepo("ec_widget_frequency");
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_header_search", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("series_feed_ads_2btn_diasble_record", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("visual_search_guide_pure_mode_", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new CollectActionPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new AwemeACLStruct.ACLCommonStruct();
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1094290eTQ.LIZ();
        return C1094290eTQ.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1094290eTQ.LIZ();
        return C1094290eTQ.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1094290eTQ.LIZ();
        return C1094290eTQ.LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(5.5f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1052420dNt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1083890eCe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1094290eTQ.LIZ();
        return C1094290eTQ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1052850dOa(new InterfaceC1065270dic() { // from class: X.0dFO
            @Override // X.InterfaceC1065270dic
            public final Object preload(Object[] objArr) {
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                Object obj2 = objArr[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadComment ");
                sb.append(aweme.getAuthorUid());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommentApi: fetchPreloadCommentList() => aid = ");
                sb2.append(aweme);
                sb2.append(".aid");
                C1053000dOp.LJ(StringBuilderCache.release(sb2));
                IRetrofit iRetrofit = CommentApi.LIZ;
                return CommentApi.LIZJ(new C1049840dJj(aweme.getAid(), 0L, 20, null, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), null, C16EP.LIZ((String) obj2), C1006140cBF.LJI(), 0, 0, null, null, "", 0, 0, "", true, null, null, null, null, null, aweme.authenticationToken, C1045810dDE.LIZ(aweme), false, 0, null, null, 0, null, null, null, null, null, null, null, 0, -50593792, NitaOptAB.OPEN_ALL), null);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1066930dlI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new AtFriendLogPbManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C2241911CiA();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1040240d4F();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1051530dMS(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return QExecutor.INSTANCE.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1055370dSe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1049860dJl(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1041280d5v.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_feed_pad_rotate_bug_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_feed_top_number_bug_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_camera_reply", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_image_component_leak", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_input_jsb_image", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_share_component_leak", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_flow_pass_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_full_screen_height_fix2", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_gif_size_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_header_height_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_header_log_impr", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_hunter_type_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_emoji_search_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_gif_disable_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_input_new_arch_publish_btn_ui_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_input_send_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_insert_cid_landing_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("just_saw_dismiss_comment_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_keyboard_activity_leak_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_longpress_panel_show_search", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_merge_negative_image_span", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_mi_fold_keyboard_height_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_miui_keyboard_height_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_multi_images_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_need_keep_keyboard_check_showing", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_pad_input_line_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_post_api_shark_url", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_publish_btn_init_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_publish_component_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_publish_land_opt", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_quick_emoji_show_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_reply_list_expand_bug_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_reply_preload_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_reply_tree_duration_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_reply_tree_second_delete_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_search_digg_sync_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_text_extend_animation_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_time_span_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_translate_pop_shown_count", 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_translate_popup_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_two_divider_fold_comment_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_update_page_param", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_video_reply_change_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_magnifier_ad_fix_setting", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentService.LIZ.getClass();
        return com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL().LLLIILIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_adjust_highlight_background_area_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_use_new_host_player_delegate", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_challenge_cell_exit_threshold", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_cache_opt_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_cache_shop_scene_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_input_history_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_logger_engine_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_long_press_panel_item_hide_arrow_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_manage_search_text_display", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_quick_emoji_input_anr_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_translate_btn_shown_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_input_container_height_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_magnifier_blink_bugfix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_magnifier_show_directly_settings", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(C1059240dYt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(LargeFontModeService.LIZ().inFeatureListExperimentGroups());
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(235));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(260));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentDependService.Companion.getClass();
        return CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentDependService.Companion.getClass();
        return CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ServiceManager.get().getServices(IPhotosCreationBarFactory.class, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentDependService.Companion.getClass();
        return CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ECKolVideoListApi.LIZ.getClass();
        return C1046980dF7.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommerceInnerVideoApi.LIZ.getClass();
        return C1046990dF8.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ECVideoMallApi.LIZ.getClass();
        return C1047010dFA.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ECVideoMallApi.LIZ.getClass();
        return C1047010dFA.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ICommentListApi.LIZ.getClass();
        return C1047000dF9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 0);
        staggeredGridLayoutManager.setGapStrategy(0);
        return staggeredGridLayoutManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f0708f5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ICommentListApi.LIZ.getClass();
        return C1047000dF9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (C1214030haY) VisionSearchPureModeEntranceExpForImg.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (SearchTextCopyApi) SearchApi.LJFF().create(SearchTextCopyApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ValueAnimator.ofInt(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SearchComponentApi.LIZ("https://ecom.snssdk.com", AFLambdaS384S0000000_26.get$arr$(37), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABIMSmallEmojiRecentUseOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_bury_click", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_cmt_manager_publish_comment", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_image_edit", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_inflow_gone_comment", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_long_press_im", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_status_view", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_comment_publish_limit", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_comment_track", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_comment_track_stability", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_force_reply_list", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_hunter_open_comment_panel", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_publish_tips", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_search_param_tracker", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feature_settings_for_tab_mob", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feed_pad_bug_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_duplicate_data_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_keyboard_leak_memory_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_keyboard_fragment_panel_leak2", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_multi_image_notice_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_multi_images_preview_add_btn_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_multi_images_bugfix_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_navigation_preload_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_opt_for_comment_track", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_opt_settings_for_digg_bury_container", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_opt_settings_for_root_component", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_screen_shot_pop", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("luna_star_anchor_microapp_preload_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Lazy lazy = OfflineCommentKeva.LIZ;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_comment_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Lazy lazy = OfflineCommentKeva.LIZ;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_comment_verify_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("douyin_tarck_add_percent_params", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ECLogService.INSTANCE.tag("BottomRightCardManager").i("call explain card closed callback.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ad_comment_detail_insert_cid_config", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return LPPFeedbackAndControlSpace.PRIORITY_MULTI_DEVICE_RESUME_PAD;
        }
        return LPPFeedbackAndControlSpace.PRIORITY_MULTI_DEVICE_RESUME;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1091340eOf((LPPConfigBaseRepo) LPPConfigManager.LIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ad_comment_tag_click_config", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new C1091350eOg((LPPConfigBaseRepo) LPPConfigManager.LIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new LPPConfigTipsRepo((LPPConfigBaseRepo) LPPConfigManager.LIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Collections.synchronizedSet(new LinkedHashSet());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCommentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(MultiDeviceResumeExperiment.LIZIZ(false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ((ICommerceService) BusinessTabLandGuide.LIZ.getValue()).getJumpTabInfoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ABManager.getInstance().getStringValue(true, "vision_search_long_press_text_comment_text_strategy", 31744, "识别图片");
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("need_forbid_local_ad", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_share_judge_fix_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ValueAnimator.ofInt(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return ABManager.getInstance().getStringValue(true, "search_app_ai_note_share_panel_scheme", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_share_to_daily_track_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_reply_ui_disable_emoji", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_comment_mention_group_close_chatroom_open_keyboard", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_comment_mention_group_share_with_text_rich_info", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ECLogService.INSTANCE.tag("RelatedCardWidgetController").i("call explain card closed callback.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_share_panel_group_name_with_count", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_share_panel_placeholder_image", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_share_remove_animator_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("un_read_feed_exposure_status_thread_setting", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_unread_share_video_emoji_show_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABIMSharePanelEnableBigEmoji.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_check_bottom_input_hint", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mention_feed_bubble_show_interval", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BravoComment.Companion.get().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentDependService.Companion.getClass();
        return CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1068910doU.LIZIZ.LJIILL(ActivityStack.getTopActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (C1214030haY) VisionSearchPureModeEntranceExpForImg.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return C1341280ktn.LIZ("school_detail", AFLambdaS386S0000000_28.get$arr$(136));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(56.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(78.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(8.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(UnitUtils.dp2px(24.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(RelationService.INSTANCE.abService().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(RelationService.INSTANCE.abService().LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SettingsManager.getInstance().getStringValue("social_camera_follow_btn_color", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(NoticePageStableOptExperiment.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(NotificationDetailAdaptLargeFontExp.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(NoticePageStableOptExperiment.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(NotificationDetailAdaptLargeFontExp.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SettingsManager.getInstance().getStringValue("new_story_consume_interaction_style_im_msg_text", "私信");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SettingsManager.getInstance().getStringValue("auto_recommend_panel_show_gif_enter_from_block_list", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SettingsManager.getInstance().getStringValue("awe_comment_album_picker_config_camera_icon_name", "拍照");
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_comment_header_template_anchor_android", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_network_violence_protect_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_arch_reply_tree_comment_root", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_at_search_show_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_author_like_check_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_component_communicate_new", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_danmaku_quick_emoji_show_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_detail_feed_bottom_publish_ui_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_exposed_vh_label_style_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_feed_bottom_input_live_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_feed_long_text_truncation_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = VisionSearchFlowDetailBlackSceneExp.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "vision_search_slides_detail_black_scene_list", 31744, List.class, list);
        if (list2 != null) {
            return list2;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_slides_detail_position", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEAlbumDetailFontSizeChange", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CommentFoldText commentFoldText = CommentFoldTipsSettings.LIZ;
        CommentFoldText commentFoldText2 = (CommentFoldText) settingsManager.getValueSafely("comment_fold_text_setting", CommentFoldText.class, commentFoldText);
        if (commentFoldText2 != null) {
            return commentFoldText2;
        }
        return commentFoldText;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_full_page_fold_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_btn_weak", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_template_gamecp_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_history_by_cid_max_count_setting", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_image_component_live_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_input_edit_font_scale_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        C964050b5M c964050b5M2 = (C964050b5M) aBManager.getValueSafely(true, "AWEFullPageEnableRelatedRecommend", 31744, C964050b5M.class, c964050b5M);
        if (c964050b5M2 != null) {
            return c964050b5M2;
        }
        return c964050b5M;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_keyboard_preload_opt_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_manager_large_font_mode_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        String stringValue = SettingsManager.getInstance().getStringValue("comment_author_video_lead_fast_comment_hint_setting", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_ui_opt_reply_comment_left_area_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_live_photo_publish_exp", 31744, 5000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "photo_scale_stack_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "comment_medium_shrink_compare_exp", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_preload_limit_fix_setting", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_publish_group_chat_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_image_publish_entrance_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_publish_image_flow_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_reply_list_avatar_preload_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_reply_list_load_opt", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (CommentReplyEarlyRequestConfig) ABManager.getInstance().getValueSafely(true, "comment_reply_touch_preload_config", 31744, CommentReplyEarlyRequestConfig.class, CommentReplyTouchPreloadExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_SR_fine_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "comment_SR_medium_shrink_ratio", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "comment_SR_ratio", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ScreenshotGuideConfig screenshotGuideConfig = (ScreenshotGuideConfig) SettingsManager.getInstance().getValueSafely("comment_screenshot_publish_guide_setting", ScreenshotGuideConfig.class, CommentScreenshotSettings.LIZ);
        if (screenshotGuideConfig == null) {
            return new ScreenshotGuideConfig();
        }
        return screenshotGuideConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1053990dQQ c1053990dQQ = CommentSinglePushGuideExperiment.LIZ;
        C1053990dQQ c1053990dQQ2 = (C1053990dQQ) aBManager.getValueSafely(true, "comment_stay_push_guide_config", 31744, C1053990dQQ.class, c1053990dQQ);
        if (c1053990dQQ2 == null) {
            C1053990dQQ c1053990dQQ3 = CommentSinglePushGuideExperiment.LIZ;
            return c1053990dQQ;
        }
        return c1053990dQQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_translate_view_holder_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_comment_reply_publish", 31744, 1);
        Lazy lazy = CommentVideoReplyExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_element_longpress_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "afd_unlogin_comment_limit_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "afd_unlogin_comment_login_guide_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "afd_unlogin_comment_up_scroll_guide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "comment_reply_list_loading_delay_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_magnifier_entrance_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        LotteryApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(LotteryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LotteryApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"titleevent", "ratingevent", "textevent", "previewevent", "sendevent", "expansionevent"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_manager_multi_select_limit", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_lag_bug_fix", 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_reply_list_request_viewed_count_setting", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_anr_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mall_saas_pre_load_cache", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("disable_show_feed_takeout_anchor", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("show_food_takeout_anchor_comment_header", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
        if (iECStoreService != null) {
            return iECStoreService.getFollowXTabSettings();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "feed_mask_disable_exp", 31744, 0);
        Lazy lazy = AdFeedMaskDisableExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("search_video_page_douyin_sousuo_guide_local_return_enable", true);
        Lazy lazy = SearchAppBannerConditionSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("search_video_page_douyin_sousuo_guide_enable", true);
        Lazy lazy = SearchAppBannerSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("search_app_bottom_install_info_enable", true);
        Lazy lazy = SearchAppBottomInstallInfoSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_card_comment_line_num", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_inner_xi_gua_video_show_listen_aweme", 31744, 0);
        Lazy lazy = SearchInnerXiGuaVideoShowListenAweme.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_long_press_playback_rate_order", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        SearchMixCardCommentOptimize.INSTANCE.getClass();
        if (SearchMixCardCommentOptimize.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        SearchMixCardCommentOptimize.INSTANCE.getClass();
        if (SearchMixCardCommentOptimize.LIZ() == SearchMixCardCommentOptimize.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        SearchMixCardCommentOptimize.INSTANCE.getClass();
        if (SearchMixCardCommentOptimize.LIZ() == SearchMixCardCommentOptimize.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        SearchMixCardCommentOptimize.INSTANCE.getClass();
        if (SearchMixCardCommentOptimize.LIZ() != SearchMixCardCommentOptimize.LIZ && SearchMixCardCommentOptimize.LIZ() != SearchMixCardCommentOptimize.LIZIZ) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        SearchMixCardCommentOptimize.INSTANCE.getClass();
        if (SearchMixCardCommentOptimize.LIZ() != SearchMixCardCommentOptimize.LIZJ && SearchMixCardCommentOptimize.LIZ() != SearchMixCardCommentOptimize.LIZLLL) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_card_author_comment_adjust_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_rise_comment_reply_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quality_topic_comment_desc_line", 31744, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        EcomSearchDocDuplicateEmovalConfig ecomSearchDocDuplicateEmovalConfig = EcomSearchDocDuplicateEmoval.LIZ;
        EcomSearchDocDuplicateEmovalConfig ecomSearchDocDuplicateEmovalConfig2 = (EcomSearchDocDuplicateEmovalConfig) settingsManager.getValueSafely("ecom_search_doc_duplicate_emoval", EcomSearchDocDuplicateEmovalConfig.class, ecomSearchDocDuplicateEmovalConfig);
        if (ecomSearchDocDuplicateEmovalConfig2 == null) {
            EcomSearchDocDuplicateEmovalConfig ecomSearchDocDuplicateEmovalConfig3 = EcomSearchDocDuplicateEmoval.LIZ;
            return ecomSearchDocDuplicateEmovalConfig;
        }
        return ecomSearchDocDuplicateEmovalConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1092970eRI c1092970eRI = MiniLunaShareUrlSettings.LIZ;
        C1092970eRI c1092970eRI2 = (C1092970eRI) settingsManager.getValueSafely("mini_luna_share_schema_config", C1092970eRI.class, c1092970eRI);
        if (c1092970eRI2 == null) {
            C1092970eRI c1092970eRI3 = MiniLunaShareUrlSettings.LIZ;
            return c1092970eRI;
        }
        return c1092970eRI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1032810csG c1032810csG = IMEmojiPanelHeightSetting.LIZ;
        C1032810csG c1032810csG2 = (C1032810csG) aBManager.getValueSafely(true, "im_emoticon_panel_height_setting", 31744, C1032810csG.class, c1032810csG);
        if (c1032810csG2 == null) {
            C1032810csG c1032810csG3 = IMEmojiPanelHeightSetting.LIZ;
            return c1032810csG;
        }
        return c1032810csG2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_long_video_container_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_reply_aweme_with_aweme_creation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1059470dZG c1059470dZG = CommentAddGroupOptExp.LIZ;
        C1059470dZG c1059470dZG2 = (C1059470dZG) aBManager.getValueSafely(true, "comment_add_group_config", 31744, C1059470dZG.class, c1059470dZG);
        if (c1059470dZG2 != null) {
            return c1059470dZG2;
        }
        return c1059470dZG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_adjust_panel_btn_hot_spot_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "delete_control_comment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "comment_reply", 31744, 0);
        Lazy lazy = CommentEvaluatePageBuildExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_feature_settings_for_digg_bury_chain", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_feature_settings_for_list_fragment_ability_coupling", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_fix_jx_fold_screen_video_pos", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1040070d3y c1040070d3y = (C1040070d3y) SettingsManager.getInstance().getValueSafely("comment_image_publish_aweme_config", C1040070d3y.class, CommentImagePublishAwemeConfig.LIZ);
        if (c1040070d3y == null) {
            return C1040070d3y.LJIIJJI;
        }
        return c1040070d3y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_image_publish_aweme_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_template_poi_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1064660dhd c1064660dhd = CommentLongPressItemBlackListSettings.LIZ;
        C1064660dhd c1064660dhd2 = (C1064660dhd) settingsManager.getValueSafely("comment_long_press_item_black_list_settings", C1064660dhd.class, c1064660dhd);
        if (c1064660dhd2 != null) {
            return c1064660dhd2;
        }
        return c1064660dhd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_multi_images_count_setting", 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1036900cyr c1036900cyr = (C1036900cyr) SettingsManager.getInstance().getValueSafely("comment_multi_images_drag_guide_setting", C1036900cyr.class, CommentMultiImageDragGuideSetting.LIZ);
        if (c1036900cyr == null) {
            return C1036900cyr.LIZJ;
        }
        return c1036900cyr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1048270dHC c1048270dHC = CommentOptSettingsForTitleHeight.LIZ;
        C1048270dHC c1048270dHC2 = (C1048270dHC) aBManager.getValueSafely(true, "comment_opt_settings_for_title_height", 31744, C1048270dHC.class, c1048270dHC);
        if (c1048270dHC2 != null) {
            return c1048270dHC2;
        }
        return c1048270dHC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1036270cxq c1036270cxq = CommentPreviewEditSettings.LIZ;
        C1036270cxq c1036270cxq2 = (C1036270cxq) settingsManager.getValueSafely("comment_preview_edit_settings", C1036270cxq.class, c1036270cxq);
        if (c1036270cxq2 == null) {
            C1036270cxq c1036270cxq3 = CommentPreviewEditSettings.LIZ;
            return c1036270cxq;
        }
        return c1036270cxq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1044640dBL c1044640dBL = CommentReplyAnimationConfig.LIZ;
        C1044640dBL c1044640dBL2 = (C1044640dBL) aBManager.getValueSafely(true, "comment_reply_animation_config", 31744, C1044640dBL.class, c1044640dBL);
        if (c1044640dBL2 != null) {
            return c1044640dBL2;
        }
        return c1044640dBL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_text_support_publish_aweme", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "xigua_feed_comment_experiment", 31744, 0);
        Lazy lazy = CommentXiguaToFeedExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fanqie_novel_bar_avoid_anchor", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_comment_preload_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "intercept_commercial_entrance_share", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "intercept_hubble_entrance_share", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_tab_favorite_challenge_font_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_cell_longpress_mask_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "share_panel_create_group_multi_message", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "time_comment_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_jingxuan_share_qrcode_new_style", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_story_close_friends_show_dou_plus_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_story_share_panel_dou_plus_hide_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_story_share_panel_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pinch_enable_big_font", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "AWEPadAlbumDetailAdapt2", 31744, false) || !PhotosService.LIZIZ.LJJJI()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lvtheater_collect_tab_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1073100dvF() { // from class: X.0dvG
            public Aweme LIZ;
            public Long LIZIZ;

            @Override // X.InterfaceC1073100dvF
            public final void LIZIZ(int i) {
                String aid;
                Long l = this.LIZIZ;
                if (l != null) {
                    long jLongValue = l.longValue();
                    Aweme aweme = this.LIZ;
                    if (aweme != null) {
                        aweme.setExposureStatusForIM(i);
                    }
                    Aweme aweme2 = this.LIZ;
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = null;
                    }
                    try {
                        AwemeStatsApi.LIZLLL(AwemeStatsApi.LIZ.awemeExposureStatsReport(aid, jLongValue, Integer.valueOf(i)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.awe23", "awexp6sta10r", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            @Override // X.InterfaceC1073100dvF
            public final boolean LIZ(Aweme aweme, String str) {
                this.LIZ = aweme;
                Long lLLFII = IMProxy.get().getExperimentService().LLFII(aweme, str);
                this.LIZIZ = lLLFII;
                if (lLLFII != null) {
                    return true;
                }
                return false;
            }
        }, new InterfaceC1073100dvF() { // from class: X.0dvE
            public Aweme LIZ;
            public String LIZIZ;

            @Override // X.InterfaceC1073100dvF
            public final void LIZIZ(int i) {
                String string;
                String aid;
                Aweme aweme = this.LIZ;
                if (aweme != null) {
                    aweme.setExposureStatusForIM(i);
                }
                C2242561CjD c2242561CjD = C2242561CjD.LIZIZ;
                Intrinsics.areEqual(this.LIZIZ, "homepage_hot");
                C1073070dvC c1073070dvC = C1073070dvC.LIZIZ;
                RelationLabelUser relationLabelUserLIZLLL = c1073070dvC.LIZLLL(this.LIZ);
                String str = null;
                if (relationLabelUserLIZLLL != null) {
                    string = Long.valueOf(relationLabelUserLIZLLL.getUid()).toString();
                } else {
                    string = null;
                }
                Aweme aweme2 = this.LIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                FastReplyComment fastReplyCommentLIZIZ = c1073070dvC.LIZIZ(this.LIZ);
                if (fastReplyCommentLIZIZ != null) {
                    str = fastReplyCommentLIZIZ.cid;
                }
                if (i != FeedExposureStatusManager.ExposureStatus.VALID.getValue()) {
                    i = FeedExposureStatusManager.ExposureStatus.INVALID.getValue();
                }
                c2242561CjD.LJI(1, 3, new C412990G1e(string, aid, str, i));
            }

            @Override // X.InterfaceC1073100dvF
            public final boolean LIZ(Aweme aweme, String str) {
                this.LIZ = aweme;
                this.LIZIZ = str;
                return C1073070dvC.LIZIZ.LIZ(aweme, str);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_anchor_framework_overwrite_source_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_anchor_framework_protect_aweme", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWELivePhotoSlidesToPhotosDetail", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ent_video_feed_font_mode_v2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_preload_for_classify_car", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "d_car_bottom_bar_replace", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_desc_hot_area_expand", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_item_bottom_above_gap_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_use_new_long_press_evaluate_text", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "main_publish_share_panel_sort", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_feed_by_encrypt_push_id", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = PhotoFlowDisableAnchorTypeConfig.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "AWEAlbumDetailAnchorTypeBlackListConfig", 31744, int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = PhotoFlowDisableAnchorTypeConfig.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendLlmAssistantService.class, false);
        if (serviceFromMap != null) {
            return (IRecommendLlmAssistantService) serviceFromMap;
        }
        return RecommendAssistantService.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "llm_interactive_recommend", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1091200eOR c1091200eOR = LPPBlurBackgroundExp.LIZ;
        C1091200eOR c1091200eOR2 = (C1091200eOR) aBManager.getValueSafely(true, "lpp_blur_background", 31744, C1091200eOR.class, c1091200eOR);
        if (c1091200eOR2 != null) {
            return c1091200eOR2;
        }
        return c1091200eOR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1091130eOK c1091130eOK = LPPNewStyleHeightConfig.LIZ;
        C1091130eOK c1091130eOK2 = (C1091130eOK) aBManager.getValueSafely(true, "lpp_style_for_play_control_height_config", 31744, C1091130eOK.class, c1091130eOK);
        if (c1091130eOK2 != null) {
            return c1091130eOK2;
        }
        return c1091130eOK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_v1_blur_background", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_press_panel_data_verify", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_exit_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_nav_mini_top_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_nav_module_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "picture_search_long_press_panel_order", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_page_panel_long_press_panel_entrance", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_exit_report_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_style_mode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_support_right_slide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_big_font_adapt_mode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "lpp_big_font_adapt_mode_v2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "share_panel_im_multi_message", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJLLJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJZL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "lpp_function_config_xigua", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bottom_above_timing_advance", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_device_continue_swap_position_enable_android", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PCResumeLongPressPanelEntranceExp.LIZ;
        C1088640eKJ c1088640eKJ = (C1088640eKJ) aBManager.getValueSafely(true, "pc_resume_long_press_panel_entrance_config", 31744, C1088640eKJ.class, null);
        if (c1088640eKJ == null) {
            return new C1088640eKJ(0, 1);
        }
        return c1088640eKJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pc_resume_share_panel_entrance", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "activity_button_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Lazy<com.bytedance.ies.ugc.aweme.network.IRetrofit> lazy = FeedActivityButtonResourcePresenter.P;
        com.bytedance.ies.ugc.aweme.network.IRetrofit value = FeedActivityButtonResourcePresenter.P.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ButtonRequestAPI) value.create(ButtonRequestAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C23593096e c23593096e = FeedVideoPlayerCtrlModeConfig.LIZ;
        C23593096e c23593096e2 = (C23593096e) aBManager.getValueSafely(true, "feed_player_ctrl_mode_config", 31744, C23593096e.class, c23593096e);
        if (c23593096e2 != null) {
            return c23593096e2;
        }
        return c23593096e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_photos_preload_count_experiment_1790", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "longpress_add_picture_search_entrance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_image_longpress_priority", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_longpress_entrance_pic_comment_inner", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_goods_detail_preload_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_longpress_entrance_pic_comment_outer", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1214030haY c1214030haY = VisionSearchPureModeEntranceExpForImg.LIZ;
        C1214030haY c1214030haY2 = (C1214030haY) aBManager.getValueSafely(true, "vision_search_pure_mode_image_album_config", 31744, C1214030haY.class, c1214030haY);
        if (c1214030haY2 == null) {
            C1214030haY c1214030haY3 = VisionSearchPureModeEntranceExpForImg.LIZ;
            return c1214030haY;
        }
        return c1214030haY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "vision_search_video_longpress_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_video_longpress_priority", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_video_longpress_rank", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_disable_quick_comment_bubble", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        QLiveData qLiveData = new QLiveData();
        if (C1093170eRc.LIZ()) {
            qLiveData.postValue(Boolean.TRUE);
        }
        return qLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("afd_comment_long_press_panel_forward_name", "转发评论到{social_brand}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("afd_comment_long_press_panel_forward_name_dialog_action", "转发评论"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_more_button", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        PhotosOptByReviewAB.Config config = PhotosOptByReviewAB.LIZ;
        PhotosOptByReviewAB.Config config2 = (PhotosOptByReviewAB.Config) aBManager.getValueSafely(true, "PhotosOptByReviewAB", 31744, PhotosOptByReviewAB.Config.class, config);
        if (config2 == null) {
            PhotosOptByReviewAB.Config config3 = PhotosOptByReviewAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_app_enable_ai_note", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_im_bottom_bar_large_font_adaptation_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        String stringValue = SettingsManager.getInstance().getStringValue("im_simplify_single_chat_fast_reply_text", "私信");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_more_button", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_share_panel_more_btn_style_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_panel_search_open_keyboard", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(5L);
        return cacheBuilderNewBuilder.build().asMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = IMComment2GroupEnableEnterFromListSetting.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("im_comment_mention_group_share_enable_enter_from_list", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_enable_comment_mention_group_share", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_more_button", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Double.valueOf(SettingsManager.getInstance().getDoubleValue("im_comment_mention_group_share_score_rate_threshold", 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_share_panel_remove_wechat", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_fast_chat_use_smart_emoji", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        FriendFeedFastChatPermanentExp.Config config = FriendFeedFastChatPermanentExp.LIZ;
        FriendFeedFastChatPermanentExp.Config config2 = (FriendFeedFastChatPermanentExp.Config) aBManager.getValueSafely(true, "im_friend_post_fast_chat_permanent", 31744, FriendFeedFastChatPermanentExp.Config.class, config);
        if (config2 == null) {
            FriendFeedFastChatPermanentExp.Config config3 = FriendFeedFastChatPermanentExp.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1079660e5p[] c1079660e5pArr = FriendFeedInteractionEmojiBarSetting.LIZ;
        C1079660e5p[] c1079660e5pArr2 = (C1079660e5p[]) settingsManager.getValueSafely("im_friend_feed_emoji_list", C1079660e5p[].class, c1079660e5pArr);
        if (c1079660e5pArr2 == null) {
            C1079660e5p[] c1079660e5pArr3 = FriendFeedInteractionEmojiBarSetting.LIZ;
            return c1079660e5pArr;
        }
        return c1079660e5pArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        FriendFeedLightInteractionExp.Config config = FriendFeedLightInteractionExp.LIZ;
        FriendFeedLightInteractionExp.Config config2 = (FriendFeedLightInteractionExp.Config) aBManager.getValueSafely(true, "AWEIMDiggFeedGuideToIM", 31744, FriendFeedLightInteractionExp.Config.class, config);
        if (config2 == null) {
            FriendFeedLightInteractionExp.Config config3 = FriendFeedLightInteractionExp.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJLLJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_pip_play_button", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJZL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1082540eAT c1082540eAT = UgSharePanelSettings.LIZIZ;
        C1082540eAT c1082540eAT2 = (C1082540eAT) settingsManager.getValueSafely("ug_share_panel_setting", C1082540eAT.class, c1082540eAT);
        if (c1082540eAT2 == null) {
            UgSharePanelSettings.LIZ.getClass();
            return c1082540eAT;
        }
        return c1082540eAT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_long_press_emoji_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_small_emoji_recent_use_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_feed_share_panel_postscript_adjust", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (C1081390e8c) ABManager.getInstance().getValueSafely(true, "im_share_panel_more_friend_btn_config", 31744, C1081390e8c.class, ImSharePanelMoreBtnExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_press_panel_remove_download_btn", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMSendMessageLinkService.class, false);
        if (serviceFromMap != null) {
            return (IIMSendMessageLinkService) serviceFromMap;
        }
        return IMSendMessageLinkService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ABManager aBManager = ABManager.getInstance();
        C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
        C1089980eMT c1089980eMT2 = (C1089980eMT) aBManager.getValueSafely(true, "im_share_contact_list_vertical_layout", 31744, C1089980eMT.class, c1089980eMT);
        if (c1089980eMT2 == null) {
            C1089980eMT c1089980eMT3 = IMAbSharePanelVerticalExp.LIZ;
            return c1089980eMT;
        }
        return c1089980eMT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1087460eIP c1087460eIP = IMAbSharePanelVerticalSettings.LIZ;
        C1087460eIP c1087460eIP2 = (C1087460eIP) settingsManager.getValueSafely("im_share_panel_contact_vertical_layout_config", C1087460eIP.class, c1087460eIP);
        if (c1087460eIP2 == null) {
            C1087460eIP c1087460eIP3 = IMAbSharePanelVerticalSettings.LIZ;
            return c1087460eIP;
        }
        return c1087460eIP2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_enable_share_can_toast", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_share_panel_interceptor_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "share_panel_download_btn_position", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_panel_first_row_function_color_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_panel_arrangement_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = NewSharePanelV2EnableSceneSetting.LIZ;
        List list = (List) settingsManager.getValueSafely("share_panel_v2_enable_scene", ArrayList.class, arrayList);
        if (list == null) {
            ArrayList<String> arrayList2 = NewSharePanelV2EnableSceneSetting.LIZ;
            return arrayList;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "2_share_panel_height_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJLLJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        String stringValue = ABManager.getInstance().getStringValue(true, "jx_sharepanel_qr_code_pos", 31744, "");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLLJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (ShareCreateGroupApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(PlatformAbility.LIZIZ.getLegacy().LIZIZ()).create(ShareCreateGroupApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mention_feed_opt_emoji_use_rec", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mention_feed_opt_bottom_msg_emoji", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mention_feed_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_card_large_font_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_player_left_adapter_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", new String[]{"homepage_mediumvideo", "homepage_mediumvideo_landscape_mode"}));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_pinch_layout_btn_exit_opt", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "flow_feed_player_opt_preload", 31744, 0);
        Lazy lazy = FlowFeedPlayOptPreloadExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "flow_feed_player_opt_use_singleton", 31744, 0);
        Lazy lazy = FlowFeedPlayOptUseSingletonExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_result_unable_video_preload", 31744, 0);
        SearchResultDisableVideoPreload.LIZ.getClass();
        if (intValue != SearchResultDisableVideoPreload.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_enable_hubble", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_enable_jingxuan", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_cast_icon_position", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_comment_header_theme_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "comment_rs_change_word_polling", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_half_screen_fixed_magnifier", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_half_screen_fixed_magnifier2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_search_inpage_big_font", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_comment_rs_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_comment_span_color_dark_mode", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "v_search_rs_entrance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dual_column_autoplay_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int i;
        if (((Boolean) LongPressPanelPhotoSearchOrderAB.LIZ.getValue()).booleanValue()) {
            i = 2805;
        } else {
            i = 2790;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "autpen_abstract_use_new_param", 31744, 1);
        Lazy lazy = AutoOpenAbstractUseNewParam.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1047910dGc c1047910dGc = CmtManagerSelectConfig.LIZ;
        C1047910dGc c1047910dGc2 = (C1047910dGc) settingsManager.getValueSafely("comment_manager_select_items", C1047910dGc.class, c1047910dGc);
        if (c1047910dGc2 == null) {
            C1047910dGc c1047910dGc3 = CmtManagerSelectConfig.LIZ;
            return c1047910dGc;
        }
        return c1047910dGc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LJZL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyToken.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.report.getValue(), ChannelKey.dislike.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.addWeChatFriends.getValue(), ChannelKey.contactFriends.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "share_keyboard_listener", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("social_camera_follow_btn_cut_same_text", "剪{social_brand}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("social_camera_follow_btn_take_same_text", "拍{social_brand}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = C1338390kp8.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("social_camera_follow_shoot_shoot_way_white_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_interactive_notice_page_stable_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_audioplayer_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Keva keva = C1091760ePL.LIZ;
        C1091760ePL.LIZ.clear();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, "清除缓存成功");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_comment_burying_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return (ImageFilterAnchorApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(ImageFilterAnchorApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "duet_vvic_picture_downgrade", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_input_bar_icon_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        CommentDependService.Companion.getClass();
        return new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag());
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        if (!XrtcProxyServiceImpl.LJJIJ().LJIIJJI() && !XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bravo_comment_search", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "comment_content_line_space_in_elder_mode_exp", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_comment_medium_image_progress_download", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return HostProxy.getHostService().getUserService().user().getCurrentUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "cmt_height_learning_exp", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_anchor_new_arch_ui_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_support_provide_audio_comments", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_chunk_second_timeout", 15000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cmt_detector_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_dual_alignment_login_action", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_template_entertainment_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cmt_error_monitor_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_feed_cache_leakage", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1043490d9U c1043490d9U = NotLoginCommentLoginGuideSettings.LIZ;
            C1043490d9U c1043490d9U2 = (C1043490d9U) settingsManager.getValueSafely("afd_unlogin_comment_login_guide_text", C1043490d9U.class, c1043490d9U);
            if (c1043490d9U2 != null) {
                return c1043490d9U2;
            }
            return c1043490d9U;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ex.NotLoginCommentLoginGuideSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return NotLoginCommentLoginGuideSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        FollowStoreVideosApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(FollowStoreVideosApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowStoreVideosApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(ArraysKt___ArraysKt.asSequence(LPPConfigSpace.values()), new AComparatorS77S0000000_24(4)), AFLambdaS382S0000000_24.get$arr$(75)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(ArraysKt___ArraysKt.asSequence(LPPFeedbackAndControlSpace.values()), new AComparatorS77S0000000_24(5)), AFLambdaS382S0000000_24.get$arr$(76)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(ArraysKt___ArraysKt.asSequence(LPPInteractiveSpace.values()), new AComparatorS77S0000000_24(6)), AFLambdaS382S0000000_24.get$arr$(77)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(ArraysKt___ArraysKt.asSequence(LPPShareSpace.values()), new AComparatorS77S0000000_24(7)), AFLambdaS382S0000000_24.get$arr$(78)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1090590eNS c1090590eNS = new C1090590eNS(null, null, null, null);
        Lazy lazy = LongPressPanelModuleConfig.LIZ;
        c1090590eNS.LJI((List) LongPressPanelModuleConfig.LIZIZ.getValue());
        c1090590eNS.LJII((List) LongPressPanelModuleConfig.LIZJ.getValue());
        c1090590eNS.LJFF((List) LongPressPanelModuleConfig.LIZLLL.getValue());
        c1090590eNS.LJ((List) LongPressPanelModuleConfig.LJ.getValue());
        return c1090590eNS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int i;
        if (PadPIPServiceImpl.LIZIZ().LJIIJJI()) {
            if (((Boolean) BgPlaySwPositionConfig.LIZ.getValue()).booleanValue()) {
                int iIntValue = ((Number) BgPlaySwPositionConfig.LIZIZ.getValue()).intValue();
                if (iIntValue != 1 && iIntValue == 2) {
                    i = 2405;
                } else {
                    i = 2985;
                }
            } else {
                i = 2570;
            }
        } else {
            i = 2980;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            ABManager aBManager = ABManager.getInstance();
            LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData = LPPFunctionConfig.LIZ;
            LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData2 = (LPPFunctionConfig.LPPFunctionConfigData) aBManager.getValueSafely(true, "lpp_function_config", 31744, LPPFunctionConfig.LPPFunctionConfigData.class, lPPFunctionConfigData);
            if (lPPFunctionConfigData2 == null) {
                LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData3 = LPPFunctionConfig.LIZ;
                return lPPFunctionConfigData;
            }
            return lPPFunctionConfigData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.exp1.LPPFunctionConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData4 = LPPFunctionConfig.LIZ;
            return LPPFunctionConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1091360eOh c1091360eOh = LPPFunctionConfigV2.LIZ;
            C1091360eOh c1091360eOh2 = (C1091360eOh) aBManager.getValueSafely(true, "lpp_function_config_v2", 31744, C1091360eOh.class, c1091360eOh);
            if (c1091360eOh2 == null) {
                C1091360eOh c1091360eOh3 = LPPFunctionConfigV2.LIZ;
                return c1091360eOh;
            }
            return c1091360eOh2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.exp1.LPPFunctionConfigV2$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1091360eOh c1091360eOh4 = LPPFunctionConfigV2.LIZ;
            return LPPFunctionConfigV2.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            ABManager aBManager = ABManager.getInstance();
            LPPFunctionReverseConfig.LPPFunctionReverseConfigData lPPFunctionReverseConfigData = LPPFunctionReverseConfig.LIZ;
            LPPFunctionReverseConfig.LPPFunctionReverseConfigData lPPFunctionReverseConfigData2 = (LPPFunctionReverseConfig.LPPFunctionReverseConfigData) aBManager.getValueSafely(true, "lpp_function_reverse_config", 31744, LPPFunctionReverseConfig.LPPFunctionReverseConfigData.class, lPPFunctionReverseConfigData);
            if (lPPFunctionReverseConfigData2 == null) {
                LPPFunctionReverseConfig.LPPFunctionReverseConfigData lPPFunctionReverseConfigData3 = LPPFunctionReverseConfig.LIZ;
                return lPPFunctionReverseConfigData;
            }
            return lPPFunctionReverseConfigData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.exp1.LPPFunctionReverseConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            LPPFunctionReverseConfig.LPPFunctionReverseConfigData lPPFunctionReverseConfigData4 = LPPFunctionReverseConfig.LIZ;
            return LPPFunctionReverseConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        boolean z;
        if (!((Boolean) VisionSearchLongPressForPicCommentInner.LIZ.getValue()).booleanValue() && !((Boolean) VisionSearchLongPressForPicCommentOuter.LIZ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1081040e83 c1081040e83 = SharePanelWeChatFriendConfigSettings.LIZ;
            C1081040e83 c1081040e832 = (C1081040e83) settingsManager.getValueSafely("wechat_config_in_share_panel", C1081040e83.class, c1081040e83);
            if (c1081040e832 != null) {
                return c1081040e832;
            }
            return c1081040e83;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.dif.sha3.SharePanelWeChatFriendConfigSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return SharePanelWeChatFriendConfigSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            return (C1070130dqS) SettingsManager.getInstance().getValueSafely("story_feed_clickable_name_config", C1070130dqS.class, StoryFeedClickableNameSettings.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.wat6.exp1.StoryFeedClickableNameSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StoryFeedClickableNameSettings.LIZ.getClass();
            return StoryFeedClickableNameSettings.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1070410dqu c1070410dqu = GeneralNoticeMigrationSetting.LIZ;
            C1070410dqu c1070410dqu2 = (C1070410dqu) settingsManager.getValueSafely("im_mark_move_notice_setting", C1070410dqu.class, c1070410dqu);
            if (c1070410dqu2 != null) {
                return c1070410dqu2;
            }
            return c1070410dqu;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ab.GeneralNoticeMigrationSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return GeneralNoticeMigrationSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        VerifySchoolManager.LIZ.getClass();
        LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(Transformations.map((LiveData) VerifySchoolManager.LIZIZ.getValue(), AFLambdaS382S0000000_24.get$arr$(117)));
        liveDataDistinctUntilChanged.observeForever(new C907803Zx(AFLambdaS382S0000000_24.get$arr$(118)));
        return liveDataDistinctUntilChanged;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        List<String> listLJ = ShareHelper.LJ();
        ArrayList arrayList = (ArrayList) listLJ;
        if (!arrayList.contains("douyin_group_psw")) {
            arrayList.add(0, "douyin_group_psw");
        }
        String str = MicroAppShareToDailyChannel.a;
        String str2 = MicroAppShareToDailyChannel.a;
        if (!arrayList.contains(str2)) {
            String str3 = ImChannel.k;
            arrayList.add(arrayList.indexOf(ImChannel.k) + 1, str2);
        }
        return listLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.privateSetting.getValue(), ChannelKey.delete.getValue(), ChannelKey.enterpriseTop.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((Boolean) CmtFastReplyOptDelegate.LIZIZ.getValue()).booleanValue()) {
            iRoundToInt = C19448610wD.LJFF(iRoundToInt);
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((Boolean) CmtFastReplyOptDelegate.LIZIZ.getValue()).booleanValue()) {
            iRoundToInt = C19448610wD.LJFF(iRoundToInt);
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((Boolean) CmtFastReplyOptDelegate.LIZIZ.getValue()).booleanValue()) {
            iRoundToInt = C19448610wD.LJFF(iRoundToInt);
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((Boolean) LightInteractionStableHelper.LIZJ.getValue()).booleanValue()) {
            iRoundToInt = C19452010wl.LIZIZ.LIZIZ().LJFF(iRoundToInt, LargeFontRule.MAX_130);
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (((Boolean) LightInteractionStableHelper.LIZJ.getValue()).booleanValue()) {
            iRoundToInt = C19452010wl.LIZIZ.LIZIZ().LJFF(iRoundToInt, LargeFontRule.MAX_130);
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Keva keva = C1091760ePL.LIZ;
        C1091760ePL.LIZ.storeStringArray("key_f2_popup_show_time_list", (String[]) new ArrayList().toArray(new String[0]));
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, "清除缓存成功");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.familiar_recommend.getValue(), ChannelKey.copyToken.getValue(), ChannelKey.report.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.dislike.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.delete.getValue(), ChannelKey.enterpriseTop.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        C1061630dck[] c1061630dckArr;
        C407150Fr4[] c407150Fr4Arr = new C407150Fr4[3];
        c407150Fr4Arr[0] = new C407150Fr4(new C1061630dck[]{new C1061630dck("forward_comment_as_story", null), new C1061630dck("copy", null), new C1061630dck("save_image", null)});
        c407150Fr4Arr[1] = new C407150Fr4(new C1061630dck[]{new C1061630dck("report", null), new C1061630dck("delete", null), new C1061630dck("comment_permission", null)});
        if (((Boolean) VisualSearchLongPressForPicComment.LIZ.getValue()).booleanValue()) {
            c1061630dckArr = new C1061630dck[]{new C1061630dck("im", null), new C1061630dck("video_reply", null), new C1061630dck("search", null), new C1061630dck("visual_search", null)};
        } else {
            c1061630dckArr = new C1061630dck[]{new C1061630dck("im", null), new C1061630dck("video_reply", null), new C1061630dck("search", null)};
        }
        c407150Fr4Arr[2] = new C407150Fr4(c1061630dckArr);
        return new C1064620dhZ(c407150Fr4Arr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Set set;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0CX8 c0cx8 = MusicCardLPPSettings.LIZ;
        C0CX8 c0cx82 = (C0CX8) settingsManager.getValueSafely("music_card_longpress_config", C0CX8.class, c0cx8);
        if (c0cx82 == null) {
            C0CX8 c0cx83 = MusicCardLPPSettings.LIZ;
        } else {
            c0cx8 = c0cx82;
        }
        List<String> listLIZIZ = c0cx8.LIZIZ();
        if (listLIZIZ == null || (set = CollectionsKt___CollectionsKt.toSet(listLIZIZ)) == null) {
            return SetsKt__SetsKt.setOf((Object[]) new String[]{LPPShareSpace.PRIORITY_FORWARD_2_STORY.getToken(), LPPFeedbackAndControlSpace.PRIORITY_FORWARD_2_STORY.getToken(), LPPInteractiveSpace.PRIORITY_FORWARD_2_STORY.getToken(), LPPPanelSpace.PRIORITY_TEMP_2_STORY.getToken(), LPPInteractiveSpace.PRIORITY_FORWARD_2_FRIEND.getToken(), LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PAD.getToken(), LPPFeedbackAndControlSpace.PRIORITY_CONTROL_SPEED.getToken(), LPPFeedbackAndControlSpace.PRIORITY_CONTROL_SPEED_HIGH.getToken(), LPPFeedbackAndControlSpace.PRIORITY_SPEED_SWITCH.getToken(), LPPFeedbackAndControlSpace.PRIORITY_DISLIKE_VIDEO.getToken(), LPPFeedbackAndControlSpace.PRIORITY_CREATE_GROUP_SHARE.getToken(), LPPConfigSpace.PRIORITY_SPECIAL_FOLLOW.getToken(), LPPConfigSpace.PRIORITY_CANCEL_FOLLOW.getToken(), LPPFeedbackAndControlSpace.PRIORITY_CLEAN_MODE.getToken(), LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PHONE.getToken(), LPPFeedbackAndControlSpace.PRIORITY_LISTEN_LATER.getToken(), LPPFeedbackAndControlSpace.PRIORITY_LISTEN_AWEME.getToken(), LPPShareSpace.PRIORITY_FAMILIAR_RECOMMEND.getToken()});
        }
        return set;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        Set set;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0CX8 c0cx8 = MusicCardLPPSettings.LIZ;
        C0CX8 c0cx82 = (C0CX8) settingsManager.getValueSafely("music_card_longpress_config", C0CX8.class, c0cx8);
        if (c0cx82 == null) {
            C0CX8 c0cx83 = MusicCardLPPSettings.LIZ;
        } else {
            c0cx8 = c0cx82;
        }
        List<String> listLIZ = c0cx8.LIZ();
        if (listLIZ != null && (set = CollectionsKt___CollectionsKt.toSet(listLIZ)) != null) {
            return set;
        }
        return SetsKt__SetsKt.setOf((Object[]) new String[]{LPPConfigModuleId.TO_STORY.getId(), LPPConfigModuleId.TO_FRIEND.getId(), LPPConfigModuleId.AUTO_FEED_PAD.getId(), LPPConfigModuleId.SPEED.getId(), LPPConfigModuleId.DISLIKE.getId(), LPPConfigModuleId.CREATE_GROUP_SHARE.getId(), LPPConfigModuleId.SPECIAL_FOLLOW.getId(), LPPConfigModuleId.UNFOLLOW.getId(), LPPConfigModuleId.CLEAN_MODE.getId(), LPPConfigModuleId.AUTO_FEED.getId(), LPPConfigModuleId.LISTEN_LATER.getId(), LPPConfigModuleId.BG_PLAY.getId(), LPPConfigModuleId.FAMILIAR_RECOMMEND.getId()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        ShareFunctionKey shareFunctionKey = ShareFunctionKey.COPY_LINK;
        ShareFunctionKey shareFunctionKey2 = ShareFunctionKey.QR_CODE;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.DOU_PLUS.getFunctionKey(), ShareFunctionKey.DOU_SHOP.getFunctionKey(), ShareFunctionKey.LOCAL_PROMOTION.getFunctionKey(), shareFunctionKey.getFunctionKey(), ShareFunctionKey.F2F.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), shareFunctionKey2.getFunctionKey(), ShareFunctionKey.MORE.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.AWEME_DESKTOP.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey(), ShareFunctionKey.ANALYSIS.getFunctionKey());
        int iIndexOf = listMutableListOf.indexOf(shareFunctionKey.getFunctionKey());
        Lazy lazy = JxSharePanelQrExp.LIZ;
        if (Intrinsics.areEqual(lazy.getValue(), "3") && iIndexOf > -1) {
            listMutableListOf.remove(shareFunctionKey2.getFunctionKey());
            listMutableListOf.add(iIndexOf, shareFunctionKey2.getFunctionKey());
        } else if (Intrinsics.areEqual(lazy.getValue(), "4") && iIndexOf > -1) {
            listMutableListOf.remove(shareFunctionKey2.getFunctionKey());
            listMutableListOf.add(iIndexOf + 1, shareFunctionKey2.getFunctionKey());
            return listMutableListOf;
        }
        return listMutableListOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS322S0000000_24 aFLambdaS322S0000000_24) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), C1084680eDv.class), TuplesKt.to(ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), RecommendFriendFunction.class), TuplesKt.to(ShareFunctionKey.DISLIKE.getFunctionKey(), C1085150eEg.class), TuplesKt.to(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), C1084720eDz.class), TuplesKt.to(ShareFunctionKey.CREATE_GROUP.getFunctionKey(), C1084690eDw.class), TuplesKt.to(ShareFunctionKey.F2F.getFunctionKey(), C1384690m1o.class), TuplesKt.to(ShareFunctionKey.QR_CODE.getFunctionKey(), C1085740eFd.class), TuplesKt.to(ShareFunctionKey.GROUP_QR_CODE.getFunctionKey(), C1087370eIG.class), TuplesKt.to(ShareFunctionKey.DOWNLOAD.getFunctionKey(), C1088470eK2.class), TuplesKt.to(ShareFunctionKey.COPY_LINK.getFunctionKey(), C1084790eE6.class), TuplesKt.to(ShareFunctionKey.DUET.getFunctionKey(), C1088480eK3.class), TuplesKt.to(ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), C1087380eIH.class), TuplesKt.to(ShareFunctionKey.DOU_PLUS.getFunctionKey(), C1088020eJJ.class), TuplesKt.to(ShareFunctionKey.DOU_SHOP.getFunctionKey(), C1087950eJC.class), TuplesKt.to(ShareFunctionKey.LOCAL_PROMOTION.getFunctionKey(), C1087930eJA.class), TuplesKt.to(ShareFunctionKey.PERMISSION.getFunctionKey(), C1087760eIt.class), TuplesKt.to(ShareFunctionKey.REEDIT.getFunctionKey(), C1087790eIw.class), TuplesKt.to(ShareFunctionKey.DELETE.getFunctionKey(), C1085240eEp.class), TuplesKt.to(ShareFunctionKey.TOP.getFunctionKey(), C1084820eE9.class), TuplesKt.to(ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey(), C1086940eHZ.class), TuplesKt.to(ShareFunctionKey.ANALYSIS.getFunctionKey(), C1085940eFx.class), TuplesKt.to(ShareFunctionKey.SHARE_COPY_TOKEN.getFunctionKey(), C1085370eF2.class), TuplesKt.to(ShareFunctionKey.IM_SHARE_GROUP_NUMBER.getFunctionKey(), C1087310eIA.class), TuplesKt.to(ShareFunctionKey.MAKE_GROUP_PUBLIC.getFunctionKey(), C1087280eI7.class), TuplesKt.to(ShareFunctionKey.SAVE_LOCAL.getFunctionKey(), C1084880eEF.class), TuplesKt.to(ShareFunctionKey.QQ.getFunctionKey(), C1087120eHr.class), TuplesKt.to(ShareFunctionKey.WEXIN.getFunctionKey(), C1087140eHt.class), TuplesKt.to(ShareFunctionKey.WEXIN_OVERSEA.getFunctionKey(), C1087140eHt.class), TuplesKt.to(ShareFunctionKey.QQ_ZONE.getFunctionKey(), C1087130eHs.class), TuplesKt.to(ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), C1087150eHu.class), TuplesKt.to(ShareFunctionKey.WEIBO.getFunctionKey(), C1087110eHq.class), TuplesKt.to(ShareFunctionKey.LARK.getFunctionKey(), C1085890eFs.class), TuplesKt.to(ShareFunctionKey.TOUTIAO.getFunctionKey(), C1085870eFq.class), TuplesKt.to(ShareFunctionKey.AD_LIKE.getFunctionKey(), C1085130eEe.class), TuplesKt.to(ShareFunctionKey.AD_DISLIKE.getFunctionKey(), C1085110eEc.class), TuplesKt.to(ShareFunctionKey.MORE.getFunctionKey(), C1087160eHv.class), TuplesKt.to(ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), C1084860eED.class), TuplesKt.to(ShareFunctionKey.AWEME_DESKTOP.getFunctionKey(), C1123400fEN.class), TuplesKt.to(ShareFunctionKey.REUSE_STICKER.getFunctionKey(), C1087440eIN.class), TuplesKt.to(ShareFunctionKey.REUSE_MV_TEMPLATE.getFunctionKey(), C1087840eJ1.class), TuplesKt.to(ShareFunctionKey.ADD_CHAPTER.getFunctionKey(), C1088530eK8.class), TuplesKt.to(ShareFunctionKey.REPORT.getFunctionKey(), C1085220eEn.class), TuplesKt.to(ShareFunctionKey.REWARD.getFunctionKey(), C1084760eE3.class), TuplesKt.to(ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey(), C1088430eJy.class), TuplesKt.to(ShareFunctionKey.INSTAGRAM_DIRECT.getFunctionKey(), C1086070eGA.class), TuplesKt.to(ShareFunctionKey.INSTAGRAM.getFunctionKey(), C1088490eK4.class), TuplesKt.to(ShareFunctionKey.WHATSAPP.getFunctionKey(), C1086140eGH.class), TuplesKt.to(ShareFunctionKey.FACEBOOK.getFunctionKey(), C1086110eGE.class), TuplesKt.to(ShareFunctionKey.EDIT_MUSIC.getFunctionKey(), C1090340eN3.class), TuplesKt.to(ShareFunctionKey.AI_NOTE.getFunctionKey(), C1084700eDx.class), TuplesKt.to(ShareFunctionKey.TEMPLATE_REPORT.getFunctionKey(), C1086710eHC.class));
    }
}
