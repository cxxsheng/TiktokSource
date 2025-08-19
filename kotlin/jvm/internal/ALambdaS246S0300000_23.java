package kotlin.jvm.internal;

import X.AbstractC1021500ca1;
import X.AbstractC1022050cau;
import X.AbstractC1022140cb3;
import X.C1005530cAG;
import X.C1006140cBF;
import X.C1009660cGv;
import X.C1018970cVw;
import X.C1020000cXb;
import X.C1021060cZJ;
import X.C1021070cZK;
import X.C1021570ca8;
import X.C1023760cdf;
import X.C1136690fZo;
import X.C1B2O;
import X.C1B7M;
import X.C20741315zE;
import X.C2254131D4m;
import X.C2324221Frd;
import X.C2401111IsM;
import X.C787880Uoh;
import X.C962350b2c;
import X.C963500b4T;
import X.C969100bDV;
import X.C969690bES;
import X.C973450bKW;
import X.C973460bKX;
import X.C975320bNX;
import X.C975330bNY;
import X.C975700bO9;
import X.C975760bOF;
import X.C976460bPN;
import X.C976470bPO;
import X.C976860bQ1;
import X.C977360bQp;
import X.C979700bUb;
import X.C980590bW2;
import X.C980660bW9;
import X.C983350baU;
import X.C983360baV;
import X.C984700bcf;
import X.C989620bkb;
import X.C989680bkh;
import X.C989900bl3;
import X.C992170boi;
import X.C992260bor;
import X.C993090bqC;
import X.C993750brG;
import X.C993910brW;
import X.C994360bsF;
import X.C996690bw0;
import X.InterfaceC1006670cC6;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.FloatInfoStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfScreenDialogOpenParams;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper$addDialogTaskObservers$1$1;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyRxSettingRequest;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingRequestCallable;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.net.DyliteAssistantNetHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.view.UnreadHistoryView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedRequestDetectInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.ugc.aweme.BurningManInfo;
import com.ss.ugc.aweme.GroupInfo;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialRequestType;
import com.ss.ugc.aweme.RandomGroupMemberInfo;
import com.ss.ugc.aweme.SparkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS246S0300000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(C976470bPO c976470bPO, C975760bOF c975760bOF, GuessLikeRepository guessLikeRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = c976470bPO;
        this.l1 = c975760bOF;
        this.l2 = guessLikeRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(C992170boi c992170boi, Ref.BooleanRef booleanRef, GuessLikeAdapter guessLikeAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c992170boi;
        this.l1 = booleanRef;
        this.l2 = guessLikeAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(C993090bqC c993090bqC, C992260bor c992260bor, C996690bw0 c996690bw0, int i) {
        super(1);
        this.$t = i;
        this.l0 = c993090bqC;
        this.l2 = c992260bor;
        this.l1 = c996690bw0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(C1018970cVw c1018970cVw, C1018970cVw c1018970cVw2, HomeController homeController, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c1018970cVw;
        this.l2 = c1018970cVw2;
        this.l0 = homeController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(NearbyC2CardData nearbyC2CardData, NearbyC2CardData nearbyC2CardData2, Iterator<? extends NearbyC2CardData> it, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l0 = nearbyC2CardData;
        this.l1 = nearbyC2CardData2;
        this.l2 = it;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyC2DialogHelper nearbyC2DialogHelper, InterfaceC973680bKt interfaceC973680bKt, NearbyDiamondVM nearbyDiamondVM, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2DialogHelper;
        this.l1 = interfaceC973680bKt;
        this.l0 = nearbyDiamondVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyC2DialogHelper nearbyC2DialogHelper, NearbyDiamondVM nearbyDiamondVM, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2DialogHelper;
        this.l1 = nearbyDiamondVM;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyC2HomepageRepository nearbyC2HomepageRepository, C976460bPN c976460bPN, C975700bO9 c975700bO9, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2HomepageRepository;
        this.l1 = c976460bPN;
        this.l0 = c975700bO9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(DyliteAssistantNetHelper dyliteAssistantNetHelper, DyliteAssistantNetHelper dyliteAssistantNetHelper2, Function1<? super C1136690fZo, Unit> function1, Function1<? super String, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = dyliteAssistantNetHelper;
        this.l1 = dyliteAssistantNetHelper2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(UnreadHistoryView unreadHistoryView, UnreadHistoryView unreadHistoryView2, Aweme aweme, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = unreadHistoryView;
        this.l0 = unreadHistoryView2;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(FetchFeedRequestDetectInterceptor fetchFeedRequestDetectInterceptor, FetchFeedRequestDetectInterceptor fetchFeedRequestDetectInterceptor2, NetworkState networkState, HashMap<String, HashMap<String, Object>> map) {
        super(1);
        this.$t = map;
        this.l2 = fetchFeedRequestDetectInterceptor;
        this.l1 = fetchFeedRequestDetectInterceptor2;
        this.l0 = networkState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(List list, List<C1021070cZK> list2, AbstractC1021500ca1 abstractC1021500ca1, MsgReachGlobalContext msgReachGlobalContext) {
        super(1);
        this.$t = msgReachGlobalContext;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = abstractC1021500ca1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(List list, List<ImSocialRequestType> list2, CountDownLatch countDownLatch, Map<ImSocialRequestType, ImSocialBaseData> map) {
        super(1);
        this.$t = map;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(Map map, Map<ImSocialRequestType, ImSocialBaseData> map2, ImSocialRequestType imSocialRequestType, CountDownLatch countDownLatch) {
        super(1);
        this.$t = countDownLatch;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = imSocialRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(Continuation continuation, Continuation<? super Integer> continuation2, NearbyDotManager nearbyDotManager, NearbyTabDotInfo nearbyTabDotInfo) {
        super(1);
        this.$t = nearbyTabDotInfo;
        this.l0 = continuation;
        this.l2 = continuation2;
        this.l1 = nearbyDotManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(Function1 function1, Function1<? super DCard, Boolean> function12, Function1<? super DCard, Boolean> function13, Function2<? super DCard, ? super DCardFactory.ReuseBy, Boolean> function2) {
        super(1);
        this.$t = function2;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = function13;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        C980660bW9 c980660bW9 = (C980660bW9) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS246S0300000_23.l2;
        Intrinsics.checkNotNull(c980660bW9);
        nearbyC2DialogHelper.LJII(c980660bW9, ((InterfaceC973680bKt) aLambdaS246S0300000_23.l1).getFragment(), (NearbyDiamondVM) aLambdaS246S0300000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJI((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, (NearbyC2HomepageResponse) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJI((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJI((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, (NearbyC2HomepageResponse) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJI((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((Number) obj).longValue();
        FetchFeedRequestDetectInterceptor fetchFeedRequestDetectInterceptor = (FetchFeedRequestDetectInterceptor) aLambdaS246S0300000_23.l2;
        fetchFeedRequestDetectInterceptor.LJIIIIZZ.LIZIZ(fetchFeedRequestDetectInterceptor, (NetworkState) aLambdaS246S0300000_23.l1, (HashMap) aLambdaS246S0300000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MsgReachFunnelChartMobExtKt.LIZ((List) aLambdaS246S0300000_23.l1, (AbstractC1021500ca1) aLambdaS246S0300000_23.l2, it, (MsgReachGlobalContext) aLambdaS246S0300000_23.l0, 3, it.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        GroupInfo it = (GroupInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) aLambdaS246S0300000_23.l1).put((ImSocialRequestType) aLambdaS246S0300000_23.l2, it);
        ((CountDownLatch) aLambdaS246S0300000_23.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        BurningManInfo it = (BurningManInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) aLambdaS246S0300000_23.l1).put((ImSocialRequestType) aLambdaS246S0300000_23.l2, it);
        ((CountDownLatch) aLambdaS246S0300000_23.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        SparkInfo it = (SparkInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) aLambdaS246S0300000_23.l1).put((ImSocialRequestType) aLambdaS246S0300000_23.l2, it);
        ((CountDownLatch) aLambdaS246S0300000_23.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((GrouponHomePageRepository) aLambdaS246S0300000_23.l2).LJII((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, (C973460bKX) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((GrouponHomePageRepository) aLambdaS246S0300000_23.l2).LJII((C975700bO9) aLambdaS246S0300000_23.l0, (C976460bPN) aLambdaS246S0300000_23.l1, (C973460bKX) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LJ(((InterfaceC973680bKt) aLambdaS246S0300000_23.l1).getFragment(), (NearbyDiamondVM) aLambdaS246S0300000_23.l0, (Pair) obj, null, AFLambdaS381S0000000_23.get$arr$(58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        BulletContainerView it = (BulletContainerView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C992260bor) aLambdaS246S0300000_23.l2).LIZ.LJIIJ.put(((C993090bqC) aLambdaS246S0300000_23.l0).LJI(), (C996690bw0) aLambdaS246S0300000_23.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS246S0300000_23.l1;
        AbstractC1021500ca1 abstractC1021500ca1 = (AbstractC1021500ca1) aLambdaS246S0300000_23.l2;
        MsgReachGlobalContext msgReachGlobalContext = (MsgReachGlobalContext) aLambdaS246S0300000_23.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(it.LJI());
        sb.append(" code=");
        sb.append(it.LIZ());
        MsgReachFunnelChartMobExtKt.LIZ(list, abstractC1021500ca1, it, msgReachGlobalContext, 1, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS246S0300000_23 r2, java.lang.Object r3) {
        /*
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r2.l2
            com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment r0 = (com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment) r0
            boolean r0 = r0.v
            r1 = 1
            if (r0 == 0) goto L31
            if (r3 == 0) goto L31
            int r0 = r3.length()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L38
            java.lang.Object r0 = r2.l1
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.toString()
        L2b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L38
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L36:
            r0 = 0
            goto L2b
        L38:
            r1 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS246S0300000_23.invoke$30(kotlin.jvm.internal.ALambdaS246S0300000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        RandomGroupMemberInfo it = (RandomGroupMemberInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRandomGroupMemberSecUidList countDown ");
        sb.append(it);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((Map) aLambdaS246S0300000_23.l1).put((ImSocialRequestType) aLambdaS246S0300000_23.l2, it);
        ((CountDownLatch) aLambdaS246S0300000_23.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        Object objFirstOrNull;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS246S0300000_23.l0;
        CountDownLatch countDownLatch = (CountDownLatch) aLambdaS246S0300000_23.l1;
        Map map = (Map) aLambdaS246S0300000_23.l2;
        for (Object obj2 : list) {
            ImSocialRequestType imSocialRequestType = ImSocialRequestType.RelationshipInfo;
            if (obj2 == imSocialRequestType && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) it)) != null) {
                map.put(imSocialRequestType, objFirstOrNull);
            }
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String str;
        NearbyBottomDialogStruct nearbyBottomDialogStruct;
        Integer numValueOf;
        C980590bW2 c980590bW2 = (C980590bW2) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS246S0300000_23.l2;
        C1B2O fragment = ((InterfaceC973680bKt) aLambdaS246S0300000_23.l1).getFragment();
        NearbyDiamondVM nearbyDiamondVM = (NearbyDiamondVM) aLambdaS246S0300000_23.l0;
        nearbyC2DialogHelper.getClass();
        C994360bsF c994360bsF = null;
        if (c980590bW2 != null) {
            c994360bsF = c980590bW2.LIZ;
            str = c980590bW2.LIZJ;
            nearbyBottomDialogStruct = c980590bW2.LIZIZ;
            numValueOf = Integer.valueOf(c980590bW2.LIZLLL);
        } else {
            str = null;
            nearbyBottomDialogStruct = null;
            numValueOf = null;
        }
        nearbyC2DialogHelper.LJFF(nearbyDiamondVM, fragment, c994360bsF, str, nearbyBottomDialogStruct, numValueOf, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        ((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LJFF((NearbyDiamondVM) aLambdaS246S0300000_23.l0, ((InterfaceC973680bKt) aLambdaS246S0300000_23.l1).getFragment(), null, C989900bl3.LIZLLL(((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LIZJ), C989900bl3.LJIIIZ(((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LIZJ), null, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS246S0300000_23 r12, java.lang.Object r13) {
        /*
            java.lang.Integer r13 = (java.lang.Integer) r13
            java.lang.Object r6 = r12.l2
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper r6 = (com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper) r6
            java.lang.Object r0 = r12.l1
            X.0bKt r0 = (X.InterfaceC973680bKt) r0
            X.1B2O r8 = r0.getFragment()
            java.lang.Object r7 = r12.l0
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r7 = (com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM) r7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            int r5 = r13.intValue()
            r6.getClass()
            r0 = 2
            if (r5 == r0) goto L7b
            r0 = 3
            r4 = 5
            if (r5 == r0) goto L2b
            if (r5 == r4) goto L2b
            r0 = 6
            if (r5 == r0) goto L7b
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LIZJ
            com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct r0 = X.C989900bl3.LJIIIZ(r0)
            r3 = 0
            if (r0 == 0) goto L3e
            com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct r0 = r0.getHalfScreen()
            if (r0 == 0) goto L3e
            java.lang.Integer r3 = r0.getStyle()
        L3e:
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LIZJ
            X.0brK r2 = X.C989900bl3.LJIIL(r0)
            if (r2 == 0) goto L55
            X.0bVu r1 = new X.0bVu
            r1.<init>()
            java.lang.String r0 = r2.LJJIJIL
            r1.LIZ = r0
            java.lang.String r0 = r2.LJJIJL
            r1.LIZIZ = r0
            r7.q = r1
        L55:
            if (r5 != r4) goto L28
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LIZJ
            com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct r0 = X.C989900bl3.LJIIIZ(r0)
            if (r0 == 0) goto L28
            com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct r0 = r0.getHalfScreen()
            if (r0 == 0) goto L28
            if (r3 == 0) goto L28
            int r0 = r3.intValue()
            if (r0 != 0) goto L28
            r9 = 0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LIZJ
            java.lang.String r10 = X.C989900bl3.LIZLLL(r0)
            r13 = 0
            r11 = r9
            r12 = r9
            r6.LJFF(r7, r8, r9, r10, r11, r12, r13)
            goto L28
        L7b:
            r6.LJIIIIZZ()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS246S0300000_23.invoke$1(kotlin.jvm.internal.ALambdaS246S0300000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        NearbyC2HomepageDitoResponse it = (NearbyC2HomepageDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onHomepageRequestEnd loadMore");
        sb.append(System.currentTimeMillis() - ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJFF);
        CrashlyticsWrapper.log("NearbyC2HomepageRepository", StringBuilderCache.release(sb));
        ((C976460bPN) aLambdaS246S0300000_23.l1).LJII = System.currentTimeMillis();
        NearbyC2HomepageRepository nearbyC2HomepageRepository = (NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2;
        NearbyC2HomepageResponse nearbyC2HomepageResponseLJFF = nearbyC2HomepageRepository.LJFF((C975700bO9) aLambdaS246S0300000_23.l0, nearbyC2HomepageRepository.LJ, it);
        ((C976460bPN) aLambdaS246S0300000_23.l1).LJIIIIZZ = System.currentTimeMillis();
        return nearbyC2HomepageResponseLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        NearbyC2HomepageDitoResponse it = (NearbyC2HomepageDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onHomepageRequestEnd update");
        sb.append(System.currentTimeMillis() - ((NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2).LJFF);
        CrashlyticsWrapper.log("NearbyC2HomepageRepository", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C976460bPN) aLambdaS246S0300000_23.l1).LJII = jCurrentTimeMillis;
        NearbyC2HomepageRepository nearbyC2HomepageRepository = (NearbyC2HomepageRepository) aLambdaS246S0300000_23.l2;
        NearbyC2HomepageResponse nearbyC2HomepageResponseLJFF = nearbyC2HomepageRepository.LJFF((C975700bO9) aLambdaS246S0300000_23.l0, nearbyC2HomepageRepository.LJ, it);
        ((C976460bPN) aLambdaS246S0300000_23.l1).LJIIIIZZ = System.currentTimeMillis();
        nearbyC2HomepageResponseLJFF.r = System.currentTimeMillis() - jCurrentTimeMillis;
        nearbyC2HomepageResponseLJFF.s = System.currentTimeMillis();
        return nearbyC2HomepageResponseLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) throws JSONException {
        String requestId;
        InterfaceC980900bWX interfaceC980900bWXLIZIZ;
        Map<String, String> mapJe;
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == NearbyPageType.TAB_GROUP_BUY) {
            LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(it);
            String requestId2 = null;
            if (lifecycleOwnerLIZ != null && (interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwnerLIZ)) != null && (mapJe = interfaceC980900bWXLIZIZ.Je()) != null) {
                ((HashMap) aLambdaS246S0300000_23.l2).putAll(mapJe);
                JSONObject jSONObject = (JSONObject) aLambdaS246S0300000_23.l1;
                for (Map.Entry<String, String> entry : mapJe.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            HashMap map = (HashMap) aLambdaS246S0300000_23.l2;
            Aweme aweme = (Aweme) aLambdaS246S0300000_23.l0;
            if (aweme != null) {
                requestId2 = aweme.getRequestId();
            }
            map.put("initial_video_req_id", requestId2);
            JSONObject jSONObject2 = (JSONObject) aLambdaS246S0300000_23.l1;
            Aweme aweme2 = (Aweme) aLambdaS246S0300000_23.l0;
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = "";
            }
            jSONObject2.put("initial_video_req_id", requestId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        Map<String, Object> mapLIZ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1018970cVw) aLambdaS246S0300000_23.l1).LIZIZ() != null) {
            ShoppingGuideViewModel shoppingGuideViewModel = ((HomeController) aLambdaS246S0300000_23.l2).LIZLLL;
            String strLIZIZ = ((C1018970cVw) aLambdaS246S0300000_23.l1).LIZIZ();
            String strLIZ = ((C1018970cVw) aLambdaS246S0300000_23.l1).LIZ();
            if (strLIZ != null) {
                mapLIZ = C1020000cXb.LIZ(strLIZ);
            } else {
                mapLIZ = null;
            }
            C1B7M.LIZJ(shoppingGuideViewModel, new C2324221Frd(strLIZIZ, null, mapLIZ, it));
        }
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS246S0300000_23.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        C963500b4T c963500b4T = (C963500b4T) obj;
        ((DyliteAssistantNetHelper) aLambdaS246S0300000_23.l2).LIZ.set(false);
        if (c963500b4T.LIZLLL()) {
            ((Function1) aLambdaS246S0300000_23.l1).invoke(c963500b4T.LIZ());
        } else {
            Function1 function1 = (Function1) aLambdaS246S0300000_23.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorNum = ");
            sb.append(c963500b4T.LIZIZ());
            sb.append(", errorTips = ");
            sb.append(c963500b4T.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String aid;
        String uid;
        User author;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UnreadHistoryView unreadHistoryView = (UnreadHistoryView) aLambdaS246S0300000_23.l2;
        Aweme aweme = (Aweme) aLambdaS246S0300000_23.l0;
        unreadHistoryView.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        C2254131D4m.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("familiar_video_index", String.valueOf(C2254131D4m.LIZLLL()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_return_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.toptip.view.UnreadHistoryView", "com.ss.android.ugc.aweme.familiar.innerview.toptip.view.UnreadHistoryView", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        ((Function0) aLambdaS246S0300000_23.l1).invoke();
        EventBusWrapper.post(new C1023760cdf(2, 0, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String string;
        AbstractC1022050cau showBubbleResult = (AbstractC1022050cau) obj;
        Intrinsics.checkNotNullParameter(showBubbleResult, "showBubbleResult");
        ((MsgReachHandler) aLambdaS246S0300000_23.l2).LJIIZILJ(null);
        Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
        C1021570ca8.LIZ().LIZLLL(((MsgReachHandler) aLambdaS246S0300000_23.l2).LIZ, null);
        C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS246S0300000_23.l0;
        AbstractC1022140cb3 abstractC1022140cb3 = showBubbleResult.LIZIZ;
        if (abstractC1022140cb3 == null || (string = abstractC1022140cb3.toString()) == null) {
            string = showBubbleResult.LIZ;
        }
        MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, 14, string, null, null, false, 28);
        ((MsgReachHandler) aLambdaS246S0300000_23.l2).LJIL((C1021060cZJ) aLambdaS246S0300000_23.l0, showBubbleResult);
        ((ConflatedEventBus) aLambdaS246S0300000_23.l1).LIZ(MsgReachHandler.MsgReachNextSignal.BubbleFailed);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        JsonObject asJsonObject;
        List list = (List) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS246S0300000_23.l2;
        Intrinsics.checkNotNull(list);
        C1B2O fragment = ((InterfaceC973680bKt) aLambdaS246S0300000_23.l1).getFragment();
        NearbyDiamondVM nearbyDiamondVM = (NearbyDiamondVM) aLambdaS246S0300000_23.l0;
        nearbyC2DialogHelper.getClass();
        try {
            asJsonObject = new JsonParser().parse(C989900bl3.LIZLLL(nearbyC2DialogHelper.LIZJ)).getAsJsonObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.nea33", "hrenparmer1cha1", "java/lang/Exception", ProfileManager.VERSION);
            asJsonObject = null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nearbyC2DialogHelper.LJ(fragment, nearbyDiamondVM, (Pair) it.next(), asJsonObject, new ALambdaS907S0100000_23((List) arrayList, (List<String>) 61));
        }
        if ((!arrayList.isEmpty()) && nearbyC2DialogHelper.LIZIZ.LIZLLL() != null) {
            C1009660cGv.LIZ(new C962350b2c(arrayList));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        int iIntValue = ((Number) obj).intValue();
        Continuation continuation = (Continuation) aLambdaS246S0300000_23.l0;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Result.m1866constructorimpl(numValueOf);
        continuation.resumeWith(numValueOf);
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        c1005530cAG.getClass();
        if (C1005530cAG.LIZ(numValueOf2)) {
            QmiHandler.removeCallbacksAndMessages2(((NearbyDotManager) aLambdaS246S0300000_23.l2).LIZLLL, null);
            InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL = C2401111IsM.LIZIZ.LLLLLILLIL();
            NearbyDotManager nearbyDotManager = (NearbyDotManager) aLambdaS246S0300000_23.l2;
            interfaceC1006670cC6LLLLLILLIL.LJIIJJI(true, nearbyDotManager.LIZJ, nearbyDotManager.LIZIZ);
        }
        if (iIntValue == 0 && (nearbyGeneralBubble = ((NearbyTabDotInfo) aLambdaS246S0300000_23.l1).getNearbyGeneralBubble()) != null) {
            long dotDowngradeTime = nearbyGeneralBubble.getDotDowngradeTime();
            if (dotDowngradeTime > 0) {
                NearbyDotManager nearbyDotManager2 = (NearbyDotManager) aLambdaS246S0300000_23.l2;
                nearbyDotManager2.LIZLLL.postDelayed((Runnable) nearbyDotManager2.LJFF.getValue(), dotDowngradeTime * 1000);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        int iIntValue = ((Number) obj).intValue();
        Continuation continuation = (Continuation) aLambdaS246S0300000_23.l0;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Result.m1866constructorimpl(numValueOf);
        continuation.resumeWith(numValueOf);
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        c1005530cAG.getClass();
        if (C1005530cAG.LIZ(numValueOf2)) {
            QmiHandler.removeCallbacksAndMessages2(((NearbyDotManager) aLambdaS246S0300000_23.l2).LIZLLL, null);
            InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL = C2401111IsM.LIZIZ.LLLLLILLIL();
            NearbyDotManager nearbyDotManager = (NearbyDotManager) aLambdaS246S0300000_23.l2;
            interfaceC1006670cC6LLLLLILLIL.LJIIJJI(true, nearbyDotManager.LIZJ, nearbyDotManager.LIZIZ);
        }
        if (iIntValue == 0 && (nearbyGeneralBubble = ((NearbyTabDotInfo) aLambdaS246S0300000_23.l1).getNearbyGeneralBubble()) != null) {
            long dotDowngradeTime = nearbyGeneralBubble.getDotDowngradeTime();
            if (dotDowngradeTime > 0) {
                NearbyDotManager nearbyDotManager2 = (NearbyDotManager) aLambdaS246S0300000_23.l2;
                nearbyDotManager2.LIZLLL.postDelayed((Runnable) nearbyDotManager2.LJFF.getValue(), dotDowngradeTime * 1000);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        boolean z;
        DCard it = (DCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) ((Function1) aLambdaS246S0300000_23.l1).invoke(it)).booleanValue() && ((Boolean) ((Function1) aLambdaS246S0300000_23.l2).invoke(it)).booleanValue() && ((Boolean) ((Function2) aLambdaS246S0300000_23.l0).invoke(it, DCardFactory.ReuseBy.REUSE_FROM_RECYCLE_POOL_WITH_SAME_TEMPLATE_AND_SAME_DATA)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        NearbyHalfScreenStruct halfScreen;
        HalfScreenDialogOpenParams halfScreenDialogOpenParams = (HalfScreenDialogOpenParams) obj;
        NearbyBottomDialogStruct guideContext = halfScreenDialogOpenParams.getGuideContext();
        if (guideContext != null && (halfScreen = guideContext.getHalfScreen()) != null) {
            String diamondUpdateInfo = halfScreenDialogOpenParams.getDiamondUpdateInfo();
            Integer style = halfScreen.getStyle();
            if (style != null && style.intValue() == 0) {
                ((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LJFF((NearbyDiamondVM) aLambdaS246S0300000_23.l1, (Fragment) aLambdaS246S0300000_23.l0, null, diamondUpdateInfo, guideContext, null, 2);
            } else {
                Integer style2 = halfScreen.getStyle();
                if (style2 != null && style2.intValue() == 1) {
                    String groupId = halfScreen.getGroupId();
                    if (groupId == null) {
                        groupId = NearbyHalfOptSetting.LIZ().getGroup(halfScreen.getId(), ((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2).LIZJ);
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyC2DialogHelper$addDialogTaskObservers$1$1((NearbyC2DialogHelper) aLambdaS246S0300000_23.l2, groupId, halfScreen.getId(), halfScreen, guideContext, diamondUpdateInfo, null), 2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS246S0300000_23 r3, java.lang.Object r4) {
        /*
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType r4 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r1 = r3.l0
            X.0boi r1 = (X.C992170boi) r1
            boolean r0 = r1 instanceof X.InterfaceC983310baQ
            r2 = 1
            if (r0 == 0) goto L99
            int[] r1 = X.C983330baS.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L4f
            r0 = 2
            if (r1 != r0) goto L6e
            java.lang.Object r1 = r3.l0
            X.0boi r1 = (X.C992170boi) r1
            boolean r0 = r1.LJIIIZ
            if (r0 != 0) goto L6e
            X.0baQ r1 = (X.InterfaceC983310baQ) r1
            java.lang.String r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L4c
            java.lang.Object r1 = r3.l0
            X.0boi r1 = (X.C992170boi) r1
            X.0baQ r1 = (X.InterfaceC983310baQ) r1
            r0 = 0
            r1.LJIIIZ(r0)
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            X.0baQ r0 = (X.InterfaceC983310baQ) r0
            r0.LIZIZ()
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            r0.LJIIJ = r2
            java.lang.Object r0 = r3.l1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r2
        L4c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            X.0baQ r0 = (X.InterfaceC983310baQ) r0
            java.lang.String r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r3.l0
            X.0boi r1 = (X.C992170boi) r1
            boolean r0 = r1.LJIIIZ
            if (r0 != 0) goto L4c
            r1.LJIIIZ = r2
            r1.LJIIJ = r2
            java.lang.Object r0 = r3.l1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r2
            goto L4c
        L6e:
            java.lang.Object r0 = r3.l2
            com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter r0 = (com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter) r0
            java.util.concurrent.CopyOnWriteArrayList<X.0boi> r1 = r0.c
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            r1.remove(r0)
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r0.LIZIZ
            java.lang.String r1 = r0.LJIIIIZZ
            if (r1 == 0) goto L92
            java.lang.Object r0 = r3.l2
            com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter r0 = (com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter) r0
            X.0bnW r0 = r0.a
            com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel r0 = r0.c
            if (r0 == 0) goto L92
            r0.LIZ(r1)
        L92:
            java.lang.Object r0 = r3.l1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r2
            goto L4c
        L99:
            java.lang.Object r0 = r3.l2
            com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter r0 = (com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter) r0
            java.util.concurrent.CopyOnWriteArrayList<X.0boi> r0 = r0.c
            r0.remove(r1)
            java.lang.Object r0 = r3.l0
            X.0boi r0 = (X.C992170boi) r0
            com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r0.LIZIZ
            java.lang.String r1 = r0.LJIIIIZZ
            if (r1 == 0) goto Lb9
            java.lang.Object r0 = r3.l2
            com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter r0 = (com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter) r0
            X.0bnW r0 = r0.a
            com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel r0 = r0.c
            if (r0 == 0) goto Lb9
            r0.LIZ(r1)
        Lb9:
            java.lang.Object r0 = r3.l1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r2
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS246S0300000_23.invoke$17(kotlin.jvm.internal.ALambdaS246S0300000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        RemoveType it = (RemoveType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C983360baV.LIZ[it.ordinal()];
        if (i != 1) {
            if (i != 2 || ((NearbyC2CardData) aLambdaS246S0300000_23.l0).isDislike()) {
                ((Iterator) aLambdaS246S0300000_23.l1).remove();
                ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
            } else {
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) aLambdaS246S0300000_23.l0;
                if (nearbyC2CardData != null && nearbyC2CardData.getRecommendAfterClickData() != null) {
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setRecommendAfterClickData(null);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setRecommendAfterClickNeedReUpdateUIDelay(true);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setChanged(true);
                    ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
                }
            }
        } else {
            NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) aLambdaS246S0300000_23.l0;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.getRecommendAfterClickData() != null) {
                if (!((NearbyC2CardData) aLambdaS246S0300000_23.l0).isDislike()) {
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setDislike(true);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setChanged(true);
                    ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
                }
            } else {
                ((Iterator) aLambdaS246S0300000_23.l1).remove();
                ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        RemoveType it = (RemoveType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C983350baU.LIZ[it.ordinal()];
        if (i != 1) {
            if (i != 2 || ((NearbyC2CardData) aLambdaS246S0300000_23.l0).isDislike()) {
                ((Iterator) aLambdaS246S0300000_23.l1).remove();
                ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
            } else {
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) aLambdaS246S0300000_23.l0;
                if (nearbyC2CardData != null && nearbyC2CardData.getRecommendAfterClickData() != null) {
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setRecommendAfterClickData(null);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setRecommendAfterClickNeedReUpdateUIDelay(true);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setChanged(true);
                    ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
                }
            }
        } else {
            NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) aLambdaS246S0300000_23.l0;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.getRecommendAfterClickData() != null) {
                if (!((NearbyC2CardData) aLambdaS246S0300000_23.l0).isDislike()) {
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setDislike(true);
                    ((NearbyC2CardData) aLambdaS246S0300000_23.l0).setChanged(true);
                    ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
                }
            } else {
                ((Iterator) aLambdaS246S0300000_23.l1).remove();
                ((Ref.BooleanRef) aLambdaS246S0300000_23.l2).element = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String imprId;
        Object obj2;
        C977360bQp c977360bQp;
        final C976860bQ1 c976860bQ1LIZ;
        int size;
        LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ;
        boolean z;
        C975330bNY c975330bNYLIZJ;
        Map<String, Object> mapLIZIZ;
        final GuessLikeDitoResponse it = (GuessLikeDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C976470bPO) aLambdaS246S0300000_23.l0).LJIIIZ = System.currentTimeMillis();
        ((C976470bPO) aLambdaS246S0300000_23.l0).LIZ(it.getMParameters(), NearbyMonitorParameterType.METRIC);
        C976470bPO c976470bPO = (C976470bPO) aLambdaS246S0300000_23.l0;
        LogPbBean logPb = it.getLogPb();
        List<C992170boi> list = null;
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        c976470bPO.LJFF("request_id", imprId);
        C975320bNX ditoPage = it.getDitoPage();
        if (ditoPage != null && (c975330bNYLIZJ = ditoPage.LIZJ()) != null && (mapLIZIZ = c975330bNYLIZJ.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("server_latency");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            ((C976470bPO) aLambdaS246S0300000_23.l0).LJIILIIL = (String) obj2;
        }
        String strLIZIZ = ((C975760bOF) aLambdaS246S0300000_23.l1).LIZIZ();
        int size2 = 0;
        if (strLIZIZ != null) {
            C975760bOF c975760bOF = (C975760bOF) aLambdaS246S0300000_23.l1;
            C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
            LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ2 = C973450bKW.LIZ(strLIZIZ);
            if (lifeMallPreloadCoverExpLIZ2 != null && lifeMallPreloadCoverExpLIZ2.LIZ() && (lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(strLIZIZ)) != null) {
                C975320bNX ditoPage2 = it.getDitoPage();
                if (c975760bOF.LIZ() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                lifeMallPreloadCoverExpLIZ.LIZJ(ditoPage2, false, z);
            }
        }
        GuessLikeRepository guessLikeRepository = (GuessLikeRepository) aLambdaS246S0300000_23.l2;
        GuessLikePageViewModel guessLikePageViewModelLIZIZ = guessLikeRepository.LIZIZ(guessLikeRepository.LIZLLL, it.getDitoPage());
        ((C976470bPO) aLambdaS246S0300000_23.l0).LJIIJ = System.currentTimeMillis();
        if (((C975760bOF) aLambdaS246S0300000_23.l1).LIZ() == 0 && (c977360bQp = ((GuessLikeRepository) aLambdaS246S0300000_23.l2).LIZ.v) != null && (c976860bQ1LIZ = c977360bQp.LIZ()) != null) {
            if (guessLikePageViewModelLIZIZ != null) {
                list = guessLikePageViewModelLIZIZ.f;
            }
            if (c976860bQ1LIZ.LIZIZ.LIZIZ() == 1) {
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (size >= c976860bQ1LIZ.LIZIZ.LIZJ()) {
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (C992170boi c992170boi : list) {
                            if (c992170boi.LIZIZ.LIZ() == null || (!r0.LIZ())) {
                                arrayList.add(c992170boi);
                            }
                        }
                        size2 = arrayList.size();
                    }
                    if (size2 >= c976860bQ1LIZ.LIZIZ.LIZJ()) {
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bPu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C976780bPt c976780bPt = C976780bPt.LIZ;
                                String scene = c976860bQ1LIZ.LIZ.LIZ;
                                GuessLikeDitoResponse data = it;
                                Intrinsics.checkNotNullParameter(scene, "scene");
                                Intrinsics.checkNotNullParameter(data, "data");
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                boolean zLIZ = C990220blZ.LIZ();
                                C976830bPy c976830bPy = new C976830bPy(AccountProxyService.userService().getCurUserId(), Boolean.valueOf(zLIZ), Long.valueOf(jCurrentTimeMillis), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), data));
                                Keva keva = C976780bPt.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(keva, "keva");
                                try {
                                    keva.storeString(scene, GsonUtil.toJson(c976830bPy));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.per1.ca.gue3", "trca", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("can storeGsonObject ");
                                    sb.append(C976830bPy.class.getSimpleName());
                                    sb.append(", key=");
                                    sb.append(scene);
                                    ALog.w("CommonKevaUtils", StringBuilderCache.release(sb), e);
                                }
                                C976780bPt.LIZJ.put(scene, new Pair<>(c976830bPy, data));
                            }
                        });
                    }
                }
            }
        }
        return guessLikePageViewModelLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        int i;
        String strLJI;
        NearbyHalfScreenStruct halfScreen;
        C989620bkb c989620bkb;
        C989620bkb c989620bkb2;
        C993910brW build = (C993910brW) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C993750brG c993750brG = ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ;
        NearbyPageType nearbyPageType = c993750brG.LJIILL;
        C979700bUb c979700bUb = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb == null || (strLIZ = c979700bUb.LIZ("city_code", c993750brG.LIZ)) == null) {
            strLIZ = ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZ;
        }
        build.LJI(strLIZ);
        build.LJJIIJZLJL(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZIZ);
        C979700bUb c979700bUb2 = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb2 == null || (strLIZ2 = c979700bUb2.LIZ("roam_city_name", ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZJ)) == null) {
            strLIZ2 = ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZJ;
        }
        build.LJJII(strLIZ2);
        C979700bUb c979700bUb3 = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb3 == null || (strLIZ3 = c979700bUb3.LIZ("roam_city_code", ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZLLL)) == null) {
            strLIZ3 = ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LIZLLL;
        }
        build.LJJIFFI(strLIZ3);
        build.LJJIIJ(NearbySettingApi.LIZIZ(nearbyPageType));
        build.LJJIII(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJ);
        if (C20741315zE.LIZ(nearbyPageType)) {
            i = 3;
        } else {
            i = 0;
        }
        build.LJIIJ(i);
        build.LJIJI(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJI);
        build.LJII(false);
        build.LJIILIIL(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJII);
        build.LJIIIZ(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIIIIZZ);
        build.LJIILL(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIIIZ);
        build.LJJI(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIIJ);
        build.LJIJJ(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIIJJI);
        C989680bkh c989680bkh = (C989680bkh) aLambdaS246S0300000_23.l1;
        Integer numLIZJ = null;
        if (c989680bkh != null && (c989620bkb2 = c989680bkh.LIZJ) != null) {
            strLJI = c989620bkb2.LJI();
        } else {
            strLJI = null;
        }
        build.LJJ(strLJI);
        build.LJIIL(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIILIIL);
        build.LJJIIZ(((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIILJJIL);
        build.LJIILLIIL(C2401111IsM.LIZIZ.z7() ? 1 : 0);
        FloatInfoStruct floatInfoStruct = new FloatInfoStruct();
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(nearbyPageType);
        if (nearbyBottomDialogStructLJIIIZ != null) {
            halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
        } else {
            halfScreen = null;
        }
        floatInfoStruct.convert(halfScreen);
        build.LJIILJJIL(floatInfoStruct.toJSONStr());
        String str = ((NearbyRxSettingRequest) aLambdaS246S0300000_23.l2).LIZ.LJIILLIIL;
        if (str == null) {
            str = "";
        }
        build.LJIJ(str);
        C989680bkh c989680bkh2 = (C989680bkh) aLambdaS246S0300000_23.l1;
        if (c989680bkh2 != null && (c989620bkb = c989680bkh2.LIZJ) != null) {
            numLIZJ = c989620bkb.LIZJ();
        }
        if (numLIZJ == null) {
            numLIZJ = 0;
        }
        build.LJFF(numLIZJ.intValue());
        build.LJIIJJI(C1006140cBF.LJIIIIZZ(nearbyPageType));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS246S0300000_23 aLambdaS246S0300000_23, Object obj) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        int i;
        String strLJI;
        NearbyHalfScreenStruct halfScreen;
        C989620bkb c989620bkb;
        C989620bkb c989620bkb2;
        C993910brW build = (C993910brW) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C993750brG c993750brG = ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a;
        NearbyPageType nearbyPageType = c993750brG.LJIILL;
        C979700bUb c979700bUb = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb == null || (strLIZ = c979700bUb.LIZ("city_code", c993750brG.LIZ)) == null) {
            strLIZ = ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZ;
        }
        build.LJI(strLIZ);
        build.LJJIIJZLJL(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZIZ);
        C979700bUb c979700bUb2 = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb2 == null || (strLIZ2 = c979700bUb2.LIZ("roam_city_name", ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZJ)) == null) {
            strLIZ2 = ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZJ;
        }
        build.LJJII(strLIZ2);
        C979700bUb c979700bUb3 = (C979700bUb) aLambdaS246S0300000_23.l0;
        if (c979700bUb3 == null || (strLIZ3 = c979700bUb3.LIZ("roam_city_code", ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZLLL)) == null) {
            strLIZ3 = ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LIZLLL;
        }
        build.LJJIFFI(strLIZ3);
        build.LJJIIJ(NearbySettingApi.LIZIZ(nearbyPageType));
        build.LJJIII(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJ);
        if (C20741315zE.LIZ(nearbyPageType)) {
            i = 3;
        } else {
            i = 0;
        }
        build.LJIIJ(i);
        build.LJIJI(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJI);
        build.LJII(false);
        build.LJIILIIL(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJII);
        build.LJIIIZ(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIIIIZZ);
        build.LJIILL(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIIIZ);
        build.LJJI(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIIJ);
        build.LJIJJ(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIIJJI);
        C989680bkh c989680bkh = (C989680bkh) aLambdaS246S0300000_23.l1;
        Integer numLIZJ = null;
        if (c989680bkh != null && (c989620bkb2 = c989680bkh.LIZJ) != null) {
            strLJI = c989620bkb2.LJI();
        } else {
            strLJI = null;
        }
        build.LJJ(strLJI);
        build.LJIIL(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIILIIL);
        build.LJJIIZ(((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIILJJIL);
        build.LJIILLIIL(C2401111IsM.LIZIZ.z7() ? 1 : 0);
        FloatInfoStruct floatInfoStruct = new FloatInfoStruct();
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(nearbyPageType);
        if (nearbyBottomDialogStructLJIIIZ != null) {
            halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
        } else {
            halfScreen = null;
        }
        floatInfoStruct.convert(halfScreen);
        build.LJIILJJIL(floatInfoStruct.toJSONStr());
        String str = ((NearbySettingRequestCallable) aLambdaS246S0300000_23.l2).a.LJIILLIIL;
        if (str == null) {
            str = "";
        }
        build.LJIJ(str);
        C989680bkh c989680bkh2 = (C989680bkh) aLambdaS246S0300000_23.l1;
        if (c989680bkh2 != null && (c989620bkb = c989680bkh2.LIZJ) != null) {
            numLIZJ = c989620bkb.LIZJ();
        }
        if (numLIZJ == null) {
            numLIZJ = 0;
        }
        build.LJFF(numLIZJ.intValue());
        build.LJIIJJI(C1006140cBF.LJIIIIZZ(nearbyPageType));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(MsgPublishPreviewFragment msgPublishPreviewFragment, IMUser iMUser, Long l, int i) {
        super(1);
        this.$t = i;
        this.l2 = msgPublishPreviewFragment;
        this.l0 = iMUser;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(GrouponHomePageRepository grouponHomePageRepository, C975700bO9 c975700bO9, C976460bPN c976460bPN, int i) {
        super(1);
        this.$t = i;
        this.l2 = grouponHomePageRepository;
        this.l0 = c975700bO9;
        this.l1 = c976460bPN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyC2HomepageRepository nearbyC2HomepageRepository, C975700bO9 c975700bO9, C976460bPN c976460bPN, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2HomepageRepository;
        this.l0 = c975700bO9;
        this.l1 = c976460bPN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyC2DialogHelper nearbyC2DialogHelper, NearbyDiamondVM nearbyDiamondVM, InterfaceC973680bKt interfaceC973680bKt, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2DialogHelper;
        this.l0 = nearbyDiamondVM;
        this.l1 = interfaceC973680bKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(HashMap map, HashMap<String, String> map2, Aweme aweme, JSONObject jSONObject) {
        super(1);
        this.$t = jSONObject;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS246S0300000_23(MsgReachHandler msgReachHandler, MsgReachHandler msgReachHandler2, C1021060cZJ c1021060cZJ, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus) {
        super(1);
        this.$t = conflatedEventBus;
        this.l2 = msgReachHandler;
        this.l0 = msgReachHandler2;
        this.l1 = c1021060cZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbyRxSettingRequest nearbyRxSettingRequest, C979700bUb c979700bUb, C989680bkh c989680bkh, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyRxSettingRequest;
        this.l0 = c979700bUb;
        this.l1 = c989680bkh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS246S0300000_23(NearbySettingRequestCallable nearbySettingRequestCallable, C979700bUb c979700bUb, C989680bkh c989680bkh, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbySettingRequestCallable;
        this.l0 = c979700bUb;
        this.l1 = c989680bkh;
    }
}
