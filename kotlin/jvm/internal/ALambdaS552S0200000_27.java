package kotlin.jvm.internal;

import X.AbstractC1233440i5r;
import X.AbstractC1233510i5y;
import X.AbstractC1242470iKQ;
import X.AbstractC1244660iNx;
import X.C0ITF;
import X.C1233400i5n;
import X.C1233410i5o;
import X.C1233420i5p;
import X.C1233430i5q;
import X.C1233450i5s;
import X.C1233460i5t;
import X.C1233540i61;
import X.C1233550i62;
import X.C1233560i63;
import X.C1233570i64;
import X.C1233580i65;
import X.C1233590i66;
import X.C1233600i67;
import X.C1233610i68;
import X.C1233620i69;
import X.C1233630i6A;
import X.C1233640i6B;
import X.C1233650i6C;
import X.C1233800i6R;
import X.C1235020i8P;
import X.C1235080i8V;
import X.C1235250i8m;
import X.C1235350i8w;
import X.C1236200iAJ;
import X.C1236380iAb;
import X.C1236480iAl;
import X.C1236550iAs;
import X.C1236830iBK;
import X.C1237070iBi;
import X.C1238600iEB;
import X.C1240050iGW;
import X.C1240130iGe;
import X.C1240950iHy;
import X.C1242280iK7;
import X.C1242660iKj;
import X.C1242730iKq;
import X.C1243490iM4;
import X.C1243880iMh;
import X.C1243890iMi;
import X.C1244150iN8;
import X.C1244540iNl;
import X.C1244600iNr;
import X.C1244770iO8;
import X.C1244790iOA;
import X.C1244820iOD;
import X.C1244890iOK;
import X.C1244900iOL;
import X.C1244920iON;
import X.C1244930iOO;
import X.C1244940iOP;
import X.C1244950iOQ;
import X.C1244970iOS;
import X.C1245030iOY;
import X.C1245170iOm;
import X.C1246130iQK;
import X.C1246420iQn;
import X.C1246430iQo;
import X.C1246440iQp;
import X.C1246450iQq;
import X.C1246470iQs;
import X.C1246500iQv;
import X.C1248810iUe;
import X.C1251250iYa;
import X.C1252660iar;
import X.C1252820ib7;
import X.C1275440jBb;
import X.C1275590jBq;
import X.C1276870jDu;
import X.C1276930jE0;
import X.C1276940jE1;
import X.C13T3;
import X.C19KB;
import X.C2059807vN;
import X.C3247017q;
import X.C471500IUf;
import X.C719402kf;
import X.C721202kx;
import X.C722102l6;
import X.C784300Uiv;
import X.C959060axJ;
import X.C963640b4h;
import X.C972820bJV;
import X.HandlerC1244670iNy;
import X.InterfaceC1233210i5U;
import X.InterfaceC1236460iAj;
import X.InterfaceC1236470iAk;
import X.InterfaceC1236670iB4;
import X.InterfaceC1237080iBj;
import X.InterfaceC1242740iKr;
import X.InterfaceC1253050ibU;
import X.InterfaceC832770Weu;
import Y.ACallableS122S0200000_27;
import Y.AConsumerS114S0100000_27;
import Y.AOSubscribeS86S1100000_20;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.util.Base64;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.api_control.event.ExceptionReporter;
import com.bytedance.api_control.impl.ApiControlPerfMonitor;
import com.bytedance.api_control.impl.BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.express.ExprRunner;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.jump.JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.engine.CloudSubEngine;
import com.bytedance.squirtle.security.jump.engine.RulerSubEngine;
import com.bytedance.squirtle.security.jump.engine.TraditionalSubEngine;
import com.bytedance.squirtle.security.jump.judge.RulerJudge;
import com.bytedance.squirtle.security.jump.judge.SeclinkJudge;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.event.SFWEventShare;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.bytedance.timon.douyin.DouyinComplianceLifecycleService;
import com.bytedance.timon.douyin.IUITrackerRecordService;
import com.bytedance.timon.douyin.UIActionLifecycleService;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timon.log.TMLogCollectorWrapper;
import com.bytedance.timon.log.system.ApiStatisticSystemV2;
import com.bytedance.timon.log.trace.HashTraceHolder;
import com.bytedance.timon.network.api.model.TMContentDetectionItem;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.trans.detect.config.TransDetectConfigManager;
import com.bytedance.timon.network.trans.detect.detector.TransRequestDetector;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.bytedance.timon_monitor_impl.basicpipline.ApiBasicModePipeline;
import com.bytedance.timon_monitor_impl.basicpipline.RuleEngineHardCodeSystem;
import com.bytedance.timon_monitor_impl.call.stastics.ActionSender;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandlerV2;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.config.TMSettingFetcher;
import com.bytedance.timonbase.pipeline.TimonBasicModeCenter;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.report.TMReportCache;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LegoTaskAddOptExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.aweme.legoImp.task.ABRetrieveConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.bytex.async.stack.DelegateManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.HandlerRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS552S0200000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(C1236380iAb c1236380iAb, CopyOnWriteArrayList copyOnWriteArrayList, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1236380iAb;
        this.l1 = copyOnWriteArrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(InterfaceC1237080iBj interfaceC1237080iBj, Map map, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1237080iBj;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(C1244790iOA c1244790iOA, C1244770iO8 c1244770iO8, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1244790iOA;
        this.l0 = c1244770iO8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(C1246420iQn c1246420iQn, TimonEntity timonEntity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1246420iQn;
        this.l0 = timonEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Activity activity, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Application application, IPluginInternalService iPluginInternalService, int i) {
        super(0);
        this.$t = i;
        this.l0 = application;
        this.l1 = iPluginInternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Application application, TMSettingFetcher tMSettingFetcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = application;
        this.l1 = tMSettingFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Context context, C1233800i6R c1233800i6R, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = c1233800i6R;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Context context, Intent[] intentArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = intentArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Bundle bundle, C784300Uiv c784300Uiv, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = c784300Uiv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(AdLpSecResourceProxy adLpSecResourceProxy, WebView webView, int i) {
        super(0);
        this.$t = i;
        this.l1 = adLpSecResourceProxy;
        this.l0 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS552S0200000_27(EntryController entryController, EntryController entryController2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = entryController;
        this.l0 = entryController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(ApiControlPerfMonitor apiControlPerfMonitor, CertContext certContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = apiControlPerfMonitor;
        this.l0 = certContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1 bpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = bpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(RulerSubEngine rulerSubEngine, Map map, int i) {
        super(0);
        this.$t = i;
        this.l1 = rulerSubEngine;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(TraditionalSubEngine.ScanTask scanTask, InterfaceC1236670iB4 interfaceC1236670iB4, int i) {
        super(0);
        this.$t = i;
        this.l1 = scanTask;
        this.l0 = interfaceC1236670iB4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(SFWEventShare sFWEventShare, C1235020i8P c1235020i8P, int i) {
        super(0);
        this.$t = i;
        this.l1 = sFWEventShare;
        this.l0 = c1235020i8P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(DouyinComplianceLifecycleService douyinComplianceLifecycleService, Application application, int i) {
        super(0);
        this.$t = i;
        this.l1 = douyinComplianceLifecycleService;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(TMLogCollectorWrapper tMLogCollectorWrapper, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l1 = tMLogCollectorWrapper;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(TransRequestDetector transRequestDetector, C1242280iK7 c1242280iK7, int i) {
        super(0);
        this.$t = i;
        this.l1 = transRequestDetector;
        this.l0 = c1242280iK7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(SceneInfoNode sceneInfoNode, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = sceneInfoNode;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS552S0200000_27(Aweme aweme, Aweme aweme2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = aweme;
        this.l1 = aweme2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(MALegoTaskComponent mALegoTaskComponent, IExternalService iExternalService, int i) {
        super(0);
        this.$t = i;
        this.l1 = mALegoTaskComponent;
        this.l0 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(DelayWorkManager delayWorkManager, DelayWorkManager.GroupWork groupWork, int i) {
        super(0);
        this.$t = i;
        this.l0 = delayWorkManager;
        this.l1 = groupWork;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(HandlerRunnable handlerRunnable, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = handlerRunnable;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(List list, AbsNetworkHookApi absNetworkHookApi, int i) {
        super(0);
        this.$t = i;
        this.l0 = list;
        this.l1 = absNetworkHookApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Map.Entry entry, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l0 = entry;
        this.l1 = function2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((EntryController) aLambdaS552S0200000_27.l1).LJJZ((Map) aLambdaS552S0200000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        return ((InterfaceC1236670iB4) aLambdaS552S0200000_27.l0).LIZJ(((TraditionalSubEngine.ScanTask) aLambdaS552S0200000_27.l1).d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((EntryController) aLambdaS552S0200000_27.l1).LJJZ((Map) aLambdaS552S0200000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((C1240130iGe) aLambdaS552S0200000_27.l1).LIZIZ((C1240050iGW) aLambdaS552S0200000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        DelegateManager.removeDelegate(aLambdaS552S0200000_27.l0, ((HandlerRunnable) aLambdaS552S0200000_27.l1).getOrigin());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        TMLogCollectorWrapper tMLogCollectorWrapper = (TMLogCollectorWrapper) aLambdaS552S0200000_27.l1;
        int i = tMLogCollectorWrapper.LJIJ + 1;
        tMLogCollectorWrapper.LJIJ = i;
        if (i < tMLogCollectorWrapper.LJIJJ) {
            tMLogCollectorWrapper.LJIIZILJ.add((Function0) aLambdaS552S0200000_27.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((ApiBasicModePipeline.AsyncReportPipeline) aLambdaS552S0200000_27.l1).traverseSystem("pipeline_root", new ALambdaS911S0100000_27(aLambdaS552S0200000_27, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((ApiBasicModePipeline.AsyncReportPipeline) aLambdaS552S0200000_27.l1).traverseSystem("pipeline_root", new ALambdaS911S0100000_27(aLambdaS552S0200000_27, 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ((Function2) aLambdaS552S0200000_27.l1).invoke(((Map.Entry) aLambdaS552S0200000_27.l0).getValue(), EnumUtils$WorkType.BACKGROUND);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        if (C1246500iQv.LIZJ((Application) aLambdaS552S0200000_27.l0)) {
            ((TMSettingFetcher) aLambdaS552S0200000_27.l1).LIZIZ("", true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        XrtcProxyServiceImpl.LJJIJ().LJFF((Activity) aLambdaS552S0200000_27.l0, (Uri) aLambdaS552S0200000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        DelayWorkManager delayWorkManager = (DelayWorkManager) aLambdaS552S0200000_27.l0;
        HashMap<String, DelayWorkManager.GroupWork> map = delayWorkManager.LIZ;
        DelayWorkManager.GroupWork groupWork = (DelayWorkManager.GroupWork) aLambdaS552S0200000_27.l1;
        synchronized (map) {
            delayWorkManager.LIZ.remove(groupWork.a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        SeclinkJudge seclinkJudge = ((CloudSubEngine) aLambdaS552S0200000_27.l1).LIZ;
        if (seclinkJudge != null) {
            return seclinkJudge.LIZJ((Map) aLambdaS552S0200000_27.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        if (((RulerSubEngine) aLambdaS552S0200000_27.l1).LIZ != null) {
            return RulerJudge.LIZLLL((Map) aLambdaS552S0200000_27.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        Object objCreateFailure;
        C1235080i8V c1235080i8V = ((SFWEventShare) aLambdaS552S0200000_27.l1).LIZJ;
        C1235020i8P c1235020i8P = (C1235020i8P) aLambdaS552S0200000_27.l0;
        c1235080i8V.getClass();
        try {
            objCreateFailure = c1235080i8V.LIZJ.LIZ(c1235020i8P);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.Space", "loo2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C2059807vN) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        UIActionLifecycleService uIActionLifecycleService = (UIActionLifecycleService) aLambdaS552S0200000_27.l1;
        Application application = (Application) aLambdaS552S0200000_27.l0;
        uIActionLifecycleService.getClass();
        application.registerActivityLifecycleCallbacks(new AbstractC1244660iNx() { // from class: X.0iUf
            public static final LinkedList<Activity> a = new LinkedList<>();

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                if (UITrackerConfig.LIZIZ()) {
                    C1248770iUa.LIZ(C1248830iUg.LIZ(activity, "Page_Destroy", new LinkedHashMap()));
                }
            }

            @Override // X.AbstractC1244660iNx, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                synchronized (C1248790iUc.class) {
                    LinkedList<Activity> linkedList = a;
                    linkedList.remove(activity);
                    linkedList.add(activity);
                }
                if (UITrackerConfig.LIZIZ()) {
                    UIActionData uIActionDataLIZ = C1248830iUg.LIZ(activity, "Page_Appear", new LinkedHashMap());
                    if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                        C1248770iUa.LIZ(uIActionDataLIZ);
                        return;
                    }
                    IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
                    iUITrackerRecordService.record(uIActionDataLIZ, activity);
                    iUITrackerRecordService.getStatusData(uIActionDataLIZ);
                }
            }

            @Override // X.AbstractC1244660iNx, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                String string;
                String string2;
                String strLIZ;
                synchronized (C1248790iUc.class) {
                    a.remove(activity);
                }
                if (UITrackerConfig.LIZIZ()) {
                    UIActionData uIActionDataLIZ = C1248830iUg.LIZ(activity, "Page_Disappear", new LinkedHashMap());
                    if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                        C1248770iUa.LIZ(uIActionDataLIZ);
                    } else {
                        IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
                        iUITrackerRecordService.record(uIActionDataLIZ, activity);
                        iUITrackerRecordService.getStatusData(uIActionDataLIZ);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("to", activity.getClass().getName());
                    InterfaceC1248840iUh interfaceC1248840iUh = C1248830iUg.LIZ;
                    if (interfaceC1248840iUh != null && (strLIZ = interfaceC1248840iUh.LIZ(activity)) != null) {
                        linkedHashMap.put("to_url", strLIZ);
                    }
                    Intent intent = activity.getIntent();
                    Intrinsics.checkExpressionValueIsNotNull(intent, "activity.intent");
                    Bundle extras = intent.getExtras();
                    if (extras != null && (string2 = extras.getString("ui_action_last_page_name_source")) != null) {
                        linkedHashMap.put("from", string2);
                    }
                    Intent intent2 = activity.getIntent();
                    Intrinsics.checkExpressionValueIsNotNull(intent2, "activity.intent");
                    Bundle extras2 = intent2.getExtras();
                    if (extras2 != null && (string = extras2.getString("ui_action_last_page_name_url")) != null) {
                        linkedHashMap.put("from_url", string);
                    }
                    linkedHashMap.put("transition_type", "push");
                    C1248770iUa.LIZ(new UIActionData("Navigation", System.currentTimeMillis(), linkedHashMap));
                }
            }
        });
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        Intrinsics.checkExpressionValueIsNotNull(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().addObserver(new C1248810iUe());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        boolean z = ScenesDetector.LIZ;
        if (!ScenesDetector.LJII()) {
            ((C1244790iOA) aLambdaS552S0200000_27.l1).LJJII();
        }
        HandlerC1244670iNy handlerC1244670iNy = ActionSender.LIZ;
        C1244770iO8 c1244770iO8 = (C1244770iO8) aLambdaS552S0200000_27.l0;
        HandlerC1244670iNy handlerC1244670iNy2 = ActionSender.LIZ;
        Message messageObtainMessage = handlerC1244670iNy2.obtainMessage();
        messageObtainMessage.obj = c1244770iO8;
        handlerC1244670iNy2.sendMessage(messageObtainMessage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        String string;
        C1251250iYa<InterfaceC1253050ibU> c1251250iYa;
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        Bundle bundle = (Bundle) aLambdaS552S0200000_27.l0;
        C784300Uiv c784300Uiv = (C784300Uiv) aLambdaS552S0200000_27.l1;
        routeMonitorManager.getClass();
        if (bundle == null || (string = bundle.getString("___route_in_monitor_session___")) == null) {
            string = "";
        }
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(string);
        if ((c1252820ib7LIZJ instanceof C1252820ib7) && c1252820ib7LIZJ != null && (c1251250iYa = c1252820ib7LIZJ.LJJ) != null) {
            c1251250iYa.LIZJ(c784300Uiv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        if (((Boolean) LegoTaskAddOptExperiment.LIZJ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS122S0200000_27((IExternalService) aLambdaS552S0200000_27.l0, (MALegoTaskComponent) aLambdaS552S0200000_27.l1, 4));
        } else {
            MALegoTaskComponent mALegoTaskComponent = (MALegoTaskComponent) aLambdaS552S0200000_27.l1;
            IExternalService iExternalService = (IExternalService) aLambdaS552S0200000_27.l0;
            mALegoTaskComponent.getClass();
            MALegoTaskComponent.LLFZ(1, iExternalService);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        if (((HashMap) aLambdaS552S0200000_27.l1).size() != 0) {
            HashMap map = new HashMap();
            map.put("data", ((HashMap) aLambdaS552S0200000_27.l1).toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3(((ABRetrieveConfig) aLambdaS552S0200000_27.l0).getAbKey(), map, "com.ss.android.ugc.aweme.legoImp.task.ABRetrieveTask", "com.ss.android.ugc.aweme.legoImp.task.ABRetrieveTask$run$1$sendMocEvent$1", "invoke", "()V", "0");
            ((HashMap) aLambdaS552S0200000_27.l1).clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        C1243490iM4.LIZIZ().monitorThrowable((Throwable) aLambdaS552S0200000_27.l1, "SceneContext Producer is null", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ui_action", ((SceneInfoNode) aLambdaS552S0200000_27.l0).toString())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        try {
            AdLpSecResourceProxy adLpSecResourceProxy = (AdLpSecResourceProxy) aLambdaS552S0200000_27.l1;
            Context context = ((WebView) aLambdaS552S0200000_27.l0).getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "webView.context");
            String strLJIIL = adLpSecResourceProxy.LJIIL(context);
            if (strLJIIL != null) {
                File[] fileArrListFiles = new File(strLJIIL).getParentFile().listFiles();
                Intrinsics.checkExpressionValueIsNotNull(fileArrListFiles, "parentDir.listFiles()");
                for (File it : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (!Intrinsics.areEqual(it.getAbsolutePath(), strLJIIL)) {
                        String name = it.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) ((AdLpSecResourceProxy) aLambdaS552S0200000_27.l1).LJJII, false, 2, (Object) null)) {
                            if (it.isDirectory()) {
                                FileUtils.removeDir(it.getAbsolutePath());
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(it);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy$onCreated$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        InterfaceC1237080iBj interfaceC1237080iBj;
        Integer numValueOf;
        try {
            WeakReference<InterfaceC1237080iBj> weakReference = C1237070iBi.LIZLLL;
            if (weakReference != null) {
                interfaceC1237080iBj = weakReference.get();
            } else {
                interfaceC1237080iBj = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismiss type ");
            if (interfaceC1237080iBj == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(interfaceC1237080iBj.type());
            }
            sb.append(numValueOf);
            sb.append(", real show type=");
            sb.append(((InterfaceC1237080iBj) aLambdaS552S0200000_27.l0).type());
            StringBuilderCache.release(sb);
            if (interfaceC1237080iBj != null) {
                interfaceC1237080iBj.dismiss();
            }
            C1237070iBi.LIZLLL = new WeakReference<>((InterfaceC1237080iBj) aLambdaS552S0200000_27.l0);
            ((InterfaceC1237080iBj) aLambdaS552S0200000_27.l0).show((Map) aLambdaS552S0200000_27.l1);
        } finally {
            try {
                C1237070iBi.LJ = true;
                return Unit.INSTANCE;
            } catch (Throwable th) {
            }
        }
        C1237070iBi.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        Object objCreateFailure;
        for (InterfaceC1242740iKr interfaceC1242740iKr : (List) aLambdaS552S0200000_27.l0) {
            ((AbsNetworkHookApi) aLambdaS552S0200000_27.l1).forwardStage();
            try {
                interfaceC1242740iKr.LIZIZ((AbsNetworkHookApi) aLambdaS552S0200000_27.l1);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.im.NetHookPipelineManager$handleGuardPipelines$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1242730iKq.LIZ("NetHookPipelineRunningGuardException", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        Object objCreateFailure;
        Iterator it = ((List) aLambdaS552S0200000_27.l0).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1242740iKr) it.next()).LIZJ((AbsNetworkHookApi) aLambdaS552S0200000_27.l1);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.im.NetHookPipelineManager$handleGuardTrafficPipelines$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1242730iKq.LIZ("NetHookPipelineRunningTrafficException", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        boolean z = TransDetectConfigManager.LIZ;
        if (TransDetectConfigManager.LJFF) {
            if (TransDetectConfigManager.LJII.contains(((C1242280iK7) aLambdaS552S0200000_27.l0).LIZLLL)) {
                Map<String, AbstractC1242470iKQ> map = C963640b4h.LIZ;
                AbstractC1242470iKQ abstractC1242470iKQ = C963640b4h.LIZ.get(((C1242280iK7) aLambdaS552S0200000_27.l0).LIZLLL);
                if (abstractC1242470iKQ != null) {
                    C1242280iK7 c1242280iK7 = (C1242280iK7) aLambdaS552S0200000_27.l0;
                    if (Intrinsics.areEqual(abstractC1242470iKQ.LIZ(), c1242280iK7.LIZLLL)) {
                        Iterator<TMContentDetectionItem> it = abstractC1242470iKQ.LIZIZ(c1242280iK7).iterator();
                        while (it.hasNext()) {
                            new TransRequestDetector().LJI(it.next());
                        }
                    }
                }
            } else {
                ((TransRequestDetector) aLambdaS552S0200000_27.l1).LJI(new TMContentDetectionItem((C1242280iK7) aLambdaS552S0200000_27.l0, null, null, TMContentDetectionItemType.NETWORKREQUEST));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS552S0200000_27 aLambdaS552S0200000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (((ApiControlPerfMonitor) aLambdaS552S0200000_27.l1).LIZ > 0) {
            jSONObject.put("api_call_total_cost", Float.valueOf((System.nanoTime() - ((ApiControlPerfMonitor) aLambdaS552S0200000_27.l1).LIZ) / 1000000.0f));
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("api_name", ((CertContext) aLambdaS552S0200000_27.l0).getEntryToken());
        jSONObject2.put("api_id", ((CertContext) aLambdaS552S0200000_27.l0).getApiId());
        jSONObject2.put("enterCategory", ((CertContext) aLambdaS552S0200000_27.l0).getEntryCategory());
        TMDataCollector.INSTANCE.reportMonitorEvent("api_call_perfomance", jSONObject2, jSONObject, null, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        boolean z;
        C1276940jE1 c1276940jE1 = new C1276940jE1();
        c1276940jE1.LIZ = (Application) aLambdaS552S0200000_27.l0;
        c1276940jE1.LIZIZ = C1238600iEB.LIZ;
        c1276940jE1.LIZJ = C3247017q.LIZ;
        c1276940jE1.LIZLLL = C19KB.LIZ;
        if ((C1275440jBb.LIZ & 4096) != 0) {
            z = true;
        } else {
            z = false;
        }
        c1276940jE1.LJI = z;
        boolean zLIZIZ = C1275590jBq.LIZIZ();
        if (zLIZIZ) {
            c1276940jE1.LJ = C1276870jDu.LIZ().LIZ;
            c1276940jE1.LJFF = zLIZIZ;
        }
        IPluginInternalService iPluginInternalService = (IPluginInternalService) aLambdaS552S0200000_27.l1;
        if (iPluginInternalService != null) {
            iPluginInternalService.LJIIJJI(new C1276930jE0(c1276940jE1));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        Object objCreateFailure;
        String strCertToken;
        try {
            C1243880iMh c1243880iMhLIZ = C1243890iMi.LIZ(((BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1) aLambdaS552S0200000_27.l1).$certContext$inlined, false);
            Throwable th = (Throwable) aLambdaS552S0200000_27.l0;
            Cert cert = ((BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1) aLambdaS552S0200000_27.l1).$certContext$inlined.getCert();
            if (cert != null) {
                strCertToken = cert.certToken();
            } else {
                strCertToken = null;
            }
            C1244150iN8.LIZIZ(c1243880iMhLIZ, th, "Bpea", strCertToken, ((BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1) aLambdaS552S0200000_27.l1).$certContext$inlined.getApiId());
            C1244150iN8.LIZ(c1243880iMhLIZ, (Throwable) aLambdaS552S0200000_27.l0, ((BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1) aLambdaS552S0200000_27.l1).$certContext$inlined);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.api8.im.BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionReporter.LIZ("bpea_api_start_exception", thM1869exceptionOrNullimpl, ((BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1) aLambdaS552S0200000_27.l1).$certContext$inlined);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        Object objCreateFailure;
        Context context = (Context) aLambdaS552S0200000_27.l0;
        Intent[] intentArr = (Intent[]) aLambdaS552S0200000_27.l1;
        try {
            ArrayList arrayList = new ArrayList(intentArr.length);
            for (Intent intent : intentArr) {
                TransmitHandler transmitHandler = CreditIntentFactory.LIZ;
                CreditIntentFactory.CreditIntent creditIntent = new CreditIntentFactory.CreditIntent(intent);
                if (!(context instanceof Activity) && (creditIntent.getFlags() & 268435456) == 0) {
                    creditIntent.addFlags(268435456);
                }
                arrayList.add(creditIntent);
            }
            context.startActivities((Intent[]) arrayList.toArray(new CreditIntentFactory.CreditIntent[0]));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.JumpEventHandler$RealCall$reLaunchApp$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Context context2 = (Context) aLambdaS552S0200000_27.l0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZ("JumpTrafficShield", "startInMainThread: ", thM1869exceptionOrNullimpl);
            CreditIntentFactory.LIZIZ(context2);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        ArrayList arrayList = new ArrayList(C1236480iAl.LJ);
        CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1236470iAk interfaceC1236470iAk = (InterfaceC1236470iAk) it.next();
            AtomicInteger atomicInteger = ThreadUtils.LIZ;
            ThreadUtils.LIZJ(new JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1(interfaceC1236470iAk, aLambdaS552S0200000_27, countDownLatch));
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(countDownLatch.await(C1236480iAl.LIZIZ.LJ(), TimeUnit.MILLISECONDS));
            Result.m1866constructorimpl(boolValueOf);
            return boolValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.JumpTrafficShield$postJumpEvent$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094 A[PHI: r2
      0x0094: PHI (r2v3 int) = (r2v2 int), (r2v11 int) binds: [B:29:0x0091, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[PHI: r1 r2
      0x0099: PHI (r1v2 float) = (r1v1 float), (r1v9 float) binds: [B:32:0x0096, B:17:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r2v4 int) = (r2v3 int), (r2v10 int) binds: [B:32:0x0096, B:17:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f A[PHI: r1 r2 r6
      0x009f: PHI (r1v3 float) = (r1v2 float), (r1v8 float) binds: [B:35:0x009c, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r2v5 int) = (r2v4 int), (r2v9 int) binds: [B:35:0x009c, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r6v1 long) = (r6v0 long), (r6v4 long) binds: [B:35:0x009c, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, X.0iUv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS552S0200000_27 r8) {
        /*
            java.lang.Object r0 = r8.l1
            com.bytedance.timon.douyin.DouyinComplianceLifecycleService r0 = (com.bytedance.timon.douyin.DouyinComplianceLifecycleService) r0
            java.lang.Object r2 = r8.l0
            android.app.Application r2 = (android.app.Application) r2
            r0.getClass()
            java.lang.String r0 = "douyin"
            com.google.gson.JsonObject r3 = X.C1243460iM1.LIZ(r0)
            r8 = 0
            if (r3 == 0) goto L8d
            java.lang.String r0 = "enable_location_stay_strategy"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L8d
            boolean r0 = r0.getAsBoolean()
            if (r0 == 0) goto L8d
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
            kotlin.jvm.internal.ALambdaS858S0100000_27 r1 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r0 = 86
            r1.<init>(r2, r0)
            com.bytedance.timonbase.utils.TMThreadUtils.LIZLLL(r1)
            if (r3 == 0) goto L90
            java.lang.String r0 = "location_fuse_type"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L90
            int r2 = r0.getAsInt()
        L3c:
            java.lang.String r0 = "poi_radius_threshold"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L94
            float r1 = r0.getAsFloat()
        L48:
            java.lang.String r0 = "first_time_threshold"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L99
            long r6 = r0.getAsLong()
        L54:
            java.lang.String r0 = "last_time_threshold"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L9f
            long r4 = r0.getAsLong()
        L60:
            java.lang.String r0 = "stay_condition_type"
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L6c
            int r8 = r0.getAsInt()
        L6c:
            X.C1249040iV1.LJI = r1
            X.C1249040iV1.LIZ = r8
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            X.0iUv r1 = new X.0iUv
            X.0iUx r0 = new X.0iUx
            r0.<init>(r6, r4)
            r1.<init>(r2, r0)
            r3.element = r1
            X.0iTs r2 = new X.0iTs
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0iTr> r1 = X.C1248280iTn.LIZ
            java.lang.String r0 = "location_cache"
            r1.put(r0, r2)
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L90:
            r2 = 0
            if (r3 == 0) goto L94
            goto L3c
        L94:
            r1 = 1120403456(0x42c80000, float:100.0)
            if (r3 == 0) goto L99
            goto L48
        L99:
            r6 = 300000(0x493e0, double:1.482197E-318)
            if (r3 == 0) goto L9f
            goto L54
        L9f:
            r4 = 1800000(0x1b7740, double:8.89318E-318)
            if (r3 == 0) goto L6c
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS552S0200000_27.invoke$14(kotlin.jvm.internal.ALambdaS552S0200000_27):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS552S0200000_27 aLambdaS552S0200000_27) throws JSONException {
        Map<String, List<String>> mapInvoke;
        Object objFirstOrNull;
        List<String> value;
        C1242280iK7 c1242280iK7 = (C1242280iK7) aLambdaS552S0200000_27.l0;
        Pair pairLIZJ = C972820bJV.LIZJ(c1242280iK7.LIZLLL, c1242280iK7.LIZJ);
        if (((Boolean) pairLIZJ.getFirst()).booleanValue()) {
            Function0<Map<String, List<String>>> function0 = ((C1242280iK7) aLambdaS552S0200000_27.l0).LJI;
            Object obj = "";
            if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                loop0: while (true) {
                    objFirstOrNull = "";
                    for (Map.Entry<String, List<String>> entry : mapInvoke.entrySet()) {
                        if (!StringsKt__StringsJVMKt.equals(entry.getKey(), "x-tt-logid", true) || ((value = entry.getValue()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) value)) != null)) {
                        }
                    }
                }
                obj = objFirstOrNull;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((C1242280iK7) aLambdaS552S0200000_27.l0).LIZLLL);
            jSONObject.put("host", ((C1242280iK7) aLambdaS552S0200000_27.l0).LIZJ);
            jSONObject.put("hit_black_reason", pairLIZJ.getSecond());
            jSONObject.put("x_tm_md", C1244600iNr.LIZ());
            jSONObject.put("X_Tt_Logid", obj);
            TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
            ((C1242660iKj) aLambdaS552S0200000_27.l1).getClass();
            tMDataCollector.reportAppLog("timon_network_app_mode_balck", jSONObject, false, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        InterfaceC1236460iAj next;
        C1236550iAs c1236550iAs = C1236480iAl.LIZLLL;
        if (c1236550iAs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("punishManager");
        }
        C1236200iAJ c1236200iAJ = (C1236200iAJ) ((Ref.ObjectRef) aLambdaS552S0200000_27.l1).element;
        C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS552S0200000_27.l0;
        if (!c1236550iAs.LIZJ) {
            return new C1236830iBK((String) null, ReturnType.PASS, 0, (C1236200iAJ) null, 29);
        }
        String str = c1236550iAs.LIZIZ.get(String.valueOf(c1236200iAJ.LIZ));
        if (str != null && str.length() != 0) {
            Iterator<InterfaceC1236460iAj> it = c1236550iAs.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.name(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1236460iAj interfaceC1236460iAj = next;
            if (interfaceC1236460iAj != null) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = c1236550iAs.LIZLLL;
                }
                return interfaceC1236460iAj.LIZIZ(currentActivity, c1236200iAJ, c1236380iAb);
            }
            return new C1236830iBK((String) null, ReturnType.PASS, 0, (C1236200iAJ) null, 29);
        }
        return new C1236830iBK((String) null, ReturnType.PASS, 0, (C1236200iAJ) null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(((Context) aLambdaS552S0200000_27.l1).getApplicationContext(), "context.applicationContext");
        SFWManager.LIZ = (C1233800i6R) aLambdaS552S0200000_27.l0;
        C1235350i8w c1235350i8w = SFWLogTrace.LIZ;
        SFWLogTrace.LIZJ((Context) aLambdaS552S0200000_27.l1);
        SecRulerAdapter.LIZJ.LIZLLL();
        final C1233540i61 c1233540i61 = new AbstractC1233510i5y() { // from class: X.0i61
            @Override // X.AbstractC1233510i5y
            public final boolean LIZIZ(List<String> list, List<String> list2) {
                int size;
                if (list.size() >= list2.size() && (size = list.size() - list2.size()) >= 0) {
                    int i = 0;
                    while (true) {
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (!Intrinsics.areEqual(list.get(i + i2), list2.get(i2))) {
                                if (i == size) {
                                    break;
                                }
                                i++;
                            }
                        }
                        return true;
                    }
                }
                return false;
            }
        };
        c1233540i61.getClass();
        final String str = "sfw_order_by";
        final C1233550i62 c1233550i62 = new AbstractC1233510i5y() { // from class: X.0i62
            @Override // X.AbstractC1233510i5y
            public final boolean LIZIZ(List<String> list, List<String> list2) {
                int i = 0;
                int i2 = 0;
                while (i < list.size() && i2 < list2.size()) {
                    if (Intrinsics.areEqual(list.get(i), list2.get(i2))) {
                        i++;
                        i2++;
                    } else {
                        i++;
                    }
                }
                if (i2 != list2.size()) {
                    return false;
                }
                return true;
            }
        };
        c1233550i62.getClass();
        final String str2 = "sfw_sequence";
        final C1233570i64 c1233570i64 = new AbstractC1233510i5y() { // from class: X.0i64
            @Override // X.AbstractC1233510i5y
            public final boolean LIZIZ(List<String> list, List<String> list2) {
                return list2.containsAll(list);
            }
        };
        c1233570i64.getClass();
        final String str3 = "sfw_in";
        final C1233560i63 c1233560i63 = new AbstractC1233510i5y() { // from class: X.0i63
            @Override // X.AbstractC1233510i5y
            public final boolean LIZIZ(List<String> list, List<String> list2) {
                return !CollectionsKt___CollectionsKt.intersect(CollectionsKt___CollectionsKt.toSet(list), CollectionsKt___CollectionsKt.toSet(list2)).isEmpty();
            }
        };
        c1233560i63.getClass();
        final String str4 = "sfw_isIntersect";
        for (Operator operator : CollectionsKt__CollectionsKt.listOf((Object[]) new Operator[]{new Operator(str, c1233540i61) { // from class: X.0i5z
            public final AbstractC1233510i5y LIZLLL;

            @Override // com.bytedance.ruler.base.interfaces.Operator
            public final Object execute(List<? extends Object> list) {
                AbstractC1233510i5y abstractC1233510i5y = this.LIZLLL;
                abstractC1233510i5y.getClass();
                if (list != null && list.size() == 2) {
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    List<String> listLIZ = AbstractC1233510i5y.LIZ(obj);
                    List<String> listLIZ2 = AbstractC1233510i5y.LIZ(obj2);
                    if (!(listLIZ instanceof List) || listLIZ == null) {
                        listLIZ = AbstractC1233510i5y.LIZ;
                    }
                    if (!(listLIZ2 instanceof List) || listLIZ2 == null) {
                        listLIZ2 = AbstractC1233510i5y.LIZ;
                    }
                    return Boolean.valueOf(abstractC1233510i5y.LIZIZ(listLIZ, listLIZ2));
                }
                return Boolean.FALSE;
            }

            {
                this.LIZLLL = c1233540i61;
            }
        }, new Operator(str2, c1233550i62) { // from class: X.0i5z
            public final AbstractC1233510i5y LIZLLL;

            @Override // com.bytedance.ruler.base.interfaces.Operator
            public final Object execute(List<? extends Object> list) {
                AbstractC1233510i5y abstractC1233510i5y = this.LIZLLL;
                abstractC1233510i5y.getClass();
                if (list != null && list.size() == 2) {
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    List<String> listLIZ = AbstractC1233510i5y.LIZ(obj);
                    List<String> listLIZ2 = AbstractC1233510i5y.LIZ(obj2);
                    if (!(listLIZ instanceof List) || listLIZ == null) {
                        listLIZ = AbstractC1233510i5y.LIZ;
                    }
                    if (!(listLIZ2 instanceof List) || listLIZ2 == null) {
                        listLIZ2 = AbstractC1233510i5y.LIZ;
                    }
                    return Boolean.valueOf(abstractC1233510i5y.LIZIZ(listLIZ, listLIZ2));
                }
                return Boolean.FALSE;
            }

            {
                this.LIZLLL = c1233550i62;
            }
        }, new Operator(str3, c1233570i64) { // from class: X.0i5z
            public final AbstractC1233510i5y LIZLLL;

            @Override // com.bytedance.ruler.base.interfaces.Operator
            public final Object execute(List<? extends Object> list) {
                AbstractC1233510i5y abstractC1233510i5y = this.LIZLLL;
                abstractC1233510i5y.getClass();
                if (list != null && list.size() == 2) {
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    List<String> listLIZ = AbstractC1233510i5y.LIZ(obj);
                    List<String> listLIZ2 = AbstractC1233510i5y.LIZ(obj2);
                    if (!(listLIZ instanceof List) || listLIZ == null) {
                        listLIZ = AbstractC1233510i5y.LIZ;
                    }
                    if (!(listLIZ2 instanceof List) || listLIZ2 == null) {
                        listLIZ2 = AbstractC1233510i5y.LIZ;
                    }
                    return Boolean.valueOf(abstractC1233510i5y.LIZIZ(listLIZ, listLIZ2));
                }
                return Boolean.FALSE;
            }

            {
                this.LIZLLL = c1233570i64;
            }
        }, new Operator(str4, c1233560i63) { // from class: X.0i5z
            public final AbstractC1233510i5y LIZLLL;

            @Override // com.bytedance.ruler.base.interfaces.Operator
            public final Object execute(List<? extends Object> list) {
                AbstractC1233510i5y abstractC1233510i5y = this.LIZLLL;
                abstractC1233510i5y.getClass();
                if (list != null && list.size() == 2) {
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    List<String> listLIZ = AbstractC1233510i5y.LIZ(obj);
                    List<String> listLIZ2 = AbstractC1233510i5y.LIZ(obj2);
                    if (!(listLIZ instanceof List) || listLIZ == null) {
                        listLIZ = AbstractC1233510i5y.LIZ;
                    }
                    if (!(listLIZ2 instanceof List) || listLIZ2 == null) {
                        listLIZ2 = AbstractC1233510i5y.LIZ;
                    }
                    return Boolean.valueOf(abstractC1233510i5y.LIZIZ(listLIZ, listLIZ2));
                }
                return Boolean.FALSE;
            }

            {
                this.LIZLLL = c1233560i63;
            }
        }})) {
            ExprRunner exprRunnerLIZIZ = C721202kx.LIZIZ();
            if (exprRunnerLIZIZ != null) {
                exprRunnerLIZIZ.addOperator(operator);
            }
        }
        final C1233450i5s c1233450i5s = new AbstractC1233440i5r() { // from class: X.0i5s
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                if (list.size() == 2 && (list.get(1) instanceof String)) {
                    Object obj = list.get(1);
                    if (obj != null) {
                        for (C1233470i5u c1233470i5u = c1233670i6E.LIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LJ) {
                            if (Intrinsics.areEqual(c1233470i5u.LIZ(), obj)) {
                                return c1233470i5u;
                            }
                            if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                                return null;
                            }
                        }
                        return null;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                return c1233670i6E.LIZ;
            }
        };
        final String str5 = "sfw_first";
        final Map map = null;
        final C1233460i5t c1233460i5t = C1233460i5t.LIZ;
        final String str6 = "sfw_last";
        final C1233590i66 c1233590i66 = new AbstractC1233440i5r() { // from class: X.0i66
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                return c1233670i6E;
            }
        };
        final String str7 = "sfw_all";
        final C1233630i6A c1233630i6A = C1233630i6A.LIZ;
        final String str8 = "sfw_ahead";
        final C1233600i67 c1233600i67 = new AbstractC1233440i5r() { // from class: X.0i67
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                long jIntValue;
                C1233470i5u c1233470i5uLIZJ;
                long jCurrentTimeMillis;
                C1233470i5u c1233470i5u = null;
                if (list.size() == 3 && (list.get(2) instanceof Integer)) {
                    Object obj = list.get(2);
                    if (obj != null) {
                        jIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 instanceof C1233470i5u) {
                            c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                        } else if (obj2 instanceof String) {
                            c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                        } else {
                            c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    if (list.size() != 2 || !(list.get(1) instanceof Integer)) {
                        return null;
                    }
                    Object obj3 = list.get(1);
                    if (obj3 != null) {
                        jIntValue = ((Integer) obj3).intValue();
                        c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                }
                if (c1233470i5uLIZJ != null) {
                    jCurrentTimeMillis = c1233470i5uLIZJ.LIZIZ();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                long j = jCurrentTimeMillis - jIntValue;
                if (c1233470i5uLIZJ != null) {
                    c1233470i5u = c1233470i5uLIZJ.LIZLLL;
                }
                C1233470i5u c1233470i5u2 = c1233470i5uLIZJ;
                while (c1233470i5u != null && c1233470i5u.LIZIZ() > j) {
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZ)) {
                        break;
                    }
                    c1233470i5u2 = c1233470i5u;
                    c1233470i5u = c1233470i5u.LIZLLL;
                }
                c1233470i5u = c1233470i5u2;
                return C1233660i6D.LIZIZ(c1233470i5u, c1233470i5uLIZJ, c1233670i6E);
            }
        };
        final String str9 = "sfw_earlier";
        final C1233650i6C c1233650i6C = new AbstractC1233440i5r() { // from class: X.0i6C
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                int iIntValue;
                C1233470i5u c1233470i5uLIZJ;
                C1233470i5u c1233470i5u = null;
                if (list.size() == 3 && (list.get(2) instanceof Integer)) {
                    Object obj = list.get(2);
                    if (obj != null) {
                        iIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 instanceof C1233470i5u) {
                            c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                        } else if (obj2 instanceof String) {
                            c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                        } else {
                            c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    if (list.size() != 2 || !(list.get(1) instanceof Integer)) {
                        return null;
                    }
                    Object obj3 = list.get(1);
                    if (obj3 != null) {
                        iIntValue = ((Integer) obj3).intValue();
                        c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                }
                if (c1233470i5uLIZJ != null) {
                    c1233470i5u = c1233470i5uLIZJ.LJ;
                }
                int i = 0;
                C1233470i5u c1233470i5u2 = c1233470i5uLIZJ;
                while (c1233470i5u != null && i < iIntValue) {
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    i++;
                    c1233470i5u2 = c1233470i5u;
                    c1233470i5u = c1233470i5u.LJ;
                }
                c1233470i5u = c1233470i5u2;
                return C1233660i6D.LIZIZ(c1233470i5uLIZJ, c1233470i5u, c1233670i6E);
            }
        };
        final String str10 = "sfw_behind";
        final C1233620i69 c1233620i69 = new AbstractC1233440i5r() { // from class: X.0i69
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                long jIntValue;
                C1233470i5u c1233470i5uLIZJ;
                long jCurrentTimeMillis;
                if (list.size() == 3 && (list.get(2) instanceof Integer)) {
                    Object obj = list.get(2);
                    if (obj != null) {
                        jIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 instanceof C1233470i5u) {
                            c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                        } else if (obj2 instanceof String) {
                            c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                        } else {
                            c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else if (list.size() == 2 && (list.get(1) instanceof Integer)) {
                    Object obj3 = list.get(1);
                    if (obj3 != null) {
                        jIntValue = ((Integer) obj3).intValue();
                        c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    return null;
                }
                if (c1233470i5uLIZJ != null) {
                    jCurrentTimeMillis = c1233470i5uLIZJ.LIZIZ();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                long j = jCurrentTimeMillis + jIntValue;
                C1233470i5u c1233470i5u = c1233470i5uLIZJ;
                C1233470i5u c1233470i5u2 = c1233470i5uLIZJ;
                while (c1233470i5u != null && c1233470i5u.LIZIZ() < j) {
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    c1233470i5u2 = c1233470i5u;
                    c1233470i5u = c1233470i5u.LJ;
                }
                c1233470i5u = c1233470i5u2;
                return C1233660i6D.LIZIZ(c1233470i5uLIZJ, c1233470i5u, c1233670i6E);
            }
        };
        final String str11 = "sfw_later";
        final C1233640i6B c1233640i6B = new AbstractC1233440i5r() { // from class: X.0i6B
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                int iIntValue;
                C1233470i5u c1233470i5uLIZJ;
                if (list.size() == 3 && (list.get(2) instanceof Integer)) {
                    Object obj = list.get(2);
                    if (obj != null) {
                        iIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 instanceof C1233470i5u) {
                            c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                        } else if (obj2 instanceof String) {
                            c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                        } else {
                            c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                        }
                        if (c1233470i5uLIZJ == null) {
                            return null;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else if (list.size() == 2 && (list.get(1) instanceof Integer)) {
                    Object obj3 = list.get(1);
                    if (obj3 != null) {
                        iIntValue = ((Integer) obj3).intValue();
                        c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    return null;
                }
                C1233470i5u c1233470i5u = c1233470i5uLIZJ.LJ;
                C1233470i5u c1233470i5u2 = c1233470i5uLIZJ;
                int i = 0;
                while (c1233470i5u != null && i < iIntValue) {
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    i++;
                    c1233470i5u2 = c1233470i5u;
                    c1233470i5u = c1233470i5u.LJ;
                }
                c1233470i5u = c1233470i5u2;
                C1233470i5u c1233470i5u3 = c1233470i5uLIZJ.LIZLLL;
                int i2 = 0;
                while (c1233470i5u3 != null && i2 < iIntValue) {
                    if (Intrinsics.areEqual(c1233470i5u3, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    i2++;
                    c1233470i5uLIZJ = c1233470i5u3;
                    c1233470i5u3 = c1233470i5u3.LIZLLL;
                }
                c1233470i5u3 = c1233470i5uLIZJ;
                return C1233660i6D.LIZIZ(c1233470i5u3, c1233470i5u, c1233670i6E);
            }
        };
        final String str12 = "sfw_around";
        final C1233610i68 c1233610i68 = new AbstractC1233440i5r() { // from class: X.0i68
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                long jIntValue;
                C1233470i5u c1233470i5uLIZJ;
                long jCurrentTimeMillis;
                C1233470i5u c1233470i5u;
                C1233470i5u c1233470i5u2 = null;
                if (list.size() == 3 && (list.get(2) instanceof Integer)) {
                    Object obj = list.get(2);
                    if (obj != null) {
                        jIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 instanceof C1233470i5u) {
                            c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                        } else if (obj2 instanceof String) {
                            c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                        } else {
                            c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    if (list.size() != 2 || !(list.get(1) instanceof Integer)) {
                        return null;
                    }
                    Object obj3 = list.get(1);
                    if (obj3 != null) {
                        jIntValue = ((Integer) obj3).intValue();
                        c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                }
                if (c1233470i5uLIZJ != null) {
                    jCurrentTimeMillis = c1233470i5uLIZJ.LIZIZ();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                long j = jCurrentTimeMillis - jIntValue;
                long j2 = jCurrentTimeMillis + jIntValue;
                if (c1233470i5uLIZJ != null) {
                    c1233470i5u = c1233470i5uLIZJ.LJ;
                } else {
                    c1233470i5u = null;
                }
                C1233470i5u c1233470i5u3 = c1233470i5uLIZJ;
                while (c1233470i5u != null && c1233470i5u.LIZIZ() < j2) {
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    c1233470i5u3 = c1233470i5u;
                    c1233470i5u = c1233470i5u.LJ;
                }
                c1233470i5u = c1233470i5u3;
                if (c1233470i5uLIZJ != null) {
                    c1233470i5u2 = c1233470i5uLIZJ.LIZLLL;
                }
                while (c1233470i5u2 != null && c1233470i5u2.LIZIZ() > j) {
                    if (Intrinsics.areEqual(c1233470i5u2, c1233670i6E.LIZIZ)) {
                        break;
                    }
                    c1233470i5uLIZJ = c1233470i5u2;
                    c1233470i5u2 = c1233470i5u2.LIZLLL;
                }
                c1233470i5u2 = c1233470i5uLIZJ;
                return C1233660i6D.LIZIZ(c1233470i5u2, c1233470i5u, c1233670i6E);
            }
        };
        final String str13 = "sfw_nearby";
        final C1233410i5o c1233410i5o = C1233410i5o.LIZ;
        final String str14 = "sfw_getProperty";
        final C1233400i5n c1233400i5n = new InterfaceC1233210i5U() { // from class: X.0i5n
            @Override // X.InterfaceC1233210i5U
            public final Object LIZ(List<? extends Object> list, Map<String, ?> map2) {
                if (list == null || list.size() != 1) {
                    return null;
                }
                Object obj = list.get(0);
                if (!(obj instanceof C1233470i5u)) {
                    obj = null;
                }
                C1233470i5u c1233470i5u = (C1233470i5u) obj;
                if (c1233470i5u == null) {
                    return null;
                }
                return c1233470i5u.LIZ();
            }
        };
        final String str15 = "sfw_take";
        final C1233420i5p c1233420i5p = new InterfaceC1233210i5U() { // from class: X.0i5p
            @Override // X.InterfaceC1233210i5U
            public final Object LIZ(List<? extends Object> list, Map<String, ?> map2) {
                Object obj = null;
                if (list == null || list.size() != 1) {
                    return null;
                }
                Object obj2 = list.get(0);
                if (obj2 instanceof C1233670i6E) {
                    obj = obj2;
                }
                C1233670i6E c1233670i6E = (C1233670i6E) obj;
                if (c1233670i6E != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C1233470i5u c1233470i5u = c1233670i6E.LIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LJ) {
                        arrayList.add(c1233470i5u.LIZ());
                        if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                            break;
                        }
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
        final String str16 = "sfw_take_list";
        final C1233430i5q c1233430i5q = new AbstractC1233440i5r() { // from class: X.0i5q
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                if (list.size() != 3) {
                    return Boolean.FALSE;
                }
                boolean z = true;
                Object obj = list.get(1);
                Object obj2 = null;
                if (!(obj instanceof List)) {
                    obj = null;
                }
                List listEmptyList = (List) obj;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Object obj3 = list.get(2);
                if (obj3 instanceof List) {
                    obj2 = obj3;
                }
                List listEmptyList2 = (List) obj2;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                boolean z2 = false;
                for (C1233470i5u c1233470i5u = c1233670i6E.LIZIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LIZLLL) {
                    String strLIZ = c1233470i5u.LIZ();
                    if (strLIZ.length() > 0 && listEmptyList.contains(strLIZ)) {
                        z2 = true;
                    } else if (!z2 && strLIZ.length() > 0 && listEmptyList2.contains(strLIZ)) {
                        break;
                    }
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZ)) {
                        break;
                    }
                }
                if (!z2 || 0 != 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        final String str17 = "sfw_open_interval";
        final C1233580i65 c1233580i65 = new AbstractC1233440i5r() { // from class: X.0i65
            @Override // X.AbstractC1233440i5r
            public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
                if (!Intrinsics.areEqual(c1233670i6E.LIZ, c1233670i6E.LIZIZ) && !Intrinsics.areEqual(c1233670i6E.LIZ.LJ, c1233670i6E.LIZIZ)) {
                    return C1233660i6D.LIZIZ(c1233670i6E.LIZ.LJ, c1233670i6E.LIZIZ.LIZLLL, c1233670i6E);
                }
                return null;
            }
        };
        final String str18 = "sfw_open";
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Func[]{new Func(str5, map, c1233450i5s) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233450i5s;
            }
        }, new Func(str6, map, c1233460i5t) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233460i5t;
            }
        }, new Func(str7, map, c1233590i66) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233590i66;
            }
        }, new Func(str8, map, c1233630i6A) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233630i6A;
            }
        }, new Func(str9, map, c1233600i67) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233600i67;
            }
        }, new Func(str10, map, c1233650i6C) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233650i6C;
            }
        }, new Func(str11, map, c1233620i69) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233620i69;
            }
        }, new Func(str12, map, c1233640i6B) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233640i6B;
            }
        }, new Func(str13, map, c1233610i68) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233610i68;
            }
        }, new Func(str14, map, c1233410i5o) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233410i5o;
            }
        }, new Func(str15, map, c1233400i5n) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233400i5n;
            }
        }, new Func(str16, map, c1233420i5p) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233420i5p;
            }
        }, new Func(str17, map, c1233430i5q) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233430i5q;
            }
        }, new Func(str18, map, c1233580i65) { // from class: X.0i5Y
            public final Map<String, ?> LIZIZ;
            public final InterfaceC1233210i5U LIZJ;

            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                return this.LIZJ.LIZ(list, this.LIZIZ);
            }

            {
                this.LIZIZ = map;
                this.LIZJ = c1233580i65;
            }
        }}).iterator();
        while (it.hasNext()) {
            C721202kx.LIZ((Func) it.next());
        }
        SecRulerAdapter secRulerAdapter = SecRulerAdapter.LIZJ;
        final AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(11);
        synchronized (secRulerAdapter) {
            C721202kx.LIZ(new Func() { // from class: X.027X
                @Override // com.bytedance.ruler.base.interfaces.Func
                public final Object execute(List<? extends Object> list) {
                    return aFLambdaS385S0000000_27.invoke(list);
                }

                {
                    super("scene_identify");
                }
            });
        }
        C1233800i6R c1233800i6R2 = SFWManager.LIZ;
        SFWManager.LIZIZ = new C1235080i8V((Context) aLambdaS552S0200000_27.l1, (C1233800i6R) aLambdaS552S0200000_27.l0);
        C1235250i8m.LIZIZ("SFWManager", "SFW Space inited");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        C0ITF c0itf = null;
        if (TimonBasicModeCenter.LJI) {
            Lazy lazy = RuleEngineHardCodeSystem.LIZ;
            C722102l6 c722102l6LIZLLL = RuleEngineHardCodeSystem.LIZ().LIZLLL(C1246420iQn.LIZIZ((C1246420iQn) aLambdaS552S0200000_27.l1, (String) RuleEngineHardCodeSystem.LIZIZ.getValue()).LIZ());
            TimonEntity timonEntity = (TimonEntity) aLambdaS552S0200000_27.l0;
            C1246420iQn c1246420iQn = (C1246420iQn) aLambdaS552S0200000_27.l1;
            C719402kf c719402kfLIZIZ = RuleEngineHardCodeSystem.LIZIZ(timonEntity, c1246420iQn.b, true, c722102l6LIZLLL, c1246420iQn.i);
            if (c719402kfLIZIZ != null) {
                Lazy lazy2 = TMReportCache.LIZ;
                C471500IUf c471500IUf = (C471500IUf) ((LinkedHashMap) TMReportCache.LIZIZ).get(Integer.valueOf(((C1246420iQn) aLambdaS552S0200000_27.l1).b));
                if (c471500IUf != null) {
                    c471500IUf.LJIIIIZZ++;
                }
                C1246440iQp.LIZ.preInvoke((TimonEntity) aLambdaS552S0200000_27.l0);
                C0ITF c0itfLIZIZ = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1246450iQq.class);
                if (c0itfLIZIZ instanceof C1246450iQq) {
                    c0itf = c0itfLIZIZ;
                }
                C1246450iQq c1246450iQq = (C1246450iQq) c0itf;
                if (c1246450iQq != null) {
                    c1246450iQq.j = CollectionsKt___CollectionsKt.toMutableList((Collection) c722102l6LIZLLL.LJFF);
                    String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), c719402kfLIZIZ);
                    Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(ruleModel)");
                    c1246450iQq.i = SetsKt__SetsKt.mutableSetOf(json);
                    c1246450iQq.h = "SensitiveApiException";
                }
                C1246430iQo c1246430iQo = C1246470iQs.LIZIZ;
                TimonEntity timonEntity2 = (TimonEntity) aLambdaS552S0200000_27.l0;
                c1246430iQo.getClass();
                C1246430iQo.LIZIZ(timonEntity2, true);
            }
        } else {
            Lazy lazy3 = RuleEngineHardCodeSystem.LIZ;
            C722102l6 c722102l6LIZLLL2 = RuleEngineHardCodeSystem.LIZ().LIZLLL(((C1246420iQn) aLambdaS552S0200000_27.l1).LIZ());
            TimonEntity timonEntity3 = (TimonEntity) aLambdaS552S0200000_27.l0;
            C1246420iQn c1246420iQn2 = (C1246420iQn) aLambdaS552S0200000_27.l1;
            C719402kf c719402kfLIZIZ2 = RuleEngineHardCodeSystem.LIZIZ(timonEntity3, c1246420iQn2.b, false, c722102l6LIZLLL2, c1246420iQn2.i);
            if (c719402kfLIZIZ2 != null) {
                Lazy lazy4 = TMReportCache.LIZ;
                C471500IUf c471500IUf2 = (C471500IUf) ((LinkedHashMap) TMReportCache.LIZIZ).get(Integer.valueOf(((C1246420iQn) aLambdaS552S0200000_27.l1).b));
                if (c471500IUf2 != null) {
                    c471500IUf2.LJIIIZ++;
                }
                C1246440iQp.LIZ.postInvoke((TimonEntity) aLambdaS552S0200000_27.l0);
                C0ITF c0itfLIZIZ2 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1246450iQq.class);
                if (c0itfLIZIZ2 instanceof C1246450iQq) {
                    c0itf = c0itfLIZIZ2;
                }
                C1246450iQq c1246450iQq2 = (C1246450iQq) c0itf;
                if (c1246450iQq2 != null) {
                    c1246450iQq2.h = "SensitiveApiException";
                    Set<String> set = c1246450iQq2.i;
                    if (set != null) {
                        String json2 = GsonProtectorUtils.toJson(TMInjection.LIZ(), c719402kfLIZIZ2);
                        Intrinsics.checkExpressionValueIsNotNull(json2, "TMInjection.gson.toJson(ruleModel)");
                        set.add(json2);
                    }
                    List<String> list = c1246450iQq2.j;
                    if (list != null) {
                        list.addAll(c722102l6LIZLLL2.LJFF);
                    }
                }
                C1246430iQo c1246430iQo2 = C1246470iQs.LIZIZ;
                TimonEntity timonEntity4 = (TimonEntity) aLambdaS552S0200000_27.l0;
                c1246430iQo2.getClass();
                C1246430iQo.LIZIZ(timonEntity4, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS552S0200000_27 aLambdaS552S0200000_27) {
        String videoModelStrDirectly;
        Object objOpt;
        JSONObject jSONObject;
        String strOptString;
        List<String> groupValues;
        String str;
        JSONArray jSONArrayOptJSONArray;
        Video video = ((Aweme) aLambdaS552S0200000_27.l0).getVideo();
        if (video != null && (videoModelStrDirectly = video.getVideoModelStrDirectly()) != null && videoModelStrDirectly.length() != 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(videoModelStrDirectly);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("dynamic_video");
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("dynamic_video_list")) != null) {
                    objOpt = jSONArrayOptJSONArray.opt(0);
                } else {
                    objOpt = null;
                }
                if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null && (strOptString = jSONObject.optString("main_url")) != null && strOptString.length() != 0) {
                    byte[] bArrDecode = Base64.decode(strOptString, 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    MatchResult matchResultFind$default = Regex.find$default(new Regex("/(\\w{8})/"), new String(bArrDecode, Charsets.UTF_8), 0, 2, null);
                    if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && str.length() != 0) {
                        CharsKt.checkRadix(16);
                        if (System.currentTimeMillis() > Long.parseLong(str, 16) * 1000) {
                            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("video url is expired. aid = ");
                            sb.append(((Aweme) aLambdaS552S0200000_27.l0).getAid());
                            c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
                            int i = C13T3.LIZ;
                            String aid = ((Aweme) aLambdaS552S0200000_27.l0).getAid();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_active_mode_url_expired", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportUrlExpired", "(Ljava/lang/String;)V", "0");
                            String strOptString2 = jSONObject2.optString("fallback_api");
                            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                            Intrinsics.checkNotNull(strOptString2);
                            Observable observableCreate = Observable.create(new AOSubscribeS86S1100000_20(new OkHttpClient(), strOptString2, 0));
                            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                            observableCreate.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS500S0200000_27((Function1) aLambdaS552S0200000_27.l1, (Function1<? super Boolean, Unit>) aLambdaS552S0200000_27.l0, (Aweme) 20), 42), new AConsumerS114S0100000_27((Function1) new ALambdaS886S0100000_2((Function1) aLambdaS552S0200000_27.l1, (Function1<? super Bitmap, Unit>) 215), 42));
                        } else {
                            ((Function1) aLambdaS552S0200000_27.l1).invoke(Boolean.FALSE);
                        }
                    } else {
                        ((Function1) aLambdaS552S0200000_27.l1).invoke(Boolean.FALSE);
                    }
                } else {
                    ((Function1) aLambdaS552S0200000_27.l1).invoke(Boolean.FALSE);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$checkUrlValid$runnable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((Function1) aLambdaS552S0200000_27.l1).invoke(Boolean.FALSE);
                C1240950iHy c1240950iHy2 = C1240950iHy.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkUrlValid(): error. ");
                sb2.append(e.getMessage());
                c1240950iHy2.error("OfflineDownloadManager", StringBuilderCache.release(sb2), null);
            }
        } else {
            ((Function1) aLambdaS552S0200000_27.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS552S0200000_27 aLambdaS552S0200000_27) throws JSONException {
        C1244790iOA c1244790iOALIZ;
        Integer numValueOf;
        List<UIActionData> list;
        UIActionData uIActionData;
        Integer num;
        Map<String, Object> linkedHashMap;
        JSBInfoData jSBInfoData;
        String str;
        List<String> listSplit$default;
        ArrayList arrayList;
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        C0ITF c0itfLIZLLL = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            jSONObject.put("id", ((C1246130iQK) c0itfLIZLLL).LIZ());
            Pair<Integer, String> pairDoSimpling = tMDataCollector.doSimpling("app_log", "timon_privacy_action_data_log", jSONObject, null);
            if (pairDoSimpling != null) {
                C0ITF c0itfLIZLLL2 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZLLL(PrivacyEvent.class);
                if (c0itfLIZLLL2 != null) {
                    PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL2;
                    if (privacyEvent instanceof PrivacyEventLegacy) {
                        c1244790iOALIZ = ApiStatisticsEventHandler.Companion.LIZ((PrivacyEventLegacy) privacyEvent, true);
                    } else {
                        C0ITF c0itfLIZLLL3 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL3 != null) {
                            c1244790iOALIZ = ApiStatisticsEventHandlerV2.Companion.LIZ(privacyEvent, (C1246130iQK) c0itfLIZLLL3, true);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                        }
                    }
                    C0ITF c0itfLIZIZ = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1245170iOm.class);
                    String str2 = null;
                    if (!(c0itfLIZIZ instanceof C1245170iOm)) {
                        c0itfLIZIZ = null;
                    }
                    C1245170iOm c1245170iOm = (C1245170iOm) c0itfLIZIZ;
                    if (c1245170iOm != null) {
                        numValueOf = Integer.valueOf(c1245170iOm.a);
                    } else {
                        numValueOf = null;
                    }
                    c1244790iOALIZ.LJJIJIIJI(numValueOf);
                    C0ITF c0itfLIZIZ2 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244920iON.class);
                    if (!(c0itfLIZIZ2 instanceof C1244920iON)) {
                        c0itfLIZIZ2 = null;
                    }
                    C1244920iON c1244920iON = (C1244920iON) c0itfLIZIZ2;
                    if (c1244920iON != null) {
                        list = c1244920iON.a;
                    } else {
                        list = null;
                    }
                    c1244790iOALIZ.LJJJLIIL(list);
                    C0ITF c0itfLIZIZ3 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244920iON.class);
                    if (!(c0itfLIZIZ3 instanceof C1244920iON)) {
                        c0itfLIZIZ3 = null;
                    }
                    C1244920iON c1244920iON2 = (C1244920iON) c0itfLIZIZ3;
                    if (c1244920iON2 != null) {
                        uIActionData = c1244920iON2.b;
                    } else {
                        uIActionData = null;
                    }
                    c1244790iOALIZ.LJJJJI(uIActionData);
                    C0ITF c0itfLIZIZ4 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244970iOS.class);
                    if (!(c0itfLIZIZ4 instanceof C1244970iOS)) {
                        c0itfLIZIZ4 = null;
                    }
                    if (c0itfLIZIZ4 != null) {
                        num = 0;
                    } else {
                        num = null;
                    }
                    c1244790iOALIZ.LJJJJJ(num);
                    C0ITF c0itfLIZIZ5 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1245030iOY.class);
                    if (!(c0itfLIZIZ5 instanceof C1245030iOY)) {
                        c0itfLIZIZ5 = null;
                    }
                    C1245030iOY c1245030iOY = (C1245030iOY) c0itfLIZIZ5;
                    if (c1245030iOY != null) {
                        LinkedList<Throwable> linkedList = c1245030iOY.a;
                        if (linkedList != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
                            Iterator<Throwable> it = linkedList.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(HashTraceHolder.LJIIIZ.LIZIZ(it.next())));
                            }
                        } else {
                            arrayList = null;
                        }
                        c1244790iOALIZ.LJJJJLL(arrayList);
                    }
                    c1244790iOALIZ.LJJIZ = pairDoSimpling.getFirst();
                    c1244790iOALIZ.LJJJ = pairDoSimpling.getSecond();
                    C0ITF c0itfLIZIZ6 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244900iOL.class);
                    if (!(c0itfLIZIZ6 instanceof C1244900iOL)) {
                        c0itfLIZIZ6 = null;
                    }
                    C1244900iOL c1244900iOL = (C1244900iOL) c0itfLIZIZ6;
                    if (c1244900iOL == null || (linkedHashMap = c1244900iOL.a) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    c1244790iOALIZ.LJJIIZ(linkedHashMap);
                    C0ITF c0itfLIZIZ7 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244890iOK.class);
                    if (!(c0itfLIZIZ7 instanceof C1244890iOK)) {
                        c0itfLIZIZ7 = null;
                    }
                    C1244890iOK c1244890iOK = (C1244890iOK) c0itfLIZIZ7;
                    if (c1244890iOK != null) {
                        jSBInfoData = c1244890iOK.b;
                    } else {
                        jSBInfoData = null;
                    }
                    c1244790iOALIZ.LJJIJIL(jSBInfoData);
                    C0ITF c0itfLIZIZ8 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244890iOK.class);
                    if (!(c0itfLIZIZ8 instanceof C1244890iOK)) {
                        c0itfLIZIZ8 = null;
                    }
                    C1244890iOK c1244890iOK2 = (C1244890iOK) c0itfLIZIZ8;
                    if (c1244890iOK2 != null) {
                        str = c1244890iOK2.f;
                    } else {
                        str = null;
                    }
                    c1244790iOALIZ.LJJJJJL(str);
                    C0ITF c0itfLIZIZ9 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244940iOP.class);
                    if (!(c0itfLIZIZ9 instanceof C1244940iOP)) {
                        c0itfLIZIZ9 = null;
                    }
                    C1244940iOP c1244940iOP = (C1244940iOP) c0itfLIZIZ9;
                    if (c1244940iOP != null) {
                        c1244790iOALIZ.LJJIII(Long.valueOf(c1244940iOP.a));
                        c1244790iOALIZ.LJJJLL(Boolean.valueOf(c1244940iOP.b));
                    }
                    if (C1244540iNl.LJ) {
                        if (ArraysKt___ArraysKt.contains(new int[]{102600, 102601}, c1244790iOALIZ.LIZ())) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Object obj = c1244790iOALIZ.LJIILL().get("extra_parameter_permissions");
                            if (!(obj instanceof String)) {
                                obj = null;
                            }
                            String str3 = (String) obj;
                            if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                for (String str4 : listSplit$default) {
                                    if (linkedHashMap2.get(str4) == null) {
                                        InterfaceC832770Weu interfaceC832770Weu = C1244820iOD.LIZ;
                                        linkedHashMap2.put(str4, new C959060axJ(ApiStatisticsEventHandler.Companion.LIZIZ(C1244820iOD.LIZ(((ApiStatisticSystemV2) aLambdaS552S0200000_27.l1).LIZ, str4)), 0));
                                    }
                                }
                            }
                            c1244790iOALIZ.LJJIZ(linkedHashMap2);
                        }
                        if (ArraysKt___ArraysKt.contains(new int[]{102611, 102612}, c1244790iOALIZ.LIZ())) {
                            C0ITF c0itfLIZIZ10 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244950iOQ.class);
                            if (!(c0itfLIZIZ10 instanceof C1244950iOQ)) {
                                c0itfLIZIZ10 = null;
                            }
                            C1244950iOQ c1244950iOQ = (C1244950iOQ) c0itfLIZIZ10;
                            if (c1244950iOQ != null) {
                                c1244790iOALIZ.LJJJJIZL(Long.valueOf(c1244950iOQ.b));
                                if (c1244950iOQ.a) {
                                    c1244790iOALIZ.LJJIJ(Boolean.TRUE);
                                }
                            }
                        }
                    }
                    C0ITF c0itfLIZIZ11 = ((TimonEntity) aLambdaS552S0200000_27.l0).LIZIZ(C1244930iOO.class);
                    if (!(c0itfLIZIZ11 instanceof C1244930iOO)) {
                        c0itfLIZIZ11 = null;
                    }
                    C1244930iOO c1244930iOO = (C1244930iOO) c0itfLIZIZ11;
                    HandlerC1244670iNy handlerC1244670iNy = ActionSender.LIZ;
                    if (c1244930iOO != null) {
                        str2 = c1244930iOO.a;
                    }
                    C1244770iO8 c1244770iO8LIZ = ActionSender.LIZ(c1244790iOALIZ, str2);
                    if (c1244930iOO == null) {
                        TimonEntity timonEntity = (TimonEntity) aLambdaS552S0200000_27.l0;
                        C1244930iOO c1244930iOO2 = new C1244930iOO(c1244770iO8LIZ.LIZJ());
                        timonEntity.getClass();
                        timonEntity.LIZ(C1244930iOO.class, c1244930iOO2);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }
            return Unit.INSTANCE;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(CloudSubEngine cloudSubEngine, Map map, int i) {
        super(0);
        this.$t = i;
        this.l1 = cloudSubEngine;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(C1242660iKj c1242660iKj, C1242280iK7 c1242280iK7, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1242660iKj;
        this.l0 = c1242280iK7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS552S0200000_27(HashMap map, HashMap<String, Object> map2, ABRetrieveConfig aBRetrieveConfig) {
        super(0);
        this.$t = aBRetrieveConfig;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(UIActionLifecycleService uIActionLifecycleService, Application application, int i) {
        super(0);
        this.$t = i;
        this.l1 = uIActionLifecycleService;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS552S0200000_27(C1240130iGe c1240130iGe, C1240130iGe<C1240050iGW> c1240130iGe2, C1240050iGW c1240050iGW) {
        super(0);
        this.$t = c1240050iGW;
        this.l1 = c1240130iGe;
        this.l0 = c1240130iGe2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(ApiStatisticSystemV2 apiStatisticSystemV2, TimonEntity timonEntity, int i) {
        super(0);
        this.$t = i;
        this.l1 = apiStatisticSystemV2;
        this.l0 = timonEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(Ref.ObjectRef objectRef, C1236380iAb c1236380iAb, int i) {
        super(0);
        this.$t = i;
        this.l1 = objectRef;
        this.l0 = c1236380iAb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS552S0200000_27(ApiBasicModePipeline.AsyncReportPipeline asyncReportPipeline, TimonEntity timonEntity, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncReportPipeline;
        this.l0 = timonEntity;
    }
}
