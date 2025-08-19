package kotlin.jvm.internal;

import X.C034L;
import X.C09E0;
import X.C1004400c8R;
import X.C1004600c8l;
import X.C1004770c92;
import X.C1005710cAY;
import X.C1005750cAc;
import X.C1005760cAd;
import X.C1006140cBF;
import X.C1009660cGv;
import X.C1010520cIJ;
import X.C1011290cJY;
import X.C1015790cQo;
import X.C1016240cRX;
import X.C1021260cZd;
import X.C1022440cbX;
import X.C1750190vXK;
import X.C1990207k9;
import X.C1G59;
import X.C20407114mQ;
import X.C21629519e6;
import X.C2248231CsM;
import X.C370490EXs;
import X.C376701Rq;
import X.C507780Joz;
import X.C961830b1m;
import X.C961860b1p;
import X.C962510b2s;
import X.C963330b4C;
import X.C968050bBo;
import X.C968880bD9;
import X.C968890bDA;
import X.C969690bES;
import X.C969760bEZ;
import X.C969780bEb;
import X.C970260bFN;
import X.C970330bFU;
import X.C970360bFX;
import X.C970370bFY;
import X.C970880bGN;
import X.C971000bGZ;
import X.C972830bJW;
import X.C973600bKl;
import X.C974310bLu;
import X.C974320bLv;
import X.C974600bMN;
import X.C974920bMt;
import X.C976500bPR;
import X.C976530bPU;
import X.C980600bW3;
import X.C986103ma;
import X.C988360biZ;
import X.C989990blC;
import X.C992170boi;
import X.InterfaceC1780606rR;
import X.InterfaceC970870bGM;
import X.InterfaceC990540bm5;
import X.InterfaceC991150bn4;
import X.RunnableC974870bMo;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.OverScroller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.model.mapping.DefaultModelExtraMappingKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.im.core.model.Member;
import com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.C2FeedVisibleStateManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.GrouponUIComponentStateManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyClickRecordMgr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyShowRecordMgr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh.FeedEventAutoRefreshHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponLynxEventTaskHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfNotifyScrollManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyPreTipToast;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.HalfStayDurationMob;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbySubPageMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2SearchHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.mob.TopToolEntranceFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2DiamondRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2ResourceRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.BubbleClickAnalyzeMobHelper;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.basic.utils.NearbyFeedCardReporter;
import com.ss.android.ugc.aweme.basic.utils.NearbyFenceManager;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxImageOptManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.NearbyC2AnchorMob;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.CommonDialogRefreshHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.utils.CommonDialogPerfManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.ModuleName;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2DiamondImageManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.cache.NearbyFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFullFeedPrepareManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.animation.utils.NearbyDiamondAnimationHelper;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleDoubleCheckManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleShortChainManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble.NearbyGuideResponse;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.closefriends.relation.CommitCFStruct;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleInitConfig;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleKeva;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.PrefetchBootFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.CommonKt;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import com.ss.android.ugc.aweme.notmaintenance.offline.shopcard.FeedShopCardStateManager;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.service.FeedCacheCenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.social.shootwaychecker.ShootWayCheckerRepo;
import com.ss.android.ugc.aweme.social.shootwaychecker.ShootWayList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import com.ss.ugc.aweme.RelationshipInfo;
import com.ss.ugc.aweme.SparkInfo;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class AFLambdaS381S0000000_23 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(272);
    public final int $t;

    public static AFLambdaS381S0000000_23 get$arr$(int i) {
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = (AFLambdaS381S0000000_23) arr$.get(i);
        if (aFLambdaS381S0000000_23 != null) {
            return aFLambdaS381S0000000_23;
        }
        arr$.compareAndSet(i, null, new AFLambdaS381S0000000_23(i));
        return (AFLambdaS381S0000000_23) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS381S0000000_23(int i) {
        super(1);
        this.$t = i;
    }

    public static final Object invoke$261(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return ((JsonElement) obj).getAsString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return ((JsonElement) obj).getAsString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyGeneralBubbleShortChainManager.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String category = (String) obj;
        Intrinsics.checkNotNullParameter(category, "category");
        return category;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        if (charSequence == null) {
            return "";
        }
        return charSequence;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NFNearbyDiamondPoiStatusHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BubbleClickAnalyzeMobHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyEnterStatusHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFeedCardReporter(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFenceManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        BulletContainerView it = (BulletContainerView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        BulletContainerView it = (BulletContainerView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyDualAbManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2FeedLynxImageOptManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2AnchorMob(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFeedColdCacheManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFeedDurationMgr(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2FeedCacheManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2FeedPreloadManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyC2DiamondRequestParams build = (NearbyC2DiamondRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyC2ResourceRequestParams build = (NearbyC2ResourceRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2SaasFeedCacheManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyPreloadManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CommonResourceAbility(it, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CommonDialogRefreshHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CommonDialogPerfManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyTabPopupMenuManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyDiamondCacheManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DopDiamondTraceHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2DiamondImageManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C974320bLv it = (C974320bLv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        int iHashCode;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        return String.valueOf(iHashCode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyFeedApi.LJ = 0L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String id = (String) obj;
        Intrinsics.checkNotNullParameter(id, "id");
        NearbyFeedPreloadManager.a.LIZIZ(id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFullFeedPrepareManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.refreshTheme(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyDiamondAnimationHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        BulletContainerView it = (BulletContainerView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyTripGuideManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyGeneralBubbleStruct it = (NearbyGeneralBubbleStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NearbyByteSyncGeneralBubbleManager.LIZJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyGeneralBubbleStruct it = (NearbyGeneralBubbleStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = NearbyGeneralBubbleShortChainManager.LIZIZ;
        NearbyByteSyncGeneralBubbleManager.LIZJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyLocationReminder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C370490EXs it = (C370490EXs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        EventBusWrapper.post(new Object() { // from class: X.0cfz
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        CloseFriendsWidgetManager.LIZ.getClass();
        CloseFriendsWidgetManager.LJIIIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFeedStyleInitConfig(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyFeedStyleKeva(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2StrategyManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyLifecycle(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isBoolean());
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getAsBoolean());
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        RemoteImageView headIcon = (RemoteImageView) obj;
        Intrinsics.checkNotNullParameter(headIcon, "headIcon");
        FrescoHelper.bindDrawableResource(headIcon, R.drawable.__res_0x7f0813f8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1010520cIJ it = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C962510b2s it = (C962510b2s) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNumber());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        MsgReachFetcher.b.LJIIJ(C1015790cQo.LIZJ, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C969760bEZ setState = (C969760bEZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C969760bEZ.LIZ(setState, false, 0, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C969760bEZ setState = (C969760bEZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C969760bEZ.LIZ(setState, false, 2, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getAsInt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonElement it = (JsonElement) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isJsonPrimitive());
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C970260bFN c970260bFN = (C970260bFN) obj;
        if (c970260bFN != null) {
            FlameAchieveCache.LJIIJ(c970260bFN, false, true, null, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1010520cIJ it = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1010520cIJ it = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonElement it = (JsonElement) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAsJsonPrimitive();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1011290cJY it = (C1011290cJY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1021260cZd subscribe = (C1021260cZd) obj;
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        subscribe.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonPrimitive it = (JsonPrimitive) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAsString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Intrinsics.checkNotNullParameter((C971000bGZ) obj, "$this$null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyMobCommonManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2FeedVisibleStateManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C974310bLu it = (C974310bLu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C974310bLu it = (C974310bLu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GrouponBsrSessionManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GrouponUIComponentStateManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CardContainerManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RefreshMonitor(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2FullLinkFmpComponent(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2FmpManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyClickRecordMgr(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyShowRecordMgr(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C969780bEb setState = (C969780bEb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C969780bEb.LIZ(setState, false, false, null, 495);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        InterfaceC990540bm5 playAction = (InterfaceC990540bm5) obj;
        Intrinsics.checkNotNullParameter(playAction, "$this$playAction");
        playAction.stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedEventAutoRefreshHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GrouponClientAiTaskHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GrouponLynxEventTaskHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DiamondPropsCacheManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new HalfNotifyScrollManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new HalfPendingParamManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1016240cRX build = (C1016240cRX) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C980600bW3 param = (C980600bW3) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        C1009660cGv.LIZ(param);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1016240cRX build = (C1016240cRX) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyPreTipToast(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new HalfStayDurationMob(it, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyHalfDialogMobHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyHalfScreenFmpManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbySubPageMobHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyUndertakePerfOptManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyC2SearchHelper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new TopToolEntranceFmpManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NewNearbyUndertakeManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NearbyPageConfig(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C370490EXs it = (C370490EXs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C973600bKl event = (C973600bKl) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.refreshTheme(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C370490EXs it = (C370490EXs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyC2DiamondRequestParams build = (NearbyC2DiamondRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GrouponHomePageRepository(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String strLJJIFFI = ((C992170boi) obj).LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        OverScroller it = (OverScroller) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        InterfaceC991150bn4 playAction = (InterfaceC991150bn4) obj;
        Intrinsics.checkNotNullParameter(playAction, "$this$playAction");
        playAction.stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new LifeMallPreRenderExp(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new LifeMallPreloadCoverExp(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C968050bBo it = (C968050bBo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C992170boi baseViewModel = (C992170boi) obj;
        Intrinsics.checkNotNullParameter(baseViewModel, "baseViewModel");
        String strLJJIFFI = baseViewModel.LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C992170boi baseViewModel = (C992170boi) obj;
        Intrinsics.checkNotNullParameter(baseViewModel, "baseViewModel");
        String strLJJIFFI = baseViewModel.LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C992170boi baseViewModel = (C992170boi) obj;
        Intrinsics.checkNotNullParameter(baseViewModel, "baseViewModel");
        String strLJJIFFI = baseViewModel.LJJIFFI();
        if (strLJJIFFI == null) {
            return "null";
        }
        return strLJJIFFI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        CharsKt.checkRadix(16);
        String string = Integer.toString(bByteValue, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsKt.padStart(string, 2, '0');
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        AbsElement card = (AbsElement) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        return Boolean.valueOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tempo", "lynx"}).contains(card.LJIILL()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyVideoAttribute nearbyVideoAttribute = ((Aweme) obj).nearbyVideoAttribute;
        boolean z = false;
        if (nearbyVideoAttribute != null && nearbyVideoAttribute.isNearbyItemCacheDisable()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Class<?> clazz = (Class) obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Class<? extends Object>[] clsArr = DefaultModelExtraMappingKt.LIZ;
        boolean z = false;
        int i = 0;
        while (true) {
            if (clsArr[i].isAssignableFrom(clazz)) {
                z = true;
                break;
            }
            i++;
            if (i >= 11) {
                break;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C973600bKl event = (C973600bKl) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == RefreshType.INIT) {
            z = true;
        } else {
            z = false;
        }
        return new C1990207k9(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C973600bKl event = (C973600bKl) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == RefreshType.INIT) {
            z = true;
        } else {
            z = false;
        }
        return new C1990207k9(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        CharsKt.checkRadix(16);
        CharsKt.checkRadix(16);
        String string = Integer.toString(bByteValue, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        return StringsKt__StringsKt.padStart(string, 2, '0');
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C974920bMt it = (C974920bMt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == ModuleName.DIAMOND) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C974920bMt it = (C974920bMt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == ModuleName.FEEDS) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        NearbyC2LynxCardPreloadManager.LIZIZ = zBooleanValue;
        if (zBooleanValue) {
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            RunnableC974870bMo runnableC974870bMo = NearbyC2LynxCardPreloadManager.LJIILL;
            if (runnableC974870bMo != null) {
                runnableC974870bMo.LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.joinToString$default(it.keySet(), null, null, null, 0, null, get$arr$(159), 31, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List ids = (List) obj;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            NearbyFeedPreloadManager.a.LIZIZ((String) it.next());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        if (!C988360biZ.LIZJ(NearbyPageType.TAB_NEARBY)) {
            NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
            if (NearbyFeedPreloadManager.LIZ("2")) {
                nearbyFeedPreloadManager.LJI(2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        CharsKt.checkRadix(16);
        CharsKt.checkRadix(16);
        String string = Integer.toString(bByteValue, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        return StringsKt__StringsKt.padStart(string, 2, '0');
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestShort error: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "GeneralBubbleShort", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C961860b1p updateViewState = (C961860b1p) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C961860b1p(true, updateViewState.LIZJ + 1, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C963330b4C updateViewState = (C963330b4C) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        Drawable drawable = updateViewState.LIZ;
        updateViewState.getClass();
        return new C963330b4C(drawable, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C961830b1m updateViewState = (C961830b1m) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        updateViewState.getClass();
        return new C961830b1m(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C961830b1m updateViewState = (C961830b1m) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        updateViewState.getClass();
        return new C961830b1m(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String str;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null && (str = aweme.aid) != null) {
            return str;
        }
        return " ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Throwable illegalStateException = (Throwable) obj;
        if (illegalStateException == null) {
            illegalStateException = new IllegalStateException("unknown error");
        }
        String stackTraceString = Log.getStackTraceString(illegalStateException);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        C986103ma.LIZ("Live", stackTraceString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean zContains;
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            zContains = VideoRecordDataSource.LJFF.contains(aid);
        } else {
            zContains = false;
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        PrefetchBootFeedResponseHandler.Companion.getClass();
        Set<String> set = PrefetchBootFeedResponseHandler.pendingDupIdSet;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Boolean.valueOf(TypeIntrinsics.asMutableCollection(set).remove(aid));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedCacheCenter feedCacheCenterLIZIZ = FeedCacheCenterService.LIZIZ();
            feedCacheCenterLIZIZ.LIZ("background:update");
            feedCacheCenterLIZIZ.clearCache("background:clearAll");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        return Boolean.valueOf(MsgReachFrameConfigAB.LIZIZ(it.LJI(), CommonKt.LJ(it.LJI())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BAN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch banInfo error: ");
        sb.append((Throwable) obj);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ImBanInfoManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeBtn onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareIntroduction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("confirmBtn onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareIntroduction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get network formatId fail: message: ");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("FormatSessionViewHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C970370bFY setState = (C970370bFY) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C970360bFX c970360bFX = setState.b;
        setState.getClass();
        return new C970370bFY(false, c970360bFX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("confirmBtn onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rawData", "")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        CharsKt.checkRadix(16);
        String string = Integer.toString(bByteValue, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsKt.padStart(string, 2, '0');
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C971000bGZ constant = (C971000bGZ) obj;
        Intrinsics.checkNotNullParameter(constant, "$this$constant");
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_232 = get$arr$(28);
        constant.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS381S0000000_232, "<set-?>");
        constant.LIZIZ = aFLambdaS381S0000000_232;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.joinToString$default(it.keySet(), null, null, null, 0, null, get$arr$(34), 31, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C974600bMN it = (C974600bMN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName.DIAMOND) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        boolean z;
        C974600bMN it = (C974600bMN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName.FEEDS) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        JsonElement jsonElement = (JsonElement) obj;
        if (jsonElement instanceof JsonPrimitive) {
            String asString = jsonElement.getAsString();
            Intrinsics.checkExpressionValueIsNotNull(asString, "it.asString");
            return asString;
        }
        String string = jsonElement.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "it.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.joinToString$default(it.keySet(), null, null, null, 0, null, get$arr$(39), 31, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1022440cbX it = (C1022440cbX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strName = it.LIZ.name();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strName.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List<Member> list = (List) obj;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        for (Member member : list) {
            Intrinsics.checkNotNull(member);
            arrayList.add(new C20407114mQ(member));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C1010520cIJ info = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        boolean z = false;
        if (info.LIZ) {
            info.LJ = "event type changed";
        } else {
            int i = info.LIZLLL;
            int i2 = info.LIZIZ;
            if (i >= i2) {
                info.LJ = "cur pos >= insert pos";
            } else if (info.LIZJ != i2) {
                info.LJ = "real insert pos != expected insert pos";
            } else {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        Object obj2;
        Number number;
        Map<String, Object> mapLIZIZ;
        GuessLikeNode guessLikeNode = (GuessLikeNode) obj;
        if (guessLikeNode != null && (mapLIZIZ = guessLikeNode.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("card_index");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Number) || (number = (Number) obj2) == null) {
            return null;
        }
        return Integer.valueOf(number.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String id = (String) obj;
        Intrinsics.checkNotNullParameter(id, "id");
        Lazy lazy = NearbyFeedCacheManager.a;
        if (Intrinsics.areEqual(id, NearbyFeedCacheManager.i)) {
            NearbyFeedCacheManager.LIZJ();
        }
        if (Intrinsics.areEqual(NearbyFeedCacheManager.h, id)) {
            NearbyFeedCacheManager.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List ids = (List) obj;
        Intrinsics.checkNotNullParameter(ids, "ids");
        for (Object obj2 : ids) {
            Lazy lazy = NearbyFeedCacheManager.a;
            if (Intrinsics.areEqual(obj2, NearbyFeedCacheManager.i)) {
                NearbyFeedCacheManager.LIZJ();
            }
            if (Intrinsics.areEqual(NearbyFeedCacheManager.h, obj2)) {
                NearbyFeedCacheManager.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestDoubleCheck response error: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "GeneralBubbleDoubleCheck", StringBuilderCache.release(sb));
        NearbyGeneralBubbleDoubleCheckManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        new C976500bPR("nearby_guide_req_monitor").LJ("", "0", null, false, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestShort error: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "GeneralBubbleShort", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        CommitCFStruct it = (CommitCFStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(it.getUid());
        sb.append(", cf_type:");
        sb.append(it.getCloseFriendType());
        sb.append(", is_cf:");
        sb.append(it.getCfStatus());
        sb.append("),");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zLJJLJLI = it.LJJLJLI();
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" check is recommend ");
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" = ");
        sb.append(zLJJLJLI);
        familiarFeedUnreadRecommendManager.LJJIIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(!zLJJLJLI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C2248231CsM.LIZ(-1L);
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTabDotHelper_mNotificationChangeCountResultSync result: ");
        sb.append(iIntValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C2248231CsM.LIZ(-1L);
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTabDotHelperNew_mNotificationChangeCountResultSync result: ");
        sb.append(iIntValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
            C1005750cAc c1005750cAc = NearbyMallStateManager.LJIIIIZZ;
            if (c1005750cAc != null) {
                c1005750cAc.cancel();
                NearbyMallStateManager.LJIIIIZZ = null;
            }
        } else {
            NearbyMallStateManager nearbyMallStateManager2 = NearbyMallStateManager.LIZ;
            C1005710cAY.LIZ = System.currentTimeMillis();
            nearbyMallStateManager2.LJII(NearbyMallStateManager.LIZJ, NearbyMallStateManager.LIZLLL, NearbyMallStateManager.LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedShopCardStateManager feedShopCardStateManager = FeedShopCardStateManager.LIZ;
            C1005760cAd c1005760cAd = FeedShopCardStateManager.LJIIIIZZ;
            if (c1005760cAd != null) {
                c1005760cAd.cancel();
                FeedShopCardStateManager.LJIIIIZZ = null;
            }
        } else {
            FeedShopCardStateManager feedShopCardStateManager2 = FeedShopCardStateManager.LIZ;
            System.currentTimeMillis();
            feedShopCardStateManager2.LJ(FeedShopCardStateManager.LIZJ, FeedShopCardStateManager.LJ, FeedShopCardStateManager.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        C968880bD9 c968880bD9LIZ;
        PoiLynxStruct it = (PoiLynxStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C968890bDA c968890bDA = (C968890bDA) CollectionsKt___CollectionsKt.firstOrNull((List) ((C034L) GsonUtil.fromJson(it.getRawData(), C034L.class)).LIZ());
        if (c968890bDA != null && (c968880bD9LIZ = c968890bDA.LIZ()) != null) {
            return Observable.just(c968880bD9LIZ);
        }
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) throws JSONException {
        ImSocialBaseData data = (ImSocialBaseData) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        RelationshipInfo relationshipInfo = (RelationshipInfo) data;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("start_time", relationshipInfo.getStartTime());
        jSONObject.put("continue_days", relationshipInfo.getContinueDays());
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) throws JSONException {
        ImSocialBaseData data = (ImSocialBaseData) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        SparkInfo sparkInfo = (SparkInfo) data;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("spark_status", sparkInfo.getStatus());
        jSONObject.put("spark_type", sparkInfo.getType());
        jSONObject.put("spark_value", sparkInfo.getSparkValue());
        jSONObject.put("continue_days", sparkInfo.getContinueDays());
        jSONObject.put("different_times", sparkInfo.getDifferentTimes());
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        return new String(new char[]{Character.forDigit((bByteValue >> 4) & 15, 16), Character.forDigit(bByteValue & 15, 16)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof NearbyC2CardData) && Intrinsics.areEqual(((NearbyC2CardData) it).getCardSubType(), NearbyC2CardSubType.DiamondGuideTipCard.getSubType())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyFeedItemList nearbyItemList = (NearbyFeedItemList) obj;
        Intrinsics.checkNotNullParameter(nearbyItemList, "nearbyItemList");
        NearbyFeedApi.LJ = System.currentTimeMillis();
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyPageType);
        if (nearbyFeedColdCacheManagerLIZ != null) {
            NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.FULL;
            String strLJII = C1006140cBF.LJII(nearbyPageType);
            Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
            nearbyFeedColdCacheManagerLIZ.LJIIJJI(nearbyFeedStyle, strLJII, nearbyItemList);
        }
        if (nearbyItemList.getItems() != null) {
            List<Aweme> items = nearbyItemList.getItems();
            Intrinsics.checkNotNull(items);
            int size = items.size();
            for (int i = 0; i < size; i++) {
                List<Aweme> items2 = nearbyItemList.getItems();
                Intrinsics.checkNotNull(items2);
                Aweme aweme = items2.get(i);
                if (aweme.getPoiStruct() != null && aweme.getPoiBizStruct() != null) {
                    PoiStruct poiStruct = aweme.getPoiStruct();
                    PoiBizStruct poiBizStruct = aweme.getPoiBizStruct();
                    Intrinsics.checkNotNull(poiBizStruct);
                    poiStruct.tradingDecInfo = poiBizStruct.getNearbyTradingDecisionInfo();
                }
            }
        }
        return nearbyItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        final FragmentActivity fragmentActivity;
        final NearbyGeneralBubbleStruct bubble = (NearbyGeneralBubbleStruct) obj;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            final C1004400c8R c1004400c8R = (C1004400c8R) ViewModelProviders.of(fragmentActivity).get(C1004400c8R.class);
            if (Intrinsics.areEqual(c1004400c8R.a.getValue(), Boolean.TRUE)) {
                boolean z = NearbyGeneralBubbleShortChainManager.LIZIZ;
                NearbyByteSyncGeneralBubbleManager.LIZJ(bubble);
            } else {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleShortChainManager$tryShowInitBubble$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1004400c8R.a.observe(fragmentActivity, new C507780Joz(new ALambdaS496S0200000_23(new Ref.BooleanRef(), bubble, 37)));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$202(kotlin.jvm.internal.AFLambdaS381S0000000_23 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r3 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeed) r3
            java.lang.String r0 = "familiarFeed"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            r2 = 1
            if (r0 == 0) goto L3b
            boolean r0 = r0.isFamiliar
            if (r0 != r2) goto L3b
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            boolean r0 = X.C10W6.LJIIL(r0)
            if (r0 != 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getAuthorUid()
        L26:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L47
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L39:
            r1 = 0
            goto L26
        L3b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            if (r0 == 0) goto L47
            int r1 = r0.recallType
            r0 = 3
            if (r1 != r0) goto L47
            goto L12
        L47:
            r2 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS381S0000000_23.invoke$202(kotlin.jvm.internal.AFLambdaS381S0000000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        int size;
        List listFilterNotNull;
        ShootWayList shootWayList = (ShootWayList) obj;
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchShootWayList success size is ");
        List<String> data = shootWayList.getData();
        if (data != null) {
            size = data.size();
        } else {
            size = 0;
        }
        sb.append(size);
        C1G59.LJIILJJIL(composerScheme, "ShootWayChecker", StringBuilderCache.release(sb));
        List<String> data2 = shootWayList.getData();
        if (data2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(data2)) != null) {
            ShootWayCheckerRepo.LIZ.getValue().storeStringArray("shoot_way_list", (String[]) listFilterNotNull.toArray(new String[0]));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        InterfaceC1780606rR it = (InterfaceC1780606rR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        System.out.println((Object) "RoomBaseContext messageCenter release");
        C970880bGN c970880bGN = (C970880bGN) it.getValue();
        Collection<KmpMessageListenerDelegate> collectionValues = c970880bGN.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "methodToDelegate.values");
        for (KmpMessageListenerDelegate kmpMessageListenerDelegate : collectionValues) {
            kmpMessageListenerDelegate.LIZLLL.clear();
            InterfaceC970870bGM interfaceC970870bGM = c970880bGN.LIZ;
            if (interfaceC970870bGM != null) {
                interfaceC970870bGM.LIZJ(kmpMessageListenerDelegate.LJ);
            }
        }
        c970880bGN.LIZJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        String str;
        boolean z;
        NearbyGuideResponse nearbyGuideResponse = (NearbyGuideResponse) obj;
        String str2 = ProfileManager.VERSION;
        if (nearbyGuideResponse.getGuideTimeStamp() > System.currentTimeMillis() / 1000) {
            boolean z2 = NearbyGeneralBubbleShortChainManager.LIZIZ;
            NearbyGeneralBubbleShortChainManager.LIZ = nearbyGuideResponse.getGuideTimeStamp();
            NearbyGeneralBubbleShortChainManager.LIZIZ = false;
            NearbyGeneralBubbleShortChainManager.LJ(NearbyGeneralBubbleShortChainManager.LIZ);
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestShort receive data ：");
            String guideDsl = nearbyGuideResponse.getGuideDsl();
            if (guideDsl != null && guideDsl.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            sb.append(z);
            CrashlyticsWrapper.log(4, "GeneralBubbleShort", StringBuilderCache.release(sb));
            nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(nearbyGuideResponse.getGuideDsl(), NearbyGeneralBubbleStruct.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.NearbyGeneralBubbleShortChainManager$requestShort$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestShort error. ");
            sb2.append(th.getMessage());
            CrashlyticsWrapper.log(4, "GeneralBubbleShort", StringBuilderCache.release(sb2));
            nearbyGeneralBubbleStruct = null;
        }
        boolean z3 = NearbyGeneralBubbleShortChainManager.LIZIZ;
        if (nearbyGeneralBubbleStruct != null) {
            nearbyGeneralBubbleStruct.setSource("nearby_guide");
            nearbyGeneralBubbleStruct.setBlockStage(0);
            C1004770c92.LJ(nearbyGeneralBubbleStruct);
            if (!NearbyGeneralBubbleShortChainManager.LIZIZ(nearbyGeneralBubbleStruct) && C1004600c8l.LIZIZ(nearbyGeneralBubbleStruct)) {
                C1004600c8l.LJ(nearbyGeneralBubbleStruct, "GeneralBubbleShort", get$arr$(182));
            }
        }
        C976500bPR c976500bPR = new C976500bPR("nearby_guide_req_monitor");
        if (!StringUtilsKt.isNonNullOrEmpty(nearbyGuideResponse.getGuideDsl())) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c976500bPR.LIZIZ("has_guide_dsl", str, NearbyMonitorParameterType.METRIC);
        if (nearbyGuideResponse.getGuideTimeStamp() <= 0) {
            str2 = "0";
        }
        c976500bPR.LIZIZ("has_time_stamp", str2, NearbyMonitorParameterType.METRIC);
        c976500bPR.LJ("", ProfileManager.VERSION, null, false, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$203(kotlin.jvm.internal.AFLambdaS381S0000000_23 r10, java.lang.Object r11) {
        /*
            com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse r11 = (com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse) r11
            com.ss.android.ugc.aweme.playlet.model.SeriesPopupStruct r0 = r11.getPopupInfo()
            r1 = 1
            if (r0 == 0) goto L39
            boolean r0 = r0.getCanPopup()
            if (r0 != r1) goto L39
            X.0cb8 r2 = new X.0cb8
            java.lang.String r3 = "homepage_playlet_stream"
            r4 = 5
            r5 = 0
            r0 = 2131236189(0x7f08155d, float:1.8088593E38)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.String r8 = "免广告权益即将消失"
            r9 = 12
            r6 = r5
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = "playlet_stream_expired_bubble"
            r2.LIZIZ = r0
            X.1D5G r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r1 == 0) goto L36
            X.0cGm r0 = new X.0cGm
            r0.<init>()
            r1.Cb0(r2, r0)
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            com.bytedance.keva.Keva r1 = X.C1009550cGk.LIZ()
            java.lang.String r11 = "playlet_tab_red_badge_store"
            java.lang.String r0 = ""
            java.lang.String r3 = r1.getString(r11, r0)
            java.lang.String r7 = ", content="
            java.lang.String r9 = "can not read or parse data to "
            java.lang.String r6 = "KevaStoreGsonObjectError"
            java.lang.String r10 = "1"
            java.lang.String r8 = "java/lang/Exception"
            java.lang.String r5 = "inv1"
            java.lang.String r4 = "c.s.a.u.aw.f.pla1.bu.con6.pla2.PlayletTabRedBadgeHandler$requestShowBubbleAndRedBadge$1"
            if (r3 == 0) goto L8c
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L8c
            X.0cGo r0 = new X.0cGo     // Catch: java.lang.Exception -> L6d
            r0.<init>()     // Catch: java.lang.Exception -> L6d
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L6d
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L6d
            java.lang.Object r3 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L6d
            goto L8d
        L6d:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<X.0cGn> r0 = X.C1009580cGn.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
        L8c:
            r3 = 0
        L8d:
            X.0cGn r3 = (X.C1009580cGn) r3
            if (r3 != 0) goto L96
            X.0cGn r3 = new X.0cGn
            r3.<init>()
        L96:
            r3.LIZ()
            r3.LJI()
            com.bytedance.keva.Keva r1 = X.C1009550cGk.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)     // Catch: java.lang.Exception -> La8
            r1.storeString(r11, r0)     // Catch: java.lang.Exception -> La8
            goto L36
        La8:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<X.0cGn> r0 = X.C1009580cGn.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS381S0000000_23.invoke$203(kotlin.jvm.internal.AFLambdaS381S0000000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        String aid;
        boolean zLJIJI;
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
        Aweme aweme = it.getAweme();
        familiarFeedUnreadRecommendManager.getClass();
        String aid2 = null;
        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
            if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
                Iterator<T> it2 = storyIdList.iterator();
                while (it2.hasNext()) {
                    if (!FamiliarTabService.INSTANCE.repetitionService().LJIJI(((StoryIdStruct) it2.next()).getStoryId())) {
                        zLJIJI = false;
                        break;
                    }
                }
                familiarFeedUnreadRecommendManager.LJJIIZ("story all read");
                zLJIJI = true;
            } else {
                familiarFeedUnreadRecommendManager.LJJIIZ("story all read");
                zLJIJI = true;
            }
        } else {
            IFamiliarRepetitionService iFamiliarRepetitionServiceRepetitionService = FamiliarTabService.INSTANCE.repetitionService();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            zLJIJI = iFamiliarRepetitionServiceRepetitionService.LJIJI(aid);
        }
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager2 = FamiliarFeedUnreadRecommendManager.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" check is not read ");
        Aweme aweme2 = it.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        sb.append(" = ");
        sb.append(!zLJIJI);
        familiarFeedUnreadRecommendManager2.LJJIIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(zLJIJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS381S0000000_23 aFLambdaS381S0000000_23, Object obj) {
        List<Long> listLJJLJ;
        Boolean boolLJJLJLI;
        C970330bFU c970330bFU;
        C970360bFX c970360bFXLIZJ;
        List<Long> listLJ;
        Boolean boolLIZ;
        ImBanInfoResponse imBanInfoResponse = (ImBanInfoResponse) obj;
        boolean zLJFF = false;
        ImBanInfoManager.LIZIZ = false;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BAN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got banInfo : ");
        Long lLIZIZ = null;
        if (imBanInfoResponse != null) {
            listLJJLJ = imBanInfoResponse.LJJLJ();
        } else {
            listLJJLJ = null;
        }
        sb.append(listLJJLJ);
        sb.append(" isPunished: ");
        if (imBanInfoResponse != null) {
            boolLJJLJLI = imBanInfoResponse.LJJLJLI();
        } else {
            boolLJJLJLI = null;
        }
        sb.append(boolLJJLJLI);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (imBanInfoResponse != null && imBanInfoResponse.status_code == 0 && imBanInfoResponse.LJJLJLI() != null) {
            c970330bFU = new C970330bFU(imBanInfoResponse.LJJLIIJ(), imBanInfoResponse.LJJLJ(), Long.valueOf(System.currentTimeMillis()), imBanInfoResponse.LJJLJLI().booleanValue(), imBanInfoResponse.LJJLIIIJLJLI(), imBanInfoResponse.LJJLIIIJLLLLLLLZ());
        } else {
            C970330bFU c970330bFU2 = ImBanInfoManager.LIZ;
            if (c970330bFU2 != null) {
                c970360bFXLIZJ = c970330bFU2.LIZJ();
            } else {
                c970360bFXLIZJ = null;
            }
            C970330bFU c970330bFU3 = ImBanInfoManager.LIZ;
            if (c970330bFU3 != null) {
                listLJ = c970330bFU3.LJ();
            } else {
                listLJ = null;
            }
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            C970330bFU c970330bFU4 = ImBanInfoManager.LIZ;
            if (c970330bFU4 != null) {
                zLJFF = c970330bFU4.LJFF();
            }
            C970330bFU c970330bFU5 = ImBanInfoManager.LIZ;
            if (c970330bFU5 != null) {
                boolLIZ = c970330bFU5.LIZ();
            } else {
                boolLIZ = null;
            }
            C970330bFU c970330bFU6 = ImBanInfoManager.LIZ;
            if (c970330bFU6 != null) {
                lLIZIZ = c970330bFU6.LIZIZ();
            }
            c970330bFU = new C970330bFU(c970360bFXLIZJ, listLJ, lValueOf, zLJFF, boolLIZ, lLIZIZ);
        }
        ImBanInfoManager.LIZ = c970330bFU;
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setImBanInfoSp(com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIZ(ImBanInfoManager.LIZ));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123 A[Catch: Exception -> 0x016d, TryCatch #0 {Exception -> 0x016d, blocks: (B:41:0x009f, B:43:0x00b0, B:45:0x00bf, B:47:0x00cb, B:49:0x00d3, B:50:0x00d5, B:52:0x00fc, B:64:0x0117, B:84:0x0144, B:70:0x0123, B:72:0x0127, B:82:0x0139, B:63:0x0110, B:83:0x0140), top: B:102:0x009f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$201(kotlin.jvm.internal.AFLambdaS381S0000000_23 r13, java.lang.Object r14) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS381S0000000_23.invoke$201(kotlin.jvm.internal.AFLambdaS381S0000000_23, java.lang.Object):java.lang.Object");
    }
}
