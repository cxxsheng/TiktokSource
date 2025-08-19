package kotlin.jvm.internal;

import X.AbstractC1268410j0G;
import X.C01CC;
import X.C0CYR;
import X.C0IV5;
import X.C1021110cZO;
import X.C1156804Xr;
import X.C1233670i6E;
import X.C1233800i6R;
import X.C1235080i8V;
import X.C1236250iAO;
import X.C1239200iF9;
import X.C1240940iHx;
import X.C1242290iK8;
import X.C1243150iLW;
import X.C1246920iRb;
import X.C1246930iRc;
import X.C1250910iY2;
import X.C1261240ioh;
import X.C1262430iqc;
import X.C1262440iqd;
import X.C1262450iqe;
import X.C1262460iqf;
import X.C1268670j0g;
import X.C1269190j1W;
import X.C1269200j1X;
import X.C1269340j1l;
import X.C1269920j2h;
import X.C1276830jDq;
import X.C1277850jFU;
import X.C1290710jaE;
import X.C19914612pB;
import X.C1D5T;
import X.C20047613Pj;
import X.C21629419e5;
import X.C2264311DdC;
import X.C2399211IpI;
import X.C440180H7t;
import X.C5836029f;
import X.C5837029g;
import X.C692702gM;
import X.C709802j7;
import X.C997103oM;
import X.InterfaceC1239860iGD;
import X.InterfaceC1240360iH1;
import X.InterfaceC1240400iH5;
import X.InterfaceC1262480iqh;
import X.RunnableC1239960iGN;
import X.RunnableC1239970iGO;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS114S0100000_27;
import Y.ARunnableS83S0300000_27;
import android.app.Activity;
import android.content.Intent;
import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ScrollingView;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.gamecp.base.network.annotation.MonitorTimeCost;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.security.traffic.SecJumpControllerImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager;
import com.bytedance.timon.network.downgrade.DowngradeManager;
import com.bytedance.timon.network.impl.config.NetConfigManager;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bugreport.BugReportCrashUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager$threadAdjustLog$1;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheEliminateDuplicateAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.EliminateDuplicateHelper;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheUpdateLogger;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedVideoDownloadConfigExp;
import com.ss.android.ugc.aweme.feed.cache.loader.UnconsumedVideoDownloader;
import com.ss.android.ugc.aweme.feed.cache.loader.store.ItemInfoSaver;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.growth.UgDataSdkRequest;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.legoImp.task.ColdBootLightLocateTask;
import com.ss.android.ugc.aweme.legoImp.task.CommunitySmartClientInitTask;
import com.ss.android.ugc.aweme.legoImp.task.FetchCombineSettingsTask;
import com.ss.android.ugc.aweme.legoImp.task.InitSkinTask;
import com.ss.android.ugc.aweme.legoImp.task.LoadRemotePatchTask;
import com.ss.android.ugc.aweme.legoImp.task.LoadReparoRemotePatchTask;
import com.ss.android.ugc.aweme.legoImp.task.MonitorInitTask;
import com.ss.android.ugc.aweme.legoImp.task.SharePreferencePreloadForAllProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.SharePreferencePreloadForNotInLaunchTask;
import com.ss.android.ugc.aweme.legoImp.task.SharePreferencePreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.ComunityPitayaInitSwitch;
import com.ss.android.ugc.aweme.net.BaseResponseObjectTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.CollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.MusicTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.UserTypeAdapterFactory;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.ruler_adapter_impl.ParamGetterInitializer;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.thread.PrestartThreadLifecycleListener;
import com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.typeadapter.BackgroundVideoDeserializer;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.c4;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import leakcanary.internal.InternalLeakCanary;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AFLambdaS385S0000000_27 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(107);
    public final int $t;

    public static AFLambdaS385S0000000_27 get$arr$(int i) {
        AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = (AFLambdaS385S0000000_27) arr$.get(i);
        if (aFLambdaS385S0000000_27 != null) {
            return aFLambdaS385S0000000_27;
        }
        arr$.compareAndSet(i, null, new AFLambdaS385S0000000_27(i));
        return (AFLambdaS385S0000000_27) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS385S0000000_27(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Boolean.valueOf(obj instanceof MonitorTimeCost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        DowngradeManager.LIZ = (C1243150iLW) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return C1246930iRc.LIZ((C1246920iRb) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        return C1246930iRc.LIZ((C1246920iRb) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ParamGetterInitializer.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ParamGetterInitializer.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ALog.i("SyncContact", "requestSyncContact failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        PrestartThreadLifecycleListener.d = bool.booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Boolean bool = (Boolean) obj;
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        Intrinsics.checkNotNull(bool);
        FrameTabReporter.LJIIL = bool.booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        StoryStruct it = (StoryStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getStory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ValuableLaunchUploader.LIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ValuableLaunchUploader.LIZ.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        BugReportCrashUtil.LIZIZ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Ensure.ensureNotReachHere((Throwable) obj, "chromiumAdj error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Ensure.ensureNotReachHere((Throwable) obj, "taskSchedulerAdj error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Ensure.ensureNotReachHere((Throwable) obj, "renderThreadAdj error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        AbstractC1268410j0G it = (AbstractC1268410j0G) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        InterfaceC1240400iH5 it = (InterfaceC1240400iH5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = it.LIZIZ();
        if (strLIZIZ == null) {
            return "null";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        InterfaceC1239860iGD it = (InterfaceC1239860iGD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        InterfaceC1239860iGD it = (InterfaceC1239860iGD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1269920j2h.LIZ = 0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        IMLog.i("parse hintInfo failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        IMLog.i("parse hintInfo failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof ScrollingView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C21629419e5 it = (C21629419e5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C21629419e5 it = (C21629419e5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecentFriendModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecentFriendModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        CrashlyticsWrapper.log(6, "VideoCutDetailUtils_", "reportZlinkClick error ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ((Number) obj).longValue();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0i6r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (FeedNetworkStateManager.LIZIZ != null && FeedNetworkStateManager.LIZIZ == NetworkState.NO_NETWORK) {
                    FeedNetworkStateManager.LIZ.getClass();
                    if (FeedNetworkStateManager.LIZ()) {
                        C1234050i6q.LIZ.getClass();
                        FeedNetworkStateManager.LJ();
                    } else {
                        C1234050i6q c1234050i6q = C1234050i6q.LIZ;
                        FeedNetworkStateManager.LJ();
                        c1234050i6q.getClass();
                        C1234050i6q.LIZ();
                    }
                }
                FeedNetworkStateManager feedNetworkStateManager = FeedNetworkStateManager.LIZ;
                FeedNetworkStateManager.LJFF = null;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        CrashlyticsWrapper.log(6, "DuetFeedPanel", "query aweme failed.");
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
        return ColdLaunchRequestCombiner.LJIIIIZZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
        return ColdLaunchRequestCombiner.LJIIIIZZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ALog.i("SyncContact", "requestSyncContact success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Long sec = (Long) obj;
        Intrinsics.checkNotNullParameter(sec, "sec");
        return Long.valueOf(1 - sec.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean zBooleanValue;
        Boolean boolLIZIZ = ((C1242290iK8) ((Map.Entry) obj).getValue()).LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        Message message = (Message) obj;
        if (message != null && message.what != 159) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        Message message = (Message) obj;
        if (message != null && message.what != 100) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        TimonPipeline.addSystem$default((TimonPipeline) obj, new TimonSystem() { // from class: X.0iQi
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "AvMatcher";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                return true;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                if (!C1246300iQb.LIZ) {
                    return true;
                }
                try {
                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
                    String str = null;
                    if (!(c0itfLIZIZ instanceof C1246130iQK)) {
                        c0itfLIZIZ = null;
                    }
                    C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
                    if (c1246130iQK == null) {
                        return true;
                    }
                    C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1244930iOO.class);
                    if (!(c0itfLIZIZ2 instanceof C1244930iOO)) {
                        c0itfLIZIZ2 = null;
                    }
                    C1244930iOO c1244930iOO = (C1244930iOO) c0itfLIZIZ2;
                    if (c1244930iOO != null) {
                        str = c1244930iOO.a;
                    }
                    switch (c1246130iQK.LIZ()) {
                        case 100100:
                            Object obj2 = c1246130iQK.e;
                            if (obj2 instanceof Camera) {
                                C1246380iQj c1246380iQj = C1246380iQj.LJ;
                                if (obj2 != null) {
                                    Camera camera = (Camera) obj2;
                                    String strLIZ = C1244590iNq.LIZ(100100);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj.LIZJ(camera, strLIZ, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.hardware.Camera");
                            }
                            return true;
                        case 100101:
                            Object obj3 = c1246130iQK.e;
                            if (obj3 instanceof Camera) {
                                C1246380iQj c1246380iQj2 = C1246380iQj.LJ;
                                if (obj3 != null) {
                                    Camera camera2 = (Camera) obj3;
                                    String strLIZ2 = C1244590iNq.LIZ(100101);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj2.LJFF(camera2, strLIZ2, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.hardware.Camera");
                            }
                            return true;
                        case 100200:
                            if (c1246130iQK.e instanceof CameraDevice.StateCallback) {
                                try {
                                    Object[] objArr = c1246130iQK.f;
                                    if (objArr != null && objArr.length == 1) {
                                        Object obj4 = objArr[0];
                                        if (obj4 != null) {
                                            CameraDevice cameraDevice = (CameraDevice) obj4;
                                            C1246380iQj c1246380iQj3 = C1246380iQj.LJ;
                                            String strLIZ3 = C1244590iNq.LIZ(100200);
                                            if (str == null) {
                                                str = "";
                                            }
                                            c1246380iQj3.LIZLLL(cameraDevice, strLIZ3, str);
                                        } else {
                                            throw new TypeCastException("null cannot be cast to non-null type android.hardware.camera2.CameraDevice");
                                        }
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                    return true;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.tim.av_matcher.sys3.AvMatcherSystem", "postInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return true;
                                }
                            }
                            return true;
                        case 100201:
                            Object obj5 = c1246130iQK.e;
                            if (obj5 instanceof CameraDevice) {
                                C1246380iQj c1246380iQj4 = C1246380iQj.LJ;
                                if (obj5 != null) {
                                    CameraDevice cameraDevice2 = (CameraDevice) obj5;
                                    String strLIZ4 = C1244590iNq.LIZ(100201);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj4.LIZIZ(cameraDevice2, strLIZ4, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.hardware.camera2.CameraDevice");
                            }
                            return true;
                        case 100400:
                            Object obj6 = c1246130iQK.e;
                            if (obj6 instanceof AudioRecord) {
                                C1246380iQj c1246380iQj5 = C1246380iQj.LJ;
                                if (obj6 != null) {
                                    AudioRecord audioRecord = (AudioRecord) obj6;
                                    String strLIZ5 = C1244590iNq.LIZ(100400);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj5.LJII(audioRecord, strLIZ5, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
                            }
                            return true;
                        case 100401:
                            Object obj7 = c1246130iQK.e;
                            if (obj7 instanceof AudioRecord) {
                                C1246380iQj c1246380iQj6 = C1246380iQj.LJ;
                                if (obj7 != null) {
                                    AudioRecord audioRecord2 = (AudioRecord) obj7;
                                    String strLIZ6 = C1244590iNq.LIZ(100401);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj6.LJIIIZ(audioRecord2, strLIZ6, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
                            }
                            return true;
                        case 100403:
                            Object obj8 = c1246130iQK.e;
                            if (obj8 instanceof AudioRecord) {
                                C1246380iQj c1246380iQj7 = C1246380iQj.LJ;
                                if (obj8 != null) {
                                    AudioRecord audioRecord3 = (AudioRecord) obj8;
                                    String strLIZ7 = C1244590iNq.LIZ(100403);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj7.LJ(audioRecord3, strLIZ7, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
                            }
                            return true;
                        case 100501:
                            Object obj9 = c1246130iQK.e;
                            if (obj9 instanceof MediaRecorder) {
                                C1246380iQj c1246380iQj8 = C1246380iQj.LJ;
                                if (obj9 != null) {
                                    MediaRecorder mediaRecorder = (MediaRecorder) obj9;
                                    String strLIZ8 = C1244590iNq.LIZ(100501);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj8.LJI(mediaRecorder, strLIZ8, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.MediaRecorder");
                            }
                            return true;
                        case 100502:
                            Object obj10 = c1246130iQK.e;
                            if (obj10 instanceof MediaRecorder) {
                                C1246380iQj c1246380iQj9 = C1246380iQj.LJ;
                                if (obj10 != null) {
                                    MediaRecorder mediaRecorder2 = (MediaRecorder) obj10;
                                    String strLIZ9 = C1244590iNq.LIZ(100502);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj9.LJIIIIZZ(mediaRecorder2, strLIZ9, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.MediaRecorder");
                            }
                            return true;
                        case 100503:
                            Object obj11 = c1246130iQK.e;
                            if (obj11 instanceof MediaRecorder) {
                                C1246380iQj c1246380iQj10 = C1246380iQj.LJ;
                                if (obj11 != null) {
                                    MediaRecorder mediaRecorder3 = (MediaRecorder) obj11;
                                    String strLIZ10 = C1244590iNq.LIZ(100503);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c1246380iQj10.LJIIJ(mediaRecorder3, strLIZ10, str);
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.media.MediaRecorder");
                            }
                            return true;
                        default:
                            return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.tim.av_matcher.sys3.AvMatcherSystem", "postInvoke", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }
        }, "ApiStatisticSystem", false, (Function0) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List<String> list = TimonClipboardSuite.LIZ;
        int i2 = TimonClipboardSuite.LJI;
        boolean z = true;
        if (zBooleanValue) {
            i = 2;
        } else {
            i = 1;
        }
        TimonClipboardSuite.LJI = i;
        if (i2 != 2 || i != 1) {
            z = false;
        }
        TimonClipboardSuite.LJII = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        TimonPipeline.addSystem$default((TimonPipeline) obj, new TimonSystem() { // from class: X.0iV5
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "reasonable_permission";
            }

            /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
            @Override // com.bytedance.timon.pipeline.TimonSystem
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r13) {
                /*
                    r12 = this;
                    boolean r0 = com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager.LIZ
                    r7 = 1
                    if (r0 != 0) goto L6
                    return r7
                L6:
                    java.lang.Class<com.bytedance.helios.api.consumer.PrivacyEventLegacy> r0 = com.bytedance.helios.api.consumer.PrivacyEventLegacy.class
                    X.0ITF r6 = r13.LIZIZ(r0)
                    boolean r0 = r6 instanceof com.bytedance.helios.api.consumer.PrivacyEventLegacy
                    r11 = 0
                    if (r0 != 0) goto L12
                    r6 = r11
                L12:
                    com.bytedance.helios.api.consumer.PrivacyEventLegacy r6 = (com.bytedance.helios.api.consumer.PrivacyEventLegacy) r6
                    if (r6 == 0) goto Lda
                    java.lang.Class<X.0iQK> r0 = X.C1246130iQK.class
                    X.0ITF r3 = r13.LIZIZ(r0)
                    boolean r0 = r3 instanceof X.C1246130iQK
                    if (r0 != 0) goto L21
                    r3 = r11
                L21:
                    X.0iQK r3 = (X.C1246130iQK) r3
                    if (r3 == 0) goto Lda
                    int r2 = r6.K
                    java.lang.Class<X.0iOO> r0 = X.C1244930iOO.class
                    X.0ITF r1 = r13.LIZIZ(r0)
                    boolean r0 = r1 instanceof X.C1244930iOO
                    if (r0 != 0) goto L32
                    r1 = r11
                L32:
                    X.0iOO r1 = (X.C1244930iOO) r1
                    java.lang.String r10 = ""
                    if (r1 == 0) goto Lcf
                    java.lang.String r8 = r1.a
                    if (r8 == 0) goto Lcf
                L3c:
                    r0 = 102600(0x190c8, float:1.43773E-40)
                    if (r2 == r0) goto L46
                    r0 = 102601(0x190c9, float:1.43775E-40)
                    if (r2 != r0) goto Lda
                L46:
                    java.lang.Object[] r2 = r3.f
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    if (r2 == 0) goto L5d
                    int r0 = r2.length
                    if (r0 <= r7) goto L5d
                    r0 = 0
                    r0 = r2[r0]
                    if (r0 == 0) goto Ld2
                    java.lang.Object[] r0 = (java.lang.Object[]) r0
                    java.util.List r1 = kotlin.collections.ArraysKt.toMutableList(r0)
                L5d:
                    java.util.Iterator r9 = r1.iterator()
                L61:
                    boolean r0 = r9.hasNext()
                    if (r0 == 0) goto Lda
                    java.lang.Object r5 = r9.next()
                    java.lang.String r5 = (java.lang.String) r5
                    java.util.Map<java.lang.String, X.0iVC> r4 = com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager.LIZLLL
                    java.lang.Object r0 = r4.get(r5)
                    if (r0 == 0) goto L93
                    java.lang.Object r0 = r4.get(r5)
                    X.0iVC r0 = (X.C1249150iVC) r0
                    if (r0 == 0) goto L7f
                    r0.LIZ = r8
                L7f:
                    java.util.Map<java.lang.String, X.0iV8> r0 = com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager.LIZJ
                    java.lang.Object r0 = r0.get(r5)
                    X.0iV8 r0 = (X.C1249110iV8) r0
                    if (r0 == 0) goto L61
                    X.0iVA r0 = r0.LIZJ()
                    if (r0 == 0) goto L61
                    r0.LIZIZ(r8)
                    goto L61
                L93:
                    android.app.Application r0 = com.bytedance.timonbase.TMEnv.LJ
                    if (r0 == 0) goto L7f
                    X.0iV7 r0 = com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager.LIZIZ
                    if (r0 == 0) goto La1
                    boolean r0 = r0.LIZIZ()
                    if (r0 == 0) goto Laf
                La1:
                    android.app.Application r0 = com.bytedance.timonbase.TMEnv.LJ
                    if (r0 != 0) goto La8
                    kotlin.jvm.internal.Intrinsics.throwNpe()
                La8:
                    int r1 = androidx.core.content.ContextCompat.checkSelfPermission(r0, r5)
                    r0 = -1
                    if (r1 != r0) goto L7f
                Laf:
                    com.bytedance.helios.api.consumer.BPEAInfo r0 = r6.v2
                    if (r0 == 0) goto Lcd
                    java.lang.String r3 = r0.getCertToken()
                Lb7:
                    java.lang.Throwable r0 = new java.lang.Throwable
                    r0.<init>()
                    X.0iVC r2 = new X.0iVC
                    if (r3 != 0) goto Lc1
                    r3 = r10
                Lc1:
                    java.lang.String r1 = com.bytedance.timon.douyin.reasonable_permission.util.ReasonablePermissionUtil.LIZIZ(r0)
                    r0 = 4
                    r2.<init>(r8, r3, r1, r0)
                    r4.put(r5, r2)
                    goto L7f
                Lcd:
                    r3 = r11
                    goto Lb7
                Lcf:
                    r8 = r10
                    goto L3c
                Ld2:
                    kotlin.TypeCastException r1 = new kotlin.TypeCastException
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.String>"
                    r1.<init>(r0)
                    throw r1
                Lda:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1249080iV5.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:128:0x01fb A[PHI: r2
              0x01fb: PHI (r2v21 java.lang.String) = (r2v18 java.lang.String), (r2v22 java.lang.String) binds: [B:135:0x021a, B:127:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:137:0x021d A[PHI: r2
              0x021d: PHI (r2v19 java.lang.String) = (r2v18 java.lang.String), (r2v21 java.lang.String) binds: [B:135:0x021a, B:129:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:171:0x028b  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00a4 A[PHI: r4
              0x00a4: PHI (r4v14 java.lang.String) = (r4v7 java.lang.String), (r4v15 java.lang.String) binds: [B:65:0x010a, B:48:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x010d A[PHI: r4
              0x010d: PHI (r4v8 java.lang.String) = (r4v7 java.lang.String), (r4v14 java.lang.String) binds: [B:65:0x010a, B:50:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x016d A[PHI: r3
              0x016d: PHI (r3v23 java.lang.String) = (r3v20 java.lang.String), (r3v24 java.lang.String) binds: [B:97:0x018c, B:89:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x018f A[PHI: r3
              0x018f: PHI (r3v21 java.lang.String) = (r3v20 java.lang.String), (r3v23 java.lang.String) binds: [B:97:0x018c, B:91:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.timon.pipeline.TimonSystem
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean postInvoke(com.bytedance.timon.pipeline.TimonEntity r35) {
                /*
                    Method dump skipped, instructions count: 690
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1249080iV5.postInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
            }
        }, "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 4;
        } else {
            i = 2;
        }
        ZdpSdkManager.LIZ = i;
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(305));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Long sec = (Long) obj;
        Intrinsics.checkNotNullParameter(sec, "sec");
        return Long.valueOf(10 - sec.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) throws IOException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InputStream inputStreamOpenStream = new URL(it).openStream();
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenStream, "openStream(...)");
        return Observable.just(ByteStreamsKt.readBytes(inputStreamOpenStream));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CpuScheduleInfo cpuInfoAfter = ThreadScheduleConfig.INSTANCE.getCpuInfoAfter(it);
        if (cpuInfoAfter == null) {
            return new CpuScheduleInfo(0L);
        }
        return cpuInfoAfter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DouyinLauncherFlavorService.LJJ().LIZJ();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DouyinLauncherFlavorService.LJJ().LJIJJ();
        it.add(new InitSkinTask());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (DouyinLauncherFlavorService.LJJ().LJIILIIL()) {
            LegoRunStateTask legoRunStateTaskLIZ = C1239200iF9.LIZ();
            Intrinsics.checkNotNullExpressionValue(legoRunStateTaskLIZ, "getFrescoTask(...)");
            it.add(legoRunStateTaskLIZ);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Long sec = (Long) obj;
        Intrinsics.checkNotNullParameter(sec, "sec");
        return Long.valueOf(3 - sec.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        List<LegoTask> listCreateAppLaunchLegoTask = C2264311DdC.LIZIZ.LJIILIIL().createAppLaunchLegoTask();
        if (!listCreateAppLaunchLegoTask.isEmpty()) {
            t2.addAll(listCreateAppLaunchLegoTask);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Throwable th = (Throwable) obj;
        CrashlyticsWrapper.logException(th);
        String message = th.getMessage();
        if (message != null) {
            BugReportCrashUtil.LIZIZ(message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SecJumpControllerImpl secJumpControllerImpl = SecJumpControllerImpl.LIZ;
        return Boolean.valueOf(SecJumpControllerImpl.LIZLLL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C1277850jFU c1277850jFU = (C1277850jFU) obj;
        if (c1277850jFU.LIZLLL == 100) {
            JatoXL.resetRenderThread();
        } else {
            JatoXL.boostRenderThread(ApplicationHolder.getApplication(), c1277850jFU.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        C0CYR it = (C0CYR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C1276830jDq info = (C1276830jDq) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(info.LIZ);
        sb.append(',');
        sb.append(info.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(SecJumpControllerImpl.LIZ.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        if (((Number) obj).longValue() > UnconsumedVideoDownloadConfigExp.LIZ().getDownloadSizeThreshold() * 1024 * 1024) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        DanmakuControlStruct danmakuControlStruct;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) throws IOException {
        BufferedWriter bufferedWriter = (BufferedWriter) obj;
        CmdManager.LJJI.getClass();
        bufferedWriter.append((CharSequence) CmdManager.LJIL);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        DanmakuControlStruct danmakuControlStruct;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportZlinkClick success ");
        sb.append((String) obj);
        CrashlyticsWrapper.log(3, "VideoCutDetailUtils_", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        DanmakuControlStruct danmakuControlStruct;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) throws Throwable {
        Throwable th = (Throwable) obj;
        String channel = C1236250iAO.LJFF;
        if (channel == null) {
            channel = AppContextManager.INSTANCE.getChannel();
        }
        if (!Intrinsics.areEqual("local_test", channel)) {
            return Unit.INSTANCE;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ParamGetterInitializer.LIZIZ = SystemClock.elapsedRealtime();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        String name;
        Activity activity = (Activity) obj;
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        SuperThreadPoolMonitor.LJ = name;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastResumeActivity: ");
        sb.append(SuperThreadPoolMonitor.LJ);
        log.d("SuperThreadPoolMonitor", StringBuilderCache.release(sb));
        SuperThreadPoolMonitor.LJFF = SystemClock.uptimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InternalLeakCanary internalLeakCanary = InternalLeakCanary.INSTANCE;
        InternalLeakCanary.applicationVisible = zBooleanValue;
        C1269340j1l c1269340j1lAccess$getHeapDumpTrigger$p = InternalLeakCanary.access$getHeapDumpTrigger$p(internalLeakCanary);
        if (zBooleanValue) {
            c1269340j1lAccess$getHeapDumpTrigger$p.LJFF = -1L;
        } else {
            c1269340j1lAccess$getHeapDumpTrigger$p.getClass();
            c1269340j1lAccess$getHeapDumpTrigger$p.LJFF = SystemClock.uptimeMillis();
            C1269190j1W c1269190j1W = C1269200j1X.LIZ;
            c1269340j1lAccess$getHeapDumpTrigger$p.LIZJ(C1269200j1X.LIZ.LJ, "app became invisible");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ScenesDetector scenesDetector = ScenesDetector.LJIILJJIL;
            ScenesDetector.LJIIL = SystemClock.elapsedRealtime();
            ScenesDetector.LJIILIIL++;
            ScenesDetector.LJIILIIL(ScenesDetector.LIZIZ(scenesDetector, false, false, false, true, false, 46));
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LJ(30000L, AFLambdaS325S0000000_27.get$arr$(365));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Lego lego = Lego.INSTANCE;
        Lego.TaskTransaction taskTransaction = lego.taskTransaction();
        taskTransaction.addTask((LegoTask) new MonitorInitTask());
        taskTransaction.commit();
        Lego.RequestTransaction requestTransaction = lego.requestTransaction();
        UgDataSdkRequest ugDataSdkRequestLJIILIIL = InitAllServiceDefaultImpl.LJJI().LJIILIIL();
        Intrinsics.checkNotNullExpressionValue(ugDataSdkRequestLJIILIIL, "getUgDataSdkRequest(...)");
        requestTransaction.addRequest((LegoRequest) ugDataSdkRequestLJIILIIL);
        requestTransaction.commit();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        t2.add(new SharePreferencePreloadTask());
        t2.add(new SharePreferencePreloadForNotInLaunchTask());
        return Boolean.valueOf(t2.add(new SharePreferencePreloadForAllProcessTask()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        CommunitySmartClientInitTask communitySmartClientInitTaskLJJIFFI;
        List tasks = (List) obj;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (((Boolean) ComunityPitayaInitSwitch.LIZ.getValue()).booleanValue() && (((C01CC.LIZ & 1) <= 0 || C709802j7.LIZIZ()) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (communitySmartClientInitTaskLJJIFFI = iLiveOuterServiceLLLLLLIL.LJJIFFI()) != null)) {
            tasks.add(communitySmartClientInitTaskLJJIFFI);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (((Boolean) ColdBootLightLocateOptAB.LIZIZ.getValue()).booleanValue()) {
            t2.add(new ColdBootLightLocateTask(true));
        }
        if (((Boolean) ColdBootLightLocateOptAB.LIZJ.getValue()).booleanValue()) {
            t2.add(new ColdBootLightLocateTask(false));
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List t2 = (List) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        LegoTask mainActivityPreloadTask = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityPreloadTask();
        Intrinsics.checkNotNullExpressionValue(mainActivityPreloadTask, "getMainActivityPreloadTask(...)");
        t2.add(mainActivityPreloadTask);
        t2.add(HomepageDetailService.LIZ().LJII());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Build.VERSION.SDK_INT < 28 ? it.what == 100 : !(it.what != 159 || C1250910iY2.LIZLLL(it) == null)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        int i = EmojiSimilarHeadVh.k;
        sb.append("EmojiSimilarHeadVh");
        sb.append("-setSingleHeyCanDescTv");
        CrashlyticsWrapper.log(6, StringBuilderCache.release(sb), ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List<String> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        synchronized (FeedCacheLoader.LIZJ) {
            for (String str : it) {
                FeedCacheLoader.LIZ.getClass();
                FeedCacheLoader.LIZLLL().clearCache(str);
                PlaytimeEvaluatorHelper.LIZ(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Integer num = (Integer) obj;
        C1240940iHx c1240940iHx = C1240940iHx.LIZIZ;
        c1240940iHx.i("onPageSelected", num.toString());
        String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(new RuntimeException());
        if (num.intValue() == 0 && System.currentTimeMillis() - C19914612pB.LIZJ < 500) {
            c1240940iHx.i("FollowFeedRelocatedDetected", strStackTraceToString);
            C1021110cZO.LIZ(1, "detected_relocated", strStackTraceToString);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = ((MethodStack) obj).time;
        Intrinsics.checkNotNullExpressionValue(l, "it.time");
        if (jCurrentTimeMillis - l.longValue() >= 600000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Activity activity = ((C692702gM) obj).LIZ;
        if (activity != null) {
            HashSet<Activity> hashSet = BackgroundStateDetectUtil.LIZ;
            Intrinsics.checkNotNull(activity);
            hashSet.add(activity);
            boolean z = C0IV5.b;
            if (C0IV5.b && AppMonitor.INSTANCE.getForegroundActivityCount() == 0) {
                C0IV5.LIZJ(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Activity activity = (Activity) obj;
        HashSet<Activity> hashSet = BackgroundStateDetectUtil.LIZ;
        if (hashSet.contains(activity)) {
            hashSet.remove(activity);
            if (hashSet.isEmpty()) {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getForegroundActivityCount() == 0) {
                    AppMonitorProcessHelper processHelper = appMonitor.getProcessHelper();
                    Intrinsics.checkNotNull(processHelper);
                    if (!processHelper.LJI()) {
                        boolean z = C0IV5.b;
                        if (!C0IV5.b) {
                            C0IV5.LIZJ(true);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        BackgroundStateDetectUtil backgroundStateDetectUtil = BackgroundStateDetectUtil.INSTANCE;
        BackgroundStateDetectUtil.LIZIZ = SystemClock.elapsedRealtime();
        boolean z = C0IV5.b;
        C0IV5.LIZJ(!r2.booleanValue());
        BackgroundStateDetectUtil backgroundStateDetectUtil2 = BackgroundStateDetectUtil.INSTANCE;
        boolean z2 = !((Boolean) obj).booleanValue();
        backgroundStateDetectUtil2.getClass();
        BackgroundStateDetectUtil.LIZIZ(z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        List list = (List) obj;
        if (list != null && list.size() == 2 && (list.get(0) instanceof C1233670i6E) && (list.get(1) instanceof String)) {
            Object obj2 = list.get(0);
            if (obj2 != null) {
                C1233670i6E c1233670i6E = (C1233670i6E) obj2;
                Object obj3 = list.get(1);
                if (obj3 != null) {
                    String str = (String) obj3;
                    C1233800i6R c1233800i6R = SFWManager.LIZ;
                    C1235080i8V c1235080i8VLIZLLL = SFWManager.LIZLLL();
                    if (c1235080i8VLIZLLL != null) {
                        boolean zLIZ = c1235080i8VLIZLLL.LJFF.LIZ(c1233670i6E, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("identifyBySceneName() called with: sceneName = ");
                        sb.append(str);
                        sb.append(", result = ");
                        sb.append(zLIZ);
                        StringBuilderCache.release(sb);
                        return Boolean.valueOf(zLIZ);
                    }
                    return Boolean.FALSE;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.squirtle.security.sfw.label.Bounds");
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonObject jsonObject = (JsonObject) obj;
        ServiceManager.get();
        Set<INetworkComplianceApiService> setCom_bytedance_timon_network_api_INetworkComplianceApiService = MonsterSingleTon.com_bytedance_timon_network_api_INetworkComplianceApiService(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timon_network_api_INetworkComplianceApiService, "ServiceManager.get().get…ceApiService::class.java)");
        for (INetworkComplianceApiService iNetworkComplianceApiService : setCom_bytedance_timon_network_api_INetworkComplianceApiService) {
            String strLIZ = iNetworkComplianceApiService.LIZ();
            NetConfigManager.LIZJ.getClass();
            JsonObject jsonObjectLIZ = NetConfigManager.LIZ(strLIZ);
            if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get(iNetworkComplianceApiService.LIZIZ())) != null && jsonElement.getAsBoolean()) {
                if (jsonObject != null) {
                    asJsonObject = jsonObject.getAsJsonObject(strLIZ);
                } else {
                    asJsonObject = null;
                }
                Lazy lazy = NetConfigManager.LIZ;
                if (!Intrinsics.areEqual(((ConcurrentHashMap) lazy.getValue()).get(strLIZ), asJsonObject)) {
                    if (asJsonObject == null) {
                        ((ConcurrentHashMap) lazy.getValue()).remove(strLIZ);
                    } else {
                        ((ConcurrentHashMap) lazy.getValue()).put(strLIZ, asJsonObject);
                    }
                    iNetworkComplianceApiService.LIZJ(asJsonObject);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C0CYR c0cyr = (C0CYR) obj;
        C1262430iqc c1262430iqcLIZ = C1262430iqc.LIZ();
        String str = c0cyr.LIZ;
        Map<String, Object> map = c0cyr.LIZIZ;
        if (c1262430iqcLIZ.LIZ.get() && c1262430iqcLIZ.LIZIZ != null) {
            C1262440iqd c1262440iqd = c1262430iqcLIZ.LIZIZ;
            InterfaceC1262480iqh interfaceC1262480iqh = (InterfaceC1262480iqh) ((ConcurrentHashMap) c1262440iqd.LIZJ).get("thread_metrics");
            if (interfaceC1262480iqh == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No registered task with ID: ");
                sb.append("thread_metrics");
                C1261240ioh.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
            } else {
                C1262460iqf c1262460iqf = (C1262460iqf) ((ConcurrentHashMap) c1262440iqd.LIZIZ).get("thread_metrics");
                if (c1262460iqf != null) {
                    C1262450iqe c1262450iqe = c1262460iqf.LIZIZ;
                    c1262450iqe.getClass();
                    c1262450iqe.LIZLLL = str;
                    c1262450iqe.LJ = map;
                    ScheduledExecutorService scheduledExecutorService = c1262440iqd.LIZ;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.submit(new ARunnableS83S0300000_27(c1262440iqd, interfaceC1262480iqh, c1262450iqe, 5));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Video videoCreateFailure;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC1240360iH1> list = UnconsumedVideoDownloader.LIZ;
        try {
            ProtoAdapter<Video> protoAdapter = Video.ADAPTER;
            videoCreateFailure = protoAdapter.decode(protoAdapter.encode(it.getVideo()));
            Result.m1866constructorimpl(videoCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.UnconsumedVideoDownloader$videoDownloader$2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            videoCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(videoCreateFailure);
        }
        if (Result.m1872isFailureimpl(videoCreateFailure)) {
            videoCreateFailure = null;
        }
        Video video = (Video) videoCreateFailure;
        C20047613Pj.LJI(video);
        return C20047613Pj.LIZIZ(video);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) throws JSONException {
        int iOptInt;
        Integer numValueOf;
        Exception exc = (Exception) obj;
        String string = exc.getClass().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (exc instanceof CronetIOException) {
            JSONObject jSONObject = new JSONObject(((CronetIOException) exc).getRequestLog());
            numValueOf = Integer.valueOf(jSONObject.optJSONObject("base").optInt("net_error"));
            if (numValueOf.intValue() < 0) {
                iOptInt = numValueOf.intValue();
            } else {
                iOptInt = jSONObject.optJSONObject("response").optInt("code");
            }
        } else {
            iOptInt = -1;
            numValueOf = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status_tea", 0);
        jSONObject2.put("error_desc", string);
        jSONObject2.put("error_code", iOptInt);
        if (numValueOf != null) {
            jSONObject2.put("net_error", numValueOf.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_in_app_push_performance_error", jSONObject2, "com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect", "com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect$reportNoticeError$1", "invoke", "(Ljava/lang/Exception;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!C440180H7t.LIZJ() && (!bool.booleanValue() || BackgroundStateDetectUtil.LIZIZ == -1 || SystemClock.elapsedRealtime() - BackgroundStateDetectUtil.LIZIZ > 20000)) {
            boolean z = C0IV5.b;
            Intrinsics.checkNotNull(bool);
            C0IV5.LIZJ(bool.booleanValue());
            BackgroundStateDetectUtil backgroundStateDetectUtil = BackgroundStateDetectUtil.INSTANCE;
            boolean zBooleanValue = bool.booleanValue();
            backgroundStateDetectUtil.getClass();
            BackgroundStateDetectUtil.LIZIZ(zBooleanValue);
            bool.booleanValue();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        long asLong;
        JsonElement jsonElement;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            ParamGetterInitializer.LJ = SystemClock.elapsedRealtime();
            Disposable disposable = ParamGetterInitializer.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            ParamGetterInitializer.LJFF = null;
            Observable observableJust = Observable.just(bool);
            JsonObject jsonObjectLIZIZ = c4.LIZIZ();
            if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("background_status_delay")) != null) {
                asLong = jsonElement.getAsLong();
            } else {
                asLong = 2000;
            }
            ParamGetterInitializer.LJFF = observableJust.delay(asLong, TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) get$arr$(95), 67));
        } else {
            ParamGetterInitializer.LJ = 0L;
            Disposable disposable2 = ParamGetterInitializer.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ParamGetterInitializer.LJFF = null;
            ParamGetterInitializer.LIZLLL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Lego lego = Lego.INSTANCE;
        Lego.Transaction transaction = lego.transaction();
        transaction.add((LegoTask) new LoadRemotePatchTask());
        transaction.commit();
        Lego.Transaction transaction2 = lego.transaction();
        transaction2.add((LegoTask) new LoadReparoRemotePatchTask());
        transaction2.commit();
        FetchCombineSettingsTask fetchCombineSettingsTask = new FetchCombineSettingsTask();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        fetchCombineSettingsTask.run(appContextManager.getApplicationContext());
        SplashAdServices.LJFF().LJIIZILJ();
        C1D5T.LIZ("DeviceInfoChanged", false);
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        String strTryGetInstallId = deviceidManager.tryGetInstallId();
        if (strTryGetInstallId == null) {
            strTryGetInstallId = "";
        }
        ISecApi iSecApiLIZ = SecApiImpl.LIZ();
        String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
        Intrinsics.checkNotNull(strTryGetDeviceId);
        iSecApiLIZ.updateDeviceIdAndInstallId(strTryGetDeviceId, strTryGetInstallId);
        if (C1268670j0g.LIZ() != ((int) appContextManager.getBussinessVersionCode())) {
            SecApiImpl.LIZ().reportData("install");
        }
        Keva repo = Keva.getRepo("cj_init_key");
        if (!repo.getBoolean("cj_init_flag", false)) {
            Task.callInBackground(new ACallableS412S0100000_25(repo, 6));
        }
        Lego.Transaction transaction3 = lego.transaction();
        transaction3.add(ComplianceServiceProvider.businessService().provideSyncPrivacySettingTask());
        transaction3.commit();
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().postBasicFuncToPrivacySetting(true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.app.launch.register.DeviceInfoChangedRegisterKt$registerDeviceInfoChanged$2$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
        C2399211IpI.LIZIZ.LJJJJLL("cold_boot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        C1277850jFU c1277850jFU = (C1277850jFU) obj;
        if (StringsKt__StringsJVMKt.startsWith$default(c1277850jFU.LIZIZ, "#", false, 2, null)) {
            int i = c1277850jFU.LIZLLL;
            if (i == 100) {
                String threadName = c1277850jFU.LIZIZ;
                Intrinsics.checkNotNullParameter(threadName, "threadName");
                C1156804Xr.LIZIZ.remove(threadName);
            } else {
                String threadName2 = c1277850jFU.LIZIZ;
                Intrinsics.checkNotNullParameter(threadName2, "threadName");
                C1156804Xr.LIZIZ.put(threadName2, Integer.valueOf(i));
            }
        } else if (Intrinsics.areEqual(c1277850jFU.LIZIZ, "main")) {
            TaskScheduler.scheduleImportantTask(ApplicationHolder.getApplication(), 1, c1277850jFU.LIZJ, c1277850jFU.LIZLLL);
        } else {
            ThreadPriorityManager$threadAdjustLog$1 threadPriorityManager$threadAdjustLog$1 = ThreadPriorityManager.LIZ;
            if (StringsKt__StringsJVMKt.startsWith$default(c1277850jFU.LIZIZ, "\\", false, 2, null)) {
                String strSubstring = c1277850jFU.LIZIZ;
                if (strSubstring.length() >= 2) {
                    strSubstring = strSubstring.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                TaskScheduler.scheduleTask(strSubstring, c1277850jFU.LIZJ, c1277850jFU.LIZLLL);
            } else {
                if (!TaskScheduler.isDataPopulated()) {
                    TaskScheduler.populateDatas(ApplicationHolder.getApplication());
                }
                TaskScheduler.scheduleTask(c1277850jFU.LIZIZ, c1277850jFU.LIZJ, c1277850jFU.LIZLLL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        Boolean boolValueOf = (Boolean) obj;
        if (AppBackgroundSwitchAB.LJI) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getProcessHelper() != null) {
                Intrinsics.checkNotNull(appMonitor.getProcessHelper());
                boolValueOf = Boolean.valueOf(!r0.LJI());
            }
        }
        Intrinsics.checkNotNull(boolValueOf);
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadUtils.isMainThread()) {
            if (zBooleanValue) {
                int i = AppBackgroundSwitchAB.LJFF + 1;
                AppBackgroundSwitchAB.LJFF = i;
                int iLIZIZ = (AppBackgroundSwitchAB.LIZIZ() / 100) % 10;
                if (iLIZIZ > 0 && i > iLIZIZ) {
                    AppBackgroundSwitchAB.LIZIZ.onNext(Boolean.TRUE);
                } else {
                    final long jUptimeMillis = SystemClock.uptimeMillis();
                    AppBackgroundSwitchAB.LJ = jUptimeMillis;
                    ((Handler) AppBackgroundSwitchAB.LIZLLL.getValue()).postDelayed(new Runnable() { // from class: X.0ihH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (jUptimeMillis != AppBackgroundSwitchAB.LJ) {
                                return;
                            }
                            AppBackgroundSwitchAB.LJ = 0L;
                            AppBackgroundSwitchAB.LIZIZ.onNext(Boolean.TRUE);
                        }
                    }, (AppBackgroundSwitchAB.LIZIZ() % 100) * 1000);
                }
            } else if (AppBackgroundSwitchAB.LJ > 0) {
                AppBackgroundSwitchAB.LJ = 0L;
            } else {
                AppBackgroundSwitchAB.LIZIZ.onNext(Boolean.FALSE);
            }
            return Unit.INSTANCE;
        }
        "must be execute on the main thread".toString();
        throw new IllegalArgumentException("must be execute on the main thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        String str;
        JSONObject jSONObjectOrNull;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.isAppBackground()) {
            FeedCacheUpdateLogger.LIZ().storeLong(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_start"), System.currentTimeMillis());
            FeedCacheLoader.LIZ.getClass();
            FeedCacheLoader.LJIILL();
            AtomicBoolean atomicBoolean = PlaytimeEvaluatorHelper.LIZ;
            if (C5836029f.LIZ()) {
                AtomicBoolean atomicBoolean2 = PlaytimeEvaluatorHelper.LIZLLL;
                if (!atomicBoolean2.get() && System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ >= 120000 && atomicBoolean2.compareAndSet(false, true)) {
                    ((ExecutorService) PlaytimeEvaluatorHelper.LJFF.getValue()).submit(new Runnable() { // from class: com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper$clearCheck$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int size;
                            int iLIZ;
                            if (PlaytimeEvaluatorHelper.LIZJ().count() < C5836029f.LIZIZ.LIZ()) {
                                return;
                            }
                            Map<String, ?> all = PlaytimeEvaluatorHelper.LIZJ().getAll();
                            all.remove("version");
                            Intrinsics.checkNotNull(all);
                            HashMap map = new HashMap();
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                try {
                                    if (entry.getValue() instanceof String) {
                                        Object value = entry.getValue();
                                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) value, ',', 0, false, 6, (Object) null);
                                        if (iIndexOf$default > 0) {
                                            Object value2 = entry.getValue();
                                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                                            String strSubstring = ((String) value2).substring(0, iIndexOf$default);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                            map.put(entry.getKey(), Long.valueOf(Long.parseLong(strSubstring, 10)));
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.PlaytimeEvaluatorHelper$clearCheck$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            Set setEntrySet = map.entrySet();
                            List listSortedWith = null;
                            if (TypeIntrinsics.isMutableSet(setEntrySet) && setEntrySet != null) {
                                listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new Comparator((PlaytimeEvaluatorHelper$clearCheck$1$sorted$1) new Function2<Map.Entry<String, Long>, Map.Entry<String, Long>, Integer>() { // from class: com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper$clearCheck$1$sorted$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Integer invoke(Map.Entry<String, Long> entry2, Map.Entry<String, Long> entry3) {
                                        int i;
                                        long jLongValue = entry3.getValue().longValue() - entry2.getValue().longValue();
                                        if (jLongValue > 0) {
                                            i = 1;
                                        } else if (jLongValue < 0) {
                                            i = -1;
                                        } else {
                                            i = 0;
                                        }
                                        return Integer.valueOf(i);
                                    }
                                }) { // from class: X.029e
                                    public final /* synthetic */ Function2 a;

                                    {
                                        Intrinsics.checkNotNullParameter(function, "function");
                                        this.a = function;
                                    }

                                    @Override // java.util.Comparator
                                    public final /* synthetic */ int compare(Object obj2, Object obj3) {
                                        return ((Number) this.a.invoke(obj2, obj3)).intValue();
                                    }
                                });
                            }
                            if (listSortedWith != null) {
                                ArrayList arrayList = new ArrayList();
                                int size2 = listSortedWith.size();
                                for (int i = size2 - 1; -1 < i; i--) {
                                    Map.Entry entry2 = (Map.Entry) listSortedWith.get(i);
                                    if (System.currentTimeMillis() - ((Number) entry2.getValue()).longValue() <= C5836029f.LIZIZ.LJFF() * 3600000) {
                                        break;
                                    }
                                    arrayList.add(entry2.getKey());
                                }
                                int size3 = size2 - arrayList.size();
                                C5837029g c5837029g = C5836029f.LIZIZ;
                                if (size3 > c5837029g.LIZ() && (iLIZ = c5837029g.LIZ()) <= (size2 - arrayList.size()) - 1) {
                                    while (true) {
                                        arrayList.add(((Map.Entry) listSortedWith.get(size)).getKey());
                                        if (size == iLIZ) {
                                            break;
                                        } else {
                                            size--;
                                        }
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    PlaytimeEvaluatorHelper.LIZJ().erase((String) it.next());
                                }
                            }
                        }
                    });
                }
            }
            RunnableC1239970iGO runnableC1239970iGO = EliminateDuplicateHelper.LIZ;
            if (((Number) FeedCacheEliminateDuplicateAB.LIZ.getValue()).intValue() > 0) {
                ThreadPoolHelper.getIOExecutor().execute(RunnableC1239960iGN.a);
            }
            Lazy lazy = ItemInfoSaver.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map<String, ?> all = ItemInfoSaver.LIZ().getAll();
            Intrinsics.checkNotNull(all);
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                Object value = entry.getValue();
                if ((value instanceof String) && (str = (String) value) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(str)) != null && jCurrentTimeMillis - jSONObjectOrNull.optLong("time") > 864000000) {
                    ItemInfoSaver.LIZ().erase(entry.getKey());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clearItemType  ");
                    sb.append(entry.getKey());
                    StringBuilderCache.release(sb);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearItemType mapSize: ");
            sb2.append(all.size());
            StringBuilderCache.release(sb2);
        } else {
            appMonitor.isAppBackground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS385S0000000_27 aFLambdaS385S0000000_27, Object obj) {
        byte[] bytes;
        InputStream inputStreamIn;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
        GsonBuilder gsonBuilderCreateAdapterGsonBuilder = JsonParseUtils.createAdapterGsonBuilder();
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new CollectionTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new MusicTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new UserTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapter(BackgroundVideo.class, new BackgroundVideoDeserializer());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new BaseResponseObjectTypeAdapterFactory());
        Gson gsonCreate = gsonBuilderCreateAdapterGsonBuilder.create();
        try {
            if (C1290710jaE.LIZ) {
                C1290710jaE.LIZIZ.incrementAndGet();
                C1290710jaE.LIZJ.set(Boolean.TRUE);
            }
            try {
                TypedInput typedInput = (TypedInput) it.body();
                if (typedInput != null && (inputStreamIn = typedInput.in()) != null) {
                    bytes = ByteStreamsKt.readBytes(inputStreamIn);
                } else {
                    bytes = null;
                }
                Intrinsics.checkNotNull(bytes);
                SettingCombineModel settingCombineModel = (SettingCombineModel) gsonCreate.fromJson(new String(bytes, Charsets.UTF_8), SettingCombineModel.class);
                settingCombineModel.checkValid();
                SettingCombineModel settingCombineModel2 = settingCombineModel;
                C1290710jaE.LIZ();
                settingCombineModel2.setLogId(ColdLaunchRequestCombiner.LJII(it.headers()));
                Intrinsics.checkNotNull(settingCombineModel2);
                return settingCombineModel2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req3.col20", "settingModelConstructorStream", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                SettingCombineModel settingCombineModel3 = new SettingCombineModel(null);
                C1290710jaE.LIZ();
                return settingCombineModel3;
            }
        } catch (Throwable th) {
            C1290710jaE.LIZ();
            throw th;
        }
    }
}
