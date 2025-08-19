package kotlin.jvm.internal;

import X.AbstractC1306500jzh;
import X.AbstractC1309450k4S;
import X.C020P;
import X.C03I7;
import X.C04EG;
import X.C06RF;
import X.C08SH;
import X.C0LYE;
import X.C0XNL;
import X.C0XUE;
import X.C1090720eNf;
import X.C10GH;
import X.C1298460jmj;
import X.C1299400joF;
import X.C1303840jvP;
import X.C1305130jxU;
import X.C1305620jyH;
import X.C1307500k1J;
import X.C1307540k1N;
import X.C1308740k3J;
import X.C1309640k4l;
import X.C1311870k8M;
import X.C1312150k8o;
import X.C1313280kAd;
import X.C1314060kBt;
import X.C1314690kCu;
import X.C1315910kEs;
import X.C1318760kJT;
import X.C1322650kPk;
import X.C1326950kWg;
import X.C1327170kX2;
import X.C1333250kgq;
import X.C1333810khk;
import X.C1334550kiw;
import X.C1336000klH;
import X.C1336800kmZ;
import X.C1337670kny;
import X.C1338700kpd;
import X.C1341180ktd;
import X.C1341410ku0;
import X.C1342040kv1;
import X.C1342830kwI;
import X.C1343040kwd;
import X.C1669780tRd;
import X.C16DU;
import X.C19362510iK;
import X.C20728115x6;
import X.C2153308Oy;
import X.C2207371BKq;
import X.C2227308hI;
import X.C2271821DpJ;
import X.C2337808z7;
import X.C512640Jwp;
import X.C934320aJP;
import X.InterfaceC1214170ham;
import X.InterfaceC1302190jsk;
import X.InterfaceC1303900jvV;
import X.InterfaceC1312240k8x;
import X.InterfaceC1314110kBy;
import X.InterfaceC1314980kDN;
import X.InterfaceC1327330kXI;
import X.InterfaceC1334110kiE;
import X.InterfaceC1334560kix;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341570kuG;
import X.InterfaceC1658006Ul;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS20S0400000_33;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import Y.AObjectS733S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.alligator.tools.now.camera.shoot.gesture.NowCameraGestureLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.base.AwemeDitoBaseActivity;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.vp.DisLikeCoverVHPresenter;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.bridge.common.MusicCollectMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.UserFollowMethod;
import com.ss.android.ugc.aweme.c2recommend.helper.C2RecommendGestureFrameLayout;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendController;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.ChallengeShareDelegate;
import com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig;
import com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment;
import com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelFragment;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$1$1;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$touchListener$1;
import com.ss.android.ugc.aweme.collection.FeedCollectView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.PendantImages;
import com.ss.android.ugc.aweme.compliance.api.interfaces.PendantSettings;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupStyle23DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeQuickEntranceSwitchHelper;
import com.ss.android.ugc.aweme.compliance.protection.widgets.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.experiment.CollectLongPressExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LoadingAnimDelayHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.FeedVideoRedPacketLynxPanelActivity;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.FeedVideoRedPacketLynxPanelFragment;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.ui.FeedVideoRedPacketLynxTemplateView;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotTopNLabel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.plugin.xground.ground.XGroundServiceImpl;
import com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFlowParam;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileTabGuideFillManager;
import com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationAdapter;
import com.ss.android.ugc.aweme.profile.guide.flow.location.view.ProfileGuideFillFlowLocationMainView;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView;
import com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.Publish;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserInfoTaskHorizontalCardExp;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserTaskHorizonCardSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.more.share.ShareServiceWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.activity.TeenLandscapeFeedActivity;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy;
import com.ss.android.ugc.aweme.teen.homepage.ui.widget.ScrollableViewPager;
import com.ss.android.ugc.aweme.teen.homepage.uitls.HomePageSearchViewHelper;
import com.ss.android.ugc.aweme.teen.homepage.uitls.PublishGuideAnimationHelper;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.notice.api.TeenNoticeApi;
import com.ss.android.ugc.aweme.teen.notice.message.TeenNoticeMoreFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultGeneralFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.mob.GeneralSearchMobShowController;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.SingleVideoItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.CollectActionViewHelperQuickWrapper;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.CollectViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.LikeActionViewHelperQuickWrapper;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.LikeViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.SingleViewActionViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import com.ss.android.ugc.aweme.tools.external.DefaultToolsExternalFlavorServiceImpl;
import com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicPlayerViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailStatusViewHolder;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS147S0400000_28;
import kotlin.jvm.internal.ALambdaS53S1000000_2;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS79S1000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes22.dex */
public class ALambdaS553S0200000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1090720eNf c1090720eNf, LPPTimingCloseModule lPPTimingCloseModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1090720eNf;
        this.l1 = lPPTimingCloseModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1312150k8o c1312150k8o, TeenLandscapeFeedActivity teenLandscapeFeedActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1312150k8o;
        this.l1 = teenLandscapeFeedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1315910kEs c1315910kEs, ComplianceSetting complianceSetting, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1315910kEs;
        this.l0 = complianceSetting;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1322650kPk c1322650kPk, BaseHalfPopupStyle23DialogFragment baseHalfPopupStyle23DialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1322650kPk;
        this.l1 = baseHalfPopupStyle23DialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(InterfaceC1327330kXI interfaceC1327330kXI, ProfileTabGuideFillManager profileTabGuideFillManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1327330kXI;
        this.l1 = profileTabGuideFillManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1341180ktd c1341180ktd, C10GH c10gh, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1341180ktd;
        this.l1 = c10gh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(InterfaceC1341570kuG interfaceC1341570kuG, CollectAction collectAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1341570kuG;
        this.l0 = collectAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(InterfaceC1341570kuG interfaceC1341570kuG, InterfaceC1341570kuG interfaceC1341570kuG2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = interfaceC1341570kuG;
        this.l1 = interfaceC1341570kuG2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1342830kwI c1342830kwI, NewFaceStickerBean newFaceStickerBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1342830kwI;
        this.l0 = newFaceStickerBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1343040kwd c1343040kwd, NewFaceStickerBean newFaceStickerBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1343040kwd;
        this.l0 = newFaceStickerBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C1669780tRd c1669780tRd, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1669780tRd;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C19362510iK c19362510iK, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19362510iK;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(C16DU c16du, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c16du;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(Activity activity, Activity activity2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C1299400joF c1299400joF, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1299400joF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C1314060kBt c1314060kBt, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1314060kBt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C1315910kEs c1315910kEs, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1315910kEs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C1326950kWg c1326950kWg, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1326950kWg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C2207371BKq c2207371BKq, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c2207371BKq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, NowCameraGestureLayout nowCameraGestureLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = nowCameraGestureLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, MusicCollectMethod musicCollectMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = musicCollectMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, UserFollowMethod userFollowMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = userFollowMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c2RecommendGestureFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, TrendsDetailStatusViewHolder trendsDetailStatusViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = trendsDetailStatusViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(Context context, Context context2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = context;
        this.l0 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(View view, DisLikeCoverVHPresenter disLikeCoverVHPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = disLikeCoverVHPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(View view, SingleVideoItemDelegate singleVideoItemDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = singleVideoItemDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(View view, SingleViewActionViewHelper singleViewActionViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = singleViewActionViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FragmentActivity fragmentActivity, C1336000klH c1336000klH, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l0 = c1336000klH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(ChallengeRecommendController challengeRecommendController, LiveCircleItem liveCircleItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = challengeRecommendController;
        this.l0 = liveCircleItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(ChallengeShareDelegate challengeShareDelegate, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = challengeShareDelegate;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FeedCollectView feedCollectView, FeedCollectPresenterV2 feedCollectPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedCollectView;
        this.l1 = feedCollectPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenModeSettingResp teenModeSettingResp, TeenHomePageFragment teenHomePageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenModeSettingResp;
        this.l1 = teenHomePageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(DmtStatusViewDialog dmtStatusViewDialog, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = dmtStatusViewDialog;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(DmtStatusViewDialog dmtStatusViewDialog, DmtStatusViewDialog dmtStatusViewDialog2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = dmtStatusViewDialog;
        this.l1 = dmtStatusViewDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(ComplianceSetting complianceSetting, C1315910kEs c1315910kEs, int i) {
        super(0);
        this.$t = i;
        this.l0 = complianceSetting;
        this.l1 = c1315910kEs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(LoadingAnimDelayHelper loadingAnimDelayHelper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = loadingAnimDelayHelper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(LPPTimingCloseModule lPPTimingCloseModule, DuxTextView duxTextView, int i) {
        super(0);
        this.$t = i;
        this.l1 = lPPTimingCloseModule;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Aweme aweme, C1333810khk c1333810khk, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c1333810khk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Aweme aweme, TeenBaseFeedViewHolder teenBaseFeedViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = teenBaseFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter, C1334550kiw c1334550kiw, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomVisionSearchEntrancePresenter;
        this.l0 = c1334550kiw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, C1338700kpd c1338700kpd, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedMusicCoverPresenterNew;
        this.l0 = c1338700kpd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MusicCoverView musicCoverView, FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicCoverView;
        this.l1 = feedMusicCoverPresenterNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MusicActivityController musicActivityController, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicActivityController;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FeedVideoRedPacketLynxPanelActivity feedVideoRedPacketLynxPanelActivity, FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedVideoRedPacketLynxPanelActivity;
        this.l0 = feedVideoRedPacketLynxTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(HotSpotTopNLabel hotSpotTopNLabel, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotSpotTopNLabel;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MusicUIPackImageTextView musicUIPackImageTextView, Drawable drawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicUIPackImageTextView;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MusicUIPackImageTextView musicUIPackImageTextView, GradientDrawable gradientDrawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicUIPackImageTextView;
        this.l0 = gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView, Music music, int i) {
        super(0);
        this.$t = i;
        this.l1 = lunaMusicDetailHeadMainMusicView;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MusicDetailHeaderViewHolder musicDetailHeaderViewHolder, Music music, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicDetailHeaderViewHolder;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(CollectEventManager collectEventManager, CollectEventManager<InterfaceC1340790kt0> collectEventManager2, Observer<C1341410ku0<InterfaceC1340790kt0>> observer) {
        super(0);
        this.$t = observer;
        this.l1 = collectEventManager;
        this.l0 = collectEventManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(RecUserHorizontalUserItemView recUserHorizontalUserItemView, RecUserUser recUserUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserHorizontalUserItemView;
        this.l0 = recUserUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(BaseNotice baseNotice, TeenNoticeMoreFragment teenNoticeMoreFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseNotice;
        this.l1 = teenNoticeMoreFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(StickerTitleBarWidget stickerTitleBarWidget, StickerTitleBarWidget stickerTitleBarWidget2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = stickerTitleBarWidget;
        this.l0 = stickerTitleBarWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenBaseFeedPanel teenBaseFeedPanel, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenBaseFeedPanel;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenBaseFeedViewHolder teenBaseFeedViewHolder, C1308740k3J c1308740k3J, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenBaseFeedViewHolder;
        this.l0 = c1308740k3J;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenFeedViewHolder teenFeedViewHolder, C1312150k8o c1312150k8o, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenFeedViewHolder;
        this.l0 = c1312150k8o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(ShareServiceWrapper shareServiceWrapper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareServiceWrapper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenHomePageFragment teenHomePageFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenHomePageFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenMainPageFragment teenMainPageFragment, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenMainPageFragment;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(TeenMainPageFragment teenMainPageFragment, TeenMainPageFragment teenMainPageFragment2, Pair<Boolean, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = teenMainPageFragment;
        this.l0 = teenMainPageFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenMainFragmentProxy teenMainFragmentProxy, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenMainFragmentProxy;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenRecommendFeedFragment teenRecommendFeedFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenRecommendFeedFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TeenSearchResultGeneralFragment teenSearchResultGeneralFragment, GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenSearchResultGeneralFragment;
        this.l0 = generalFeedRecyclerViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(CollectActionViewHelperQuickWrapper collectActionViewHelperQuickWrapper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = collectActionViewHelperQuickWrapper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(LikeActionViewHelperQuickWrapper likeActionViewHelperQuickWrapper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = likeActionViewHelperQuickWrapper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(SearchVideoPlayerViewHelper searchVideoPlayerViewHelper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoPlayerViewHelper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(MAPublishComponent mAPublishComponent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = mAPublishComponent;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(TrendsDetailHeadPresenter trendsDetailHeadPresenter, Music music, int i) {
        super(0);
        this.$t = i;
        this.l1 = trendsDetailHeadPresenter;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Object obj, TeenMainFragmentProxy teenMainFragmentProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
        this.l1 = teenMainFragmentProxy;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
        C1314690kCu.LJ((FragmentActivity) aLambdaS553S0200000_28.l0, (Function1) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        boolean z = TerminalTeenageManagerNew.LIZ;
        TerminalTeenageManagerNew.LIZLLL((FragmentActivity) aLambdaS553S0200000_28.l0, (Function1) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIIJ((C1315910kEs) aLambdaS553S0200000_28.l1, (ComplianceSetting) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
        C1314690kCu.LJ((Activity) aLambdaS553S0200000_28.l0, (Function1) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((Function1) aLambdaS553S0200000_28.l0).invoke((IXrtcSdkService) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        boolean z = TerminalTeenageManagerNew.LIZ;
        TerminalTeenageManagerNew.LIZLLL((Activity) aLambdaS553S0200000_28.l0, (Function1) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((Function1) aLambdaS553S0200000_28.l0).invoke((IXrtcSdkService) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((InterfaceC1341570kuG) aLambdaS553S0200000_28.l1).LIZLLL((CollectAction) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((InterfaceC1341570kuG) aLambdaS553S0200000_28.l1).LJFF((CollectAction) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((InterfaceC1341570kuG) aLambdaS553S0200000_28.l1).LIZJ((CollectAction) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((InterfaceC1341570kuG) aLambdaS553S0200000_28.l0).LJ((Map) aLambdaS553S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((InterfaceC1341570kuG) aLambdaS553S0200000_28.l1).LIZ((CollectAction) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((CollectEventManager) aLambdaS553S0200000_28.l1).LIZIZ.removeObserver((Observer) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((CollectEventManager) aLambdaS553S0200000_28.l1).LIZ.removeObserver((Observer) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final View view = (View) aLambdaS553S0200000_28.l0;
        final SingleVideoItemDelegate singleVideoItemDelegate = (SingleVideoItemDelegate) aLambdaS553S0200000_28.l1;
        return new SearchVideoPlayerViewHelper(view, singleVideoItemDelegate) { // from class: X.0k53
            public final /* synthetic */ View o;
            public final /* synthetic */ SingleVideoItemDelegate p;

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final SmartImageView LJIIIIZZ() {
                return (SmartImageView) this.p.k.getValue();
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final LongPressLayout LJIIJJI() {
                return (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.z_c_res_0x7f0aaad1);
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final FrameLayout LJIIL() {
                return (FrameLayout) this.p.j.getValue();
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final void LJIILLIIL(MotionEvent motionEvent) {
                C1318760kJT c1318760kJT = (C1318760kJT) this.p.h.getValue();
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(motionEvent, "video_player_double_click");
                }
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final void LJIILL(LongPressLayout view2) {
                TeenSearchGeneralFeedOpenHelper teenSearchGeneralFeedOpenHelperLIZ;
                Intrinsics.checkNotNullParameter(view2, "view");
                C2224908gu.LJFF(view2);
                C1310450k64 c1310450k64 = this.b;
                if (c1310450k64 != null && (teenSearchGeneralFeedOpenHelperLIZ = C1310010k5M.LIZ(c1310450k64)) != null) {
                    teenSearchGeneralFeedOpenHelperLIZ.LJIIIIZZ((View) this.p.i.getValue(), this.f, this.g, 0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                this.o = view;
                this.p = singleVideoItemDelegate;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final View view = (View) aLambdaS553S0200000_28.l0;
        final SingleViewActionViewHelper singleViewActionViewHelper = (SingleViewActionViewHelper) aLambdaS553S0200000_28.l1;
        return new CollectViewHelper(view) { // from class: X.0k4f
            @Override // X.AbstractC1309480k4V
            public final View LJIIJJI() {
                return (View) singleViewActionViewHelper.e.getValue();
            }

            @Override // X.AbstractC1309480k4V
            public final TextView LJIIIIZZ() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.e.getValue(), R.id.yfs);
            }

            @Override // X.AbstractC1309480k4V
            public final ImageView LJIIIZ() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.e.getValue(), R.id.yfo);
            }

            @Override // X.AbstractC1309480k4V
            public final LottieAnimationView LJIIJ() {
                return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.e.getValue(), R.id.yfq);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final View view = (View) aLambdaS553S0200000_28.l0;
        final SingleViewActionViewHelper singleViewActionViewHelper = (SingleViewActionViewHelper) aLambdaS553S0200000_28.l1;
        return new LikeViewHelper(view) { // from class: X.0k4h
            @Override // X.AbstractC1309480k4V
            public final View LJIIJJI() {
                return (View) singleViewActionViewHelper.f.getValue();
            }

            @Override // X.AbstractC1309480k4V
            public final TextView LJIIIIZZ() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.f.getValue(), R.id.yfs);
            }

            @Override // X.AbstractC1309480k4V
            public final ImageView LJIIIZ() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.f.getValue(), R.id.yfo);
            }

            @Override // X.AbstractC1309480k4V
            public final LottieAnimationView LJIIJ() {
                return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.f.getValue(), R.id.yfq);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final View view = (View) aLambdaS553S0200000_28.l0;
        final SingleViewActionViewHelper singleViewActionViewHelper = (SingleViewActionViewHelper) aLambdaS553S0200000_28.l1;
        return new AbstractC1309450k4S(view) { // from class: X.0k4g
            @Override // X.AbstractC1309480k4V
            public final LottieAnimationView LJIIJ() {
                return null;
            }

            @Override // X.AbstractC1309480k4V
            public final View LJIIJJI() {
                return (View) singleViewActionViewHelper.g.getValue();
            }

            @Override // X.AbstractC1309480k4V
            public final TextView LJIIIIZZ() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.g.getValue(), R.id.yfs);
            }

            @Override // X.AbstractC1309480k4V
            public final ImageView LJIIIZ() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) singleViewActionViewHelper.g.getValue(), R.id.yfq);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        SearchVideoPlayerViewHelper.LJJI((SearchVideoPlayerViewHelper) aLambdaS553S0200000_28.l1, (Aweme) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((View) aLambdaS553S0200000_28.l0).getContext()), R.layout.__res_0x7f0d2162, ((DisLikeCoverVHPresenter) aLambdaS553S0200000_28.l1).l, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TrendsDetailHeadPresenter trendsDetailHeadPresenter;
        TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel;
        if (!IPadMultiScreenDelegate.INSTANCE.LJIJJ(null) && (trendsDetailMusicPlayerViewModel = (trendsDetailHeadPresenter = (TrendsDetailHeadPresenter) aLambdaS553S0200000_28.l1).LJ) != null) {
            trendsDetailMusicPlayerViewModel.Zk1(trendsDetailHeadPresenter.LIZIZ, (Music) aLambdaS553S0200000_28.l0, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout((Context) aLambdaS553S0200000_28.l0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, ((TrendsDetailStatusViewHolder) aLambdaS553S0200000_28.l1).j));
        return dmtLoadingLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        return Integer.valueOf(((C19362510iK) aLambdaS553S0200000_28.l1).getWidth() - ((int) UIUtils.dip2Px((Context) aLambdaS553S0200000_28.l0, 24.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Object obj = (Context) aLambdaS553S0200000_28.l0;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver((MusicCollectMethod) aLambdaS553S0200000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Object obj = (Context) aLambdaS553S0200000_28.l0;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().removeObserver((MusicCollectMethod) aLambdaS553S0200000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Object obj = (Context) aLambdaS553S0200000_28.l0;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver((UserFollowMethod) aLambdaS553S0200000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Object obj = (Context) aLambdaS553S0200000_28.l0;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().removeObserver((UserFollowMethod) aLambdaS553S0200000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Context context = (Context) aLambdaS553S0200000_28.l0;
        final C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout = (C2RecommendGestureFrameLayout) aLambdaS553S0200000_28.l1;
        return new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0kWy
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                c2RecommendGestureFrameLayout.b = detector.getScaleFactor();
                C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout2 = c2RecommendGestureFrameLayout;
                InterfaceC1327140kWz interfaceC1327140kWz = c2RecommendGestureFrameLayout2.a;
                if (interfaceC1327140kWz != null) {
                    interfaceC1327140kWz.LIZJ(c2RecommendGestureFrameLayout2.b);
                    return false;
                }
                return false;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout2 = c2RecommendGestureFrameLayout;
                c2RecommendGestureFrameLayout2.b = 1.0f;
                if (!c2RecommendGestureFrameLayout2.e) {
                    InterfaceC1327140kWz interfaceC1327140kWz = c2RecommendGestureFrameLayout2.a;
                    if (interfaceC1327140kWz != null) {
                        interfaceC1327140kWz.LIZIZ();
                    }
                    c2RecommendGestureFrameLayout.e = true;
                } else {
                    InterfaceC1327140kWz interfaceC1327140kWz2 = c2RecommendGestureFrameLayout2.a;
                    if (interfaceC1327140kWz2 != null) {
                        interfaceC1327140kWz2.LIZJ(1.0f);
                        return true;
                    }
                }
                return true;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C0LYE c0lye;
        View view = (View) aLambdaS553S0200000_28.l0;
        if (!(view instanceof C0LYE) || (c0lye = (C0LYE) view) == null) {
            return null;
        }
        return new C1333250kgq((RecyclerView) aLambdaS553S0200000_28.l1, c0lye);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Function1 function1 = (Function1) aLambdaS553S0200000_28.l0;
        IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) aLambdaS553S0200000_28.l1;
        Intrinsics.checkNotNull(iXrtcSdkService);
        function1.invoke(iXrtcSdkService);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS553S0200000_28.l0;
        CapcutPanelConfig capcutPanelConfig = (CapcutPanelConfig) aLambdaS553S0200000_28.l1;
        ChoosePopupCapcutPanelFragment choosePopupCapcutPanelFragment = new ChoosePopupCapcutPanelFragment();
        choosePopupCapcutPanelFragment.setPanelConfig(capcutPanelConfig);
        choosePopupCapcutPanelFragment.show(fragmentActivity.getSupportFragmentManager(), "ChoosePopupCapcutPanel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        return ((C1322650kPk) aLambdaS553S0200000_28.l0).LIZLLL.LIZ.get(((BaseHalfPopupStyle23DialogFragment) aLambdaS553S0200000_28.l1).currentSelectedIndex);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity;
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        teenageModeManager.LJIIJJI(fragmentActivity, (C1315910kEs) aLambdaS553S0200000_28.l1, 1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        TeenageModeManagerNew.LJIIJJI(fragmentActivity, (C1315910kEs) aLambdaS553S0200000_28.l1, 1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((DmtStatusViewDialog) aLambdaS553S0200000_28.l0).dismiss();
        Function0 function0 = (Function0) aLambdaS553S0200000_28.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((DmtStatusViewDialog) aLambdaS553S0200000_28.l1).dismiss();
        TeenModeQuickEntranceSwitchHelper.LIZJ((Activity) aLambdaS553S0200000_28.l0, "fast_entrance");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
        Context context = (Context) aLambdaS553S0200000_28.l1;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1314690kCu.LJ((Activity) context, (Function1) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        boolean z = TerminalTeenageManagerNew.LIZ;
        Context context = (Context) aLambdaS553S0200000_28.l1;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        TerminalTeenageManagerNew.LIZLLL((Activity) context, (Function1) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((C1090720eNf) aLambdaS553S0200000_28.l0).L1(C1327170kX2.LIZ(((LPPTimingCloseModule) aLambdaS553S0200000_28.l1).h.LJIJI()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((DuxTextView) aLambdaS553S0200000_28.l0).setText(C1327170kX2.LIZ(((LPPTimingCloseModule) aLambdaS553S0200000_28.l1).h.LJIJI()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Function1 function1 = (Function1) aLambdaS553S0200000_28.l0;
        IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) aLambdaS553S0200000_28.l1;
        Intrinsics.checkNotNull(iXrtcSdkService);
        function1.invoke(iXrtcSdkService);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((DuxTextView) aLambdaS553S0200000_28.l0).setText(C1327170kX2.LIZ(((LPPTimingCloseModule) aLambdaS553S0200000_28.l1).h.LJIJI()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((MusicCoverView) aLambdaS553S0200000_28.l0, ((FeedMusicCoverPresenterNew) aLambdaS553S0200000_28.l1).g1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((MusicCoverView) aLambdaS553S0200000_28.l0, ((FeedMusicCoverPresenterNew) aLambdaS553S0200000_28.l1).p1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1337670kny c1337670kny = C1337670kny.LIZIZ;
        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aLambdaS553S0200000_28.l1;
        C1338700kpd c1338700kpd = (C1338700kpd) aLambdaS553S0200000_28.l0;
        feedMusicCoverPresenterNew.LJJJJL(c1338700kpd);
        return c1337670kny.LIZLLL(c1338700kpd.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((MusicActivityController) aLambdaS553S0200000_28.l1).LJIILIIL = Integer.valueOf(((View) aLambdaS553S0200000_28.l0).getWidth());
        ((MusicActivityController) aLambdaS553S0200000_28.l1).LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        AppJumpEntry.startActivity((Activity) ((Context) aLambdaS553S0200000_28.l0), ((C1299400joF) aLambdaS553S0200000_28.l1).LIZIZ, (Cert) TokenCert.Companion.with("bpea-im_open_location_navigation"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        SmartImageView smartImageView = ((MusicUIPackImageTextView) aLambdaS553S0200000_28.l1).a;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            smartImageView = null;
        }
        smartImageView.setImageDrawable((GradientDrawable) aLambdaS553S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        CollectEventManager collectEventManager = (CollectEventManager) aLambdaS553S0200000_28.l1;
        collectEventManager.LJFF(new ALambdaS553S0200000_28(collectEventManager, (CollectEventManager<InterfaceC1340790kt0>) aLambdaS553S0200000_28.l0, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 62));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        CollectEventManager collectEventManager = (CollectEventManager) aLambdaS553S0200000_28.l1;
        collectEventManager.LJFF(new ALambdaS553S0200000_28(collectEventManager, (CollectEventManager<InterfaceC1340790kt0>) aLambdaS553S0200000_28.l0, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 64));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        final ProfileGuideFillFlowLocationMainView profileGuideFillFlowLocationMainView = (ProfileGuideFillFlowLocationMainView) aLambdaS553S0200000_28.l1;
        return new ProfileGuideFillFlowLocationAdapter(fragmentActivity, "", new InterfaceC1314110kBy() { // from class: X.0kBv
            @Override // X.InterfaceC1314110kBy
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                profileGuideFillFlowLocationMainView.LJ(i, i2, str, str2, z);
            }
        }, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1342830kwI c1342830kwI = (C1342830kwI) aLambdaS553S0200000_28.l1;
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aLambdaS553S0200000_28.l0;
        Bundle bundle = c1342830kwI.d;
        c1342830kwI.getClass();
        return Boolean.valueOf(C1342040kv1.LIZ(c1342830kwI, newFaceStickerBean, bundle));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        C1343040kwd c1343040kwd = (C1343040kwd) aLambdaS553S0200000_28.l1;
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aLambdaS553S0200000_28.l0;
        Bundle bundle = c1343040kwd.d;
        c1343040kwd.getClass();
        return Boolean.valueOf(C1342040kv1.LIZ(c1343040kwd, newFaceStickerBean, bundle));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((Activity) aLambdaS553S0200000_28.l0).finish();
        ((AwemeDitoBaseActivity) aLambdaS553S0200000_28.l1).c = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS553S0200000_28 aLambdaS553S0200000_28) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS553S0200000_28.l0), R.layout.__res_0x7f0d1621, (C2207371BKq) aLambdaS553S0200000_28.l1, false);
        ((C2207371BKq) aLambdaS553S0200000_28.l1).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TrendsDetailHeadPresenter trendsDetailHeadPresenter = (TrendsDetailHeadPresenter) aLambdaS553S0200000_28.l1;
        TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel = trendsDetailHeadPresenter.LJ;
        if (trendsDetailMusicPlayerViewModel != null) {
            trendsDetailMusicPlayerViewModel.Zk1(trendsDetailHeadPresenter.LIZIZ, (Music) aLambdaS553S0200000_28.l0, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Context context = (Context) aLambdaS553S0200000_28.l0;
        final NowCameraGestureLayout nowCameraGestureLayout = (NowCameraGestureLayout) aLambdaS553S0200000_28.l1;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0kRQ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function0<Boolean> onDoubleTap = nowCameraGestureLayout.getOnDoubleTap();
                if (onDoubleTap != null) {
                    return onDoubleTap.invoke().booleanValue();
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<MotionEvent, Boolean> onSingleTap = nowCameraGestureLayout.getOnSingleTap();
                if (onSingleTap != null) {
                    return onSingleTap.invoke(e).booleanValue();
                }
                return super.onSingleTapConfirmed(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                Function4<MotionEvent, MotionEvent, Float, Float, Boolean> onFling = nowCameraGestureLayout.getOnFling();
                if (onFling != null) {
                    return onFling.invoke(motionEvent, e2, Float.valueOf(f), Float.valueOf(f2)).booleanValue();
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NowCameraGestureLayout$gestureDetector$2_invoke");
        return new GestureDetectorCompat(context, simpleOnGestureListener, transmitHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Context context = (Context) aLambdaS553S0200000_28.l0;
        final NowCameraGestureLayout nowCameraGestureLayout = (NowCameraGestureLayout) aLambdaS553S0200000_28.l1;
        ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0kRR
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                float currentSpan = detector.getCurrentSpan() - detector.getPreviousSpan();
                Function2<Float, Float, Boolean> onScale = nowCameraGestureLayout.getOnScale();
                if (onScale != null) {
                    return onScale.invoke(Float.valueOf(currentSpan), Float.valueOf(detector.getScaleFactor())).booleanValue();
                }
                return false;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NowCameraGestureLayout$scaleDetector$2_invoke");
        return new ScaleGestureDetector(context, onScaleGestureListener, transmitHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        DuxTextView duxTextView = new DuxTextView((Context) aLambdaS553S0200000_28.l0, null, 0);
        TrendsDetailStatusViewHolder trendsDetailStatusViewHolder = (TrendsDetailStatusViewHolder) aLambdaS553S0200000_28.l1;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-1, trendsDetailStatusViewHolder.j));
        duxTextView.setGravity(17);
        duxTextView.setTextSpec(DuxTextView.TextSpec.H4S);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        duxTextView.setText(R.string.load_status_click_retry);
        return duxTextView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        DuxTextView duxTextView = new DuxTextView((Context) aLambdaS553S0200000_28.l0, null, 0);
        TrendsDetailStatusViewHolder trendsDetailStatusViewHolder = (TrendsDetailStatusViewHolder) aLambdaS553S0200000_28.l1;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-1, trendsDetailStatusViewHolder.j));
        duxTextView.setGravity(17);
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        duxTextView.setText(R.string.__res_0x7f11226e);
        return duxTextView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ((ChallengeRecommendController) aLambdaS553S0200000_28.l1).LIZIZ.LIZIZ((LiveCircleItem) aLambdaS553S0200000_28.l0);
        ((ChallengeRecommendController) aLambdaS553S0200000_28.l1).LIZLLL.onNext((LiveCircleItem) aLambdaS553S0200000_28.l0);
        ((ChallengeRecommendController) aLambdaS553S0200000_28.l1).LIZJ.onNext(new Challenge());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        int i = ((ChallengeShareDelegate) aLambdaS553S0200000_28.l1).c;
        if (i > 0) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS553S0200000_28.l0, i);
        }
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS553S0200000_28.l0, R.id.x1q);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS553S0200000_28.l1;
        C1336000klH config = (C1336000klH) aLambdaS553S0200000_28.l0;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(config, "config");
        ChoosePopupListPanelFragment choosePopupListPanelFragment = new ChoosePopupListPanelFragment();
        choosePopupListPanelFragment.setConfig$follow_shot_impl_release(config);
        choosePopupListPanelFragment.show(fragmentActivity.getSupportFragmentManager(), "ChoosePopupListPanel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LJIILJJIL((ComplianceSetting) aLambdaS553S0200000_28.l0);
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            C020P.LIZ("ComplianceManager getComplianceSettingWithCallback onSuccess.");
            ComplianceServiceProvider.teenModeService().processComplianceSettings((C1315910kEs) aLambdaS553S0200000_28.l1, (ComplianceSetting) aLambdaS553S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        String aid = null;
        QmiHandler.removeCallbacksAndMessages2(((LoadingAnimDelayHelper) aLambdaS553S0200000_28.l1).LIZ, null);
        ((LinkedHashMap) ((LoadingAnimDelayHelper) aLambdaS553S0200000_28.l1).LIZIZ).clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((LoadingAnimDelayHelper) aLambdaS553S0200000_28.l1);
        sb.append(" onStopAllAnimation awemeId ");
        Aweme aweme = (Aweme) aLambdaS553S0200000_28.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((HotSpotTopNLabel) aLambdaS553S0200000_28.l1).a.getValue(), R.id._3go_res_0x7f0abf64);
        String str = HotSpotUtils.LIZ;
        textView.setTypeface(HotSpotUtils.LIZIZ(((ViewGroup) aLambdaS553S0200000_28.l0).getContext()));
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        SmartImageView smartImageView = ((MusicUIPackImageTextView) aLambdaS553S0200000_28.l1).b;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            smartImageView = null;
        }
        smartImageView.setImageDrawable((Drawable) aLambdaS553S0200000_28.l0);
        SmartImageView smartImageView3 = ((MusicUIPackImageTextView) aLambdaS553S0200000_28.l1).b;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
        } else {
            smartImageView2 = smartImageView3;
        }
        smartImageView2.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # initXRtcIfNeed_5, onFailure scene=");
        sb.append((InitScene) aLambdaS553S0200000_28.l0);
        sb.append(" failed");
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        InterfaceC1302190jsk interfaceC1302190jsk = (InterfaceC1302190jsk) aLambdaS553S0200000_28.l1;
        if (interfaceC1302190jsk != null) {
            interfaceC1302190jsk.onFailed(0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$66(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        if (((C1341180ktd) aLambdaS553S0200000_28.l0).LIZIZ.getCollectStatus() == 0) {
            Function0<Unit> function0 = ((C1341180ktd) aLambdaS553S0200000_28.l0).LJFF;
            if (function0 != null) {
                function0.invoke();
                return Unit.INSTANCE;
            }
            return null;
        }
        if (((C1341180ktd) aLambdaS553S0200000_28.l0).LJ) {
            final C10GH c10gh = (C10GH) aLambdaS553S0200000_28.l1;
            ThreadUtils.LIZJ(150L, new Runnable() { // from class: X.0ku2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c10gh.LJ();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$67(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        if (((C1341180ktd) aLambdaS553S0200000_28.l0).LIZIZ.getCollectStatus() == 0) {
            Function0<Unit> function0 = ((C1341180ktd) aLambdaS553S0200000_28.l0).LJFF;
            if (function0 != null) {
                function0.invoke();
                return Unit.INSTANCE;
            }
            return null;
        }
        if (((C1341180ktd) aLambdaS553S0200000_28.l0).LJ) {
            return (C10GH) aLambdaS553S0200000_28.l1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # initXRtcIfNeed_6, onExecute scene=");
        sb.append((InitScene) aLambdaS553S0200000_28.l0);
        sb.append(" failed");
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        InterfaceC1302190jsk interfaceC1302190jsk = (InterfaceC1302190jsk) aLambdaS553S0200000_28.l1;
        if (interfaceC1302190jsk != null) {
            interfaceC1302190jsk.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS553S0200000_28.l0;
        ProfileGuideFillFlowLocationAdapter profileGuideFillFlowLocationAdapter = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            final C1314060kBt c1314060kBt = (C1314060kBt) aLambdaS553S0200000_28.l1;
            String str = c1314060kBt.e;
            if (str == null) {
                str = "";
            }
            profileGuideFillFlowLocationAdapter = new ProfileGuideFillFlowLocationAdapter(fragmentActivity, str, new InterfaceC1314110kBy() { // from class: X.0kBu
                @Override // X.InterfaceC1314110kBy
                public final void LIZ(int i, int i2, String str2, String str3, boolean z) {
                    c1314060kBt.LIZJ(i, i2, str2, str3, z);
                }
            }, false);
        }
        return profileGuideFillFlowLocationAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity fragmentActivity;
        TeenBaseFeedPanel teenBaseFeedPanel = (TeenBaseFeedPanel) aLambdaS553S0200000_28.l1;
        Aweme aweme = (Aweme) aLambdaS553S0200000_28.l0;
        if (aweme == null) {
            teenBaseFeedPanel.getClass();
        } else {
            Activity activity = teenBaseFeedPanel.getActivity();
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                ScrollSwitchViewModel.Companion.get(fragmentActivity).setAwemeInfo(aweme);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Aweme aweme = (Aweme) aLambdaS553S0200000_28.l0;
        TeenBaseFeedViewHolder teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) aLambdaS553S0200000_28.l1;
        C1309640k4l c1309640k4l = new C1309640k4l(aweme, teenBaseFeedViewHolder.b, teenBaseFeedViewHolder.c, teenBaseFeedViewHolder.A);
        C1318760kJT c1318760kJT = ((TeenBaseFeedViewHolder) aLambdaS553S0200000_28.l1).z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(c1309640k4l, "feed_item_params_data");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ShareServiceWrapper shareServiceWrapper = (ShareServiceWrapper) aLambdaS553S0200000_28.l1;
        int i = ((Aweme) aLambdaS553S0200000_28.l0).photosCurPos;
        if (i < 0) {
            i = 0;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i));
        InterfaceC1312240k8x interfaceC1312240k8x = shareServiceWrapper.LIZIZ;
        if (interfaceC1312240k8x != null) {
            C20728115x6 c20728115x6 = shareServiceWrapper.LJ;
            c20728115x6.LIZIZ = false;
            interfaceC1312240k8x.LJIIIIZZ(listListOf, c20728115x6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$80(kotlin.jvm.internal.ALambdaS553S0200000_28 r1) {
        /*
            java.lang.Object r0 = r1.l0
            X.0k8o r0 = (X.C1312150k8o) r0
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L2e
            java.lang.Object r0 = r1.l1
            com.ss.android.ugc.aweme.teen.detailfeed.ui.activity.TeenLandscapeFeedActivity r0 = (com.ss.android.ugc.aweme.teen.detailfeed.ui.activity.TeenLandscapeFeedActivity) r0
            com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenLandscapeFeedFragment r0 = r0.c
            if (r0 == 0) goto L2c
            X.0jyd r0 = r0.MV()
            if (r0 == 0) goto L2c
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.d
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
        L20:
            boolean r0 = X.C1311660k81.LIZJ(r0)
            if (r0 != 0) goto L2e
            r0 = 1
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2c:
            r0 = 0
            goto L20
        L2e:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS553S0200000_28.invoke$80(kotlin.jvm.internal.ALambdaS553S0200000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        AbstractC1306500jzh abstractC1306500jzhLIZ;
        View view_$_findCachedViewById = ((TeenMainPageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.qdv);
        if (view_$_findCachedViewById != null && (abstractC1306500jzhLIZ = ((MainBottomTabView) view_$_findCachedViewById).LIZ("TEEN_TAB_PUBLISH")) != null) {
            TeenMainPageFragment teenMainPageFragment = (TeenMainPageFragment) aLambdaS553S0200000_28.l1;
            PublishGuideAnimationHelper publishGuideAnimationHelper = new PublishGuideAnimationHelper((C1307540k1N) abstractC1306500jzhLIZ, (FragmentActivity) aLambdaS553S0200000_28.l0);
            teenMainPageFragment.r = publishGuideAnimationHelper;
            publishGuideAnimationHelper.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Aweme aweme;
        C1303840jvP c1303840jvP;
        ActivityResultCaller activityResultCallerLJJIII;
        Object obj = aLambdaS553S0200000_28.l0;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (c1303840jvP = ((TeenMainFragmentProxy) aLambdaS553S0200000_28.l1).LIZIZ) != null && (activityResultCallerLJJIII = c1303840jvP.LJJIII("teen_page_profile")) != null && (activityResultCallerLJJIII instanceof InterfaceC1303900jvV)) {
            ((InterfaceC1303900jvV) activityResultCallerLJJIII).SB(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        if (!((CollectActionViewHelperQuickWrapper) aLambdaS553S0200000_28.l1).LIZ((Aweme) aLambdaS553S0200000_28.l0) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ((CollectActionViewHelperQuickWrapper) aLambdaS553S0200000_28.l1).LJIIIZ((Aweme) aLambdaS553S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        if (!((LikeActionViewHelperQuickWrapper) aLambdaS553S0200000_28.l1).LIZ((Aweme) aLambdaS553S0200000_28.l0) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ((LikeActionViewHelperQuickWrapper) aLambdaS553S0200000_28.l1).LJIIIZ((Aweme) aLambdaS553S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        String str;
        String str2;
        AsyncQuery asyncQueryLJIIJ = ((C16DU) aLambdaS553S0200000_28.l1).getQuery().LJIIJ(R.id.kk0);
        C16DU c16du = (C16DU) aLambdaS553S0200000_28.l1;
        c16du.getClass();
        StringBuilder sb = StringBuilderCache.get();
        StandardBarInfoStruct standardBarInfoStruct = c16du.q;
        UrlModel urlModel = null;
        if (standardBarInfoStruct != null) {
            str = standardBarInfoStruct.title;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" · ");
        StandardBarInfoStruct standardBarInfoStruct2 = c16du.q;
        if (standardBarInfoStruct2 != null) {
            str2 = standardBarInfoStruct2.text;
        } else {
            str2 = null;
        }
        sb.append(str2);
        asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS553S0200000_28.l0, R.id.kj8);
        StandardBarInfoStruct standardBarInfoStruct3 = ((C16DU) aLambdaS553S0200000_28.l1).q;
        if (standardBarInfoStruct3 != null) {
            urlModel = standardBarInfoStruct3.iconUrl;
        }
        FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        LongPressLayout longPressLayout;
        View viewLJJIJL = ((C1669780tRd) aLambdaS553S0200000_28.l1).getQuery().LJIIJ(R.id.rk__res_0x7f0a745e).LJIJJLI().LJJIJL();
        if (viewLJJIJL != null) {
            View rootView = ((View) aLambdaS553S0200000_28.l0).getRootView();
            if (rootView != null) {
                longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p23);
            } else {
                longPressLayout = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJIJL, ViewUtils.LJIIIIZZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS20S0400000_33((C1669780tRd) aLambdaS553S0200000_28.l1, longPressLayout, viewLJJIJL, (View) aLambdaS553S0200000_28.l0, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        XGroundService xGroundServiceImpl;
        Aweme aweme = (Aweme) aLambdaS553S0200000_28.l0;
        if (aweme != null) {
            C1333810khk c1333810khk = (C1333810khk) aLambdaS553S0200000_28.l1;
            if (aweme != c1333810khk.c) {
                c1333810khk.W();
                C1333810khk c1333810khk2 = (C1333810khk) aLambdaS553S0200000_28.l1;
                Set<String> set = XGroundServiceImpl.LIZIZ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(XGroundService.class, false);
                if (serviceFromMap != null) {
                    xGroundServiceImpl = (XGroundService) serviceFromMap;
                } else {
                    xGroundServiceImpl = new XGroundServiceImpl();
                }
                c1333810khk2.d = xGroundServiceImpl;
                C1333810khk c1333810khk3 = (C1333810khk) aLambdaS553S0200000_28.l1;
                XGroundService xGroundService = c1333810khk3.d;
                if (xGroundService != null) {
                    xGroundService.LIZLLL((Aweme) aLambdaS553S0200000_28.l0, c1333810khk3);
                }
                ((C1333810khk) aLambdaS553S0200000_28.l1).c = (Aweme) aLambdaS553S0200000_28.l0;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Activity activity = ViewUtils.getActivity((Context) aLambdaS553S0200000_28.l0);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        final C934320aJP c934320aJP = (C934320aJP) ViewModelProviders.of(fragmentActivity).get(C934320aJP.class);
        C1326950kWg c1326950kWg = (C1326950kWg) aLambdaS553S0200000_28.l1;
        final AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(c1326950kWg, 61);
        final AObjectS165S0100000_28 aObjectS165S0100000_282 = new AObjectS165S0100000_28(c1326950kWg, 62);
        final AObjectS165S0100000_28 aObjectS165S0100000_283 = new AObjectS165S0100000_28(c1326950kWg, 60);
        final AObjectS165S0100000_28 aObjectS165S0100000_284 = new AObjectS165S0100000_28(c1326950kWg, 63);
        c934320aJP.f.observe(fragmentActivity, aObjectS165S0100000_28);
        c934320aJP.c.observe(fragmentActivity, aObjectS165S0100000_282);
        c934320aJP.e.observe(fragmentActivity, aObjectS165S0100000_283);
        c934320aJP.d.observe(fragmentActivity, aObjectS165S0100000_284);
        MutableLiveData<String> mutableLiveData = c934320aJP.b;
        final C1326950kWg c1326950kWg2 = (C1326950kWg) aLambdaS553S0200000_28.l1;
        mutableLiveData.observe(fragmentActivity, new Observer() { // from class: X.0kWi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (TextUtils.equals((String) obj, c1326950kWg2.c)) {
                    Iterator<AbstractC1326900kWb> it = c1326950kWg2.f.d.iterator();
                    while (it.hasNext()) {
                        it.next().onDestroy();
                    }
                    c934320aJP.f.removeObserver(aObjectS165S0100000_28);
                    c934320aJP.c.removeObserver(aObjectS165S0100000_282);
                    c934320aJP.d.removeObserver(aObjectS165S0100000_284);
                    c934320aJP.e.removeObserver(aObjectS165S0100000_283);
                }
            }
        });
        return c934320aJP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        View view = null;
        try {
            QUIModule qUIModule = (QUIModule) aLambdaS553S0200000_28.l0;
            View view2 = ((QUIManager) aLambdaS553S0200000_28.l1).rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            QUIModule parent = ((QUIModule) aLambdaS553S0200000_28.l0).getParent();
            Intrinsics.checkNotNull(parent);
            return qUIModule.onCreateView(context, (ViewGroup) parent.getView());
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.ui.QUIManager$createView$2", "inv1", "android/view/InflateException", ProfileManager.VERSION);
            QUIModule qUIModule2 = (QUIModule) aLambdaS553S0200000_28.l0;
            View view3 = ((QUIManager) aLambdaS553S0200000_28.l1).rootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view3;
            }
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            QUIModule parent2 = ((QUIModule) aLambdaS553S0200000_28.l0).getParent();
            Intrinsics.checkNotNull(parent2);
            return qUIModule2.onCreateView(context2, (ViewGroup) parent2.getView());
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        MusicDetailPlayerVM musicDetailPlayerVM;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJ()) {
            ((MusicDetailHeaderViewHolder) aLambdaS553S0200000_28.l1).e.LJIILLIIL(true);
            if (iPadMultiScreenDelegate.LJIJJ(null)) {
                ((MusicDetailHeaderViewHolder) aLambdaS553S0200000_28.l1).e.LJIJI();
            } else {
                MusicDetailHeadPresenter musicDetailHeadPresenter = ((MusicDetailHeaderViewHolder) aLambdaS553S0200000_28.l1).e;
                Music music = (Music) aLambdaS553S0200000_28.l0;
                musicDetailHeadPresenter.getClass();
                if (C1336800kmZ.LJIIIIZZ() && musicDetailHeadPresenter.LJIILJJIL && (musicDetailPlayerVM = musicDetailHeadPresenter.LJI) != null) {
                    musicDetailPlayerVM.al1(musicDetailHeadPresenter.LIZ, music, true, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        String tag = ((InterfaceC1327330kXI) aLambdaS553S0200000_28.l0).getTag();
        if (Intrinsics.areEqual(tag, "homepage_post_tab_empty_guide_avatar")) {
            ((ProfileTabGuideFillManager) aLambdaS553S0200000_28.l1).getClass();
            return AbsGuideFillFlowManager.LJIIIIZZ(new String[]{"avatar"}, null);
        }
        if (Intrinsics.areEqual(tag, "homepage_post_tab_empty_guide_nickname")) {
            ProfileGuideFlowParam profileGuideFlowParam = new ProfileGuideFlowParam();
            if (ProfileUserInfoTaskHorizontalCardExp.LIZ()) {
                profileGuideFlowParam.setNickNameHint(ProfileUserTaskHorizonCardSettings.LIZ().LIZJ());
            }
            ((ProfileTabGuideFillManager) aLambdaS553S0200000_28.l1).getClass();
            return AbsGuideFillFlowManager.LJIIIIZZ(new String[]{"nickname"}, profileGuideFlowParam);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        InterfaceC1314980kDN interfaceC1314980kDN;
        KeyEventDispatcher.Component activity = ((TeenFeedViewHolder) aLambdaS553S0200000_28.l1).b.getActivity();
        if (activity instanceof InterfaceC1314980kDN) {
            interfaceC1314980kDN = (InterfaceC1314980kDN) activity;
        } else {
            interfaceC1314980kDN = null;
        }
        boolean z = true;
        if ((interfaceC1314980kDN != null && !interfaceC1314980kDN.LLLLII()) || ((C1312150k8o) aLambdaS553S0200000_28.l0).LJ || !((TeenFeedViewHolder) aLambdaS553S0200000_28.l1).b.isVisible() || C2337808z7.LIZ.size() > 0 || TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) ((TeenFeedViewHolder) aLambdaS553S0200000_28.l1).i.getValue())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MainBottomTabView mainBottomTabView = (MainBottomTabView) ((TeenMainPageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.qdv);
        if (mainBottomTabView != null) {
            mainBottomTabView.LIZLLL("TEEN_TAB_HOME");
        }
        MainBottomTabView mainBottomTabView2 = (MainBottomTabView) ((TeenMainPageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.qdv);
        if (mainBottomTabView2 != null) {
            mainBottomTabView2.LJ("TEEN_TAB_HOME");
        }
        if (Intrinsics.areEqual(((Pair) aLambdaS553S0200000_28.l0).getSecond(), "click_homepage")) {
            MainBottomTabView mainBottomTabView3 = (MainBottomTabView) ((TeenMainPageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.qdv);
            AbstractC1306500jzh abstractC1306500jzhLIZ = null;
            if (mainBottomTabView3 != null) {
                abstractC1306500jzhLIZ = mainBottomTabView3.LIZ("TEEN_TAB_HOME");
            }
            if ((abstractC1306500jzhLIZ instanceof C1307500k1J) && abstractC1306500jzhLIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1306500jzhLIZ, R.id.zvm)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.5f).scaleY(0.5f).setDuration(120L).withEndAction(new Runnable() { // from class: X.03pv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                    }
                }).start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TeenRecommendFeedFragment teenRecommendFeedFragment = (TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1;
        teenRecommendFeedFragment.initStatusView(teenRecommendFeedFragment.getStatusView());
        ((TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1).getStatusView().showOnRefresh(false);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = ((TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1).B;
        LoadMoreFrameLayout loadMoreFrameLayout = null;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.LJI(false, (int) UIUtils.dip2Px(((View) aLambdaS553S0200000_28.l0).getContext(), 49.0f), (int) UIUtils.dip2Px(((View) aLambdaS553S0200000_28.l0).getContext(), 113.0f));
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = ((TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1).B;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        final TeenRecommendFeedFragment teenRecommendFeedFragment2 = (TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1;
        feedSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0jws
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                TeenRecommendFeedFragment.WV(teenRecommendFeedFragment2, true, false, 2);
            }
        });
        LoadMoreFrameLayout loadMoreFrameLayout2 = ((TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1).C;
        if (loadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
        } else {
            loadMoreFrameLayout = loadMoreFrameLayout2;
        }
        final TeenRecommendFeedFragment teenRecommendFeedFragment3 = (TeenRecommendFeedFragment) aLambdaS553S0200000_28.l1;
        loadMoreFrameLayout.setLoadMoreListener(new InterfaceC1658006Ul() { // from class: X.0jwt
            @Override // X.InterfaceC1658006Ul
            public final void onLoadMore() {
                teenRecommendFeedFragment3.tryLoadMore();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TeenSearchGeneralFeedOpenHelper teenSearchGeneralFeedOpenHelper = (TeenSearchGeneralFeedOpenHelper) ((TeenSearchResultGeneralFragment) aLambdaS553S0200000_28.l1).l.getValue();
        if (teenSearchGeneralFeedOpenHelper != null) {
            teenSearchGeneralFeedOpenHelper.LJII(false);
        }
        GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper = (GeneralFeedRecyclerViewHelper) aLambdaS553S0200000_28.l0;
        RecyclerView rv = (RecyclerView) ((TeenSearchResultGeneralFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.jxb);
        generalFeedRecyclerViewHelper.getClass();
        Intrinsics.checkNotNullParameter(rv, "rv");
        GeneralSearchAutoPlayController generalSearchAutoPlayController = generalFeedRecyclerViewHelper.LIZJ;
        if (generalSearchAutoPlayController != null) {
            generalSearchAutoPlayController.LIZLLL = false;
            generalSearchAutoPlayController.LIZ();
            GeneralSearchAutoPlayController.VideoAutoPlayHelper videoAutoPlayHelperLIZIZ = generalSearchAutoPlayController.LIZIZ();
            videoAutoPlayHelperLIZIZ.getClass();
            GeneralSearchAutoPlayController.this.LJI(0, videoAutoPlayHelperLIZIZ.LLJJIJIL(rv));
            videoAutoPlayHelperLIZIZ.a.LIZJ = 0;
            videoAutoPlayHelperLIZIZ.b.LIZJ = 0;
        }
        GeneralSearchMobShowController generalSearchMobShowController = generalFeedRecyclerViewHelper.LIZLLL;
        if (generalSearchMobShowController != null) {
            ((ArrayList) generalSearchMobShowController.d).clear();
            generalSearchMobShowController.a = false;
            generalSearchMobShowController.LLJJJIL(rv);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$2] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        View viewLJJIJL;
        if (CollectLongPressExp.LIZIZ) {
            final LongTouchListener longTouchListener = new LongTouchListener(((FeedCollectView) aLambdaS553S0200000_28.l0).rootView(), LivePhotoEditExperiments.DEFAULT, false, (FeedCollectPresenterV2$initCollectView$2$touchListener$1) new Function1<View, Boolean>() { // from class: com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$touchListener$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(View view) {
                    View it = view;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(AccountProxyService.userService().isLogin());
                }
            });
            if (LeftHandEnlargeAb.LIZIZ("favorite") && LeftHandEnlargeAb.LIZ(((FeedCollectPresenterV2) aLambdaS553S0200000_28.l1).g) && (viewLJJIJL = ((FeedCollectPresenterV2) aLambdaS553S0200000_28.l1).getQuery().LJIIJ(R.id.d68).LJIJJLI().LJJIJL()) != null) {
                ((FeedCollectPresenterV2) aLambdaS553S0200000_28.l1).E = new LongTouchListener(viewLJJIJL, LivePhotoEditExperiments.DEFAULT, false, (FeedCollectPresenterV2$initCollectView$2$1$1) new Function1<View, Boolean>() { // from class: com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(View view) {
                        View it = view;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(AccountProxyService.userService().isLogin());
                    }
                });
            }
            try {
                final FeedCollectPresenterV2 feedCollectPresenterV2 = (FeedCollectPresenterV2) aLambdaS553S0200000_28.l1;
                final FeedCollectView feedCollectView = (FeedCollectView) aLambdaS553S0200000_28.l0;
                feedCollectPresenterV2.D = new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2$initCollectView$2$2
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, FeedCollectPresenterV2$initCollectView$2$2.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(FeedCollectPresenterV2$initCollectView$2$2 feedCollectPresenterV2$initCollectView$2$2, View view) {
                        VideoControl videoControl;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(feedCollectPresenterV2$initCollectView$2$2.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.FeedCollectPresenterV2$initCollectView$2$2", "com_ss_android_ugc_aweme_collection_FeedCollectPresenterV2$initCollectView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Aweme aweme = feedCollectPresenterV2.h;
                        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
                            DmtToast.makeNeutralToast(feedCollectPresenterV2.getQContext().context(), R.string.__res_0x7f11b731).show();
                        } else {
                            FeedCollectPresenterV2.G = System.currentTimeMillis();
                            feedCollectPresenterV2.LJJJJLI().LIZIZ(new ALambdaS147S0400000_28(feedCollectPresenterV2, feedCollectView, view, longTouchListener, 0), new AObjectS733S0100000_4(feedCollectPresenterV2, 0));
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(feedCollectView.rootView(), ((FeedCollectPresenterV2) aLambdaS553S0200000_28.l1).D);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(((FeedCollectView) aLambdaS553S0200000_28.l0).rootView(), longTouchListener);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col1.FeedCollectPresenterV2$initCollectView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                FeedCommonLogger.LIZ.d("QuickPopupWindow", "NullPointerException when setLongClick");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        InterfaceC1334560kix interfaceC1334560kix = RelatedSearchFragment.o;
        String sessionId = ((FeedBottomVisionSearchEntrancePresenter) aLambdaS553S0200000_28.l1).LJJJJLI();
        C1334550kiw startParam = (C1334550kiw) aLambdaS553S0200000_28.l0;
        Context context = ((FeedBottomVisionSearchEntrancePresenter) aLambdaS553S0200000_28.l1).getQContext().context();
        InterfaceC1334560kix enterVisionSearchInterface = ((FeedBottomVisionSearchEntrancePresenter) aLambdaS553S0200000_28.l1).s;
        if (enterVisionSearchInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterVisionSearchInterface");
            enterVisionSearchInterface = null;
        }
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterVisionSearchInterface, "enterVisionSearchInterface");
        C2271821DpJ.LJIIJJI = false;
        RelatedSearchFragment.o = enterVisionSearchInterface;
        if (context instanceof FragmentActivity) {
            FragmentActivity activity = (FragmentActivity) context;
            Intrinsics.checkNotNullParameter(activity, "activity");
            VisionSearchSharedViewModel visionSearchSharedViewModel = (VisionSearchSharedViewModel) ViewModelProviders.of(activity).get(VisionSearchSharedViewModel.class);
            visionSearchSharedViewModel.getClass();
            visionSearchSharedViewModel.c = startParam;
            visionSearchSharedViewModel.d = sessionId;
            ((LiveData) visionSearchSharedViewModel.b.getValue()).setValue(Boolean.TRUE);
            try {
                ((FragmentActivity) context).getSupportFragmentManager().executePendingTransactions();
                FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(enterVisionSearchInterface.LIZJ(), new RelatedSearchFragment(), "RelatedSearchFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rel9.ui.fra.rel33", "lau", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FeedVideoRedPacketLynxPanelActivity feedVideoRedPacketLynxPanelActivity = (FeedVideoRedPacketLynxPanelActivity) aLambdaS553S0200000_28.l1;
        VideoItemParams videoItemParams = FeedVideoRedPacketLynxPanelActivity.e;
        FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView = (FeedVideoRedPacketLynxTemplateView) aLambdaS553S0200000_28.l0;
        Function2<? super Boolean, ? super RedPacketInfo, Unit> function2 = FeedVideoRedPacketLynxPanelActivity.h;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (feedVideoRedPacketLynxPanelActivity != null) {
            C2153308Oy c2153308Oy = new C2153308Oy();
            c2153308Oy.LJJLIIIJJI(videoItemParams.getAweme());
            c2153308Oy.LJLIIIL(videoItemParams.getEventType());
            c2153308Oy.LJLL(videoItemParams.getPageType());
            c2153308Oy.LJLLL(videoItemParams.LJJIJIIJIL());
            c2153308Oy.LJJZZIII(videoItemParams.LJIJI());
            c2153308Oy.LJJLIIIJJIZ(videoItemParams.LJI());
            c2153308Oy.mFeedContext = videoItemParams.mFeedContext;
            c2153308Oy.LJLILLLLZI(videoItemParams.LJJ());
            c2153308Oy.mOnInternalEventListener = videoItemParams.mOnInternalEventListener;
            c2153308Oy.feedItemFragment = videoItemParams.feedItemFragment;
            c2153308Oy.fragment = videoItemParams.fragment;
            c2153308Oy.mDataCenter = videoItemParams.mDataCenter;
            FeedVideoRedPacketLynxPanelFragment feedVideoRedPacketLynxPanelFragment = new FeedVideoRedPacketLynxPanelFragment();
            feedVideoRedPacketLynxPanelFragment.c = c2153308Oy;
            c2153308Oy.a = feedVideoRedPacketLynxPanelFragment;
            feedVideoRedPacketLynxPanelFragment.e = feedVideoRedPacketLynxTemplateView;
            feedVideoRedPacketLynxPanelFragment.h = function2;
            FragmentManager supportFragmentManager = feedVideoRedPacketLynxPanelActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.dj__res_0x7f0a1b6e, feedVideoRedPacketLynxPanelFragment, "FeedVideoRedPacketFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        MusicDetailHeadPresenter musicDetailHeadPresenter;
        MusicDetailHeadPresenter musicDetailHeadPresenter2;
        MusicDetailPlayerVM musicDetailPlayerVM;
        MusicDetailHeadPresenter musicDetailHeadPresenter3;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJ()) {
            C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).c;
            if (c06rf instanceof MusicDetailHeadPresenter) {
                musicDetailHeadPresenter = (MusicDetailHeadPresenter) c06rf;
            } else {
                musicDetailHeadPresenter = null;
            }
            if (musicDetailHeadPresenter != null) {
                musicDetailHeadPresenter.LJIILLIIL(true);
            }
            if (iPadMultiScreenDelegate.LJIJJ(null)) {
                ImageView imageView = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).k;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                DuxTextView duxTextView = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).l;
                if (duxTextView != null) {
                    duxTextView.setVisibility(8);
                }
                C06RF c06rf2 = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).c;
                if ((c06rf2 instanceof MusicDetailHeadPresenter) && (musicDetailHeadPresenter3 = (MusicDetailHeadPresenter) c06rf2) != null) {
                    musicDetailHeadPresenter3.LJIJI();
                }
            } else {
                ImageView imageView2 = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).k;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                DuxTextView duxTextView2 = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).l;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(0);
                }
                C06RF c06rf3 = ((LunaMusicDetailHeadMainMusicView) aLambdaS553S0200000_28.l1).c;
                if ((c06rf3 instanceof MusicDetailHeadPresenter) && (musicDetailHeadPresenter2 = (MusicDetailHeadPresenter) c06rf3) != null) {
                    Music music = (Music) aLambdaS553S0200000_28.l0;
                    if (C1336800kmZ.LJIIIIZZ() && musicDetailHeadPresenter2.LJIILJJIL && (musicDetailPlayerVM = musicDetailHeadPresenter2.LJI) != null) {
                        musicDetailPlayerVM.al1(musicDetailHeadPresenter2.LIZ, music, true, false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Context context = ((RecUserHorizontalUserItemView) aLambdaS553S0200000_28.l1).getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        int i = 2;
        if (((RecUserUser) aLambdaS553S0200000_28.l0).getFollowStatus() != 0) {
            i = 0;
        } else if (((RecUserUser) aLambdaS553S0200000_28.l0).isSecret()) {
            i = 4;
        } else if (((RecUserUser) aLambdaS553S0200000_28.l0).getFollowerStatus() != 1) {
            i = 1;
        }
        if (((RecUserUser) aLambdaS553S0200000_28.l0).getFollowStatus() == 4) {
            if (context != null) {
                ((RecUserHorizontalUserItemView) aLambdaS553S0200000_28.l1).LJIIIZ(i);
            }
        } else if (i == 4) {
            if (context != null) {
                ((RecUserHorizontalUserItemView) aLambdaS553S0200000_28.l1).getClass();
                SharePrefCacheItem<Integer> privacyAccountFollowCount = SharePrefCache.inst().getPrivacyAccountFollowCount();
                Integer cache = privacyAccountFollowCount.getCache();
                if (cache != null && cache.intValue() == 0) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                    builder.setMessage(R.string.__res_0x7f116c86);
                    builder.setPositiveButton(R.string.__res_0x7f113a6c, (DialogInterface.OnClickListener) null);
                    builder.create().showDefaultDialog();
                } else {
                    Intrinsics.checkNotNull(cache);
                    int iIntValue = cache.intValue();
                    if (1 <= iIntValue && iIntValue < 4) {
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f116c87).show();
                    }
                }
                privacyAccountFollowCount.LIZLLL(Integer.valueOf(cache.intValue() + 1), false);
                ((RecUserHorizontalUserItemView) aLambdaS553S0200000_28.l1).LJIIIZ(i);
            }
        } else {
            ((RecUserHorizontalUserItemView) aLambdaS553S0200000_28.l1).LJIIIZ(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$77(kotlin.jvm.internal.ALambdaS553S0200000_28 r6) {
        /*
            X.0k8W r0 = X.C1311970k8W.a
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder r0 = (com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder) r0
            android.widget.FrameLayout r5 = r0.j
            java.lang.Object r1 = r6.l0
            X.0k3J r1 = (X.C1308740k3J) r1
            java.lang.String r0 = "playerWrapperView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "commonMobParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.C1311970k8W.j = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            r4 = 0
            if (r0 == 0) goto La8
            int r1 = r0.getAwemeType()
            r0 = 68
            if (r1 != r0) goto La8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            if (r0 == 0) goto La8
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto La8
            int r0 = r0.size()
            if (r0 <= 0) goto La8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            if (r0 == 0) goto La6
            int r0 = r0.photosCurPos
        L39:
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            if (r0 == 0) goto La4
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto La4
            int r0 = r0.size()
        L49:
            if (r0 <= r1) goto L93
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            if (r0 == 0) goto La2
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto La2
            java.lang.Object r1 = r0.get(r1)
            com.ss.ugc.aweme.ImageUrlStruct r1 = (com.ss.ugc.aweme.ImageUrlStruct) r1
        L59:
            android.content.Context r3 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.0k4Q r2 = new X.0k4Q
            r2.<init>()
            if (r1 == 0) goto L81
            X.08hE r0 = X.C1019330cWW.LIZ(r1)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            r1.with(r3)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            java.lang.String r0 = "slides"
            r1.callerId(r0)
            r1.loadBitmap(r2)
        L81:
            X.C1311970k8W.e = r4
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder r0 = (com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder) r0
            com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L90
            r0.setDisableScroll(r4)
        L90:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L93:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1311970k8W.g
            if (r0 == 0) goto La2
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto La2
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.ImageUrlStruct r1 = (com.ss.ugc.aweme.ImageUrlStruct) r1
            goto L59
        La2:
            r1 = 0
            goto L59
        La4:
            r0 = 0
            goto L49
        La6:
            r0 = 0
            goto L39
        La8:
            android.graphics.Bitmap r2 = X.C1310410k60.LIZIZ(r5)
            int r1 = r5.getWidth()
            int r0 = r5.getHeight()
            X.C1311970k8W.LJII(r1, r0, r2)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS553S0200000_28.invoke$77(kotlin.jvm.internal.ALambdaS553S0200000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        Object obj;
        TeenAutoPlayApi teenAutoPlayApi;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        LocalBroadcastManager.getInstance((FragmentActivity) aLambdaS553S0200000_28.l0).registerReceiver(((TeenMainFragment) aLambdaS553S0200000_28.l1).getNetWorkStateReceiver(), intentFilter);
        ((TeenMainFragment) aLambdaS553S0200000_28.l1).initEyeProtection((FragmentActivity) aLambdaS553S0200000_28.l0);
        Bundle arguments = ((TeenMainFragment) aLambdaS553S0200000_28.l1).getArguments();
        if (arguments == null || (obj = arguments.get("enter_from")) == null) {
            obj = "app_launch";
        }
        if (!TeenModeServiceProxy.INSTANCE.hasLogTeenLaunch()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", obj);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_launch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainFragment", "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainFragment$onViewCreated$1", "invoke", "()V", "0");
        }
        TeenAutoPlayApi teenAutoPlayApi2 = (TeenAutoPlayApi) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class));
        if (teenAutoPlayApi2 != null && teenAutoPlayApi2.isExperimentEnable() && (teenAutoPlayApi = (TeenAutoPlayApi) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))) != null) {
            teenAutoPlayApi.refreshAutoPlayEnableState();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        final String activityId;
        final String schema;
        boolean z;
        PendantImages resourceUrls;
        EventBus.getDefault().removeStickyEvent((TeenModeSettingResp) aLambdaS553S0200000_28.l0);
        PendantSettings pendantSettings = ((TeenModeSettingResp) aLambdaS553S0200000_28.l0).getPendantSettings();
        UrlModel foldingUrl = null;
        if (pendantSettings != null) {
            activityId = pendantSettings.getActivityId();
        } else {
            activityId = null;
        }
        PendantSettings pendantSettings2 = ((TeenModeSettingResp) aLambdaS553S0200000_28.l0).getPendantSettings();
        if (pendantSettings2 != null) {
            schema = pendantSettings2.getSchema();
        } else {
            schema = null;
        }
        PendantSettings pendantSettings3 = ((TeenModeSettingResp) aLambdaS553S0200000_28.l0).getPendantSettings();
        if (pendantSettings3 != null && (resourceUrls = pendantSettings3.getResourceUrls()) != null) {
            foldingUrl = resourceUrls.getFoldingUrl();
        }
        if (StringUtilsKt.isNonNullOrEmpty(activityId) && StringUtilsKt.isNonNullOrEmpty(schema) && foldingUrl != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manual_close_pendant");
        sb.append(activityId);
        sb.append(C1305620jyH.LIZIZ.getCurUserId());
        boolean z2 = ((Keva) ((TeenHomePageFragment) aLambdaS553S0200000_28.l1).u.getValue()).getBoolean(StringBuilderCache.release(sb), false);
        if (z && !z2) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(foldingUrl));
            TeenHomePageFragment teenHomePageFragment = (TeenHomePageFragment) aLambdaS553S0200000_28.l1;
            lightenImageRequestBuilderLoad.getClass();
            lightenImageRequestBuilderLoad.LIZLLL = teenHomePageFragment.getActivity();
            lightenImageRequestBuilderLoad.into((ISmartImageView) ((TeenHomePageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.z4h));
            final TeenHomePageFragment teenHomePageFragment2 = (TeenHomePageFragment) aLambdaS553S0200000_28.l1;
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$onTeenModeSettingsResponse$1$1
                /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFailed(android.net.Uri r5, android.view.View r6, java.lang.Throwable r7) {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment r1 = r1
                        r0 = 2131405283(0x7f0aa9e3, float:1.8431557E38)
                        android.view.View r0 = r1._$_findCachedViewById(r0)
                        com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJIILL(r0)
                        com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment r1 = r1
                        r0 = 2131369324(0x7f0a1d6c, float:1.8358623E38)
                        android.view.View r0 = r1._$_findCachedViewById(r0)
                        com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJIILL(r0)
                        com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment r0 = r1
                        r3 = 0
                        r0.f12980m = r3
                        r2 = 0
                        if (r7 == 0) goto L49
                        java.lang.String r1 = r7.getMessage()
                        if (r1 == 0) goto L2c
                        int r0 = r1.length()
                        if (r0 != 0) goto L32
                    L2c:
                        if (r7 == 0) goto L49
                        java.lang.String r1 = r7.toString()
                    L32:
                        com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment r0 = r1
                        if (r5 == 0) goto L3a
                        java.lang.String r2 = r5.toString()
                    L3a:
                        r0.getClass()
                        com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment.AV(r2, r1, r3)
                        java.lang.String r2 = "pendant foldingUrl load failed"
                        r1 = 4
                        java.lang.String r0 = "TeenHomePageFragment"
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
                        return
                    L49:
                        r1 = r2
                        goto L32
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$onTeenModeSettingsResponse$1$1.onFailed(android.net.Uri, android.view.View, java.lang.Throwable):void");
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    UiExtKt.LJJIFFI(teenHomePageFragment2._$_findCachedViewById(R.id.z4h), true);
                    UiExtKt.LJJIFFI(teenHomePageFragment2._$_findCachedViewById(R.id.dwx), true);
                    TeenHomePageFragment teenHomePageFragment3 = teenHomePageFragment2;
                    teenHomePageFragment3.f12980m = true;
                    View view_$_findCachedViewById = teenHomePageFragment3._$_findCachedViewById(R.id.z4h);
                    final String str = schema;
                    final String str2 = activityId;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1 teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1, View view2) {
                            String simpleName;
                            teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1.getClass();
                            Boolean boolLIZIZ = UiExtKt.LIZIZ(view2);
                            if (boolLIZIZ != null) {
                                boolLIZIZ.booleanValue();
                                SmartRouter.buildRoute(view2.getContext(), str).open();
                                C1298460jmj.LIZ.onEvent("teen_pendant_click", new ALambdaS53S1000000_2(str2, 4));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1.toString());
                                    sb2.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.fra.TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1", "com_ss_android_ugc_aweme_teen_homepage_ui_fragment_TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    View view_$_findCachedViewById2 = teenHomePageFragment2._$_findCachedViewById(R.id.dwx);
                    final TeenHomePageFragment teenHomePageFragment4 = teenHomePageFragment2;
                    final String str3 = activityId;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2 teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2, View view2) {
                            String simpleName;
                            teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2.getClass();
                            Boolean boolLIZIZ = UiExtKt.LIZIZ(view2);
                            if (boolLIZIZ != null) {
                                boolLIZIZ.booleanValue();
                                UiExtKt.LJIILL(teenHomePageFragment4._$_findCachedViewById(R.id.z4h));
                                UiExtKt.LJIILL(teenHomePageFragment4._$_findCachedViewById(R.id.dwx));
                                teenHomePageFragment4.f12980m = false;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("manual_close_pendant");
                                sb2.append(str3);
                                sb2.append(C1305620jyH.LIZIZ.getCurUserId());
                                ((Keva) teenHomePageFragment4.u.getValue()).storeBoolean(StringBuilderCache.release(sb2), true);
                                C1298460jmj.LIZ.onEvent("teen_pendant_hide", new ALambdaS79S1000000_28(str3, 9));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(",2,");
                                    sb3.append(teenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2.toString());
                                    sb3.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb3.append(simpleName);
                                    sb3.append(',');
                                    sb3.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb3.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.fra.TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2", "com_ss_android_ugc_aweme_teen_homepage_ui_fragment_TeenHomePageFragment$onTeenModeSettingsResponse$1$1$onComplete$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    C1298460jmj.LIZ.onEvent("teen_pendant_show", new ALambdaS79S1000000_28(activityId, 10));
                    teenHomePageFragment2.getClass();
                    TeenHomePageFragment.AV(null, null, true);
                    CrashlyticsWrapper.log(4, "TeenHomePageFragment", "pendant foldingUrl load completed");
                }
            });
        } else {
            UiExtKt.LJIILL(((TeenHomePageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.z4h));
            UiExtKt.LJIILL(((TeenHomePageFragment) aLambdaS553S0200000_28.l1)._$_findCachedViewById(R.id.dwx));
            ((TeenHomePageFragment) aLambdaS553S0200000_28.l1).f12980m = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataIsValid:");
            sb2.append(z);
            sb2.append(" manualClosed:");
            sb2.append(z2);
            CrashlyticsWrapper.log(4, "TeenHomePageFragment", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        TeenHomePageFragment teenHomePageFragment = (TeenHomePageFragment) aLambdaS553S0200000_28.l1;
        teenHomePageFragment.getClass();
        new HomePageSearchViewHelper(teenHomePageFragment).LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenHomePageFragment._$_findCachedViewById(R.id.z3p), new ACListenerS65S0100000_28(teenHomePageFragment, 85));
        teenHomePageFragment.h = new C1313280kAd((DoubleColorBallAnimationView) teenHomePageFragment._$_findCachedViewById(R.id.z3z), teenHomePageFragment._$_findCachedViewById(R.id.z31), teenHomePageFragment._$_findCachedViewById(R.id.z30), teenHomePageFragment._$_findCachedViewById(R.id.z3p), teenHomePageFragment._$_findCachedViewById(R.id.z3r), teenHomePageFragment._$_findCachedViewById(R.id.z7x), CollectionsKt__CollectionsJVMKt.listOf(teenHomePageFragment._$_findCachedViewById(R.id.z3s)));
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) teenHomePageFragment._$_findCachedViewById(R.id.z3z);
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setCycleBias(1);
        }
        final TeenHomePageFragment teenHomePageFragment2 = (TeenHomePageFragment) aLambdaS553S0200000_28.l1;
        UiExtKt.LJ(teenHomePageFragment2._$_findCachedViewById(R.id.z3r), new ALambdaS912S0100000_28(teenHomePageFragment2, 482));
        ((DmtTabLayout) teenHomePageFragment2._$_findCachedViewById(R.id.z3r)).setCustomTabViewResId(R.layout.__res_0x7f0d3680);
        ((DmtTabLayout) teenHomePageFragment2._$_findCachedViewById(R.id.z3r)).setupWithViewPager((ViewPager) teenHomePageFragment2._$_findCachedViewById(R.id.z3t));
        ((DmtTabLayout) teenHomePageFragment2._$_findCachedViewById(R.id.z3r)).setSelectedTabHorizontalPadding(TagFlowLayout.LIZIZ(teenHomePageFragment2.getContext(), 27.0f));
        ((DmtTabLayout) teenHomePageFragment2._$_findCachedViewById(R.id.z3r)).setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0jwd
            @Override // X.InterfaceC1214170ham
            public final void LIZ(DmtTabLayout.Tab tab) {
                String tabType;
                if (((DmtTabLayout) teenHomePageFragment2._$_findCachedViewById(R.id.z3r)).getSelectedTabPosition() == tab.getPosition()) {
                    HomePageTabActivityVM homePageTabVM = teenHomePageFragment2.getHomePageTabVM();
                    if (homePageTabVM != null && (tabType = homePageTabVM.getTabType(tab.getPosition())) != null) {
                        MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) teenHomePageFragment2.s.getValue();
                        if (mainPageDataViewModel != null) {
                            mainPageDataViewModel.repeatClickTab(tabType);
                        }
                    } else {
                        return;
                    }
                } else {
                    teenHomePageFragment2.k = true;
                    if (tab.getPosition() == 0) {
                        C1304050jvk.LIZIZ("homepage_hot", "click_follow_tab");
                    } else {
                        C1304050jvk.LIZIZ("homepage_follow", "click_hot_tab");
                    }
                    tab.LIZIZ();
                }
                FragmentActivity activity = teenHomePageFragment2.getActivity();
                if (activity != null) {
                    MainPageDataViewModel.Companion.get(activity).showToRecommendGuide(false);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        HomePageTabActivityVM homePageTabActivityVM;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent;
        final TeenMainFragmentProxy teenMainFragmentProxy = (TeenMainFragmentProxy) aLambdaS553S0200000_28.l1;
        FragmentActivity owner = (FragmentActivity) aLambdaS553S0200000_28.l0;
        teenMainFragmentProxy.getClass();
        ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(owner);
        scrollSwitchViewModel.setDataStreamBridgeForCurrentPagerItem(new DataStreamBridge() { // from class: X.0jvU
            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final int getValue() {
                ScrollableViewPager scrollableViewPager = teenMainFragmentProxy.LIZ;
                if (scrollableViewPager != null) {
                    return scrollableViewPager.getCurrentItem();
                }
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final void setValue(int i) throws Resources.NotFoundException {
                ScrollableViewPager scrollableViewPager = teenMainFragmentProxy.LIZ;
                if (scrollableViewPager != null) {
                    scrollableViewPager.setCurrentItem(i);
                }
            }

            @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
            public final void setValue(int i, boolean z) throws Resources.NotFoundException {
                ScrollableViewPager scrollableViewPager = teenMainFragmentProxy.LIZ;
                if (scrollableViewPager != null) {
                    scrollableViewPager.LJJJ(i, z);
                }
            }
        });
        scrollSwitchViewModel.setCurrentPager("teen_page_feed", true);
        AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(scrollSwitchViewModel, 188);
        Intrinsics.checkNotNullParameter(owner, "owner");
        scrollSwitchViewModel.i.observe(owner, aObjectS165S0100000_28);
        scrollSwitchViewModel.d.observe(owner, new AObjectS165S0100000_28(teenMainFragmentProxy, 189));
        scrollSwitchViewModel.c.observe(owner, new AObjectS165S0100000_28(teenMainFragmentProxy, BuildConfig.VERSION_CODE));
        scrollSwitchViewModel.Zk1(owner, new Observer() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy$initViewModel$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TeenLaunchTaskUtils.LIZIZ(new ALambdaS553S0200000_28(obj, teenMainFragmentProxy, 86), AFLambdaS326S0000000_28.get$arr$(598));
            }
        });
        scrollSwitchViewModel.getScreenOrientation().observe(owner, new C512640Jwp(new ALambdaS501S0200000_28(teenMainFragmentProxy, owner, 93)));
        if (TeenC2RecommendExp.INSTANCE.getEnable() && (homePageTabActivityVM = (HomePageTabActivityVM) C0XUE.LIZIZ(owner, HomePageTabActivityVM.class)) != null && (recommendC2SelectedEvent = homePageTabActivityVM.getRecommendC2SelectedEvent()) != null) {
            recommendC2SelectedEvent.observe(owner, new C512640Jwp(new ALambdaS912S0100000_28(teenMainFragmentProxy, 492)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        FragmentActivity activity;
        ViewModel viewModel;
        String nid = ((BaseNotice) aLambdaS553S0200000_28.l0).getNid();
        if (nid != null && (activity = ((TeenNoticeMoreFragment) aLambdaS553S0200000_28.l1).getActivity()) != null) {
            try {
                viewModel = new ViewModelProvider(activity).get((Class<ViewModel>) C1311870k8M.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.not.mes.TeenNoticeMoreFragment$Companion$open$noticeMoreFragment$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                viewModel = null;
            }
            C1311870k8M c1311870k8M = (C1311870k8M) viewModel;
            if (c1311870k8M != null) {
                Iterator<BaseNotice> it = c1311870k8M.al1().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getNid(), nid)) {
                        if (i != -1) {
                            List<BaseNotice> listAl1 = c1311870k8M.al1();
                            listAl1.remove(i);
                            c1311870k8M.Yk1(listAl1);
                            c1311870k8M.h.setValue(new C1305130jxU<>(3, listAl1, Integer.valueOf(i), 8));
                            TeenNoticeApi.LIZ.getClass();
                            TeenNoticeApi value = TeenNoticeApi.Companion.LIZIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            UiExtKt.LJFF(value.deleteNotice(nid, 1), null, null);
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        if (((MAPublishComponent) aLambdaS553S0200000_28.l1).getActivity() != null) {
            MAPublishComponent mAPublishComponent = (MAPublishComponent) aLambdaS553S0200000_28.l1;
            WeakHandler weakHandler = new WeakHandler((MAPublishComponent) aLambdaS553S0200000_28.l1);
            QmiHandler.setName2(weakHandler, "MAPublishComponent$onCreate$1_invoke_mHandler");
            mAPublishComponent.b = weakHandler;
            EventBus.getDefault().register((MAPublishComponent) aLambdaS553S0200000_28.l1);
            boolean zHasExtra = ((MAPublishComponent) aLambdaS553S0200000_28.l1).getActivity().getIntent().hasExtra("enable_optimize_main_not_in_stack");
            ((MAPublishComponent) aLambdaS553S0200000_28.l1).getActivity().getIntent().putExtra("enable_main_always_bind_publish", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProcessPublish MainActivityCreate isMainNotInStackPublish:");
            sb.append(zHasExtra);
            C03I7.LIZ(StringBuilderCache.release(sb));
            boolean z = Publish.isInPublish;
            if ((((Bundle) aLambdaS553S0200000_28.l0) == null && zHasExtra) || Publish.isNeedProcessPublish || z) {
                Publish.isNeedProcessPublish = false;
                MAPublishComponent mAPublishComponent2 = (MAPublishComponent) aLambdaS553S0200000_28.l1;
                Intent intent = mAPublishComponent2.getActivity().getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                mAPublishComponent2.LLIIIL(intent, true);
            }
            DefaultToolsExternalFlavorServiceImpl.LJ().LIZLLL();
            ALog.i("Tools-Client.draftCheckPoint", "before load plugin");
            final MAPublishComponent mAPublishComponent3 = (MAPublishComponent) aLambdaS553S0200000_28.l1;
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent$onCreate$1$1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ALog.i("Tools-Client.draftCheckPoint", "start load IExternalService from MAPublishComponent");
                    AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                    asyncServiceAsyncSpi.setSilentInstall(true);
                    WeakHandler weakHandler2 = mAPublishComponent3.b;
                    if (weakHandler2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                        weakHandler2 = null;
                    }
                    asyncServiceAsyncSpi.execute(weakHandler2, new ALambdaS912S0100000_28(mAPublishComponent3, 601));
                    return null;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS553S0200000_28 aLambdaS553S0200000_28) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        StickerTitleBarWidget stickerTitleBarWidget = (StickerTitleBarWidget) aLambdaS553S0200000_28.l1;
        C04EG c04eg = new C04EG(stickerTitleBarWidget.a, Boolean.valueOf(stickerTitleBarWidget.h), 6);
        final StickerTitleBarWidget stickerTitleBarWidget2 = (StickerTitleBarWidget) aLambdaS553S0200000_28.l1;
        Function0 function0 = (Function0) aLambdaS553S0200000_28.l0;
        DmtTextView dmtTextView = (DmtTextView) c04eg.LIZ(R.id.title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(function0, 4054));
        ((ArrayList) c04eg.c).add(new ALambdaS890S0100000_6(dmtTextView, 717));
        ImageView imageView = (ImageView) c04eg.LIZ(R.id.back_btn);
        imageView.setEnabled(true);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(stickerTitleBarWidget2, 4055));
        CheckableImageView checkableImageView = (CheckableImageView) c04eg.LIZ(R.id.ibs);
        stickerTitleBarWidget2.selectNonNullSubscribe(stickerTitleBarWidget2.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget$titleBarLayout$2$1$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS604S0200000_28(stickerTitleBarWidget2, checkableImageView, 10));
        checkableImageView.setEnabled(true);
        checkableImageView.setVisibility(0);
        if (!stickerTitleBarWidget2.h) {
            checkableImageView.setVisibility(8);
        }
        checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kw3
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    StickerTitleBarWidget stickerTitleBarWidget3 = stickerTitleBarWidget2;
                    stickerTitleBarWidget3.b.bl1(stickerTitleBarWidget3.f);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageView, new ACListenerS19S0200000_6(stickerTitleBarWidget2, checkableImageView, 124));
        ((ArrayList) c04eg.c).add(new ALambdaS479S0200000_6(checkableImageView, stickerTitleBarWidget2, 86));
        final ImageView imageView2 = (ImageView) c04eg.LIZ(R.id.x1q);
        stickerTitleBarWidget2.selectNonNullSubscribe(stickerTitleBarWidget2.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget$titleBarLayout$2$1$4$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getShareEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(imageView2, 64));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new DebounceOnClickListener() { // from class: X.0BMx
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                DialogFragment dialogFragment;
                if (imageView2.getAlpha() < 1.0E-6f) {
                    StickerTitleBarWidget stickerTitleBarWidget3 = stickerTitleBarWidget2;
                    if (stickerTitleBarWidget3.h) {
                        Fragment fragment = stickerTitleBarWidget3.d;
                        if ((fragment instanceof HalfStickerPropDetailFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
                            dialogFragment.dismissAllowingStateLoss();
                            return;
                        }
                        return;
                    }
                }
                stickerTitleBarWidget2.b.el1();
            }
        });
        if (stickerTitleBarWidget2.h) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c04eg, R.id.vx1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._3ak_res_0x7f0abe70);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams4.bottomMargin = C08SH.LIZ(4);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = c04eg.LIZ(R.id.back_btn).getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = C08SH.LIZ(10);
            }
            ViewGroup.LayoutParams layoutParams3 = c04eg.LIZ(R.id.ibs).getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams3.bottomMargin = C08SH.LIZ(10);
            }
            ViewGroup.LayoutParams layoutParams4 = c04eg.LIZ(R.id.x1q).getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams2.bottomMargin = C08SH.LIZ(10);
            }
        }
        return c04eg;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0172 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0257 A[LOOP:0: B:81:0x0251->B:83:0x0257, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS553S0200000_28 r20) {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS553S0200000_28.invoke$27(kotlin.jvm.internal.ALambdaS553S0200000_28):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(QUIModule qUIModule, QUIManager qUIManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = qUIModule;
        this.l1 = qUIManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(InitScene initScene, InterfaceC1302190jsk interfaceC1302190jsk, int i) {
        super(0);
        this.$t = i;
        this.l0 = initScene;
        this.l1 = interfaceC1302190jsk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FragmentActivity fragmentActivity, CapcutPanelConfig capcutPanelConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = capcutPanelConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(View view, RecyclerView recyclerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Context context, ProfileGuideFillFlowLocationMainView profileGuideFillFlowLocationMainView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = profileGuideFillFlowLocationMainView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(FragmentActivity fragmentActivity, TeenMainFragment teenMainFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = teenMainFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS553S0200000_28(Function1 function1, Function1<? super IXrtcSdkService, Unit> function12, IXrtcSdkService iXrtcSdkService) {
        super(0);
        this.$t = iXrtcSdkService;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS553S0200000_28(Activity activity, AwemeDitoBaseActivity awemeDitoBaseActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = awemeDitoBaseActivity;
    }
}
