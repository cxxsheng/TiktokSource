package kotlin.jvm.internal;

import O.O;
import X.C087D;
import X.C0H37;
import X.C0HAY;
import X.C0HCM;
import X.C0HCS;
import X.C0HDR;
import X.C0HEX;
import X.C0HMM;
import X.C0HMO;
import X.C0HMQ;
import X.C0HTK;
import X.C0HW1;
import X.C0I03;
import X.C0I0C;
import X.C0I1T;
import X.C0I2R;
import X.C0I36;
import X.C0I37;
import X.C0I3A;
import X.C0I3D;
import X.C0I3F;
import X.C0I3G;
import X.C0I3M;
import X.C0WE2;
import X.C1274800jAZ;
import X.C1277010jE8;
import X.C1294300jg1;
import X.C1621630sBy;
import X.C179600fn;
import X.C19929112rW;
import X.C1FEY;
import X.C1IIL;
import X.C2033907rC;
import X.C2317371Fga;
import X.C2318031Fhe;
import X.C385001Uv;
import X.C403530FlE;
import X.C436790Gxm;
import X.C442000HEt;
import X.C443910HMc;
import X.C446060HUj;
import X.C446090HUm;
import X.C453900HkH;
import X.C455790HnK;
import X.C457180HpZ;
import X.C458640Hrv;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463130HzA;
import X.C463140HzB;
import X.C463210HzI;
import X.C463450Hzg;
import X.C464450I3c;
import X.C464680I3z;
import X.C468020IGv;
import X.C468340IIb;
import X.C472780IZd;
import X.C669110Q6g;
import X.ExecutorC436800Gxn;
import X.InterfaceC446080HUl;
import X.InterfaceC468350IIc;
import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ad.common.uaid.identity.UAIDDelegate;
import com.bytedance.android.chunkstreamprediction.network.ChunkStreamDefaultThreadExecutor;
import com.bytedance.android.ec.opt.asynctask.TaskExecutor;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.live.livepullstream.service.CastScreenStreamService;
import com.bytedance.android.livesdk.performance.LiveSystemVolumeManager;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.dns.DnsOptimizerImpl;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootStorageServiceImpl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.xr.business.pull.ScreenLockUtils;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.bdp.appbase.base.log.diagnose.DiagnoseSettings;
import com.bytedance.bdp.appbase.base.log.diagnose.LogWriter;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.service.shortcut.AddShortcutExperiment;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.utility.concurrent.TTThreadPoolExecutor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.fluent2.util.FluentExecutors;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.background_js.helper.SecureHelper;
import com.bytedance.keva.Keva;
import com.bytedance.libcore.perfcollector.ScalpelIoPerfCollector;
import com.bytedance.libcore.perfcollector.osproxy.IoMonitor;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigManager;
import com.bytedance.libcore.runnable.ScalpelRunnableTagHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameOutProcessPreload;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.oscar.common.device.DeviceUtils;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.task.UnisusPool;
import com.bytedance.unisus.uniservice.task.UnisusPoolService;
import com.bytedance.unisus.uniservice.task.UnisusThreadFactory;
import com.bytedance.user.engagement.common.ability.MonitorAbility;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl;
import com.bytedance.user.engagement.sys.suggestion.service.impl.SysSuggestionChannelManagerServiceImpl;
import com.example.ug.explore.api.experiment.UgOptimizeWidgetRefreshSetting;
import com.example.ug.explore.api.experiment.UgRefreshOptExpV2;
import com.example.ug.explore.api.experiment.VivoSysVersionForWidgetSettings;
import com.example.ug.explore.api.experiment.VivoSysVersionForWidgetSettingsKt;
import com.example.ug.explore.api.experiment.WidgetHelperLiveConfig;
import com.example.ug.explore.api.widget.guide.configsystem.CustomSystemInstallDialogData;
import com.example.ug.explore.api.widget.guide.configsystem.SysCustomInstallDialogSetting;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.google.gson.Gson;
import com.huawei.searchabilitymanager.client.SearchServiceAbility;
import com.minigame.merge.miniapp.manager.AudioBroadcastManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ThreadBlockMonitor;
import com.ss.android.ugc.aweme.ab.RegisterDexThreadPrioAB;
import com.ss.android.ugc.aweme.ad.innovation.OfflineResourceConfig;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.log.UAIDABConfig;
import com.ss.android.ugc.aweme.deximage.DexImageConfig;
import com.ss.android.ugc.aweme.deximage.Logger;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveClassPreloadAB;
import com.ss.android.ugc.aweme.experiment.BrowseHistoryOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HuaweiSdkClientKey;
import com.ss.android.ugc.aweme.experiment.HuaweiSdkClientKeyValue;
import com.ss.android.ugc.aweme.experiment.IntentCacheConfig;
import com.ss.android.ugc.aweme.experiment.MallClassPreloadScatterExp;
import com.ss.android.ugc.aweme.experiment.PrefetchJobExperiment;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptAB;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptV3AB;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationConfig;
import com.ss.android.ugc.aweme.feed.experiment.FakeIconExperimentV2;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconStatusSore;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.business.HomeToastTask;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interfaces.IDexImageConfig;
import com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.HomeSideBarDataInitTask;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.HwSafetyDetectServiceImpl;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.VolumeChangeObserver;
import com.ss.android.ugc.aweme.net.NetworkPerfReverseExperiment;
import com.ss.android.ugc.aweme.net.OpaqueData;
import com.ss.android.ugc.aweme.net.preload.PlayerSourcePreloadTask;
import com.ss.android.ugc.aweme.nunki.HookActivityManagerDegradeAB;
import com.ss.android.ugc.aweme.pad_impl.fold.experiment.FoldVerticalThresholdOpt;
import com.ss.android.ugc.aweme.player.dasp.system.SystemVolumeHelper;
import com.ss.android.ugc.aweme.property.IndependentCameraRecordSnapBoost;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.settings.LowMemoryKillConfig;
import com.ss.android.ugc.aweme.shortvideo.water.WaterMaskLayerKt;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialrelation.pack.core.PackThreadPool;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.util.AppInstalledTime;
import com.ss.android.ugc.awemepushapi.settings.PushLegalityCheckExperiment;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.common.exception.UnzipException;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AFLambdaS306S0000000_10 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(300);
    public final int $t;

    public static List LIZ$1(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(611634718);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static Enumeration com_bytedance_bpea_entry_api_device_info_NetworkInterfaceEntry$Companion$getNetworkInterfacesUnsafe$1_568675870_java_net_NetworkInterface_getNetworkInterfaces$0() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(568675870);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static AFLambdaS306S0000000_10 get$arr$(int i) {
        AFLambdaS306S0000000_10 aFLambdaS306S0000000_10 = (AFLambdaS306S0000000_10) arr$.get(i);
        if (aFLambdaS306S0000000_10 != null) {
            return aFLambdaS306S0000000_10;
        }
        arr$.compareAndSet(i, null, new AFLambdaS306S0000000_10(i));
        return (AFLambdaS306S0000000_10) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C0I3F.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C0I36.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C0I3D.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Object() { // from class: X.0I3E
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C0I3A.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C0I3G.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return InstallStatusUtil.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C464450I3c.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return RomStatusUtil.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return AppWidgetMappingsUtil.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return PlayerSourcePreloadTask.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return "is not huawei device, return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return "onInitFinish";
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return "is not huawei device, return";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS306S0000000_10(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Executors.defaultThreadFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new C0I3M("app_widget_keva_storage");
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxO
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "feedback-log");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxP
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "realtime-log");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: X.0GzC
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                AudioBroadcastManager audioBroadcastManager = AudioBroadcastManager.LIZ;
                Iterator it = AudioBroadcastManager.LIZ().iterator();
                while (it.hasNext()) {
                    ((BroadcastReceiver) it.next()).onReceive(context, intent);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new CastScreenStreamService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new OfflineResourceConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new HomeSideBarDataInitTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("checkpoint_exit_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("dex_image_preload_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: X.0Gz8
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                if (Intrinsics.areEqual(intent.getAction(), "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                    Lazy lazy = LiveSystemVolumeManager.LIZ;
                    LiveSystemVolumeManager.LJ = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", -1);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new DnsOptimizerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("fake_icon_status_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new C0HCS(C0HAY.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new HwSafetyDetectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new C0HEX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("pad_performance");
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C458640Hrv.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("privacy_search_storage");
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new C446060HUj();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        UserEngagementManager.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory() { // from class: X.0H8A
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("userpack-dispatcher-thread-");
                sb.append(transmitThread.getId());
                ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                transmitThread.setDaemon(true);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: X.0Gzb
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                    try {
                        Task.call(new Callable() { // from class: X.0H3r
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("connectivity");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                NetworkStateManager.getInstance().LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService));
                                NetworkStateManager.getInstance().getNetworkType();
                                return Unit.INSTANCE;
                            }
                        }, ThreadPoolHelper.getIOExecutor());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.n.net30", "com_ss_android_ugc_aweme_teen_homepage_network_NetWorkStateReceiver__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new DAVUnZipFunc() { // from class: X.0HQC
            public static boolean LIZ(String str, String str2) throws Throwable {
                ZipInputStream zipInputStream;
                String canonicalPath;
                File file = new File(str);
                if (file.exists()) {
                    FileUtils.LJIJI(file.getAbsolutePath());
                }
                ZipInputStream zipInputStream2 = null;
                try {
                    try {
                        canonicalPath = file.getCanonicalPath();
                        zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str2)));
                    } catch (Throwable th) {
                        th = th;
                        zipInputStream = zipInputStream2;
                        if (zipInputStream != null) {
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                }
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (nextEntry != null) {
                        String name = nextEntry.getName();
                        Intrinsics.checkNotNull(name);
                        if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            File file2 = new File(file, name);
                            String canonicalPath2 = file2.getCanonicalPath();
                            Intrinsics.checkNotNull(canonicalPath2);
                            Intrinsics.checkNotNull(canonicalPath);
                            if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath2, canonicalPath, false, 2, null)) {
                                if (nextEntry.isDirectory()) {
                                    file2.mkdirs();
                                    nextEntry = zipInputStream.getNextEntry();
                                } else {
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null && !parentFile.exists()) {
                                        parentFile.mkdirs();
                                    } else if (file2.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    }
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    zipInputStream.closeEntry();
                                    nextEntry = zipInputStream.getNextEntry();
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Entry is outside of the target dir: ");
                                sb.append(nextEntry.getName());
                                throw new UnzipException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    try {
                        zipInputStream.close();
                        return true;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ima1.dav.dav1", "unza", "java/lang/Exception", ProfileManager.VERSION);
                        e2.getMessage();
                        return true;
                    }
                } catch (Exception e3) {
                    e = e3;
                    zipInputStream2 = zipInputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.dav.dav1", "unza", "java/lang/Exception", ProfileManager.VERSION);
                    if (zipInputStream2 != null) {
                        try {
                            zipInputStream2.close();
                            return false;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.ima1.dav.dav1", "unza", "java/lang/Exception", ProfileManager.VERSION);
                            e4.getMessage();
                            return false;
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        zipInputStream.close();
                        throw th;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.ima1.dav.dav1", "unza", "java/lang/Exception", ProfileManager.VERSION);
                        e5.getMessage();
                        throw th;
                    }
                }
            }

            public static void LIZIZ(String str, String str2) throws IOException {
                ZipFile zipFile = new ZipFile(str);
                File file = new File(str2);
                if (file.exists()) {
                    FileUtils.LJIJI(file.getAbsolutePath());
                }
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                byte[] bArr = new byte[8192];
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Intrinsics.checkNotNullExpressionValue(zipEntryNextElement, "nextElement(...)");
                    ZipEntry zipEntry = zipEntryNextElement;
                    File file2 = new File(file, zipEntry.getName());
                    String name = zipEntry.getName();
                    if (name != null && !StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                        if (zipEntry.isDirectory()) {
                            file2.mkdirs();
                        } else {
                            if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                                file2.getParentFile().mkdirs();
                            }
                            InputStream inputStream = zipFile.getInputStream(zipEntry);
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                } else {
                                    bufferedOutputStream.write(bArr, 0, i);
                                }
                            }
                            inputStream.close();
                            bufferedOutputStream.close();
                        }
                    }
                }
            }

            @Override // com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc
            public final boolean unZip(String str, String str2, boolean z) throws Throwable {
                if (str == null || StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                    return false;
                }
                try {
                    try {
                        LIZIZ(str, str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.dav.dav1", "unz1", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            LIZ(str, str2);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ima1.dav.dav1", "unz1", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e2.getMessage();
                            if (message == null) {
                                message = "Unzip Failed";
                            }
                            throw new UnzipException(message);
                        }
                    }
                    if (!z) {
                        return true;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
                    return true;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.ima1.dav.dav1", "unz", "java/lang/Exception", ProfileManager.VERSION);
                    e3.getMessage();
                    return false;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("app_widget_keva_storage", 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return PThreadExecutorsUtils.newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Keva.getRepo("ug_common_utils");
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new DAVUnZipFunc() { // from class: X.0HQF
            public static boolean LIZ(String zipFilePath, String unzipFileFolderPath) {
                Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
                Intrinsics.checkNotNullParameter(unzipFileFolderPath, "unzipFileFolderPath");
                try {
                    C0HQE.LIZJ(zipFilePath, unzipFileFolderPath);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.dav.fil13", "unz1", "java/lang/Exception", ProfileManager.VERSION);
                    String fileName = UGFileUtilsKt.getFileName(zipFilePath, false);
                    if (fileName != null) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Unzip][B][File: ");
                        sb.append(fileName);
                        sb.append("][");
                        sb.append(C444680HPb.LIZ(3, e));
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease, null);
                    }
                    try {
                        return C0HQE.LIZIZ(zipFilePath, unzipFileFolderPath);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.eff.dav.fil13", "unz1", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            }

            @Override // com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc
            public final boolean unZip(String str, String str2, boolean z) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    try {
                        boolean zLIZ = LIZ(str, str2);
                        if (z) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
                        }
                        return zLIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.dav.dav1", "unz", "java/lang/Exception", ProfileManager.VERSION);
                        e.getMessage();
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: X.0H2n
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Intent intent) {
                InterfaceC438830H2o interfaceC438830H2o;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    InterfaceC438830H2o interfaceC438830H2o2 = ScreenLockUtils.LIZIZ;
                    if (interfaceC438830H2o2 != null) {
                        interfaceC438830H2o2.onScreenOn();
                        return;
                    }
                    return;
                }
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    InterfaceC438830H2o interfaceC438830H2o3 = ScreenLockUtils.LIZIZ;
                    if (interfaceC438830H2o3 == null) {
                        return;
                    }
                    interfaceC438830H2o3.onScreenOff();
                    return;
                }
                if (!"android.intent.action.USER_PRESENT".equals(action) || (interfaceC438830H2o = ScreenLockUtils.LIZIZ) == null) {
                    return;
                }
                interfaceC438830H2o.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new IntentFilter("android.intent.action.BATTERY_CHANGED");
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: com.tt.miniapp.manager.AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1
            public AsyncContext _async_context;

            public void com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1__onReceive$___twin___(Context context, Intent intent) {
                Iterator<BroadcastReceiver> it = AudioBroadcastManager.INSTANCE.getBecomingNoisyBroadcastReceivers().iterator();
                while (it.hasNext()) {
                    it.next().onReceive(context, intent);
                }
            }

            public static void com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1 audioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(audioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1, context, intent);
            }

            public static void com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1 audioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                audioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1.com_tt_miniapp_manager_AudioBroadcastManager$realBecomingNoisyBroadcastReceiver$2$1__onReceive$___twin___(context, intent);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return BdpInnerSettingsHelper.getMiniAppSettings("bdp_stark_mini_apk");
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return com_bytedance_bpea_entry_api_device_info_NetworkInterfaceEntry$Companion$getNetworkInterfacesUnsafe$1_568675870_java_net_NetworkInterface_getNetworkInterfaces$0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxK
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "gecko-access-thread");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxL
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "gecko-callback-thread");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxN
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "gecko-io-thread");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ExecutorC436800Gxn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ChunkStreamDefaultThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Executor() { // from class: X.0H1z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                AFLambdaS306S0000000_10.m3082lambda$semisugar$invoke$lambda0$0$2(runnable);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fastboot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new BroadcastReceiver() { // from class: X.0H0j
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(intent.getIntExtra("type", 0));
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 1) {
                        if (numValueOf.intValue() == 2) {
                            SharedPreferences sharedPreferences = C464330I2q.LIZ;
                            try {
                                Field declaredField = ClassLoader.class.getDeclaredField("classTable");
                                declaredField.setAccessible(true);
                                ClassLoader classLoader = C464330I2q.class.getClassLoader();
                                declaredField.set(classLoader, 305419896);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, "a.b.c.d");
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.res17", "mockNativeCrash", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return;
                            }
                        }
                        if (numValueOf.intValue() != 3) {
                            if (numValueOf.intValue() == 4) {
                                SharedPreferences sharedPreferences2 = C464330I2q.LIZ;
                                ApmDelegate.getInstance().exitSafeMode();
                                return;
                            }
                            return;
                        }
                        while (true) {
                            SystemClock.sleep(5000L);
                        }
                    } else {
                        throw new OutOfMemoryError("jiangwei1517,启动链路上发现一个java oom crash");
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Runnable() { // from class: X.0H8h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((CopyOnWriteArrayList) ScalpelRunnableTagHelper.LIZLLL.getValue()).clear();
                for (Map.Entry entry : ((ConcurrentHashMap) ScalpelRunnableTagHelper.LIZIZ.getValue()).entrySet()) {
                    if (((Number) entry.getValue()).longValue() >= 5) {
                        ((CopyOnWriteArrayList) ScalpelRunnableTagHelper.LIZLLL.getValue()).add(entry.getKey());
                    }
                }
                ((ConcurrentHashMap) ScalpelRunnableTagHelper.LIZIZ.getValue()).clear();
                Handler handlerLIZ = C440310H8g.LIZ.LIZ();
                if (handlerLIZ != null) {
                    handlerLIZ.postDelayed(this, 60000L);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new TaskExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C472780IZd.LIZIZ("mgl_export_preload_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return TaskExecutor.Companion.get().getCommonExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("luckycat_xbridge_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusPoolService.class);
        if (!(iUnisusService instanceof UnisusPoolService)) {
            iUnisusService = null;
        }
        return (UnisusPoolService) iUnisusService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        final Context applicationContext = C463110Hz8.LIZIZ().getApplicationContext();
        return new C0HCM(applicationContext) { // from class: X.0HCT
            @Override // X.C0HCM, X.C0HCH
            public final SharedPreferences.Editor edit() {
                return new C0HCR(this, super.edit());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Context applicationContext;
        Application application = C0I37.LIZ;
        if (application == null) {
            applicationContext = null;
        } else {
            applicationContext = application.getApplicationContext();
        }
        return PushMultiProcessSharedProvider.getMultiprocessShared(applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(VivoSysVersionForWidgetSettingsKt.LIZ(1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(VivoSysVersionForWidgetSettingsKt.LIZ(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return PushMultiProcessSharedProvider.getMultiprocessShared(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        return new C0H37(contextLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ThreadMethodProxy.currentThread().getThreadGroup();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        return intentFilter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PassBackWebInfoBusiness$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(PrefetchJobExperiment.LIZ() & 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(PrefetchJobExperiment.LIZ() >>> 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        int i = RegisterDexOptAB.LIZ;
        boolean z = true;
        if (RegisterDexOptAB.LIZ != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        return Integer.valueOf((RegisterDexOptV3AB.LIZIZ >> 15) & 8191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        return Integer.valueOf((RegisterDexOptV3AB.LIZIZ >> 2) & 8191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        if ((RegisterDexOptV3AB.LIZIZ & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        if (RegisterDexOptV3AB.LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        if (RegisterDexOptV3AB.LIZIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        boolean z = true;
        if ((RegisterDexOptV3AB.LIZIZ & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return (PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_voice_permission_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return iOExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        LruCache<Integer, C403530FlE> lruCache = IoMonitor.LIZ;
        IoMonitor.LIZJ = 8L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new VolumeChangeObserver(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ABManager.getInstance().getStringValue(true, "exp_perf_network_reverse", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtensionsKt$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainProcessExitMonitor$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AutoCutManager$cutTaskHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FeedPendant");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "TeenAlbumPlayControlContext$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_feed_cache_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ActivityWorkComponent$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Log.d("UserEngagementManager", "startSysSuggest");
        UserEngagementManager.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("qos_service_credential", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_voip_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ImageBeatConfig$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C2317371Fga.LIZ.getResources().getDrawable(R.drawable.__res_0x7f083188);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C2317371Fga.LIZ.getResources().getDrawable(R.drawable.__res_0x7f08318b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return C2317371Fga.LIZ.getResources().getDrawable(R.drawable.__res_0x7f083149);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return KevaSpAopHook.getSharedPreferences(ApplicationHolder.getApplication(), "awesome_splash", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtilsKt$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DouPlusStayEventHelper$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtil$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(Process.myPid());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$2, reason: not valid java name */
    public static void m3082lambda$semisugar$invoke$lambda0$0$2(Runnable command) {
        TransmitHandler transmitHandler = FluentExecutors.LIZ;
        Intrinsics.checkNotNullExpressionValue(command, "command");
        FluentExecutors.LIZ(command);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "background_clean_progress_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        Thread looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        Intrinsics.checkExpressionValueIsNotNull(looperThread, "Looper.getMainLooper().thread");
        return Long.valueOf(looperThread.getId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LuckyCatALogHelper", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCatALogHelper$logHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LuckyCatALogHelper", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogALogHelper$logHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("shake_detector_executor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ShakeDetectorExecutor$WORKER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FMPMonitorTracker");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "FMPMonitorTracker$fmpTrackerHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("unisus-logic", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "UnisusPool$sLogicHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        C463080Hz5.LIZ("HwFusionSearchServiceImpl", "init mSearchServiceAbility");
        C463210HzI c463210HzI = C463110Hz8.LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        return new SearchServiceAbility(c463210HzI.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<String> arrayList = UgOptimizeWidgetRefreshSetting.LIZ;
            ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("ug_optimize_widget_refresh_list", ArrayList.class, arrayList);
            if (arrayList2 == null) {
                ArrayList<String> arrayList3 = UgOptimizeWidgetRefreshSetting.LIZ;
                return arrayList;
            }
            return arrayList2;
        } catch (Throwable unused) {
            ArrayList<String> arrayList4 = UgOptimizeWidgetRefreshSetting.LIZ;
            return UgOptimizeWidgetRefreshSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C464680I3z c464680I3z = UgRefreshOptExpV2.LIZ;
            C464680I3z c464680I3z2 = (C464680I3z) settingsManager.getValueSafely("ug_refresh_opt_exp_v2", C464680I3z.class, c464680I3z);
            if (c464680I3z2 == null) {
                C464680I3z c464680I3z3 = UgRefreshOptExpV2.LIZ;
                return c464680I3z;
            }
            return c464680I3z2;
        } catch (Throwable unused) {
            C464680I3z c464680I3z4 = UgRefreshOptExpV2.LIZ;
            return UgRefreshOptExpV2.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("ug_use_accurate_alarm_refresh_widget", false);
        } catch (Throwable unused) {
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0I1T c0i1t = VivoSysVersionForWidgetSettings.LIZ;
            C0I1T c0i1t2 = (C0I1T) settingsManager.getValueSafely("ug_vivo_version_for_widget_setting", C0I1T.class, c0i1t);
            if (c0i1t2 != null) {
                return c0i1t2;
            }
            return c0i1t;
        } catch (Throwable unused) {
            return VivoSysVersionForWidgetSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "is_widget_active_live", 31744, true);
        } catch (Throwable unused) {
            Lazy lazy = WidgetHelperLiveConfig.LIZ;
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            CustomSystemInstallDialogData customSystemInstallDialogData = SysCustomInstallDialogSetting.LIZ;
            CustomSystemInstallDialogData customSystemInstallDialogData2 = (CustomSystemInstallDialogData) settingsManager.getValueSafely("system_custom_install_dialog_setting", CustomSystemInstallDialogData.class, customSystemInstallDialogData);
            if (customSystemInstallDialogData2 != null) {
                return customSystemInstallDialogData2;
            }
            return customSystemInstallDialogData;
        } catch (Throwable unused) {
            return SysCustomInstallDialogSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("game_perf_config");
        boolean zOptBoolean = true;
        if (jSONObjectLIZIZ != null) {
            zOptBoolean = jSONObjectLIZIZ.optBoolean("enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("reward_ad_shake_detector_executor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ShakeDetectorExecutor$WORKER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        if (((Number) RegisterDexThreadPrioAB.LIZ.getValue()).intValue() != 100) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "register_dex_thread_priority", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "groupon_preload_class_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ABManager aBManager = ABManager.getInstance();
        C443910HMc c443910HMc = UAIDABConfig.LIZ;
        C443910HMc c443910HMc2 = (C443910HMc) aBManager.getValueSafely(true, "uaid_config_new", 31744, C443910HMc.class, c443910HMc);
        if (c443910HMc2 == null) {
            C443910HMc c443910HMc3 = UAIDABConfig.LIZ;
            return c443910HMc;
        }
        return c443910HMc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("work thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "Utils$work$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDexImageConfig.class, false);
        if (serviceFromMap != null) {
            return (IDexImageConfig) serviceFromMap;
        }
        return DexImageConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDexImageConfig.class, false);
        if (serviceFromMap != null) {
            return (IDexImageConfig) serviceFromMap;
        }
        return DexImageConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDexImageConfig.class, false);
        if (serviceFromMap != null) {
            return (IDexImageConfig) serviceFromMap;
        }
        return DexImageConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "downloader_remove_common_params", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ABManager aBManager = ABManager.getInstance();
        C457180HpZ c457180HpZ = LowInteractiveClassPreloadAB.LIZ;
        C457180HpZ c457180HpZ2 = (C457180HpZ) aBManager.getValueSafely(true, "low_interactive_class_preload_ab", 31744, C457180HpZ.class, c457180HpZ);
        if (c457180HpZ2 == null) {
            C457180HpZ c457180HpZ3 = LowInteractiveClassPreloadAB.LIZ;
            return c457180HpZ;
        }
        return c457180HpZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "browse_history_opt", 31744, 0);
        Lazy lazy = BrowseHistoryOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "class_preload_scatter_interval_time", 31744, 100L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "class_preload_scatter_number", 31744, LivePhotoEditExperiments.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "class_preload_task_anr_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "crash_restart_main", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "depths_disable_instr_proxy", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            return (Boolean) iLivePlayerHostServiceHostService.getSettingsValueForKey("live_same_stream_optimize_enable", Boolean.FALSE);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disable_main_process_monitor_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ecom_search_preload_task_scatter_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return NewThreadPoolHelper.INSTANCE.newThreadPool(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "execute_thread_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "groupon_preload_task_scatter_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HuaweiSdkClientKey.LIZ;
        return (HuaweiSdkClientKeyValue) aBManager.getValueSafely(true, "huawei_sdk_client_key", 31744, HuaweiSdkClientKeyValue.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return (List) ABManager.getInstance().getValueSafely(true, "intent_cache_config", 31744, List.class, IntentCacheConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mall_preload_task_scatter_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "prefetch_job_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "regular_preload_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "save_instance_opt_1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_log", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("shake_detector_executor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ShakeDetectorExecutor$WORKER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_video_download_size_limit", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_video_duration_limit", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        IPushProcessLaunch pushProcessLaunch;
        IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
        if (iPerfServiceLIZ != null && (pushProcessLaunch = iPerfServiceLIZ.getPushProcessLaunch()) != null) {
            pushProcessLaunch.tryStartMainProcessListener();
        }
        IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "start postStartMainProcessListener");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(KevaSpAopHook.getSharedPreferences(C455790HnK.LJ.d, "aweme_ug_data_sdk_setting", 0).getBoolean("has_uploaded_aplist", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ug_launcher_number_show_toast", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_dixintong_sdk", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("replace_toast", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_only_see_screen_shot_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("audio");
        if (systemService instanceof AudioManager) {
            return (AudioManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean booleanValue = true;
        if (!C1IIL.LJ() && !C1IIL.LJFF()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "push_process_background", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_snap_boost_profile_retry", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "accessibilityActionSetProgress", "id", "android"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object systemService;
        Application application = ReplayContext.LIZ;
        Application application2 = ReplayContext.LIZ;
        Object obj = null;
        if (application2 != null) {
            systemService = application2.getSystemService("display");
        } else {
            systemService = null;
        }
        if (systemService instanceof DisplayManager) {
            obj = systemService;
        }
        return (DisplayManager) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "volume_receiver_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(Intrinsics.areEqual(NetworkPerfReverseExperiment.LIZIZ.getValue(), ""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        Lazy lazy = HookActivityManagerDegradeAB.LIZ;
        return (Boolean) C1277010jE8.LIZ(Boolean.valueOf(c385001UvLJ.LIZ("hook_activity_manager_task_degrade", "com/ss/android/ugc/aweme/nunki/HookActivityManagerDegradeAB", "ExpGroup1", false)), Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fold_vertical_threshold_opt", 31744, 615));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_android_fold_");
        sb.append(Build.MODEL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Integer.valueOf(((Number) FoldVerticalThresholdOpt.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pad-performance");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ExtensionsKt$workHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_android_pad_");
        sb.append(Build.MODEL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("audio");
        if (systemService instanceof AudioManager) {
            return (AudioManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = new TransmitHandler(SystemVolumeHelper.LIZIZ.getLooper());
        QmiHandler.setName2(transmitHandler, "SystemVolumeHelper$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_custom_push_add_icon_huawei", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            return (C087D) SettingsManager.getInstance().getValue("array_index_oob_settings", C087D.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.ArrayIndexOOBSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        C442000HEt c442000HEt = (C442000HEt) SettingsManager.getInstance().getValueSafely("low_memory_kill_config", C442000HEt.class, LowMemoryKillConfig.LIZ);
        if (c442000HEt == null) {
            return new C442000HEt(270, 6, 3);
        }
        return c442000HEt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("water");
        sb.append(File.separatorChar);
        String strRelease = StringBuilderCache.release(sb);
        FileUtils.LJII(strRelease, false);
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return Unit.INSTANCE;
        }
        throw new IllegalThreadStateException("cannot invoke in background thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Lazy<HandlerThread> lazy = RelatedVideoTransitionFragmentV2.j;
        ThreadMethodProxy.start(lazy.getValue());
        TransmitHandler transmitHandler = new TransmitHandler(lazy.getValue().getLooper());
        QmiHandler.setName2(transmitHandler, "RelatedVideoTransitionFragmentV2$Companion$threadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_video_isolated_cache_storage_opt_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_outer_push_cancel_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ABManager aBManager = ABManager.getInstance();
        C453900HkH c453900HkH = PushLegalityCheckExperiment.LIZ;
        C453900HkH c453900HkH2 = (C453900HkH) aBManager.getValueSafely(true, "push_legality_check_config", 31744, C453900HkH.class, c453900HkH);
        if (c453900HkH2 == null) {
            C453900HkH c453900HkH3 = PushLegalityCheckExperiment.LIZ;
            return c453900HkH;
        }
        return c453900HkH2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "red_badge_equal_message_tab", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "remove_redbadge_once_enter_app", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FrameMetricsHelper");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "FrameMetricsHelper$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0HQM
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return new TransmitThread() { // from class: X.0HQL
                    public CallbackRunnable _d_p;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            Process.setThreadPriority(10);
                            Runnable runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("latex-parse");
                    }
                };
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        return transmitThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new Regex(ArraysKt___ArraysKt.joinToString$default(C0HDR.LJ, "|", "(", ")", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("xr_notification_loop");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "XrNotificationRequestManager$notificationHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("xr_notification_watchdog");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "XrNotificationRequestManager$watchDogHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xr_fix_14_notification_anr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        BdpThreadService bdpThreadService = (BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class);
        if (bdpThreadService == null) {
            return new C436790Gxm();
        }
        return bdpThreadService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "bdp_diagnose_log");
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Lazy lazy = DiagnoseSettings.LIZLLL;
        return new LogWriter(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        int iOptInt = 0;
        if (jSONObjectLIZ != null) {
            iOptInt = jSONObjectLIZ.optInt("type", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("microapp_add_desktop_opt");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("goSettingOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("microApkCheckMicroApkOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("microApkCheckShortCutOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("microapkOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("shortcutCheckMicroApkOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("shortcutOpt", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        boolean zOptBoolean = false;
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("shortcutOpt2", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject jSONObjectLIZ = AddShortcutExperiment.LIZ();
        long jOptLong = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        if (jSONObjectLIZ != null) {
            jOptLong = jSONObjectLIZ.optLong("shortcutTimeOutOpt", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Lazy lazy = AddShortcutExperiment.LIZ;
        return Long.valueOf(((Number) AddShortcutExperiment.LJFF.getValue()).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "com.bytedance.bdp.appbase.ab.vids");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderNewBuilder.connectTimeout(10L, timeUnit);
        builderNewBuilder.readTimeout(10L, timeUnit);
        builderNewBuilder.writeTimeout(10L, timeUnit);
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = false;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.RomUtils$isMiui$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("forest_handler_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$forestHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("forest_report_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$reportHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(3, 3, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GxM
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "gecko-check-update-thread");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        return transmitThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("gecko-delay-thread", 3);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "GeckoExecutors$delayHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("MonitorManagerThread", 0);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "MonitorManager$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("gkfs-sequence");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "GkFSExecutor$defaultExecutor$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LokiPreloadCacheThread", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PreloadCacheKt$expireHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z = false;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.ut.RomUtils$isMiui$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PreloadV2", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PreloadV2$memReadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PreloadCache", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PreloadCacheKt$expireHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.osproxy.IoMonitor$descriptorField$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject config = MiniGameOutProcessPreload.INSTANCE.getConfig();
        boolean z = false;
        if (config != null && config.optInt("enable", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        JSONObject config = MiniGameOutProcessPreload.INSTANCE.getConfig();
        boolean z = false;
        if (config != null && config.optInt("preload_process", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String str;
        AppUtils.LJII.getClass();
        PackageInfo packageInfoLIZIZ = AppUtils.LIZIZ();
        if (packageInfoLIZIZ != null && (str = packageInfoLIZIZ.versionName) != null) {
            return str;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        if ((ApplicationUtil.INSTANCE.getApplication().getApplicationInfo().flags & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return Boolean.valueOf(ProcessUtil.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Lazy lazy = OptimizeConfigKt.LIZ;
        return new TTThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GwV
            public static final AtomicInteger d = new AtomicInteger(1);
            public final ThreadGroup a;
            public final AtomicInteger b = new AtomicInteger(1);
            public final String c;

            {
                ThreadGroup threadGroup;
                SecurityManager securityManager = System.getSecurityManager();
                if (securityManager != null) {
                    threadGroup = securityManager.getThreadGroup();
                } else {
                    threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
                }
                this.a = threadGroup;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bdx_bridge_serial_executors");
                sb.append('-');
                sb.append(d.getAndIncrement());
                sb.append("-Thread-");
                this.c = StringBuilderCache.release(sb);
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                ThreadGroup threadGroup = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append(this.b.getAndIncrement());
                TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                if (transmitThread.getPriority() != 5) {
                    ThreadMethodProxy.setPriority(transmitThread, 5);
                }
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("UGLogger", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "UGLogger$logHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object obj;
        try {
            Field bytesFiled = TypedByteArray.class.getDeclaredField("bytes");
            Intrinsics.checkExpressionValueIsNotNull(bytesFiled, "bytesFiled");
            bytesFiled.setAccessible(true);
            kotlin.Result.m1866constructorimpl(bytesFiled);
            obj = bytesFiled;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTnetModifier$bytesFiled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = kotlin.Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Field) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        try {
            kotlin.Result.m1866constructorimpl(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.tools.kcp.ultrasetting.runtime.reflect.__UltraSettingFactoryInitializer__").getDeclaredMethod("init", new Class[0]), null, new Object[0]));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.t.kc.ultrasettings.ru.UltraSettingsManager$reflectiveInit$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        UnisusPool unisusPool = UnisusPool.INSTANCE;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(UnisusPool.NORMAL_CORE_POOL_SIZE, UnisusPool.NORMAL_MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new UnisusThreadFactory("unisus-normal"), UnisusPool.sRejectHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        return transmitThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        if (settingsServiceImpl.LIZIZ().LJZI().LJ()) {
            if (settingsServiceImpl.LIZIZ().LJZI().LJFF() || !TextUtils.isEmpty(C463450Hzg.LIZ())) {
                DeviceRegisterServiceImpl.LIZJ(null, false);
            }
        } else {
            C463080Hz5.LJ("DeviceRegisterServiceImpl", "requestAndUploadDeviceToken not execute, due to enableCloudSuggestion is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(SysSuggestionService.SuggestionType.HW_XIAOYI, new C0I0C("com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter")), TuplesKt.to(SysSuggestionService.SuggestionType.OPPO_SYS, new C0I0C("com.bytedance.user.engagement.sys.suggestion.oppo.card.OppoSuggestionAdapter")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = HorizonExecutors.LIZ;
        String property = System.getProperty("java.runtime.name");
        if (property != null) {
            String lowerCase = property.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "android", false, 2, (Object) null)) {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(HorizonExecutors.LIZJ, HorizonExecutors.LIZLLL, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                return transmitThreadPoolExecutor;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJI().getDir("live_capture_audio", 0).getAbsolutePath());
        sb.append(File.separator);
        sb.append("origin_audio");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        try {
            File file = new File((String) ThreadBlockMonitor.LIZIZ.getValue());
            if (!file.exists()) {
                file.mkdirs();
            }
            return C1294300jg1.LJIIL(file, (int) AppContextManager.INSTANCE.getUpdateVersionCode(), 5242880L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ThreadBlockMonitor$mDiskLruCache$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Keva repo = Keva.getRepo("regular_preload_ab");
        long j = repo.getLong("version_code", -1L);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (j != appContextManager.getUpdateVersionCode()) {
            if (j != -1) {
                repo.clear();
            }
            repo.storeLong("version_code", appContextManager.getUpdateVersionCode());
        }
        return repo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        C0HMQ c0hmq = UAIDDelegate.LIZ;
        C0HMQ c0hmq2 = UAIDDelegate.LIZ;
        final C0HMO c0hmo = c0hmq2.LIZIZ;
        final C0HMO c0hmo2 = c0hmq2.LIZJ;
        final C0HMO c0hmo3 = c0hmq2.LIZLLL;
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ProfileManager.VERSION, new C0HMM(c0hmo) { // from class: X.0HMX
            @Override // X.C0HMM
            public final String LIZJ() {
                return ProfileManager.VERSION;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0hmo);
                Intrinsics.checkNotNullParameter(c0hmo, "config");
            }

            @Override // X.C0HMM
            public final C443940HMf LIZ(Context context, Network network) throws JSONException, InterruptedException {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appId", "300012449765");
                    jSONObject.put("version", "1.0");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(jCurrentTimeMillis);
                    String str = simpleDateFormat.format(calendar.getTime());
                    jSONObject.put("timestamp", str);
                    jSONObject.put("appkey", "90E4DEDAD9B1CB57EA1538871ED468A7");
                    jSONObject.put("businessType", "3");
                    String string = UUID.randomUUID().toString();
                    jSONObject.put("traceId", string);
                    jSONObject.put("msgId", string);
                    String strC = O.C("3000124497653", string, str, string, "1.090E4DEDAD9B1CB57EA1538871ED468A7");
                    byte[] bArr = C443890HMa.LIZ;
                    try {
                        strLIZIZ = C443890HMa.LIZIZ(MessageDigest.getInstance("MD5").digest(strC.getBytes("utf-8")));
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.EncryptUtils", "md", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        strLIZIZ = null;
                        jSONObject.put("sign", strLIZIZ);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        C443970HMi.LIZ(network, "https://msg.cmpassport.com/h5/getMobile", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new C0HMZ(context, countDownLatch) { // from class: X.0HMV
                            public final /* synthetic */ CountDownLatch LIZIZ;

                            @Override // X.C0HMZ
                            public final void onFailure() {
                                this.LIZIZ.countDown();
                                this.LIZ.LIZIZ.LIZIZ = "51128";
                                this.LIZIZ.countDown();
                            }

                            @Override // X.C0HMZ
                            public final void onResponse(String response) {
                                String string2;
                                String string3;
                                JSONObject jSONObject2;
                                Intrinsics.checkNotNullParameter(response, "response");
                                try {
                                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(new JSONObject(response), "body");
                                    string2 = JSONObjectProtectorUtils.getString(jSONObject2, MiPushCommandMessage.KEY_RESULT_CODE);
                                    Intrinsics.checkNotNullExpressionValue(string2, "responseBody.getString(\"resultCode\")");
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ChinaMobileUAIDFetcher$fetchNewToken$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                    string2 = "51128";
                                }
                                if (Intrinsics.areEqual("103000", string2)) {
                                    string2 = "01128";
                                    string3 = JSONObjectProtectorUtils.getString(jSONObject2, "token");
                                    Intrinsics.checkNotNullExpressionValue(string3, "responseBody.getString(\"token\")");
                                } else {
                                    string3 = "";
                                }
                                C443940HMf c443940HMf = this.LIZ.LIZIZ;
                                c443940HMf.LIZ = string3;
                                c443940HMf.LIZIZ = string2;
                                c443940HMf.LIZLLL = ProfileManager.VERSION;
                                c443940HMf.LIZJ = ProfileManager.VERSION;
                                c443940HMf.LJ = 0;
                                c443940HMf.LJI = System.currentTimeMillis();
                                this.LIZIZ.countDown();
                            }

                            {
                                this.LIZIZ = countDownLatch;
                            }
                        });
                        countDownLatch.await(5000L, TimeUnit.MICROSECONDS);
                        return this.LIZIZ;
                    } catch (NoSuchAlgorithmException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ut.EncryptUtils", "md", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                        strLIZIZ = null;
                        jSONObject.put("sign", strLIZIZ);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        CountDownLatch countDownLatch2 = new CountDownLatch(1);
                        C443970HMi.LIZ(network, "https://msg.cmpassport.com/h5/getMobile", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, new C0HMZ(context, countDownLatch2) { // from class: X.0HMV
                            public final /* synthetic */ CountDownLatch LIZIZ;

                            @Override // X.C0HMZ
                            public final void onFailure() {
                                this.LIZIZ.countDown();
                                this.LIZ.LIZIZ.LIZIZ = "51128";
                                this.LIZIZ.countDown();
                            }

                            @Override // X.C0HMZ
                            public final void onResponse(String response) {
                                String string2;
                                String string3;
                                JSONObject jSONObject2;
                                Intrinsics.checkNotNullParameter(response, "response");
                                try {
                                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(new JSONObject(response), "body");
                                    string2 = JSONObjectProtectorUtils.getString(jSONObject2, MiPushCommandMessage.KEY_RESULT_CODE);
                                    Intrinsics.checkNotNullExpressionValue(string2, "responseBody.getString(\"resultCode\")");
                                } catch (Exception e22) {
                                    CatcherTrace.reportThrowable(e22, "c.b.ad.com.uaid.identity.ChinaMobileUAIDFetcher$fetchNewToken$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                    string2 = "51128";
                                }
                                if (Intrinsics.areEqual("103000", string2)) {
                                    string2 = "01128";
                                    string3 = JSONObjectProtectorUtils.getString(jSONObject2, "token");
                                    Intrinsics.checkNotNullExpressionValue(string3, "responseBody.getString(\"token\")");
                                } else {
                                    string3 = "";
                                }
                                C443940HMf c443940HMf = this.LIZ.LIZIZ;
                                c443940HMf.LIZ = string3;
                                c443940HMf.LIZIZ = string2;
                                c443940HMf.LIZLLL = ProfileManager.VERSION;
                                c443940HMf.LIZJ = ProfileManager.VERSION;
                                c443940HMf.LJ = 0;
                                c443940HMf.LJI = System.currentTimeMillis();
                                this.LIZIZ.countDown();
                            }

                            {
                                this.LIZIZ = countDownLatch2;
                            }
                        });
                        countDownLatch2.await(5000L, TimeUnit.MICROSECONDS);
                        return this.LIZIZ;
                    }
                    jSONObject.put("sign", strLIZIZ);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ad.com.uaid.identity.ut.RequestBodyUtils", "packMobileBody", "org/json/JSONException", ProfileManager.VERSION);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                CountDownLatch countDownLatch22 = new CountDownLatch(1);
                C443970HMi.LIZ(network, "https://msg.cmpassport.com/h5/getMobile", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString22, new C0HMZ(context, countDownLatch22) { // from class: X.0HMV
                    public final /* synthetic */ CountDownLatch LIZIZ;

                    @Override // X.C0HMZ
                    public final void onFailure() {
                        this.LIZIZ.countDown();
                        this.LIZ.LIZIZ.LIZIZ = "51128";
                        this.LIZIZ.countDown();
                    }

                    @Override // X.C0HMZ
                    public final void onResponse(String response) {
                        String string2;
                        String string3;
                        JSONObject jSONObject2;
                        Intrinsics.checkNotNullParameter(response, "response");
                        try {
                            jSONObject2 = JSONObjectProtectorUtils.getJSONObject(new JSONObject(response), "body");
                            string2 = JSONObjectProtectorUtils.getString(jSONObject2, MiPushCommandMessage.KEY_RESULT_CODE);
                            Intrinsics.checkNotNullExpressionValue(string2, "responseBody.getString(\"resultCode\")");
                        } catch (Exception e22) {
                            CatcherTrace.reportThrowable(e22, "c.b.ad.com.uaid.identity.ChinaMobileUAIDFetcher$fetchNewToken$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            string2 = "51128";
                        }
                        if (Intrinsics.areEqual("103000", string2)) {
                            string2 = "01128";
                            string3 = JSONObjectProtectorUtils.getString(jSONObject2, "token");
                            Intrinsics.checkNotNullExpressionValue(string3, "responseBody.getString(\"token\")");
                        } else {
                            string3 = "";
                        }
                        C443940HMf c443940HMf = this.LIZ.LIZIZ;
                        c443940HMf.LIZ = string3;
                        c443940HMf.LIZIZ = string2;
                        c443940HMf.LIZLLL = ProfileManager.VERSION;
                        c443940HMf.LIZJ = ProfileManager.VERSION;
                        c443940HMf.LJ = 0;
                        c443940HMf.LJI = System.currentTimeMillis();
                        this.LIZIZ.countDown();
                    }

                    {
                        this.LIZIZ = countDownLatch22;
                    }
                });
                countDownLatch22.await(5000L, TimeUnit.MICROSECONDS);
                return this.LIZIZ;
            }
        }), TuplesKt.to("2", new C0HMM(c0hmo2) { // from class: X.0HMY
            @Override // X.C0HMM
            public final String LIZJ() {
                return "2";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0hmo2);
                Intrinsics.checkNotNullParameter(c0hmo2, "config");
            }

            @Override // X.C0HMM
            public final C443940HMf LIZ(Context context, Network network) throws JSONException, InterruptedException, NoSuchAlgorithmException {
                String strSubstring;
                String string;
                JSONObject jSONObject;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(context, "context");
                byte[] bArr = C443890HMa.LIZ;
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                    keyPairGenerator.initialize(1024, new SecureRandom());
                    strSubstring = Base64.encodeToString(keyPairGenerator.generateKeyPair().getPrivate().getEncoded(), 0).substring(0, 16);
                } catch (NoSuchAlgorithmException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.EncryptUtils", "produceRandomStr", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                    strSubstring = "";
                }
                StringBuilder sb = new StringBuilder("https://id6.me/gw/preuniq.do");
                sb.append("?");
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("appId", "9386206798");
                    jSONObject.put("clientType", "Android-30100");
                    jSONObject.put("format", "json");
                    jSONObject.put("version", "v1.5");
                    strLIZLLL = C443890HMa.LIZLLL(strSubstring.getBytes());
                    jSONObject.put("paramKey", strLIZLLL);
                    try {
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                try {
                    String strLIZ = C443890HMa.LIZ(strSubstring, true, ("timeStamp=" + System.currentTimeMillis()).getBytes());
                    jSONObject.put("paramStr", strLIZ);
                    String[] strArr = {"9386206798", "Android-30100", "json", strLIZLLL, strLIZ, "v1.5"};
                    StringBuilder sb2 = new StringBuilder();
                    int i = 0;
                    do {
                        sb2.append(strArr[i]);
                        i++;
                    } while (i < 6);
                    jSONObject.put("sign", C443890HMa.LIZJ(sb2.toString()));
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = JSONObjectProtectorUtils.getString(jSONObject, next);
                        sb.append(next);
                        sb.append("=");
                        sb.append(string2);
                        sb.append("&");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    string = sb.toString();
                } catch (Exception e4) {
                    e = e4;
                    CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.RequestBodyUtils", "packTelecom", "java/lang/Exception", ProfileManager.VERSION);
                    string = null;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    C443970HMi.LIZ(network, string, null, new C0HMZ(strSubstring, context, countDownLatch) { // from class: X.0HMW
                        public final /* synthetic */ String LIZIZ;
                        public final /* synthetic */ CountDownLatch LIZJ;

                        @Override // X.C0HMZ
                        public final void onFailure() {
                            this.LIZ.LIZIZ.LIZIZ = "51128";
                            this.LIZJ.countDown();
                        }

                        @Override // X.C0HMZ
                        public final void onResponse(String response) {
                            String strValueOf;
                            String string3;
                            JSONObject jSONObject2;
                            Intrinsics.checkNotNullParameter(response, "response");
                            try {
                                jSONObject2 = new JSONObject(response);
                                strValueOf = String.valueOf(JSONObjectProtectorUtils.getInt(jSONObject2, "result"));
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.b.ad.com.uaid.identity.ChinaTelecomUAIDFetcher$fetchNewToken$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                strValueOf = "51128";
                            }
                            if (Intrinsics.areEqual("0", strValueOf)) {
                                strValueOf = "01128";
                                String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "data");
                                byte[] bArr2 = C443890HMa.LIZ;
                                if (string4.length() % 2 != 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("0");
                                    sb3.append(string4);
                                    string4 = StringBuilderCache.release(sb3);
                                }
                                int length = string4.length() / 2;
                                byte[] bArr3 = new byte[length];
                                for (int i2 = 0; i2 < length; i2++) {
                                    int i3 = i2 * 2;
                                    bArr3[i2] = (byte) Integer.parseInt(string4.substring(i3, i3 + 2), 16);
                                }
                                string3 = JSONObjectProtectorUtils.getString(new JSONObject(C443890HMa.LIZ(this.LIZIZ, false, bArr3)), "accessCode");
                                Intrinsics.checkNotNullExpressionValue(string3, "data.getString(\"accessCode\")");
                            } else {
                                string3 = "";
                            }
                            C443940HMf c443940HMf = this.LIZ.LIZIZ;
                            c443940HMf.LIZ = string3;
                            c443940HMf.LIZIZ = strValueOf;
                            c443940HMf.LIZLLL = "2";
                            c443940HMf.LIZJ = "2";
                            c443940HMf.LJ = 0;
                            c443940HMf.LJI = System.currentTimeMillis();
                            this.LIZJ.countDown();
                        }

                        {
                            this.LIZJ = countDownLatch;
                        }
                    });
                    countDownLatch.await(5000L, TimeUnit.MICROSECONDS);
                    return this.LIZIZ;
                }
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                C443970HMi.LIZ(network, string, null, new C0HMZ(strSubstring, context, countDownLatch2) { // from class: X.0HMW
                    public final /* synthetic */ String LIZIZ;
                    public final /* synthetic */ CountDownLatch LIZJ;

                    @Override // X.C0HMZ
                    public final void onFailure() {
                        this.LIZ.LIZIZ.LIZIZ = "51128";
                        this.LIZJ.countDown();
                    }

                    @Override // X.C0HMZ
                    public final void onResponse(String response) {
                        String strValueOf;
                        String string3;
                        JSONObject jSONObject2;
                        Intrinsics.checkNotNullParameter(response, "response");
                        try {
                            jSONObject2 = new JSONObject(response);
                            strValueOf = String.valueOf(JSONObjectProtectorUtils.getInt(jSONObject2, "result"));
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.ad.com.uaid.identity.ChinaTelecomUAIDFetcher$fetchNewToken$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            strValueOf = "51128";
                        }
                        if (Intrinsics.areEqual("0", strValueOf)) {
                            strValueOf = "01128";
                            String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "data");
                            byte[] bArr2 = C443890HMa.LIZ;
                            if (string4.length() % 2 != 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("0");
                                sb3.append(string4);
                                string4 = StringBuilderCache.release(sb3);
                            }
                            int length = string4.length() / 2;
                            byte[] bArr3 = new byte[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                int i3 = i2 * 2;
                                bArr3[i2] = (byte) Integer.parseInt(string4.substring(i3, i3 + 2), 16);
                            }
                            string3 = JSONObjectProtectorUtils.getString(new JSONObject(C443890HMa.LIZ(this.LIZIZ, false, bArr3)), "accessCode");
                            Intrinsics.checkNotNullExpressionValue(string3, "data.getString(\"accessCode\")");
                        } else {
                            string3 = "";
                        }
                        C443940HMf c443940HMf = this.LIZ.LIZIZ;
                        c443940HMf.LIZ = string3;
                        c443940HMf.LIZIZ = strValueOf;
                        c443940HMf.LIZLLL = "2";
                        c443940HMf.LIZJ = "2";
                        c443940HMf.LJ = 0;
                        c443940HMf.LJI = System.currentTimeMillis();
                        this.LIZJ.countDown();
                    }

                    {
                        this.LIZJ = countDownLatch2;
                    }
                });
                countDownLatch2.await(5000L, TimeUnit.MICROSECONDS);
                return this.LIZIZ;
            }
        }), TuplesKt.to("3", new C0HMM(c0hmo3) { // from class: X.0HMg
            @Override // X.C0HMM
            public final String LIZJ() {
                return "3";
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x011c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.String LJFF() throws java.net.SocketException {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C443950HMg.LJFF():java.lang.String");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0hmo3);
                Intrinsics.checkNotNullParameter(c0hmo3, "config");
            }

            public final String LJ(Network network) throws IOException {
                JSONObject jSONObjectLJII = LJII(network, "https://nisportal.10010.com:9001/api?appid=1554778161154");
                if (jSONObjectLJII.has("code")) {
                    this.LIZIZ.LIZIZ = JSONObjectProtectorUtils.getString(jSONObjectLJII, "code");
                    return null;
                }
                if (jSONObjectLJII.has("authurl")) {
                    this.LIZIZ.LIZIZ = "81128";
                    return JSONObjectProtectorUtils.getString(jSONObjectLJII, "authurl");
                }
                this.LIZIZ.LIZIZ = "61128";
                return null;
            }

            @Override // X.C0HMM
            public final C443940HMf LIZ(Context context, Network network) {
                String strLJFF;
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    String strLJ = LJ(network);
                    if (strLJ != null && (strLJFF = LJFF()) != null) {
                        LJI(network, strLJ, strLJFF);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ChinaUnicomUAIDFetcher", "fetchNewToken", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZIZ.LIZIZ = e.getMessage();
                }
                return this.LIZIZ;
            }

            public static JSONObject LJII(Network network, String str) throws IOException {
                HttpURLConnection httpURLConnection;
                URL url = new URL(str);
                if (network == null) {
                    URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                    if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection != null) {
                        httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                    }
                } else {
                    URLConnection uRLConnectionOpenConnection = network.openConnection(url);
                    if (uRLConnectionOpenConnection != null) {
                        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                    }
                }
                InputStream inputStream = null;
                try {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDefaultUseCaches(false);
                        httpURLConnection.connect();
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                            byte[] bArr = new byte[2048];
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                                if (i <= 0) {
                                    JSONObject jSONObject = new JSONObject(sb.toString());
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                    httpURLConnection.disconnect();
                                    return jSONObject;
                                }
                                Charset charset = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                                sb.append(new String(bArr, 0, i, charset));
                            }
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            httpURLConnection.disconnect();
                            return jSONObject2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ChinaUnicomUAIDFetcher", "startGetRequest", "java/lang/Exception", ProfileManager.VERSION);
                        JSONObject jSONObject3 = new JSONObject();
                        if (0 != 0) {
                            inputStream.close();
                        }
                        httpURLConnection.disconnect();
                        return jSONObject3;
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            }

            public final void LJI(Network network, String str, String str2) throws IOException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("/api?appid=1554778161154&private_ip=");
                sb.append(str2);
                JSONObject jSONObjectLJII = LJII(network, StringBuilderCache.release(sb));
                if (jSONObjectLJII.has("err_code")) {
                    this.LIZIZ.LIZIZ = JSONObjectProtectorUtils.getString(jSONObjectLJII, "err_code");
                    return;
                }
                if (jSONObjectLJII.has("code") && jSONObjectLJII.has("province")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObjectLJII, "code");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObjectLJII, "province");
                    C443940HMf c443940HMf = this.LIZIZ;
                    c443940HMf.LIZ = string;
                    c443940HMf.LIZIZ = "01128";
                    c443940HMf.LIZLLL = "3";
                    c443940HMf.LIZJ = "3";
                    c443940HMf.LJ = 0;
                    c443940HMf.LJFF = string2;
                    c443940HMf.LJI = System.currentTimeMillis();
                }
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        XiaoyiDonationConfig.DonationConfig donationConfig = (XiaoyiDonationConfig.DonationConfig) ABManager.getInstance().getValueSafely(true, "xiaoyi_donation_config", 31744, XiaoyiDonationConfig.DonationConfig.class, XiaoyiDonationConfig.LIZ);
        if (donationConfig == null) {
            return new XiaoyiDonationConfig.DonationConfig(0, 9, 0, 9, 0);
        }
        return donationConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PermissionBootStorageServiceImpl.LJ.getClass();
        Lazy lazy = PermissionBootStorageServiceImpl.LIZIZ;
        KProperty[] kPropertyArr = PermissionBootStorageServiceImpl.LIZ;
        C2033907rC c2033907rC = (C2033907rC) C0HW1.LIZ(C2033907rC.class, ((C0HCM) lazy.getValue()).getString("permission_boot_push_strategy_history", ""));
        if (c2033907rC == null) {
            return new C2033907rC(new LinkedHashMap(), new LinkedHashMap());
        }
        return c2033907rC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        long jLongValue;
        if (FakeIconStatusSore.LIZIZ() >= 1) {
            jLongValue = ((Number) FakeIconExperimentV2.LJ.getValue()).longValue();
        } else {
            jLongValue = ((Number) FakeIconExperimentV2.LIZLLL.getValue()).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628519a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Lego lego = Lego.INSTANCE;
        if (lego.isColdBoot()) {
            Lego.TaskTransaction taskTransaction = lego.taskTransaction();
            taskTransaction.addTask((LegoTask) new HomeToastTask());
            taskTransaction.commit();
        } else {
            Worker.postMain(new Runnable() { // from class: X.0I4I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lego.TaskTransaction taskTransaction2 = Lego.INSTANCE.taskTransaction();
                    taskTransaction2.addTask((LegoTask) new HomeToastTask());
                    taskTransaction2.commit();
                }
            }, 1500);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linkedHashMap.put("version_code", String.valueOf(appContextManager.getVersionCode()));
        linkedHashMap.put("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("device_platform", "android");
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$234(kotlin.jvm.internal.AFLambdaS306S0000000_10 r1) {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.ugc.aweme.lego.utils.ProcessUtils.isMainProcess(r0)
            if (r0 == 0) goto L27
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L27
            java.lang.Class<com.ss.android.ugc.aweme.launcher.ILauncherService> r0 = com.ss.android.ugc.aweme.launcher.ILauncherService.class
            r1 = 0
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r1)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.launcher.ILauncherService r0 = (com.ss.android.ugc.aweme.launcher.ILauncherService) r0
        L21:
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L28
        L27:
            r1 = 1
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L2d:
            com.ss.android.ugc.aweme.launcher.LauncherServiceImpl r0 = com.ss.android.ugc.aweme.launcher.LauncherServiceImpl.LIZJ()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$234(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        ArrayList<String> arrayList = OpaqueData.LIZ;
        ArrayList arrayList2 = new ArrayList(BalanceExecutionNormalLow.ID);
        System.currentTimeMillis();
        Iterator<String> it = OpaqueData.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList2.add(Base64.decode(next, 0));
        }
        System.currentTimeMillis();
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) WaterMaskLayerKt.LIZ.getValue());
        sb.append("mask");
        sb.append(File.separatorChar);
        String strRelease = StringBuilderCache.release(sb);
        FileUtils.LJII(strRelease, false);
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new TransmitThreadPoolExecutor(((Number) PackThreadPool.LIZLLL.getValue()).intValue(), ((Number) PackThreadPool.LJ.getValue()).intValue(), PackThreadPool.LIZ().LIZ(), TimeUnit.SECONDS, new LinkedBlockingQueue(((Number) PackThreadPool.LJFF.getValue()).intValue()), new ThreadFactory() { // from class: X.0H8B
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("userpack-dispatcher-thread-");
                sb.append(transmitThread.getId());
                ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                transmitThread.setDaemon(true);
                return transmitThread;
            }
        }, new ThreadPoolExecutor.CallerRunsPolicy());
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return NewThreadPoolHelper.INSTANCE.newThreadPool(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ExemptThreadFactory("resource_thread_pool", false, false), new ThreadPoolExecutor.AbortPolicy());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.AFLambdaS306S0000000_10 r6) {
        /*
            java.lang.String r1 = android.os.Build.DISPLAY
            r3 = 0
            if (r1 == 0) goto L1b
            int r0 = r1.length()
            if (r0 == 0) goto L1b
            java.lang.String r0 = "DISPLAY"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "Flyme"
            r5 = 6
            r6 = 0
            r4 = r3
            int r0 = kotlin.text.StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6)
            if (r0 >= 0) goto L2f
        L1b:
            java.lang.String r0 = android.os.Build.USER
            if (r0 == 0) goto L30
            int r0 = r0.length()
            if (r0 == 0) goto L30
            java.lang.String r1 = android.os.Build.USER
            java.lang.String r0 = "flyme"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L30
        L2f:
            r3 = 1
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$4(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        return new TransmitThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors() * 2, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$65(kotlin.jvm.internal.AFLambdaS306S0000000_10 r6) {
        /*
            java.lang.String r1 = android.os.Build.DISPLAY
            r3 = 0
            if (r1 == 0) goto L1b
            int r0 = r1.length()
            if (r0 == 0) goto L1b
            java.lang.String r0 = "DISPLAY"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "Flyme"
            r5 = 6
            r6 = 0
            r4 = r3
            int r0 = kotlin.text.StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6)
            if (r0 >= 0) goto L2f
        L1b:
            java.lang.String r0 = android.os.Build.USER
            if (r0 == 0) goto L30
            int r0 = r0.length()
            if (r0 == 0) goto L30
            java.lang.String r1 = android.os.Build.USER
            java.lang.String r0 = "flyme"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L30
        L2f:
            r3 = 1
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$65(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        TransmitHandler transmitHandler = FluentExecutors.LIZ;
        String property = System.getProperty("java.runtime.name");
        if (property != null) {
            String lowerCase = property.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "android", false, 2, (Object) null)) {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(FluentExecutors.LIZJ, FluentExecutors.LIZLLL, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                return transmitThreadPoolExecutor;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$74(kotlin.jvm.internal.AFLambdaS306S0000000_10 r2) {
        /*
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isOnePlusLOLLIPOP()
            if (r0 != 0) goto L31
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils.LIZ
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils.LIZ
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toUpperCase(r1)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "ONEPLUS"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
            r0 = 0
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L31:
            r0 = 1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$74(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        boolean z;
        SharedPreferences sharedPreferences;
        try {
            Context context = C0WE2.LIZIZ;
            if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "apm_sg", 0)) != null) {
                z = sharedPreferences.getBoolean("fresh_install", true);
                if (z) {
                    sharedPreferences.edit().putBoolean("fresh_install", false).apply();
                }
            } else {
                z = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.ut.ap.AppUtils$isFreshInstall$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String path;
        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
            path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getPath();
            Intrinsics.checkNotNull(path);
        } else {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(AppContextManager.INSTANCE.getApplicationContext());
            Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
            Intrinsics.checkNotNull(path);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(File.separator);
        sb.append("ThreadBlockMonitor");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object objTryPreloadClasses;
        try {
            if (!SnapBoost.hasInited()) {
                SnapBoost.init(AppContextManager.INSTANCE.getApplicationContext(), false);
            }
            ClassList classListFindClassList = SnapBoost.findClassList("snapboost_mall.txt");
            Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
            if (((Boolean) MallClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
                C0I2R.LIZIZ(classListFindClassList);
                objTryPreloadClasses = Unit.INSTANCE;
            } else {
                objTryPreloadClasses = classListFindClassList.tryPreloadClasses();
            }
            kotlin.Result.m1866constructorimpl(objTryPreloadClasses);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.MallPreloadClassKt$preloadMallClass$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        Logger.LIZ.getClass();
        Object value = Logger.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        sb.append(((IDexImageConfig) value).outputPath());
        String str = File.separator;
        sb.append(str);
        sb.append("deximage");
        sb.append(str);
        sb.append("log");
        sb.append(str);
        sb.append(System.currentTimeMillis());
        sb.append(".txt");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$207(kotlin.jvm.internal.AFLambdaS306S0000000_10 r6) {
        /*
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isEmui()
            r6 = 1
            r5 = 26
            if (r0 == 0) goto Ld
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 >= r5) goto L41
        Ld:
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isOppo()
            if (r0 == 0) goto L19
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 >= r0) goto L41
        L19:
            X.0H0y r0 = com.ss.android.ugc.aweme.feed.fakeicon.AppWidgetGuideHelper.LIZ
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r4 = 0
            if (r2 == 0) goto L46
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = r2.toUpperCase(r1)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2 = 0
            java.lang.String r1 = "HONOR"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r4, r0, r2)
            if (r0 == 0) goto L46
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L46
        L41:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L46:
            r6 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$207(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object objCreateFailure;
        if (C179600fn.LIZ) {
            try {
                if (!SnapBoost.hasInited()) {
                    SnapBoost.init(AppContextManager.INSTANCE.getApplicationContext(), false);
                }
                objCreateFailure = SnapBoost.findClassList("snapboost_ecom_search.txt").tryPreloadClasses();
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.pe.EcomSearchSnapBoost$preloadEcomSearchClass$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("zyh", "exception when snapboost ecom search", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        AppInstalledTime.INSTANCE.getClass();
        try {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, applicationContext.getPackageName(), 0)) != null) {
                return Long.valueOf(System.currentTimeMillis() - AppInstalledTime.LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo));
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.uti.app83", "gapkins3du", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$61(kotlin.jvm.internal.AFLambdaS306S0000000_10 r5) {
        /*
            r5 = 0
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C1560200qat.LIZ     // Catch: java.lang.Throwable -> L52
            android.content.Context r1 = X.C1560200qat.LIZIZ()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L14
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L52
        Lf:
            boolean r0 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Throwable -> L52
            if (r0 != 0) goto L17
            goto L16
        L14:
            r1 = r5
            goto Lf
        L16:
            r1 = r5
        L17:
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L46
            java.util.List r1 = LIZ$1(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = "am.runningAppProcesses"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L52
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Throwable -> L52
        L28:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L44
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L52
            r0 = r2
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0     // Catch: java.lang.Throwable -> L52
            int r1 = r0.pid     // Catch: java.lang.Throwable -> L52
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L52
            if (r1 != r0) goto L3e
            goto L40
        L3e:
            r0 = 0
            goto L41
        L40:
            r0 = 1
        L41:
            if (r0 == 0) goto L28
            goto L48
        L44:
            r2 = r5
            goto L48
        L46:
            r1 = r5
            goto L4e
        L48:
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L46
            java.lang.String r1 = r2.processName     // Catch: java.lang.Throwable -> L52
        L4e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L52
            goto L65
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.b.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$4"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L65:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L6c
            r5 = r1
        L6c:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$61(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) throws Exception {
        Signature signature = Signature.getInstance("SHA256withRSA");
        Lazy lazy = SecureHelper.LIZ;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxXwlWBhQDAVSD6SPuXfUyPqS9TVsQSM8UIjhD7aQQVdaPl354z4I535uIrG4wO5qOYDH0i8a0vcg1r2li2rOFVmoGhZR+m8XkUsi0Y/4Wmfzp1sdht0xBGUlFU1eImHzWkZ0AoYg7i2VrAZbnbleLqbJ4dC6HxYOlGXyJbA86pr8kuyvvq8KITCSHnYH+HWNVe4EnfBB6V3r270/D5wIuyFBANMMKOceHoPd26ItchDWNAF8zAVPFGra5b03PkCXNnECLav7aMkvgtr8NM4SakcHpt6AaA2JqMXDtMrEZqauSXgqgaDftHQv9K7LODJ+R6F/W7+/4U5uDxG2C8VnYwIDAQAB", 0)));
            Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
            signature.initVerify(publicKeyGeneratePublic);
            return signature;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.background_js.h.SecureHelper", "lopub1k", "java/lang/NullPointerException", ProfileManager.VERSION);
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.background_js.h.SecureHelper", "lopub1k", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hu.background_js.h.SecureHelper", "lopub1k", "java/security/spec/InvalidKeySpecException", ProfileManager.VERSION);
            throw new Exception("公钥非法");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        LruCache<Integer, C403530FlE> lruCache = IoMonitor.LIZ;
        if (!C446090HUm.LIZ) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.io.Libcore");
                Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("os");
                final Object obj = field.get(null);
                field.set(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.io.Os")}, new InvocationHandler(obj) { // from class: X.0HUk
                    public final Object a;

                    {
                        this.a = obj;
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                        String name = method.getName();
                        if (!TextUtils.isEmpty(name) && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            name.getClass();
                            if (!name.equals("open")) {
                                if (name.equals("close")) {
                                    try {
                                        LruCache<Integer, C403530FlE> lruCache2 = IoMonitor.LIZ;
                                        IoMonitor.LIZ((FileDescriptor) objArr[0]);
                                        return method.invoke(this.a, objArr);
                                    } catch (InvocationTargetException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.osproxy.OsInvocationHandler", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                            } else {
                                try {
                                    Object objInvoke = method.invoke(this.a, objArr);
                                    if (objInvoke instanceof FileDescriptor) {
                                        LruCache<Integer, C403530FlE> lruCache3 = IoMonitor.LIZ;
                                        IoMonitor.LIZIZ((FileDescriptor) objInvoke, (String) objArr[0]);
                                    }
                                    return objInvoke;
                                } catch (InvocationTargetException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.lib.perfcollector.osproxy.OsInvocationHandler", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                        }
                        try {
                            return method.invoke(this.a, objArr);
                        } catch (InvocationTargetException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.lib.perfcollector.osproxy.OsInvocationHandler", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            throw e3.getCause();
                        }
                    }
                }));
                C446090HUm.LIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.perfcollector.osproxy.OsHook", "hookOsInterface", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LruCache<Integer, C403530FlE> lruCache2 = IoMonitor.LIZ;
        ScalpelIoPerfCollector.LIZIZ.getClass();
        Object listener = ScalpelIoPerfCollector.LJ.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC446080HUl> copyOnWriteArrayList = IoMonitor.LIZIZ;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        Lazy lazy = ScalpelPerfConfigManager.LIZ;
        ScalpelPerfConfigManager.LIZ((C1274800jAZ) ScalpelIoPerfCollector.LJFF.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        String string;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(DeviceUtils.LIZIZ, "apm_sg", 0);
        if (sharedPreferences != null) {
            string = sharedPreferences.getString("app_version2", "");
        } else {
            string = null;
        }
        AppUtils.LJII.getClass();
        if ((!Intrinsics.areEqual(string, AppUtils.LIZ())) && sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("app_version2", AppUtils.LIZ())) != null) {
            editorPutString.apply();
        }
        return Boolean.valueOf(!Intrinsics.areEqual(string, AppUtils.LIZ()));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.AFLambdaS306S0000000_10 r10) {
        /*
            com.bytedance.oscar.common.utils.app.AppUtils r0 = com.bytedance.oscar.common.utils.app.AppUtils.LJII
            r0.getClass()
            android.content.pm.PackageInfo r6 = com.bytedance.oscar.common.utils.app.AppUtils.LIZIZ()
            if (r6 == 0) goto L72
            r2 = 101325(0x18bcd, float:1.41987E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6f
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6f
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "J"
            r9.<init>(r1, r0)
            r0 = 783295923(0x2eb025b3, float:8.01025E-11)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101325(0x18bcd, float:1.41987E-40)
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "firstInstallTime"
            java.lang.String r8 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L60
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "firstInstallTime"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L5b:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L60:
            long r0 = r6.firstInstallTime
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "firstInstallTime"
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L5b
        L6f:
            long r0 = r6.firstInstallTime
            goto L5b
        L72:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$90(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$92(kotlin.jvm.internal.AFLambdaS306S0000000_10 r10) {
        /*
            com.bytedance.oscar.common.utils.app.AppUtils r0 = com.bytedance.oscar.common.utils.app.AppUtils.LJII
            r0.getClass()
            android.content.pm.PackageInfo r6 = com.bytedance.oscar.common.utils.app.AppUtils.LIZIZ()
            if (r6 == 0) goto L72
            r2 = 101326(0x18bce, float:1.41988E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6f
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6f
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "J"
            r9.<init>(r1, r0)
            r0 = -709856729(0xffffffffd5b07227, float:-2.42505409E13)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101326(0x18bce, float:1.41988E-40)
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "lastUpdateTime"
            java.lang.String r8 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L60
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "lastUpdateTime"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L5b:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L60:
            long r0 = r6.lastUpdateTime
            java.lang.String r4 = "android/content/pm/PackageInfo"
            java.lang.String r5 = "lastUpdateTime"
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L5b
        L6f:
            long r0 = r6.lastUpdateTime
            goto L5b
        L72:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS306S0000000_10.invoke$92(kotlin.jvm.internal.AFLambdaS306S0000000_10):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        MonitorAbility monitorAbility = MonitorAbility.a;
        C463110Hz8 c463110Hz8 = C463110Hz8.LIZ;
        monitorAbility.add(jSONObject, "host_aid", String.valueOf(C463110Hz8.LIZ().LIZ));
        monitorAbility.add(jSONObject, "channel", C463110Hz8.LIZ().LIZ());
        monitorAbility.add(jSONObject, Constants.EXTRA_KEY_APP_VERSION, C463110Hz8.LIZ().LIZLLL());
        monitorAbility.add(jSONObject, "update_version_code", Intrinsics.stringPlus(" ", Integer.valueOf(C463110Hz8.LIZ().LIZIZ())));
        monitorAbility.add(jSONObject, Constants.PACKAGE_NAME, C463110Hz8.LIZIZ().getPackageName());
        if (C463110Hz8.LIZJ == null) {
            c463110Hz8.LJI();
            C463140HzB c463140HzB = C463110Hz8.LJ;
            if (c463140HzB != null) {
                C463110Hz8.LIZJ = c463140HzB;
            }
        }
        C463140HzB c463140HzB2 = C463110Hz8.LIZJ;
        if (c463140HzB2 == null || (str = c463140HzB2.LIZ) == null) {
            str = "";
        }
        monitorAbility.add(jSONObject, "device_id", str);
        monitorAbility.add(jSONObject, "sdk_version", "0.3.4-alpha.39");
        SDKMonitorUtils.setDefaultReportUrl("507780", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect/"));
        SDKMonitorUtils.setConfigUrl("507780", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
        SDKMonitorUtils.initMonitor(C463110Hz8.LIZIZ(), "507780", jSONObject, new C463130HzA());
        return SDKMonitorUtils.getInstance("507780");
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object obj;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
        for (Map.Entry entry : ((Map) SysSuggestionChannelManagerServiceImpl.LIZIZ.getValue()).entrySet()) {
            String simpleName = entry.getClass().getSimpleName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(entry.getKey());
            sb.append(" -> ");
            sb.append((Object) simpleName);
            C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", StringBuilderCache.release(sb));
            C0I0C c0i0c = (C0I0C) entry.getValue();
            synchronized (c0i0c) {
                obj = c0i0c.LIZIZ;
                if (obj == null) {
                    try {
                        c0i0c.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(c0i0c.LIZ).getDeclaredField("INSTANCE").get(null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.h.KtxObjectInitializer", "gob", "java/lang/Throwable", ProfileManager.VERSION);
                        C463080Hz5.LIZJ("KtxObjectInitializer", "Error when init " + c0i0c.LIZ + ' ', th);
                    }
                    obj = c0i0c.LIZIZ;
                }
            }
            C0I03 c0i03 = (C0I03) obj;
            if (c0i03 != null && c0i03.isAvailable()) {
                linkedHashSet.add(c0i03);
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        Object objCreateFailure;
        AppWidgetMappingsUtil appWidgetMappingsUtil = AppWidgetMappingsUtil.LIZ;
        if (!C468340IIb.LIZIZ) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.AppWidgetMappingsManager").newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type java.lang.Object");
                if (objNewInstance instanceof InterfaceC468350IIc) {
                    synchronized (C468340IIb.LIZJ) {
                        ((InterfaceC468350IIc) objNewInstance).initAppWidgetProviderMappings(C468340IIb.LIZ);
                    }
                }
                C468340IIb.LIZIZ = true;
                objCreateFailure = Unit.INSTANCE;
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com102.app78", "inmap2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.log(6, "AppWidgetMappings", O.C("init: error while initMappings : ", thM1869exceptionOrNullimpl.getMessage()));
            }
        }
        Map<String, String> map = C468340IIb.LIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        for (Map.Entry entry : mutableMap.entrySet()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                String str = (String) entry.getKey();
                int iHashCode = str.hashCode();
                if (iHashCode != -1597097873) {
                    if (iHashCode != -1289481800) {
                        if (iHashCode == -45443500 && str.equals("SEARCH_WORDS_WITH_TOOLS_WIDGET")) {
                            mutableMap.put(entry.getKey(), "com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider");
                        }
                    } else if (str.equals("SEARCH_WORD_WITH_TOOLS_WIDGET_V2")) {
                        mutableMap.put(entry.getKey(), "com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider2");
                    }
                } else if (str.equals("SEARCH_WORD_WITH_HOTSPOT_WIDGET")) {
                    mutableMap.put(entry.getKey(), "com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithHotspotProvider");
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        return mutableMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        int i = IndependentCameraRecordSnapBoost.LIZ;
        int iLIZ = IndependentCameraRecordSnapBoost.LIZ(8, 16, 131072, 32);
        if (iLIZ <= -2) {
            PortraitCenterService.LJIIJ.getClass();
            int portraitAsInt = C19929112rW.LIZ().getPortraitAsInt("shoot_label_v2", -1);
            if (portraitAsInt != 2) {
                if (portraitAsInt != 3) {
                    iLIZ = IndependentCameraRecordSnapBoost.LIZ(1024, 2048, 1048576, null);
                } else {
                    iLIZ = IndependentCameraRecordSnapBoost.LIZ(64, 128, 262144, null);
                }
            } else {
                iLIZ = IndependentCameraRecordSnapBoost.LIZ(256, 512, 524288, null);
            }
            if (IndependentCameraRecordSnapBoost.LIZIZ(16384) && C19929112rW.LIZ().getPortraitAsInt("shoot_urg_label", -1) == 3) {
                iLIZ = Math.max(iLIZ, IndependentCameraRecordSnapBoost.LIZ(32768, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP, null, null));
            }
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS306S0000000_10 aFLambdaS306S0000000_10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("third_link_out", CollectionsKt__CollectionsKt.arrayListOf("https://render.alipay.com/p/s/i/?scheme=alipays%3A%2F%2Fplatformapi%2Fstartapp%3FappId%3D68687805%26sceneCode%3DKF_HZHD%26chInfo%3Dch_douyin%26pikshemo%3DYES%26subSceneCode%3Ddouyinjisuban_membertask_0531%26url%3Dhttps%253A%252F%252Frender.alipay.com%252Fp%252Fyuyan%252F180020380000000023%252Fpoint-sign-in.html%2526sceneCode%253DKF_HZHD%2526chInfo%253Dch_douyin%2526pikshemo%253DYES%2526subSceneCode%253Ddouyinjisuban_membertask_0531%26chInfo%3Dch_douyinjisuban", "https://market.m.taobao.com/app/tb-zhibo-app/callapp-mid-center/home.html?bizCode=douyinjisuban&fromSource=71&noMark=true", "https://activity.baidu.com/mbox/4a84a19867/matrixInvokePage", "https://map.baidu.com/zt/magicCube/46ba9f2a/magic/share/index.html?down=iphone&fr=douyin"));
        linkedHashMap.put("global_white_scheme_list", CollectionsKt__CollectionsKt.arrayListOf("aweme"));
        linkedHashMap.put("global_white_action_list", CollectionsKt__CollectionsKt.arrayListOf("android.intent.action.DIAL", "android.intent.action.CALL", "android.intent.action.SENDTO", "android.content.pm.action.REQUEST_PERMISSIONS", "android.service.wallpaper.CHANGE_LIVE_WALLPAPER", "android.settings.APP_NOTIFICATION_SETTINGS", "android.settings.APPLICATION_DETAILS_SETTINGS", "android.settings.APPLICATION_SETTINGS", "android.settings.WIFI_SETTINGS", "android.settings.SETTINGS", "android.settings.LOCATION_SOURCE_SETTINGS", "com.meizu.safe.security.SHOW_APPSEC", "android.intent.action.GET_CONTENT", "android.intent.action.CHOOSER", "android.media.action.IMAGE_CAPTURE", "android.media.action.VIDEO_CAPTURE", "android.provider.MediaStore.RECORD_SOUND", "android.intent.action.PICK", "android.intent.action.PROCESS_TEXT", "com.android.camera.action.CROP", "android.content.pm.extra.REQUEST_PERMISSIONS_NAMES", "android.intent.action.SEND", "android.intent.action.CREATE_DOCUMENT", "android.intent.action.WEB_SEARCH", "android.settings.INTERNAL_STORAGE_SETTINGS", "android.settings.ALL_APPS_NOTIFICATION_SETTINGS", "android.intent.action.VOICE_COMMAND", "android.intent.action.CALL_BUTTON", "android.media.action.STILL_IMAGE_CAMERA", "android.intent.action.SEARCH", "android.settings.action.MANAGE_OVERLAY_PERMISSION", "miui.intent.action.APP_PERM_EDITOR", "android.settings.MANAGE_UNKNOWN_APP_SOURCES", "android.settings.action.APP_USAGE_SETTINGS", "android.settings.ZEN_MODE_PRIORITY_SETTINGS", "android.settings.ACCESSIBILITY_SETTINGS", "ACTION_MANAGE_OVERLAY_PERMISSION", "android.intent.action.OPEN_DOCUMENT"));
        linkedHashMap.put("seclink_third_out", CollectionsKt__CollectionsKt.arrayListOf("h5.m.taobao.com", "mobile.yangkeduo.com", "login.m.taobao.com", "item.m.jd.com", "login.feishu.cn"));
        linkedHashMap.put("global_white_category_list", CollectionsKt__CollectionsKt.arrayListOf("android.intent.category.HOME"));
        linkedHashMap.put("reconfirm_out", CollectionsKt__CollectionsKt.arrayListOf("z-qishui.douyin.com", "haohuo.jinritemai.com", "m.retouchpics.com", "lv.ulikecam.com", "aweme.snssdk.com", "login.feishu.cn", "applink.feishu.cn", "reading.snssdk.com", "accounts.feishu.cn", "effectlink.douyin.com", "article.zlink.toutiao.com", "z.editorjianying.com", "pf.baohuaxia.com", "z.toutiao.com", "z.pipix.com", "bytedance.larkoffice.com", "z.ixigua.com", "l.douyin.com", "inf.baohuaxia.com", "ep.zlink.toutiao.com", "www.xingtu.cn", "m.ulikecam.com", "novelfm.zlink.toutiao.com", "www.iesdouyin.com", "tp-pay.snssdk.com", "www.retouchpics.com", "m.dcdapp.com", "cashier.douyinpay.com", "z.ulikecam.com"));
        linkedHashMap.put("search_page_id_out_regex", CollectionsKt__CollectionsKt.arrayListOf("^https:\\/\\/h5\\.wenxingonline\\.com.*", "^https:\\/\\/m\\.zhangle\\.com.*", "^https:\\/\\/zlnewreportprod\\.chinatai\\.com\\.cn.*", "^https:\\/\\/bytedance\\.htfc\\.com.*", "^https:\\/\\/wxaurl\\.cn\\/XtXCM7gqUMn.*"));
        linkedHashMap.put("global_white_pkg_list", CollectionsKt__CollectionsKt.arrayListOf("com.huawei.systemmanager", "com.bairenkeji.icaller", "com.coloros.safecenter", "com.yulong.android.security", "com.miui.securitycenter", "com.android.settings", "android", "com.bbk.launcher2", "com.android.contacts", "com.android.permissioncontroller", "com.android.dialer", "com.android.systemui", "com.miui.notification", "com.huawei.android.launcher", "com.android.launcher", "com.hihonor.android.launcher", "com.miui.home", "com.oppo.launcher", "com.sec.android.app.launcher", "com.meizu.flyme.launcher", "net.oneplus.launcher", "com.android.launcher3", "com.vivo.simplelauncher", "com.zte.mifavor.launcher", "com.motorola.launcher3", "com.smartisanos.launcher", "cn.nubia.launcher", "com.zui.launcher", "com.qiku.android.launcher3", "com.freeme.launcher", "com.coloros.filemanager", "com.android.filemanager", "com.android.managedprovisioning", "com.smartisanos.textboom", "com.huawei.android.internal.app", "com.zui.safecenter", "com.hihonor.android.internal.app", "com.vivo.permissionmanager"));
        linkedHashMap.put("global_white_host_list", CollectionsKt__CollectionsKt.arrayListOf("https://v.douyin.com"));
        linkedHashMap.put("global_white_path_list", new ArrayList());
        linkedHashMap.put("global_white_url_list", new ArrayList());
        return linkedHashMap;
    }
}
