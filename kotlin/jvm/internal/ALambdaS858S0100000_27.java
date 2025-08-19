package kotlin.jvm.internal;

import O.O;
import X.AbstractC1242960iLD;
import X.C025Z;
import X.C02G4;
import X.C02UT;
import X.C0ITO;
import X.C0M4G;
import X.C1137320fap;
import X.C1139350fe6;
import X.C1232540i4P;
import X.C1233010i5A;
import X.C1233800i6R;
import X.C1235250i8m;
import X.C1235330i8u;
import X.C1235360i8x;
import X.C1235460i97;
import X.C1235490i9A;
import X.C1235590i9K;
import X.C1235610i9M;
import X.C1235810i9g;
import X.C1235940i9t;
import X.C1235960i9v;
import X.C1236200iAJ;
import X.C1236380iAb;
import X.C1236410iAe;
import X.C1236480iAl;
import X.C1236490iAm;
import X.C1236510iAo;
import X.C1236620iAz;
import X.C1236710iB8;
import X.C1236740iBB;
import X.C1236790iBG;
import X.C1239980iGP;
import X.C1241080iIB;
import X.C1241140iIH;
import X.C1241250iIS;
import X.C1242220iK1;
import X.C1242340iKD;
import X.C1242350iKE;
import X.C1243040iLL;
import X.C1243090iLQ;
import X.C1243150iLW;
import X.C1243200iLb;
import X.C1243270iLi;
import X.C1243490iM4;
import X.C1243720iMR;
import X.C1244600iNr;
import X.C1244610iNs;
import X.C1244620iNt;
import X.C1244690iO0;
import X.C1244700iO1;
import X.C1244730iO4;
import X.C1244740iO5;
import X.C1246450iQq;
import X.C1249000iUx;
import X.C1249040iV1;
import X.C1249110iV8;
import X.C1249250iVM;
import X.C1249500iVl;
import X.C1250030iWc;
import X.C1252670ias;
import X.C1252790ib4;
import X.C1253790icg;
import X.C1254210idM;
import X.C1255920ig7;
import X.C1261800ipb;
import X.C1262920irP;
import X.C1263060ird;
import X.C1269340j1l;
import X.C1272790j7K;
import X.C1273100j7p;
import X.C1273200j7z;
import X.C1274580jAD;
import X.C1274730jAS;
import X.C1274920jAl;
import X.C1275060jAz;
import X.C1277010jE8;
import X.C1279650jIO;
import X.C1281350jL8;
import X.C1289060jXZ;
import X.C1294520jgN;
import X.C1295790jiQ;
import X.C1295820jiT;
import X.C1305840jyd;
import X.C1310090k5U;
import X.C1880990ywI;
import X.C1FEY;
import X.C202392141b;
import X.C23556094t;
import X.C385001Uv;
import X.C467920IGl;
import X.C513801sb;
import X.C5767026o;
import X.C714702ju;
import X.C722102l6;
import X.C722402l9;
import X.C818850VxY;
import X.C833820Wgb;
import X.C963260b45;
import X.C972820bJV;
import X.C997103oM;
import X.InterfaceC1235320i8t;
import X.InterfaceC1236520iAp;
import X.InterfaceC1237000iBb;
import X.InterfaceC1237080iBj;
import X.InterfaceC1240020iGT;
import X.InterfaceC1240400iH5;
import X.InterfaceC1242780iKv;
import X.InterfaceC1242990iLG;
import X.InterfaceC1252720iax;
import X.InterfaceC1273250j84;
import X.InterfaceC1273300j89;
import X.InterfaceC1273880j95;
import X.InterfaceC1274550jAA;
import X.InterfaceC1274990jAs;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1659530tB6;
import X.InterfaceC832770Weu;
import X.RunnableC1256820ihZ;
import X.RunnableC1269400j1r;
import Y.ACallableS221S0000000_27;
import Y.AComparatorS80S0000000_27;
import Y.AConsumerS114S0100000_27;
import Y.AConsumerS185S0000000_27;
import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.camera2.CameraDevice;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.profit.lottery.LotteryIconModel;
import com.bytedance.android.live.profit.redpacket.RedPacketViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin;
import com.bytedance.api_control.event.ExceptionReporter$reportBPEAInvokeException$1;
import com.bytedance.api_control.event.ExceptionReporter$reportMonitorInvokeException$1;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.frameworks.baselib.netx.cache.disk.DiskCache;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.android.rifle.initializer.IRifleConfig;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.service.schema.IParam;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdANRDetectOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashMetaInfoCache;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdANRServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryActivityLifecycleCallback;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashPredictServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.dito.request.ChunkData;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.keva.Keva;
import com.bytedance.libcore.business.network.IBusinessDataReportApi;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.network.IExploreApi;
import com.bytedance.libcore.network.IPerfDataReportApi;
import com.bytedance.libcore.perfcollector.ScalpelBlockGcCollector;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.scalpel.bigjank.IBigJankApi;
import com.bytedance.scalpel.bigjank.IHighFreqRefreshApi;
import com.bytedance.scalpel.bigjson.network.IJsonApi;
import com.bytedance.scalpel.highfever.IHighFeverApi;
import com.bytedance.scalpel.protos.GCRecord;
import com.bytedance.scalpel.protos.JsonInfo;
import com.bytedance.scalpel.protos.JsonParseMsg;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.protos.TimeStampRange;
import com.bytedance.scalpel.simplelaunch.LaunchPerfCollector;
import com.bytedance.scalpel.slowlaunch.ISlowLaunchApi;
import com.bytedance.scalpel.slowlaunch.LightSlowLaunch;
import com.bytedance.scalpel.slowlaunch.SlowLaunchModel;
import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.bytedance.scalpel.slowlaunch.WeightSlowLaunch;
import com.bytedance.squirtle.security.jump.JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1;
import com.bytedance.squirtle.security.jump.consumer.ConsumeManager;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.logbook.SetConfigQuery;
import com.bytedance.squirtle.security.network.config.FilterRule;
import com.bytedance.squirtle.security.node.RouteSceneDetector$detectRoute$1;
import com.bytedance.squirtle.security.route.impl.RulerEngineExecute;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.SFWModuleName;
import com.bytedance.sweep.tools.collector.BaseRaphaelCollector;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.timon.bpea.impl.monitor.PerfReport;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.timon.clipboard.suite.report.ReportHelper;
import com.bytedance.timon.douyin.location.LocationCacheSystem;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.foundation.interfaces.IStore;
import com.bytedance.timon.log.TMLogCollector;
import com.bytedance.timon.log.TMLogCollector$logApiCall$2;
import com.bytedance.timon.log.TMLogCollectorWrapper;
import com.bytedance.timon.log.TMLogCollectorWrapper$logApiCall$2;
import com.bytedance.timon.log.model.TimonLog;
import com.bytedance.timon.network.downgrade.DowngradeKeyManager;
import com.bytedance.timon.network.downgrade.net.DowngradeNetService;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.model.CostTimeLog;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timon.network.hook.urlconnection.TMHttpURLConnectionHookProxy;
import com.bytedance.timon.network.hook.urlconnection.TMHttpsURLConnectionHookProxy;
import com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl;
import com.bytedance.timon.ruler.adapter.RulerHardCodeValidatorServiceImpl;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon_monitor_impl.call.consumer.ApiCallApplogConsumer;
import com.bytedance.timonbase.ITMBasicModeLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.config.TMSettingFetcher;
import com.bytedance.timonbase.pipeline.TimonBasicModeCenter;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonkit.Timon;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.squareup.wire.Message;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.MapAdapter;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.cache.store.FileDataDepository;
import com.ss.android.ugc.aweme.commercialize.pitaya.AdRankDepend;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeToolsDegradeAB;
import com.ss.android.ugc.aweme.degrade.experiment.ToolDegradeConfig;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LegoTaskAddOptExperiment;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheUpdateLogger;
import com.ss.android.ugc.aweme.feed.cache.experiment.AvailableCountIncludeUnconsumedConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp;
import com.ss.android.ugc.aweme.feed.cache.loader.MultistageCacheDataLoader;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.UnreadCacheProvider;
import com.ss.android.ugc.aweme.feed.logger.internal.HunterLoggerManager;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.tetris.component.MARecommendFeedComponent;
import com.ss.android.ugc.aweme.feed.utils.RealAdFeedFpsMonitor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment.MPFDialogManagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.KeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.launcher.config.impl.RifleConfigImpl;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConditionInfoImpl;
import com.ss.android.ugc.aweme.lego.business.dynamic.ScheduleInfoImpl;
import com.ss.android.ugc.aweme.lego.business.dynamic.ScheduleValueParser;
import com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl;
import com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyItemImpl;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfoImpl;
import com.ss.android.ugc.aweme.lego.business.execution.SchedulerBalanceImpl;
import com.ss.android.ugc.aweme.lego.condition.BaseDynamicCondition;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptSceneExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.aweme.legoImp.task.TimonBasicTask$initial$1$teenGetter$2;
import com.ss.android.ugc.aweme.legoImp.task.TimonTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraPluginServiceInitTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingManager;
import com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.o.common.logger.DHunterLogger;
import com.ss.android.ugc.aweme.plugin.v2.prepare.MiraPluginLoadPresenter;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRServiceImpl;
import com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment;
import com.ss.android.ugc.aweme.requestcombine.model.NoticeCountCombineModel;
import com.ss.android.ugc.aweme.requestcombine.request.CombineLiveSettingRequest;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.SdkImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomeSearchLottieGuideViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.uitls.HomePageSearchViewHelper;
import com.ss.android.ugc.aweme.teen.notice.message.TeenNoticeFragment;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultGeneralFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.tools.external.ma.MACameraComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.ForwardHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.HandlerImpl;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;
import com.ss.android.ugc.effectmanager.disklrucache.DiskLruCache;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS858S0100000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C722102l6 c722102l6, int i) {
        super(0);
        this.$t = i;
        this.l0 = c722102l6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1137320fap c1137320fap, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1137320fap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1233800i6R c1233800i6R, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1233800i6R;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1235360i8x c1235360i8x, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1235360i8x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1235490i9A c1235490i9A, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1235490i9A;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1235610i9M c1235610i9M, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1235610i9M;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1236380iAb c1236380iAb, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1236380iAb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1236490iAm c1236490iAm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1236490iAm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(InterfaceC1237000iBb interfaceC1237000iBb, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1237000iBb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1241140iIH c1241140iIH, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1241140iIH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(InterfaceC1242780iKv interfaceC1242780iKv, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1242780iKv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1243090iLQ c1243090iLQ, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1243090iLQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1243270iLi c1243270iLi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1243270iLi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1246450iQq c1246450iQq, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1246450iQq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1249110iV8 c1249110iV8, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1249110iV8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1252790ib4 c1252790ib4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1252790ib4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1255920ig7 c1255920ig7, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1255920ig7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1269340j1l c1269340j1l, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1269340j1l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1274730jAS c1274730jAS, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1274730jAS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(InterfaceC1274990jAs interfaceC1274990jAs, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1274990jAs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1279650jIO c1279650jIO, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1279650jIO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS858S0100000_27(C1295790jiQ c1295790jiQ, C1295790jiQ<Object> c1295790jiQ2) {
        super(0);
        this.$t = c1295790jiQ2;
        this.l0 = c1295790jiQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1310090k5U c1310090k5U, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1310090k5U;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Application application, int i) {
        super(0);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(CameraDevice cameraDevice, int i) {
        super(0);
        this.$t = i;
        this.l0 = cameraDevice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(LotteryIconModel lotteryIconModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lotteryIconModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(EntryController entryController, int i) {
        super(0);
        this.$t = i;
        this.l0 = entryController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(AbsLigoEventProcessPlugin absLigoEventProcessPlugin, int i) {
        super(0);
        this.$t = i;
        this.l0 = absLigoEventProcessPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ExceptionReporter$reportBPEAInvokeException$1 exceptionReporter$reportBPEAInvokeException$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = exceptionReporter$reportBPEAInvokeException$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ExceptionReporter$reportMonitorInvokeException$1 exceptionReporter$reportMonitorInvokeException$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = exceptionReporter$reportMonitorInvokeException$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(DiskCache diskCache, int i) {
        super(0);
        this.$t = i;
        this.l0 = diskCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(NetXChunk netXChunk, int i) {
        super(0);
        this.$t = i;
        this.l0 = netXChunk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RifleEventCenter rifleEventCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = rifleEventCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Trigger trigger, int i) {
        super(0);
        this.$t = i;
        this.l0 = trigger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ForceTrigger forceTrigger, int i) {
        super(0);
        this.$t = i;
        this.l0 = forceTrigger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SplashMetaInfoCache splashMetaInfoCache, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashMetaInfoCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SplashAdANRServiceImpl splashAdANRServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashAdANRServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SplashAdEntryActivityLifecycleCallback splashAdEntryActivityLifecycleCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashAdEntryActivityLifecycleCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SplashPredictServiceImpl splashPredictServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashPredictServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ChunkData chunkData, int i) {
        super(0);
        this.$t = i;
        this.l0 = chunkData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(com.bytedance.locallife.dito.common.request.ChunkData chunkData, int i) {
        super(0);
        this.$t = i;
        this.l0 = chunkData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(LaunchPerfCollector launchPerfCollector, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchPerfCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(LightSlowLaunch lightSlowLaunch, int i) {
        super(0);
        this.$t = i;
        this.l0 = lightSlowLaunch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(WeightSlowLaunch weightSlowLaunch, int i) {
        super(0);
        this.$t = i;
        this.l0 = weightSlowLaunch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1 jumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = jumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(FilterRule filterRule, int i) {
        super(0);
        this.$t = i;
        this.l0 = filterRule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RouteSceneDetector$detectRoute$1 routeSceneDetector$detectRoute$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = routeSceneDetector$detectRoute$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(BaseRaphaelCollector baseRaphaelCollector, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseRaphaelCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(PerfReport perfReport, int i) {
        super(0);
        this.$t = i;
        this.l0 = perfReport;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMLogCollector$logApiCall$2 tMLogCollector$logApiCall$2, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMLogCollector$logApiCall$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMLogCollector tMLogCollector, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMLogCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMLogCollectorWrapper$logApiCall$2 tMLogCollectorWrapper$logApiCall$2, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMLogCollectorWrapper$logApiCall$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMLogCollectorWrapper tMLogCollectorWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMLogCollectorWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TimonLog timonLog, int i) {
        super(0);
        this.$t = i;
        this.l0 = timonLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(AbsNetworkHookApi absNetworkHookApi, int i) {
        super(0);
        this.$t = i;
        this.l0 = absNetworkHookApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(CostTimeline costTimeline, int i) {
        super(0);
        this.$t = i;
        this.l0 = costTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMHttpURLConnectionHookProxy tMHttpURLConnectionHookProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMHttpURLConnectionHookProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMHttpsURLConnectionHookProxy tMHttpsURLConnectionHookProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMHttpsURLConnectionHookProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SceneInfoNode sceneInfoNode, int i) {
        super(0);
        this.$t = i;
        this.l0 = sceneInfoNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ApiCallApplogConsumer apiCallApplogConsumer, int i) {
        super(0);
        this.$t = i;
        this.l0 = apiCallApplogConsumer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TMSettingFetcher tMSettingFetcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMSettingFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MapAdapter mapAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = mapAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(AwemeAppTaskProvider awemeAppTaskProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeAppTaskProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(FileDataDepository fileDataDepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileDataDepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MultistageCacheDataLoader multistageCacheDataLoader, int i) {
        super(0);
        this.$t = i;
        this.l0 = multistageCacheDataLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(FeedCacheProvider feedCacheProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedCacheProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(UnreadCacheProvider unreadCacheProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = unreadCacheProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MARecommendFeedComponent mARecommendFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mARecommendFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RealAdFeedFpsMonitor realAdFeedFpsMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = realAdFeedFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MABaseOptimizeComponent mABaseOptimizeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mABaseOptimizeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MALegoTaskComponent mALegoTaskComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mALegoTaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(DanmuEmojiEditDialog danmuEmojiEditDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = danmuEmojiEditDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(KeyWordReplyActivity keyWordReplyActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = keyWordReplyActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(DefaultCrashReporter defaultCrashReporter, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultCrashReporter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Lego.Transaction transaction, int i) {
        super(0);
        this.$t = i;
        this.l0 = transaction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(DynamicConditionInfoImpl dynamicConditionInfoImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = dynamicConditionInfoImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ScheduleInfoImpl scheduleInfoImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = scheduleInfoImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SessionStrategyImpl sessionStrategyImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionStrategyImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ThreadScheduleInfoImpl threadScheduleInfoImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = threadScheduleInfoImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TimonTask timonTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = timonTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(BaseManager baseManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ScalpelNetworkContext scalpelNetworkContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = scalpelNetworkContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(AbstractConfigContainer abstractConfigContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractConfigContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(DHunterLogger dHunterLogger, int i) {
        super(0);
        this.$t = i;
        this.l0 = dHunterLogger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MiraPluginLoadPresenter miraPluginLoadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = miraPluginLoadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(PoiServiceImpl poiServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = poiServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(NoticeCountCombineModel noticeCountCombineModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = noticeCountCombineModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(CombineLiveSettingRequest combineLiveSettingRequest, int i) {
        super(0);
        this.$t = i;
        this.l0 = combineLiveSettingRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RigServiceImpl rigServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = rigServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SdkImpl sdkImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = sdkImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEMediaParserFrameProviderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = paymentSettingConnectHistoryDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TeenBaseFeedPanel teenBaseFeedPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenBaseFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(HomePageSearchViewHelper homePageSearchViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = homePageSearchViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TeenNoticeFragment teenNoticeFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenNoticeFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MACameraComponent mACameraComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mACameraComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ForwardHandler forwardHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = forwardHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(PthreadHandlerThreadV2 pthreadHandlerThreadV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = pthreadHandlerThreadV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(PthreadThreadV2 pthreadThreadV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = pthreadThreadV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(File file, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Object obj, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS858S0100000_27(List list, List<C1275060jAz> list2) {
        super(0);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Map map, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(CopyOnWriteArrayList copyOnWriteArrayList, int i) {
        super(0);
        this.$t = i;
        this.l0 = copyOnWriteArrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ALambdaS0S0112100_27 aLambdaS0S0112100_27, int i) {
        super(0);
        this.$t = i;
        this.l0 = aLambdaS0S0112100_27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(ALambdaS858S0100000_27 aLambdaS858S0100000_27, int i) {
        super(0);
        this.$t = i;
        this.l0 = aLambdaS858S0100000_27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(int[] iArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = iArr;
    }

    public static void com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$close$1_1252954336_android_hardware_camera2_CameraDevice_close$0(CameraDevice cameraDevice) {
        if (HeliosOptimize.shouldSkip(100201, cameraDevice)) {
            cameraDevice.close();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100201, cameraDevice, objArr)) {
            cameraDevice.close();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1252954336);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraDevice.close();
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$3, reason: not valid java name */
    public static /* synthetic */ void m3179lambda$semisugar$invoke$lambda0$0$3(String str) {
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$4, reason: not valid java name */
    public static /* synthetic */ void m3189lambda$semisugar$invoke$lambda1$0$4(Throwable th) {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return (Application) aLambdaS858S0100000_27.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws Exception {
        throw ((Exception) aLambdaS858S0100000_27.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(final ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new Runnable() { // from class: X.0ibT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1252790ib4) this.a.l0).LIZ = "";
                C1251150iYQ.LIZJ = false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((Exception) aLambdaS858S0100000_27.l0).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMHttpURLConnectionHookProxy tMHttpURLConnectionHookProxy = (TMHttpURLConnectionHookProxy) aLambdaS858S0100000_27.l0;
        return new URLConnectionRequestHookImpl(tMHttpURLConnectionHookProxy.LJ, tMHttpURLConnectionHookProxy, tMHttpURLConnectionHookProxy.LJFF, AbsNetworkHookApi.Stage.REQUEST_FUSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new C1250030iWc((TMHttpURLConnectionHookProxy) aLambdaS858S0100000_27.l0, AbsNetworkHookApi.Stage.RESPONSE_FUSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMHttpsURLConnectionHookProxy tMHttpsURLConnectionHookProxy = (TMHttpsURLConnectionHookProxy) aLambdaS858S0100000_27.l0;
        return new URLConnectionRequestHookImpl(tMHttpsURLConnectionHookProxy.LJ, tMHttpsURLConnectionHookProxy, tMHttpsURLConnectionHookProxy.LJFF, AbsNetworkHookApi.Stage.REQUEST_FUSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new C1250030iWc((TMHttpsURLConnectionHookProxy) aLambdaS858S0100000_27.l0, AbsNetworkHookApi.Stage.RESPONSE_FUSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String body = ((AbsNetworkHookApi) aLambdaS858S0100000_27.l0).getBody();
        if (body == null) {
            return "";
        }
        return body;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((AbstractC1242960iLD) ((AbsNetworkHookApi) aLambdaS858S0100000_27.l0)).LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String body = ((AbsNetworkHookApi) aLambdaS858S0100000_27.l0).getBody();
        if (body == null) {
            return "";
        }
        return body;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String strLJI = ((AbstractC1242960iLD) ((AbsNetworkHookApi) aLambdaS858S0100000_27.l0)).LJI();
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String tTNetLog = ((InterfaceC1242990iLG) ((AbsNetworkHookApi) aLambdaS858S0100000_27.l0)).getTTNetLog();
        if (tTNetLog == null) {
            return "";
        }
        return tTNetLog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$close$1_1252954336_android_hardware_camera2_CameraDevice_close$0((CameraDevice) aLambdaS858S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", (JSONObject) aLambdaS858S0100000_27.l0, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((Function0) aLambdaS858S0100000_27.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_service_init", (JSONObject) aLambdaS858S0100000_27.l0, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1243490iM4.LIZ().log("timon_service_v2_init", (JSONObject) aLambdaS858S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        boolean z = ScenesDetector.LIZ;
        ScenesDetector.LJFF((Application) aLambdaS858S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((MapAdapter) aLambdaS858S0100000_27.l0).LIZ.getAdapter(JsonElement.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((AwemeAppTaskProvider) aLambdaS858S0100000_27.l0).getClass();
        return new MiraPluginServiceInitTask("AwemeAppTaskProvider");
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return C0M4G.LIZ(((MARecommendFeedComponent) aLambdaS858S0100000_27.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return FpsMonitorFactory.Companion.create(((RealAdFeedFpsMonitor) aLambdaS858S0100000_27.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return C0M4G.LIZ(((MABaseOptimizeComponent) aLambdaS858S0100000_27.l0).getActivity());
    }

    public static final Object invoke$160(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Function0 function0 = (Function0) aLambdaS858S0100000_27.l0;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((Exception) aLambdaS858S0100000_27.l0).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return Boolean.valueOf(((TimonTask) aLambdaS858S0100000_27.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return HunterLoggerManager.LIZIZ().LIZ(((DHunterLogger) aLambdaS858S0100000_27.l0).LIZ, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        final PoiServiceImpl poiServiceImpl = (PoiServiceImpl) aLambdaS858S0100000_27.l0;
        return new SchemaInterceptor() { // from class: X.0jcO
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v12, types: [T, android.net.Uri] */
            /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Object] */
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final boolean convert(ISchemaMutableData schemaData) {
                Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                ?? value = new UrlParam(schemaData, "url").getValue();
                if (value != 0) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = value;
                    Iterator<InterfaceC1292040jcN> it = poiServiceImpl.LJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        InterfaceC1292040jcN next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        objectRef.element = next.LIZ(schemaData, (Uri) objectRef.element);
                    }
                    if (!Intrinsics.areEqual(objectRef.element, (Object) value)) {
                        schemaData.addParam("url", new IParam() { // from class: X.0Ujn
                            @Override // com.bytedance.ies.bullet.service.schema.IParam
                            public final String valueToString() {
                                String string = objectRef.element.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return string;
                            }
                        }, true);
                    }
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((TeenBaseFeedPanel) aLambdaS858S0100000_27.l0).getFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((Function0) aLambdaS858S0100000_27.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((Function0) aLambdaS858S0100000_27.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        final SplashAdANRServiceImpl splashAdANRServiceImpl = (SplashAdANRServiceImpl) aLambdaS858S0100000_27.l0;
        return new AnrListener() { // from class: X.0jFZ
            @Override // com.bytedance.sysoptimizer.anr.AnrListener
            public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
                if (z && SplashAdANRDetectOpt.LIZ() == 1 && i >= ((Number) SplashAdANRDetectOpt.LIZLLL.getValue()).intValue()) {
                    splashAdANRServiceImpl.LIZIZ.set(true);
                } else {
                    splashAdANRServiceImpl.LIZIZ.set(false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((LaunchPerfCollector) aLambdaS858S0100000_27.l0, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((LaunchPerfCollector) aLambdaS858S0100000_27.l0, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((LaunchPerfCollector) aLambdaS858S0100000_27.l0, 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        final LaunchPerfCollector launchPerfCollector = (LaunchPerfCollector) aLambdaS858S0100000_27.l0;
        return new InterfaceC1273880j95() { // from class: X.0jAF
            @Override // X.InterfaceC1273880j95
            public final void LIZ(long j, PerfInfoType dataType, Message<?, ?> message) {
                Intrinsics.checkNotNullParameter(dataType, "dataType");
                Intrinsics.checkNotNullParameter(message, "message");
                if (dataType.getValue() == PerfInfoType.TypeLaunchTask.getValue()) {
                    ((CopyOnWriteArrayList) launchPerfCollector.LIZ().LIZLLL.LIZIZ.getValue()).add(message);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((LightSlowLaunch) aLambdaS858S0100000_27.l0, 22);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((WeightSlowLaunch) aLambdaS858S0100000_27.l0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((WeightSlowLaunch) aLambdaS858S0100000_27.l0, 24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((WeightSlowLaunch) aLambdaS858S0100000_27.l0, 25);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new ARunnableS363S0100000_27((WeightSlowLaunch) aLambdaS858S0100000_27.l0, 26);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        final WeightSlowLaunch weightSlowLaunch = (WeightSlowLaunch) aLambdaS858S0100000_27.l0;
        return new InterfaceC1273880j95() { // from class: X.0jA8
            @Override // X.InterfaceC1273880j95
            public final void LIZ(long j, PerfInfoType dataType, Message<?, ?> message) {
                Intrinsics.checkNotNullParameter(dataType, "dataType");
                Intrinsics.checkNotNullParameter(message, "message");
                if (dataType.getValue() == PerfInfoType.TypeLaunchTask.getValue()) {
                    ((CopyOnWriteArrayList) weightSlowLaunch.LJII().LIZLLL.LIZIZ.getValue()).add(message);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1236480iAl c1236480iAl = C1236620iAz.LIZ;
        C1236200iAJ c1236200iAJ = (C1236200iAJ) ((Ref.ObjectRef) aLambdaS858S0100000_27.l0).element;
        C1236620iAz.LIZ.getClass();
        return c1236200iAJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return C1236710iB8.LIZIZ((C1236380iAb) aLambdaS858S0100000_27.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((EntryController) aLambdaS858S0100000_27.l0).LJLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return C1236710iB8.LIZIZ((C1236380iAb) aLambdaS858S0100000_27.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        InterfaceC1237080iBj interfaceC1237080iBj = ((UIMessage) aLambdaS858S0100000_27.l0).LJIIIZ;
        if (interfaceC1237080iBj != null) {
            interfaceC1237080iBj.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Function0<Unit> function0 = ((UIMessage) aLambdaS858S0100000_27.l0).LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        return SFWManager.LIZJ(SFWModuleName.ROUTE_TRACE, (Map) aLambdaS858S0100000_27.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        return SFWManager.LIZJ(SFWModuleName.ROUTE_TRACE, (Map) aLambdaS858S0100000_27.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return C1241080iIB.LIZIZ(((C1233800i6R) aLambdaS858S0100000_27.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((Function0) aLambdaS858S0100000_27.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", (JSONObject) aLambdaS858S0100000_27.l0, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMLogCollector tMLogCollector = ((TMLogCollector$logApiCall$2) aLambdaS858S0100000_27.l0).this$0;
        C1249500iVl.LIZ(tMLogCollector.LJFF, tMLogCollector.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS858S0100000_27.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1233010i5A) ViewModelProviders.of(fragmentActivity).get(C1233010i5A.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            ExceptionReporter$reportBPEAInvokeException$1 exceptionReporter$reportBPEAInvokeException$1 = (ExceptionReporter$reportBPEAInvokeException$1) aLambdaS858S0100000_27.l0;
            return C025Z.LIZ(exceptionReporter$reportBPEAInvokeException$1.$eventType, exceptionReporter$reportBPEAInvokeException$1.$throwable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.api8.ev.ExceptionReporter$reportBPEAInvokeException$1$javaStackBuilder$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return ((ExceptionReporter$reportBPEAInvokeException$1) aLambdaS858S0100000_27.l0).$eventType;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_network_transmission_encryption", new JSONObject(GsonProtectorUtils.toJson(TMInjection.LIZ(), (C1243270iLi) aLambdaS858S0100000_27.l0)), false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_network_transmission_encryption", new JSONObject(GsonProtectorUtils.toJson(TMInjection.LIZ(), (C1243270iLi) aLambdaS858S0100000_27.l0)), false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new C1243040iLL(((TMHttpURLConnectionHookProxy) aLambdaS858S0100000_27.l0).LIZIZ(), ((TMHttpURLConnectionHookProxy) aLambdaS858S0100000_27.l0).LIZJ(), AbsNetworkHookApi.Stage.TRAFFIC_GUARD);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            ExceptionReporter$reportMonitorInvokeException$1 exceptionReporter$reportMonitorInvokeException$1 = (ExceptionReporter$reportMonitorInvokeException$1) aLambdaS858S0100000_27.l0;
            return C025Z.LIZ(exceptionReporter$reportMonitorInvokeException$1.$eventType, exceptionReporter$reportMonitorInvokeException$1.$throwable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.api8.ev.ExceptionReporter$reportMonitorInvokeException$1$javaStackBuilder$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return ((ExceptionReporter$reportMonitorInvokeException$1) aLambdaS858S0100000_27.l0).$eventType;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new C1243040iLL(((TMHttpsURLConnectionHookProxy) aLambdaS858S0100000_27.l0).LIZIZ(), ((TMHttpsURLConnectionHookProxy) aLambdaS858S0100000_27.l0).LIZJ(), AbsNetworkHookApi.Stage.TRAFFIC_GUARD);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        JSONObject jSONObject = (JSONObject) aLambdaS858S0100000_27.l0;
        if (jSONObject != null) {
            TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", jSONObject, false, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((TMSettingFetcher) ((ALambdaS858S0100000_27) aLambdaS858S0100000_27.l0).l0).a.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1244610iNs c1244610iNsLIZ = C1244620iNt.LIZ();
        if (c1244610iNsLIZ != null) {
            C1244620iNt.LIZ = c1244610iNsLIZ;
        }
        boolean z = ScenesDetector.LIZ;
        ScenesDetector.LJFF((Application) aLambdaS858S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            DiskCache diskCache = (DiskCache) aLambdaS858S0100000_27.l0;
            return C1294520jgN.LJFF(diskCache.LJ, diskCache.LIZ, diskCache.LJFF);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.DiskCache$diskLruCache$2", "inv1", "java/io/IOException", ProfileManager.VERSION);
            int i = C1289060jXZ.LIZ;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        DeepLinkHandlerActivity deepLinkHandlerActivity;
        Activity activity = (Activity) aLambdaS858S0100000_27.l0;
        if ((activity instanceof DeepLinkHandlerActivity) && (deepLinkHandlerActivity = (DeepLinkHandlerActivity) activity) != null) {
            deepLinkHandlerActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return RFRServiceImpl.LJIIIIZZ().LJFF(new AdRankDepend((InterfaceC1659530tB6) aLambdaS858S0100000_27.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((Function1) aLambdaS858S0100000_27.l0).invoke(MaterialAbAbility.LJIIIZ);
        MaterialAbAbility.LIZ.getClass();
        MaterialAbAbility.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS858S0100000_27.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1235940i9t) ViewModelProviders.of(fragmentActivity).get(C1235940i9t.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((NetXChunk) aLambdaS858S0100000_27.l0).getMimeType() == null) {
            return "UTF-8";
        }
        return MimeUtil.parseCharset(((NetXChunk) aLambdaS858S0100000_27.l0).getMimeType(), "UTF-8");
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FeedCacheUpdateLogger.LIZ().storeLong(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_end"), System.currentTimeMillis());
        ((MultistageCacheDataLoader) aLambdaS858S0100000_27.l0).LJIIIZ.decrementAndGet();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_cache_dep_");
        sb.append(((FeedCacheProvider) aLambdaS858S0100000_27.l0).LIZ);
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FeedItemList feedItemListLJ = ((IRecommendFeedRestoreService) ((UnreadCacheProvider) aLambdaS858S0100000_27.l0).LIZ.getValue()).LJ();
        ((UnreadCacheProvider) aLambdaS858S0100000_27.l0).LIZJ = true;
        return feedItemListLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Object obj = ((NetXChunk) aLambdaS858S0100000_27.l0).getExtra().get("content-type");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Fragment fragment = ((MPFDialogManagerComponent) aLambdaS858S0100000_27.l0).getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C1232540i4P(fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        IExternalService.Companion.onPostLoaded(new ALambdaS911S0100000_27((MALegoTaskComponent) aLambdaS858S0100000_27.l0, 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS858S0100000_27.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1235960i9v) ViewModelProviders.of(fragmentActivity).get(C1235960i9v.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return (C23556094t) ViewModelProviders.of((KeyWordReplyActivity) aLambdaS858S0100000_27.l0).get(C23556094t.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        boolean z;
        if (LegoCommitOptExperiment.INSTANCE.getCommitOpt() && LegoCommitOptSceneExperiment.INSTANCE.inScene(((Lego.Transaction) aLambdaS858S0100000_27.l0).scene)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Trigger) aLambdaS858S0100000_27.l0);
        sb.append(" is aborted because last trigger is still running.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Trigger) aLambdaS858S0100000_27.l0);
        sb.append(" is aborted because last trigger is still running.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Trigger) aLambdaS858S0100000_27.l0);
        sb.append(" is aborted because last trigger is still running.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force ");
        sb.append((ForceTrigger) aLambdaS858S0100000_27.l0);
        sb.append(" is aborted because last trigger is still running.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return Boolean.valueOf(((AbstractConfigContainer) aLambdaS858S0100000_27.l0).LJ().getBoolean(((AbstractConfigContainer) aLambdaS858S0100000_27.l0).LIZJ(), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new C1281350jL8(CollectionsKt___CollectionsKt.toSet(((MiraPluginLoadPresenter) aLambdaS858S0100000_27.l0).LIZJ.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force ");
        sb.append((ForceTrigger) aLambdaS858S0100000_27.l0);
        sb.append(" is aborted because last trigger is still running.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FragmentActivity activity = ((RelatedSearchFragment) aLambdaS858S0100000_27.l0).getActivity();
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (VisionSearchSharedViewModel) ViewModelProviders.of(activity).get(VisionSearchSharedViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return DiskLruCache.open(new File(((C1295790jiQ) aLambdaS858S0100000_27.l0).LIZ), 1, 1, ((C1295790jiQ) aLambdaS858S0100000_27.l0).LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Map<String, ? extends Object> map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PASS with ");
        C1236200iAJ c1236200iAJ = ((C1236380iAb) aLambdaS858S0100000_27.l0).LJI;
        if (c1236200iAJ != null) {
            map = c1236200iAJ.LIZLLL;
        } else {
            map = null;
        }
        sb.append(map);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog = (PaymentSettingConnectHistoryDialog) aLambdaS858S0100000_27.l0;
        BuildersKt__Builders_commonKt.launch$default(paymentSettingConnectHistoryDialog._coroutineMainScope, null, null, new PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1(paymentSettingConnectHistoryDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        MutableLiveData<Boolean> showSearchLottie;
        HomeSearchLottieGuideViewModel homeSearchLottieGuideViewModel = (HomeSearchLottieGuideViewModel) ((HomePageSearchViewHelper) aLambdaS858S0100000_27.l0).LIZIZ.getValue();
        if (homeSearchLottieGuideViewModel != null && (showSearchLottie = homeSearchLottieGuideViewModel.getShowSearchLottie()) != null) {
            showSearchLottie.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ForwardHandler forwardHandler = (ForwardHandler) aLambdaS858S0100000_27.l0;
        return new HandlerImpl(forwardHandler, forwardHandler.executor.getQueue(), ((ForwardHandler) aLambdaS858S0100000_27.l0).executor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (SuperThreadPool.INSTANCE.isEnable(4)) {
            return new ThreadProxy((PthreadHandlerThreadV2) aLambdaS858S0100000_27.l0, true, 4);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (SuperThreadPool.INSTANCE.isEnable(1)) {
            return new ThreadProxy((PthreadThreadV2) aLambdaS858S0100000_27.l0, false, 1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((SplashAdEntryActivityLifecycleCallback) aLambdaS858S0100000_27.l0).getEnable()) {
            return InnerService.LIZIZ.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return new SimpleDateFormat("yyyy-MM-dd-HH", (Locale) ((SplashPredictServiceImpl) aLambdaS858S0100000_27.l0).LIZIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((ChunkData) aLambdaS858S0100000_27.l0).getMimeType() == null) {
            return "UTF-8";
        }
        return MimeUtil.parseCharset(((ChunkData) aLambdaS858S0100000_27.l0).getMimeType(), "UTF-8");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context is not in TaskRoot: ");
        sb.append(((Context) aLambdaS858S0100000_27.l0).getClass().getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((com.bytedance.locallife.dito.common.request.ChunkData) aLambdaS858S0100000_27.l0).getMimeType() == null) {
            return "UTF-8";
        }
        return MimeUtil.parseCharset(((com.bytedance.locallife.dito.common.request.ChunkData) aLambdaS858S0100000_27.l0).getMimeType(), "UTF-8");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LotteryIconModel$applyState$2_invoke");
        final LotteryIconModel lotteryIconModel = (LotteryIconModel) aLambdaS858S0100000_27.l0;
        transmitHandler.post(new Runnable() { // from class: X.0sbu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                lotteryIconModel.s.LIZJ(new C1637690sbs());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RedPacketViewModel$updateState$2$observer$1_invoke");
        final RedPacketViewModel redPacketViewModel = (RedPacketViewModel) aLambdaS858S0100000_27.l0;
        transmitHandler.post(new Runnable() { // from class: X.0i5C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                redPacketViewModel.LIZIZ(false);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanResponse=");
        sb.append((C722102l6) aLambdaS858S0100000_27.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appjump initialize end. settings=");
        sb.append((C1236490iAm) aLambdaS858S0100000_27.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
        if (C1236480iAl.LIZIZ.LJIILL()) {
            ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIIIZ = new Throwable("JumpEventStackTrace");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckinNode Result = ");
        sb.append(((C1235360i8x) aLambdaS858S0100000_27.l0).LJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return ((ILogbookService) ((C1235610i9M) aLambdaS858S0100000_27.l0).LJIIIZ.getValue()).LJIIIIZZ(SetConfigQuery.AcceptableSchema);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String str = C1262920irP.LIZ;
        C1261800ipb c1261800ipb = ((BaseRaphaelCollector) aLambdaS858S0100000_27.l0).LIZIZ;
        Intrinsics.checkNotNull(c1261800ipb);
        return C1262920irP.LIZIZ(c1261800ipb.LIZ, ((BaseRaphaelCollector) aLambdaS858S0100000_27.l0).LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        PerfReport perfReport = (PerfReport) aLambdaS858S0100000_27.l0;
        tMDataCollector.reportMonitorEvent(perfReport.LIZLLL, perfReport.LIZIZ, perfReport.LIZ, perfReport.LIZJ, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..execute action ignored! (rule=");
        sb.append(((AbsLigoEventProcessPlugin) aLambdaS858S0100000_27.l0).LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        ((JSONObject) aLambdaS858S0100000_27.l0).put("source", "legacy_bpea_check");
        TMDataCollector.INSTANCE.reportAppLog("timon_bpea_inner_cost", (JSONObject) aLambdaS858S0100000_27.l0, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        JSONObject jSONObject = (JSONObject) aLambdaS858S0100000_27.l0;
        if (AppLogReportUtil.LIZJ) {
            jSONObject.put("source", "legacy_bpea_check");
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject, 83));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_control_init_cost", aLambdaS858S0100000_27.l0);
        jSONObject.put("source", "legacy_bpea_init");
        TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..execute action success! (rule=");
        sb.append(((AbsLigoEventProcessPlugin) aLambdaS858S0100000_27.l0).LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ALambdaS0S0112100_27 aLambdaS0S0112100_27 = (ALambdaS0S0112100_27) aLambdaS858S0100000_27.l0;
        super/*com.bytedance.timon.log.TMLogCollector*/.LJFF(aLambdaS0S0112100_27.i3, aLambdaS0S0112100_27.i2, aLambdaS0S0112100_27.j4, aLambdaS0S0112100_27.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMLogCollector tMLogCollector = (TMLogCollector) aLambdaS858S0100000_27.l0;
        if (tMLogCollector.LIZ.get()) {
            C1249250iVM c1249250iVM = tMLogCollector.LJ;
            int i = tMLogCollector.LJII;
            InterfaceC832770Weu interfaceC832770Weu = c1249250iVM.LIZJ;
            if (interfaceC832770Weu != null) {
                interfaceC832770Weu.putInt(c1249250iVM.LIZLLL, i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((TimonLog) aLambdaS858S0100000_27.l0).LIZLLL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_network_transmission_encryption", new JSONObject(GsonProtectorUtils.toJson(TMInjection.LIZ(), (C1243270iLi) aLambdaS858S0100000_27.l0)), false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector.INSTANCE.reportAppLog("timon_network_transmission_encryption", new JSONObject(GsonProtectorUtils.toJson(TMInjection.LIZ(), (C1243270iLi) aLambdaS858S0100000_27.l0)), false, null);
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$21, reason: not valid java name */
    public static void m3176lambda$semisugar$invoke$lambda0$0$21(WeightSlowLaunch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LJIILIIL) {
            C0ITO.LIZ.LIZ().post((Runnable) this$0.LJII.getValue());
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$22, reason: not valid java name */
    public static void m3177lambda$semisugar$invoke$lambda0$0$22(WeightSlowLaunch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LJIIL) {
            C0ITO.LIZ.LIZ().post((Runnable) this$0.LJII.getValue());
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        CopyOnWriteArrayList<CostTimeLog> reportTimeLogs = ((CostTimeline) aLambdaS858S0100000_27.l0).getReportTimeLogs();
        if (reportTimeLogs != null) {
            Iterator<CostTimeLog> it = reportTimeLogs.iterator();
            while (it.hasNext()) {
                CostTimeLog next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("subscriber_event_name", next.getLabel());
                jSONObject.put("subscriber_event_cost_time", next.getCost());
                TMDataCollector.INSTANCE.reportAppLog("timon_network_control_performance", jSONObject, false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        C1246450iQq c1246450iQq = (C1246450iQq) aLambdaS858S0100000_27.l0;
        String str = c1246450iQq.f;
        if (str == null) {
            str = "";
        }
        tMDataCollector.reportException("SensitiveApiException", str, c1246450iQq.b, "helios_log_type", "EnsureNotReachHere", c1246450iQq.c, true, c1246450iQq.d, c1246450iQq.e, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((TMSettingFetcher) aLambdaS858S0100000_27.l0).getClass();
        if (TMSettingFetcher.LIZ(0)) {
            ((TMSettingFetcher) aLambdaS858S0100000_27.l0).c.invoke();
            ((TMSettingFetcher) aLambdaS858S0100000_27.l0).a.set(false);
        } else {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LJ(5000L, new ALambdaS858S0100000_27(aLambdaS858S0100000_27, 123));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1137320fap c1137320fap = (C1137320fap) aLambdaS858S0100000_27.l0;
        c1137320fap.getClass();
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = new TransmitScheduledThreadPoolExecutor(1);
        final String str = c1137320fap.LIZLLL;
        transmitScheduledThreadPoolExecutor.setThreadFactory(new ThreadFactory() { // from class: X.0iJ8
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                final String str2 = str;
                ThreadMethodProxy.setName(transmitThread, str2);
                transmitThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0fcP
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unhandled exception in thread ");
                        sb.append(str2);
                        sb.append(": ");
                        sb.append(th.getMessage());
                        C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb));
                    }
                });
                return transmitThread;
            }
        });
        transmitScheduledThreadPoolExecutor.setKeepAliveTime(15L, TimeUnit.SECONDS);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitScheduledThreadPoolExecutor, true);
        return transmitScheduledThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            IOUtils.clearDir((File) aLambdaS858S0100000_27.l0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.fil.FileServiceImpl$cleanTempDirAsync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear temp dir");
            sb.append(((File) aLambdaS858S0100000_27.l0).getAbsoluteFile());
            sb.append("fail");
            BdpLogger.e("FileService", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache_");
        sb.append(((C1241140iIH) aLambdaS858S0100000_27.l0).LIZ);
        sb.append("_date");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(StringBuilderCache.release(sb), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file_id_");
        sb.append(((FileDataDepository) aLambdaS858S0100000_27.l0).LIZ);
        sb.append("_repo");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(StringBuilderCache.release(sb), ((FileDataDepository) aLambdaS858S0100000_27.l0).LJ ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String strLJIILL;
        MultistageCacheDataLoader multistageCacheDataLoader = (MultistageCacheDataLoader) aLambdaS858S0100000_27.l0;
        multistageCacheDataLoader.getClass();
        if (FeedCachePrePickExp.LIZ()) {
            strLJIILL = multistageCacheDataLoader.LJIILL();
        } else {
            multistageCacheDataLoader.LJ.LIZ(1, new ALambdaS858S0100000_27(multistageCacheDataLoader, 141));
            strLJIILL = multistageCacheDataLoader.LJI;
        }
        multistageCacheDataLoader.LJIIIIZZ = strLJIILL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        InterfaceC1240400iH5 next;
        MultistageCacheDataLoader multistageCacheDataLoader = (MultistageCacheDataLoader) aLambdaS858S0100000_27.l0;
        Iterator<InterfaceC1240400iH5> it = multistageCacheDataLoader.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                multistageCacheDataLoader.LJI = next.LJIIL();
                if (multistageCacheDataLoader.LJI != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        multistageCacheDataLoader.LJFF = next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("peekCacheOnce: ");
        sb.append(((MultistageCacheDataLoader) aLambdaS858S0100000_27.l0).LJI);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        List<InterfaceC1240020iGT> list = ((C1239980iGP) aLambdaS858S0100000_27.l0).LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (InterfaceC1240020iGT interfaceC1240020iGT : list) {
            arrayList.add(new Pair(interfaceC1240020iGT.getProvider(), interfaceC1240020iGT.LIZ()));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Long lValueOf = -1L;
        Iterator<T> it = ((C1239980iGP) aLambdaS858S0100000_27.l0).LIZ.iterator();
        while (it.hasNext()) {
            lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(lValueOf.longValue(), ((InterfaceC1240020iGT) it.next()).LLFII()));
        }
        return lValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        List<BackgroundImage> backgroundImageList = ((DanmuEmojiEditDialog) aLambdaS858S0100000_27.l0).getBackgroundImageList();
        if (backgroundImageList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(backgroundImageList, 10));
            Iterator<T> it = backgroundImageList.iterator();
            while (it.hasNext()) {
                arrayList.add(((BackgroundImage) it.next()).getDefaultText());
            }
            return arrayList;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_");
        sb.append(((DefaultCrashReporter) aLambdaS858S0100000_27.l0).LIZIZ.getValue());
        sb.append('_');
        int i = DefaultCrashReporter.LJI;
        int i2 = i + 1;
        if (i2 < Integer.MAX_VALUE) {
            DefaultCrashReporter.LJI = i2;
        } else {
            i = 0;
            DefaultCrashReporter.LJI = 0;
        }
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        ScheduleValueParser.Companion companion = ScheduleValueParser.Companion;
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_condition");
        return companion.condition(repoNameForR.getInt(StringBuilderCache.release(sb), -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        ScheduleValueParser.Companion companion = ScheduleValueParser.Companion;
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_resource");
        return companion.resourceType(repoNameForR.getInt(StringBuilderCache.release(sb), -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        return ScheduleValueParser.Companion.scheduleType(TaskScheduleConfig.INSTANCE.getRepoNameForR().getInt(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Boolean.FALSE;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_session_start");
        return Boolean.valueOf(repoNameForR.getBoolean(StringBuilderCache.release(sb), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Boolean.FALSE;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_valid");
        return Boolean.valueOf(repoNameForR.getBoolean(StringBuilderCache.release(sb), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return SessionStrategyType.AVOID;
        }
        Keva keva = ((SessionStrategyImpl) aLambdaS858S0100000_27.l0).repo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SessionStrategyImpl) aLambdaS858S0100000_27.l0).key);
        sb.append(((SessionStrategyImpl) aLambdaS858S0100000_27.l0).typeSuffix);
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        if (i != 1) {
            if (i != 2) {
                return SessionStrategyType.AVOID;
            }
            return SessionStrategyType.OVERRIDE;
        }
        return SessionStrategyType.AVOID;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ThreadScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_cpu_info");
        long j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong(StringBuilderCache.release(sb), -1L);
        if (j <= 0) {
            return null;
        }
        return new CpuScheduleInfo(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ThreadScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_cpu_info_after");
        long j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong(StringBuilderCache.release(sb), -1L);
        if (j <= 0) {
            return null;
        }
        return new CpuScheduleInfo(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Boolean.FALSE;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ThreadScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_session_start");
        return Boolean.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ThreadScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_session_strategy");
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt(StringBuilderCache.release(sb), 0) <= 0) {
            return null;
        }
        String str = ((ThreadScheduleInfoImpl) aLambdaS858S0100000_27.l0).key;
        Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
        return new SessionStrategyImpl(str, kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "_session_strategy_type", "_session_strategy_items");
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return 0L;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_expiration");
        return Long.valueOf(repoNameForR.getLong(StringBuilderCache.release(sb), 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_i_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_i_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_i_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return 0L;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_max");
        return Long.valueOf(repoNameForR.getLong(StringBuilderCache.release(sb), 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return 0L;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_min");
        return Long.valueOf(repoNameForR.getLong(StringBuilderCache.release(sb), 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_d_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_d_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_d_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t0_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t0_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t0_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t1_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t1_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_t1_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_h_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_h_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_h_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_l_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_l_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_l_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_w_h");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_w_l");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return Double.valueOf(0.0d);
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SchedulerBalanceImpl) aLambdaS858S0100000_27.l0).id);
        sb.append("_balance_w_n");
        return Double.valueOf(repoNameForR.getDouble(StringBuilderCache.release(sb), 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        JSONObject json = ((SceneInfoNode) aLambdaS858S0100000_27.l0).toJson(ApplicationHolder.getApplication(), true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("producer_action_data", json);
            jSONObject.put("event_type", "ui_action_producer");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.SceneContextTask$run$1$reportProducerAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TMDataCollector.INSTANCE.reportAppLog("timon_privacy_action_data_log", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        NoticeList noticeList;
        android.os.Message messageObtain = android.os.Message.obtain();
        NoticeCountCombineModel noticeCountCombineModel = (NoticeCountCombineModel) aLambdaS858S0100000_27.l0;
        if (noticeCountCombineModel != null) {
            noticeList = noticeCountCombineModel.getNoticeList();
        } else {
            noticeList = null;
        }
        messageObtain.obj = noticeList;
        messageObtain.what = 1;
        Intrinsics.checkNotNull(messageObtain);
        Lazy lazy = NoticeManager.LIZ;
        NoticeManager.LIZJ().initNoticeCountFromCombine(messageObtain);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        NoticeList noticeList;
        android.os.Message messageObtain = android.os.Message.obtain();
        NoticeCountCombineModel noticeCountCombineModel = (NoticeCountCombineModel) aLambdaS858S0100000_27.l0;
        if (noticeCountCombineModel != null) {
            noticeList = noticeCountCombineModel.getNoticeList();
        } else {
            noticeList = null;
        }
        messageObtain.obj = noticeList;
        messageObtain.what = 1;
        Intrinsics.checkNotNull(messageObtain);
        Lazy lazy = NoticeManager.LIZ;
        NoticeManager.LIZJ().initNoticeCountFromCombine(messageObtain);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return CollectionsKt__CollectionsKt.arrayListOf(new Header("launch-time", String.valueOf(C997103oM.LIZ.LJIIIIZZ)), new Header("build_timestamp", String.valueOf(((Number) ((RigServiceImpl) aLambdaS858S0100000_27.l0).LIZ.getValue()).longValue())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Context context = (Context) aLambdaS858S0100000_27.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("ve_frame_cache2/");
        sb.append(System.currentTimeMillis());
        return new C1295790jiQ(context, StringBuilderCache.release(sb), new C1295820jiT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Fragment fragment = ((TeenBaseFeedPanel) aLambdaS858S0100000_27.l0).getFragment();
        ViewModel viewModel = null;
        if (fragment == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) TeenSharedVideoStateVM.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.co.TeenBaseFeedPanel$sharedVideoStateVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (TeenSharedVideoStateVM) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ComponentActivity componentActivity = (ComponentActivity) ((HomePageSearchViewHelper) aLambdaS858S0100000_27.l0).LIZJ.getValue();
        ViewModel viewModel = null;
        if (componentActivity == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(componentActivity).get((Class<ViewModel>) HomeSearchLottieGuideViewModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.uit1.HomePageSearchViewHelper$searchViewModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (HomeSearchLottieGuideViewModel) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        FragmentActivity activity = ((TeenNoticeFragment) aLambdaS858S0100000_27.l0).getActivity();
        ViewModel viewModel = null;
        if (activity == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(activity).get((Class<ViewModel>) MainPageDataViewModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.not.mes.TeenNoticeFragment$mainPageDataViewModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (MainPageDataViewModel) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TeenSearchResultGeneralFragment teenSearchResultGeneralFragment = (TeenSearchResultGeneralFragment) aLambdaS858S0100000_27.l0;
        ViewModel viewModel = null;
        if (teenSearchResultGeneralFragment != null) {
            try {
                viewModel = new ViewModelProvider(teenSearchResultGeneralFragment).get((Class<ViewModel>) TeenSearchGeneralViewModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.fra.TeenSearchResultGeneralFragment$generalSearchViewModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (TeenSearchGeneralViewModel) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TeenSearchResultGeneralFragment teenSearchResultGeneralFragment = (TeenSearchResultGeneralFragment) aLambdaS858S0100000_27.l0;
        ViewModel viewModel = null;
        if (teenSearchResultGeneralFragment != null) {
            try {
                viewModel = new ViewModelProvider(teenSearchResultGeneralFragment).get((Class<ViewModel>) C1305840jyd.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.fra.TeenSearchResultGeneralFragment$teenVideoPlayVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C1305840jyd) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Fragment fragment = (Fragment) aLambdaS858S0100000_27.l0;
        ViewModel viewModel = null;
        if (fragment != null) {
            try {
                viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) C1305840jyd.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.pl.GeneralSearchNetworkCheckHelper$teenVideoPlayVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C1305840jyd) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Fragment fragment = ((C1310090k5U) aLambdaS858S0100000_27.l0).a;
        ViewModel viewModel = null;
        if (fragment != null) {
            try {
                viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) TeenSearchGeneralViewModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.pl.GeneralSearchPlayerMobHelper$teenSearchGeneralVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (TeenSearchGeneralViewModel) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Fragment fragment = ((C1310090k5U) aLambdaS858S0100000_27.l0).a;
        ViewModel viewModel = null;
        if (fragment != null) {
            try {
                viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) C1305840jyd.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.pl.GeneralSearchPlayerMobHelper$teenVideoPlayVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C1305840jyd) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            IOUtils.clearDir((File) aLambdaS858S0100000_27.l0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ba.fil.FileServiceImpl$cleanTempDirAsync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear temp dir");
            sb.append(((File) aLambdaS858S0100000_27.l0).getAbsoluteFile());
            sb.append("fail");
            BdpLogger.e("FileService", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0j1r] */
    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1269340j1l c1269340j1l = (C1269340j1l) aLambdaS858S0100000_27.l0;
        Handler handler = c1269340j1l.LJII;
        Function0<Unit> runnableC1269400j1r = c1269340j1l.LJ;
        if (runnableC1269400j1r != null) {
            runnableC1269400j1r = new RunnableC1269400j1r(runnableC1269400j1r);
        }
        QmiHandler.removeCallbacks2(handler, (Runnable) runnableC1269400j1r);
        c1269340j1l.LIZIZ().cancel(-1000111);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0j1r] */
    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1269340j1l c1269340j1l = (C1269340j1l) aLambdaS858S0100000_27.l0;
        Handler handler = c1269340j1l.LJII;
        Function0<Unit> runnableC1269400j1r = c1269340j1l.LIZLLL;
        if (runnableC1269400j1r != null) {
            runnableC1269400j1r = new RunnableC1269400j1r(runnableC1269400j1r);
        }
        QmiHandler.removeCallbacks2(handler, (Runnable) runnableC1269400j1r);
        c1269340j1l.LIZIZ().cancel(-101110101);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadDeeplinkConfig: ");
        C1241250iIS c1241250iIS = (C1241250iIS) ((Ref.ObjectRef) aLambdaS858S0100000_27.l0).element;
        if (c1241250iIS != null) {
            lValueOf = Long.valueOf(c1241250iIS.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$54(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Object objCreateFailure;
        try {
            JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1 jumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1 = (JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1) aLambdaS858S0100000_27.l0;
            ALambdaS552S0200000_27 aLambdaS552S0200000_27 = jumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1.b;
            objCreateFailure = Boolean.valueOf(((CopyOnWriteArrayList) aLambdaS552S0200000_27.l1).add(jumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1.a.LIZIZ((C1236380iAb) aLambdaS552S0200000_27.l0)));
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        return objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        List<? extends Object> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ruler ScanResult fffResults=");
        C722102l6 c722102l6 = (C722102l6) aLambdaS858S0100000_27.l0;
        ArrayList<C722402l9> arrayList = null;
        if (c722102l6 != null) {
            list = c722102l6.LJIIJ;
        } else {
            list = null;
        }
        sb.append(list);
        sb.append(", ruleResult=");
        C722102l6 c722102l62 = (C722102l6) aLambdaS858S0100000_27.l0;
        if (c722102l62 != null) {
            arrayList = c722102l62.LJIIIZ;
        }
        sb.append(arrayList);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Object objCreateFailure;
        try {
            C1233800i6R c1233800i6R = SFWManager.LIZ;
            objCreateFailure = SFWManager.LIZJ(SFWModuleName.APP_JUMP, (Map) aLambdaS858S0100000_27.l0);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.jud.RulerJudge$internalScanWithReal$executeResult$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZ("RulerJudge", "internalScanWithReal: ", thM1869exceptionOrNullimpl);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C722102l6) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (Intrinsics.areEqual(((C1235490i9A) aLambdaS858S0100000_27.l0).LIZIZ(), "hybrid")) {
            return null;
        }
        Gson gson = C1242220iK1.LIZ;
        String strLIZJ = C1242220iK1.LIZJ((C1235490i9A) aLambdaS858S0100000_27.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send: ");
        sb.append(strLIZJ);
        C1235250i8m.LIZIZ("PerfProbe", StringBuilderCache.release(sb));
        return new JSONObject(strLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckinFinish NewRouteNode: ");
        sb.append((C1235360i8x) aLambdaS858S0100000_27.l0);
        sb.append(", Result: ");
        sb.append(((C1235360i8x) aLambdaS858S0100000_27.l0).LJ);
        sb.append(", CostTime: ");
        sb.append(((C1235360i8x) aLambdaS858S0100000_27.l0).LJIIIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((C1235360i8x) aLambdaS858S0100000_27.l0) != null) {
            ArrayList arrayList = new ArrayList();
            C1235330i8u c1235330i8u = ((C1235360i8x) aLambdaS858S0100000_27.l0).LJIJJLI;
            if (c1235330i8u != null && (!Intrinsics.areEqual(c1235330i8u.LIZJ(), "unknown"))) {
                arrayList.add(c1235330i8u);
            }
            List list = (List) ((C1235360i8x) aLambdaS858S0100000_27.l0).LJIIL.getValue();
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ArrayList arrayList = new ArrayList();
        List<C1235330i8u> list = (List) ((C1235360i8x) aLambdaS858S0100000_27.l0).LJIIL.getValue();
        if (list != null) {
            for (C1235330i8u c1235330i8u : list) {
                if (Intrinsics.areEqual(c1235330i8u.LIZJ(), "unknown")) {
                    break;
                }
                arrayList.add(c1235330i8u);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        int i;
        C1235460i97 c1235460i97;
        C1235810i9g c1235810i9g = C1235590i9K.LIZ;
        RouteSceneDetector$detectRoute$1 routeSceneDetector$detectRoute$1 = (RouteSceneDetector$detectRoute$1) aLambdaS858S0100000_27.l0;
        C02G4 c02g4 = routeSceneDetector$detectRoute$1.c;
        C1235360i8x c1235360i8x = routeSceneDetector$detectRoute$1.a;
        C1235360i8x c1235360i8x2 = routeSceneDetector$detectRoute$1.b;
        if (c1235360i8x2 != null && (c1235460i97 = c1235360i8x2.LJI) != null) {
            i = c1235460i97.LIZIZ;
        } else {
            i = -100;
        }
        RulerEngineExecute rulerEngineExecute = C1235590i9K.LJFF;
        if (rulerEngineExecute == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerEngineExecute");
        }
        return rulerEngineExecute.LIZ(i, c02g4, c1235360i8x);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        C1244690iO0 c1244690iO0 = (C1244690iO0) aLambdaS858S0100000_27.l0;
        StackTraceElement[] stackTrace = c1244690iO0.LIZJ.getStackTrace();
        c1244690iO0.getClass();
        StringBuilder sb = new StringBuilder();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
                sb.append('\n');
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        try {
            if (((C1249110iV8) aLambdaS858S0100000_27.l0).LIZ().size() == 0) {
                ((C1249110iV8) aLambdaS858S0100000_27.l0).LJ();
            }
            C1243490iM4.LIZ().log("regulatory_violation_info_detection", new JSONObject(new Gson().toJson((C1249110iV8) aLambdaS858S0100000_27.l0)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.dou.reasonable_permission.uti.ReasonablePermissionUtil$reportPermissionRequestNotReasonable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((TMLogCollector) aLambdaS858S0100000_27.l0).LIZ.get()) {
            TMLogCollector tMLogCollector = (TMLogCollector) aLambdaS858S0100000_27.l0;
            if (!tMLogCollector.LIZIZ) {
                tMLogCollector.LIZLLL("delay_init");
                ((TMLogCollector) aLambdaS858S0100000_27.l0).LIZIZ = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Iterator<Function0<Unit>> it = ((TMLogCollectorWrapper) aLambdaS858S0100000_27.l0).LJIIZILJ.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((TMLogCollectorWrapper) aLambdaS858S0100000_27.l0).LJIIZILJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        TMLogCollectorWrapper$logApiCall$2 tMLogCollectorWrapper$logApiCall$2 = (TMLogCollectorWrapper$logApiCall$2) aLambdaS858S0100000_27.l0;
        super/*com.bytedance.timon.log.TMLogCollector*/.LIZ(tMLogCollectorWrapper$logApiCall$2.$id, tMLogCollectorWrapper$logApiCall$2.$token, tMLogCollectorWrapper$logApiCall$2.$isDowngrade, tMLogCollectorWrapper$logApiCall$2.$params, tMLogCollectorWrapper$logApiCall$2.$topPage, tMLogCollectorWrapper$logApiCall$2.$appMode, tMLogCollectorWrapper$logApiCall$2.$traceType, tMLogCollectorWrapper$logApiCall$2.$throwableList, tMLogCollectorWrapper$logApiCall$2.$hashToken, tMLogCollectorWrapper$logApiCall$2.$pts, tMLogCollectorWrapper$logApiCall$2.$sceneContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Iterator<Function0<Unit>> it = ((TMLogCollectorWrapper) aLambdaS858S0100000_27.l0).LJIIZILJ.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((TMLogCollectorWrapper) aLambdaS858S0100000_27.l0).LJIIZILJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        IStore iStoreLIZJ = C1243490iM4.LIZJ();
        Context context = ((C1243090iLQ) aLambdaS858S0100000_27.l0).LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TIMON_TOKEN_TREE_DICT_REPO_");
        sb.append(((C1243090iLQ) aLambdaS858S0100000_27.l0).LJI);
        return iStoreLIZJ.LIZ(0, context, StringBuilderCache.release(sb));
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$17, reason: not valid java name */
    public static void m3174lambda$semisugar$invoke$lambda0$0$17(LaunchPerfCollector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LJIIIIZZ) {
            this$0.LJIIIIZZ = true;
            SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
            Iterator it = ((List) SlowLaunchTracer.LJ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1274550jAA) it.next()).LIZ();
            }
            this$0.LIZ().LIZJ();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Headers headers = ((C1255920ig7) aLambdaS858S0100000_27.l0).LJIILLIIL.headers();
        if (headers != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setNames = headers.names();
            Intrinsics.checkExpressionValueIsNotNull(setNames, "headers.names()");
            for (String name : setNames) {
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                Object arrayList = linkedHashMap.get(lowerCase);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lowerCase, arrayList);
                }
                List list = (List) arrayList;
                String str = headers.get(name);
                if (str == null) {
                    str = "";
                }
                list.add(str);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Headers headers;
        Response response = ((C1255920ig7) aLambdaS858S0100000_27.l0).LJIIZILJ;
        if (response != null && (headers = response.headers()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setNames = headers.names();
            Intrinsics.checkExpressionValueIsNotNull(setNames, "headers.names()");
            for (String name : setNames) {
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                Object arrayList = linkedHashMap.get(lowerCase);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lowerCase, arrayList);
                }
                List list = (List) arrayList;
                String str = headers.get(name);
                if (str == null) {
                    str = "";
                }
                list.add(str);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("use_http_schema", ProfileManager.VERSION), TuplesKt.to("host", ((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getHost()), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getPath()), TuplesKt.to("logid", String.valueOf(((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getExtra("x-logid"))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        ((ApiCallApplogConsumer) aLambdaS858S0100000_27.l0).getClass();
        try {
            String strLIZ = C467920IGl.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRB: ");
            sb.append(strLIZ);
            C1243720iMR.LJ("ApiMonitorCall-applog", StringBuilderCache.release(sb));
            return strLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.call.con37.api27", "getReleaseBuild", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getReleaseBuild failed: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                C1243720iMR.LIZJ("ApiMonitorCall-applog", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", thM1869exceptionOrNullimpl.getMessage());
                TMDataCollector.INSTANCE.reportMonitorEvent("timon_event_get_release_build_fail", jSONObject, null, null, 0, false);
                return null;
            }
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        int size;
        List<Pair> list = (List) ((C1239980iGP) aLambdaS858S0100000_27.l0).LIZJ.getValue();
        C1239980iGP c1239980iGP = (C1239980iGP) aLambdaS858S0100000_27.l0;
        int size2 = 0;
        int i = 0;
        for (Pair pair : list) {
            if (c1239980iGP.LIZIZ && Intrinsics.areEqual(pair.getFirst(), "sati_stand_by")) {
                size = 0;
            } else {
                size = ((List) pair.getSecond()).size();
            }
            i += size;
        }
        if (!((Boolean) AvailableCountIncludeUnconsumedConfig.LIZ.getValue()).booleanValue()) {
            return Integer.valueOf(i);
        }
        boolean zLJFF = RecommendFeedRestoreService.LJII().LJFF();
        List<String> listLIZ = RecommendFeedListRestoreService.LJIIIZ().LIZ();
        if (listLIZ != null) {
            size2 = listLIZ.size();
        }
        return Integer.valueOf(i + (zLJFF ? 1 : 0) + size2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        List<InterfaceC1240020iGT> list = ((C1239980iGP) aLambdaS858S0100000_27.l0).LIZ;
        Long lValueOf = -1L;
        C1239980iGP c1239980iGP = (C1239980iGP) aLambdaS858S0100000_27.l0;
        for (InterfaceC1240020iGT interfaceC1240020iGT : list) {
            long jLongValue = lValueOf.longValue();
            if (!c1239980iGP.LIZIZ || !Intrinsics.areEqual(interfaceC1240020iGT.getProvider(), "sati_stand_by")) {
                jLongValue = RangesKt___RangesKt.coerceAtLeast(jLongValue, interfaceC1240020iGT.LLI());
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        return lValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Set<String> stringSet = ((C1279650jIO) aLambdaS858S0100000_27.l0).LIZJ.getStringSet("key_cached_uid_set", new LinkedHashSet());
        stringSet.add(((C1279650jIO) aLambdaS858S0100000_27.l0).LIZLLL);
        ((C1279650jIO) aLambdaS858S0100000_27.l0).LIZJ.storeStringSet("key_cached_uid_set", stringSet);
        Keva keva = ((C1279650jIO) aLambdaS858S0100000_27.l0).LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_cached_uid_prefix_");
        sb.append(((C1279650jIO) aLambdaS858S0100000_27.l0).LIZLLL);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        IRifleConfig rifleConfigImpl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRifleConfig.class, false);
        if (serviceFromMap != null) {
            rifleConfigImpl = (IRifleConfig) serviceFromMap;
        } else {
            rifleConfigImpl = new RifleConfigImpl();
        }
        List<Pair<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>>> listLIZIZ = rifleConfigImpl.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ((RifleEventCenter) aLambdaS858S0100000_27.l0).LIZJ((EventType) pair.getFirst(), (InterfaceC1515020pQ1) pair.getSecond(), linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
        new StringBuilder();
        String strC = O.C(((DynamicConditionInfoImpl) aLambdaS858S0100000_27.l0).name, "_dynamic_conditions");
        String[] stringArray = repoNameForR.getStringArray(strC, new String[0]);
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            try {
                ScheduleValueParser.Companion companion = ScheduleValueParser.Companion;
                Intrinsics.checkNotNull(str);
                Condition condition = companion.condition(Integer.parseInt(str));
                if (condition != null) {
                    arrayList.add(condition);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.bu.dy.DynamicConditionInfoImpl$condition$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return new BaseDynamicCondition(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        boolean z;
        LinkedHashMap linkedHashMap = null;
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            Keva repoNameForR = TaskScheduleConfig.INSTANCE.getRepoNameForR();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
            sb.append("_codes");
            String[] stringArray = repoNameForR.getStringArray(StringBuilderCache.release(sb), new String[0]);
            if (stringArray != null) {
                if (stringArray.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (true ^ z) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : stringArray) {
                        try {
                            Intrinsics.checkNotNull(str);
                            linkedHashMap.put(Integer.valueOf(Integer.parseInt(str)), TaskScheduleConfig.INSTANCE.getUNKNOWN_INFO());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.bu.dy.ScheduleInfoImpl$codes$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return null;
        }
        TaskScheduleConfig taskScheduleConfig = TaskScheduleConfig.INSTANCE;
        Keva repoNameForR = taskScheduleConfig.getRepoNameForR();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key);
        sb.append("_session_strategy");
        if (repoNameForR.getInt(StringBuilderCache.release(sb), 0) <= 0) {
            return null;
        }
        return new SessionStrategyImpl(((ScheduleInfoImpl) aLambdaS858S0100000_27.l0).key, taskScheduleConfig.getRepoNameForR(), "_session_strategy_type", "_session_strategy_items");
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        String type = ((BaseManager) aLambdaS858S0100000_27.l0).LJIIIIZZ();
        Intrinsics.checkNotNullParameter(type, "type");
        File fileLIZIZ = C1263060ird.LIZIZ(application, type);
        if (fileLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZIZ.getAbsolutePath());
            sb.append('/');
            sb.append(System.currentTimeMillis());
            File fileLIZJ = FileUtils.LIZJ(StringBuilderCache.release(sb), false);
            if (fileLIZJ != null && fileLIZJ.exists()) {
                return fileLIZJ;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return CollectionsKt__CollectionsKt.arrayListOf(new Header("launch-time", String.valueOf(C997103oM.LIZ.LJIIIIZZ)), new Header("boot-time", String.valueOf(((Number) ((ScalpelNetworkContext) aLambdaS858S0100000_27.l0).LIZ.getValue()).longValue())), new Header("X-Tt-Token", TTTokenManager.LJFF()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            LiveOuterService.LLLLLLIL().LJLJJLL().getClass();
            return LiveSDKSettingManager.LIZIZ;
        }
        if (((CombineLiveSettingRequest) aLambdaS858S0100000_27.l0).LJII()) {
            LiveOuterService.LLLLLLIL().LLLLLIL().LIZ().getClass();
            return LiveSDKSettingManager.LIZIZ;
        }
        LiveOuterService.LLLLLLIL().LLJJJJ().getClass();
        return LiveSDKSettingManager.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(com.ss.android.ugc.tools.utils.FileUtils.LJIIJJI(((VEMediaParserFrameProviderImpl) aLambdaS858S0100000_27.l0).a));
        sb.append('/');
        String strRelease = StringBuilderCache.release(sb);
        Context context = ((VEMediaParserFrameProviderImpl) aLambdaS858S0100000_27.l0).a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("ve_frame_cache2/");
        sb2.append(System.currentTimeMillis());
        return new C1295790jiQ(context, StringBuilderCache.release(sb2), new C1295820jiT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        InterfaceC1237000iBb interfaceC1237000iBb = (InterfaceC1237000iBb) aLambdaS858S0100000_27.l0;
        PackageManager packageManager = AppContextManager.INSTANCE.getApplicationContext().getPackageManager();
        Intent[] intentArrLIZLLL = interfaceC1237000iBb.LIZLLL();
        JSONArray jSONArray = new JSONArray();
        if (intentArrLIZLLL != null) {
            for (Intent intent : intentArrLIZLLL) {
                ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 1);
                if (resolveInfoResolveActivity != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(resolveInfoResolveActivity.activityInfo.packageName);
                    sb.append('/');
                    sb.append(resolveInfoResolveActivity.activityInfo.name);
                    jSONArray.put(StringBuilderCache.release(sb));
                }
            }
        }
        jSONObject.put("full_intents", jSONArray);
        jSONObject.put("to_handle_package", interfaceC1237000iBb.LJ());
        jSONObject.put("source", interfaceC1237000iBb.source());
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        IInitTaskService iInitTaskServiceInitService;
        if (((MACameraComponent) aLambdaS858S0100000_27.l0).getActivity() != null && !((MainTabPreferences) HomeSpManager.getSP(((MACameraComponent) aLambdaS858S0100000_27.l0).getActivity(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iInitTaskServiceInitService = orNull.initService()) != null) {
                iInitTaskServiceInitService.avCameraInitManagerInit(0, false, false);
            }
            ((C202392141b) ViewModelProviders.of(((MACameraComponent) aLambdaS858S0100000_27.l0).getActivity()).get(C202392141b.class)).b = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            IBusinessDataReportApi.Companion.LIZ.getClass();
            IBusinessDataReportApi value = IBusinessDataReportApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportPerfData = value.reportPerfData(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportPerfData.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 5), new AConsumerS114S0100000_27(interfaceC1274990jAs, 6));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        int[] iArr = (int[]) aLambdaS858S0100000_27.l0;
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            int i2 = iArr[i];
            i++;
            jSONArray.put(i2);
        }
        jSONObject.put("explore_type", jSONArray);
        jSONObject.put("apiVersion", 1);
        jSONObject.put("appLaunchTime", SAppContext.LIZ.launchTime());
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        IExploreApi.Companion.LIZ.getClass();
        IExploreApi value = IExploreApi.Companion.LIZJ.getValue();
        if (value != null) {
            value.report(requestBodyCreate, C1272790j7K.LIZ()).subscribe(new AConsumerS185S0000000_27(1), new AConsumerS185S0000000_27(2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            IPerfDataReportApi.Companion.LIZ.getClass();
            IPerfDataReportApi value = IPerfDataReportApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportPerfData = value.reportPerfData(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportPerfData.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 9), new AConsumerS114S0100000_27(interfaceC1274990jAs, 10));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            IBigJankApi.Companion.LIZ.getClass();
            IBigJankApi value = IBigJankApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportBigJank = value.reportBigJank(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportBigJank.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 11), new AConsumerS114S0100000_27(interfaceC1274990jAs, 12));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            IHighFreqRefreshApi.Companion.LIZ.getClass();
            IHighFreqRefreshApi value = IHighFreqRefreshApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportHighFregRefresh = value.reportHighFregRefresh(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportHighFregRefresh.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 13), new AConsumerS114S0100000_27(interfaceC1274990jAs, 14));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            IHighFeverApi.Companion.LIZ.getClass();
            IHighFeverApi value = IHighFeverApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportPower = value.reportPower(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportPower.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 17), new AConsumerS114S0100000_27(interfaceC1274990jAs, 18));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ != null) {
            ISlowLaunchApi.Companion.LIZ.getClass();
            ISlowLaunchApi value = ISlowLaunchApi.Companion.LIZJ.getValue();
            if (value != null) {
                Observable<String> observableReportSlowLaunch = value.reportSlowLaunch(new TypedByteArray("application/octet-stream", ((InterfaceC1274990jAs) aLambdaS858S0100000_27.l0).getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ());
                InterfaceC1274990jAs interfaceC1274990jAs = (InterfaceC1274990jAs) aLambdaS858S0100000_27.l0;
                observableReportSlowLaunch.subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 19), new AConsumerS114S0100000_27(interfaceC1274990jAs, 20));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String str;
        Map<String, Object> mapLIZIZ;
        AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
        C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS858S0100000_27.l0;
        c1236380iAb.LJIILL = c1236380iAb.LIZIZ.getData();
        c1236380iAb.LJIILLIIL = c1236380iAb.LIZIZ.getAction();
        c1236380iAb.LJIIZILJ = c1236380iAb.LIZIZ.getType();
        Set<String> categories = c1236380iAb.LIZIZ.getCategories();
        String className = null;
        if (categories != null) {
            str = (String) CollectionsKt___CollectionsKt.first(categories);
        } else {
            str = null;
        }
        c1236380iAb.LJIJ = str;
        ComponentName component = c1236380iAb.LIZIZ.getComponent();
        if (component != null) {
            className = component.getClassName();
        }
        c1236380iAb.LJIJI = className;
        c1236380iAb.LJFF = C1236480iAl.LIZ(c1236380iAb.LJ);
        InterfaceC1236520iAp interfaceC1236520iAp = C1236480iAl.LJI;
        if (interfaceC1236520iAp != null && (mapLIZIZ = interfaceC1236520iAp.LIZIZ()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapLIZIZ);
            c1236380iAb.LJIILJJIL = linkedHashMap;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Object objCreateFailure;
        CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList = ConsumeManager.LIZ;
        final C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS858S0100000_27.l0;
        Iterator<InterfaceC1235320i8t> it = ConsumeManager.LIZ.iterator();
        while (it.hasNext()) {
            final InterfaceC1235320i8t next = it.next();
            if (next.LIZ()) {
                try {
                    next.onJumpEvent(c1236380iAb);
                    objCreateFailure = Unit.INSTANCE;
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.con37.ConsumeManager", "notifyEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                }
                kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            } else {
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZLLL(new Runnable() { // from class: X.0i8s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure2;
                        try {
                            next.onJumpEvent(c1236380iAb);
                            objCreateFailure2 = Unit.INSTANCE;
                            kotlin.Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.ju.con37.ConsumeManager$notifyEvent$$inlined$forEach$lambda$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            kotlin.Result.m1866constructorimpl(objCreateFailure2);
                        }
                        kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        int i;
        AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aLambdaS858S0100000_27.l0;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = copyOnWriteArrayList.iterator();
        C1236790iBG c1236790iBG = null;
        C1236200iAJ c1236200iAJ = null;
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            C1236200iAJ c1236200iAJ2 = (C1236200iAJ) it.next();
            arrayList.addAll(c1236200iAJ2.LIZJ);
            linkedHashMap.putAll(c1236200iAJ2.LIZLLL);
            if (c1236200iAJ != null) {
                i2 = c1236200iAJ.LIZ;
            }
            int i3 = c1236200iAJ2.LIZ;
            if (i3 == 100 || (i2 != 100 && i2 < i3)) {
                c1236200iAJ = c1236200iAJ2;
            }
        }
        if (c1236200iAJ != null) {
            i = c1236200iAJ.LIZ;
            c1236790iBG = c1236200iAJ.LIZIZ;
        } else {
            i = 0;
        }
        return new C1236200iAJ(i, c1236790iBG, arrayList, linkedHashMap, 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        List<String> listLIZIZ = ((AbsLigoEventProcessPlugin) aLambdaS858S0100000_27.l0).LIZIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        AbsLigoEventProcessPlugin absLigoEventProcessPlugin = (AbsLigoEventProcessPlugin) aLambdaS858S0100000_27.l0;
        if (arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid event process plugin, concern list null, rulename=");
            sb.append(absLigoEventProcessPlugin.LIZ);
            C1880990ywI.LIZJ(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        int i = C1249040iV1.LIZ;
        Application application = (Application) aLambdaS858S0100000_27.l0;
        if (!C1249040iV1.LIZJ) {
            C1249040iV1.LIZJ = true;
            if (Build.VERSION.SDK_INT >= 24) {
                Object systemService = application.getSystemService("connectivity");
                if (systemService != null) {
                    final ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    try {
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), new ConnectivityManager.NetworkCallback() { // from class: X.0iV4
                            public AsyncContext _async_context;

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                super.onLost(network);
                                C1249040iV1.LJFF = "none";
                                C1249040iV1.LJ = false;
                                C1249040iV1.LJII = true;
                                C1249040iV1.LJIIIIZZ.clear();
                                C1249040iV1.LJIIIZ = null;
                                C1249040iV1.LIZ();
                                C1249040iV1.LIZIZ = 0;
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                NetworkCapabilities networkCapabilities;
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    super.onAvailable(network);
                                    ConnectivityManager connectivityManager2 = connectivityManager;
                                    if (connectivityManager2 != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(network)) != null) {
                                        int i2 = 1;
                                        if (networkCapabilities.hasTransport(1)) {
                                            int i3 = C1249040iV1.LIZ;
                                            String string = network.toString();
                                            Intrinsics.checkExpressionValueIsNotNull(string, "network.toString()");
                                            C1249040iV1.LJFF = string;
                                            C1249040iV1.LJ = true;
                                            C1249040iV1.LJII = true;
                                            C1249040iV1.LJIIIIZZ.clear();
                                            C1249040iV1.LJIIIZ = null;
                                            C1249040iV1.LIZ();
                                            if (!networkCapabilities.hasCapability(11)) {
                                                i2 = 2;
                                            }
                                            C1249040iV1.LIZIZ = i2;
                                        }
                                    }
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.timonkit.dou.sceneprediction.PrivacySceneManager", "regnetcal1", "java/lang/Throwable", ProfileManager.VERSION);
                        Ensure.ensureNotReachHere(th, "location_cache_strategy_exception");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getPath()), TuplesKt.to("host", ((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getHost()), TuplesKt.to("hit_black_reason", C972820bJV.LIZJ(((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getPath(), ((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getHost()).getSecond()), TuplesKt.to("x_tm_md", C1244600iNr.LIZ()), TuplesKt.to("X_Tt_Logid", String.valueOf(((InterfaceC1242780iKv) aLambdaS858S0100000_27.l0).getExtra("x-logid"))));
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$24, reason: not valid java name */
    public static void m3178lambda$semisugar$invoke$lambda0$0$24(WeightSlowLaunch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LIZJ) {
            this$0.LIZJ = true;
            SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
            Iterator it = ((List) SlowLaunchTracer.LJ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1274550jAA) it.next()).LIZ();
            }
            this$0.LJII().LIZJ();
            ((CopyOnWriteArrayList) this$0.LJII().LIZJ.getValue()).addAll((CopyOnWriteArrayList) this$0.LJI.getValue());
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        if (DowngradeNetService.LIZJ) {
            C1243490iM4.LIZLLL().d("Timon-net-monitor-", "fetchSensitiveData: request already exist，abort this time request");
        } else {
            DowngradeNetService.LIZJ = true;
            try {
                try {
                    C1243200iLb<C1243150iLW> c1243200iLbBody = ((DowngradeNetService.SensitiveDataApi) DowngradeNetService.LIZIZ.getValue()).getSensitiveDataInfo(TMEnv.LJFF, TMEnv.LJIIJ.invoke(), String.valueOf(DowngradeKeyManager.LIZ()), String.valueOf(DowngradeKeyManager.LIZIZ())).execute().body();
                    if (c1243200iLbBody.LIZJ() == 120006) {
                        DowngradeNetService.LIZLLL = 3;
                    } else if (c1243200iLbBody.LIZJ() != 0) {
                        DowngradeNetService.LIZLLL++;
                    } else {
                        DowngradeNetService.LIZLLL = 0;
                    }
                    if (c1243200iLbBody.LIZLLL()) {
                        ((Function1) aLambdaS858S0100000_27.l0).invoke(c1243200iLbBody.LIZ());
                    } else {
                        ((Function1) aLambdaS858S0100000_27.l0).invoke(null);
                    }
                    ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchSensitiveData: ");
                    sb.append(c1243200iLbBody.LIZ());
                    iLoggerLIZLLL.d("Timon-net-monitor-", StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.tim.n.dow5.ne.DowngradeNetService$realFetch$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    DowngradeNetService.LIZLLL++;
                    C1243490iM4.LIZLLL().d("Timon-net-monitor-", "fetchSensitiveData: failed");
                }
            } finally {
                DowngradeNetService.LIZJ = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        RunnableC1256820ihZ runnableC1256820ihZ = RunnableC1256820ihZ.a;
        if (((Boolean) LegoTaskAddOptExperiment.LIZIZ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS221S0000000_27(3));
        } else {
            runnableC1256820ihZ.run();
        }
        if (NunkiOptAB.LIZ()) {
            ALambdaS858S0100000_27 aLambdaS858S0100000_272 = new ALambdaS858S0100000_27((MALegoTaskComponent) aLambdaS858S0100000_27.l0, 154);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                C1277010jE8.LIZLLL(aLambdaS858S0100000_272, new ALambdaS203S1100000_27("tool_preload", (String) aLambdaS858S0100000_272, 14));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS858S0100000_272.invoke();
            }
        } else {
            ToolDegradeConfig toolDegradeConfig = AwemeToolsDegradeAB.LIZ;
            if (!((Set) AwemeToolsDegradeAB.LIZIZ.getValue()).contains("tool_preload")) {
                IExternalService.Companion.onPostLoaded(new ALambdaS911S0100000_27((MALegoTaskComponent) aLambdaS858S0100000_27.l0, 47));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws NumberFormatException {
        int iIntValue;
        int i = 1;
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        SessionStrategyImpl sessionStrategyImpl = (SessionStrategyImpl) aLambdaS858S0100000_27.l0;
        Keva keva = sessionStrategyImpl.repo;
        new StringBuilder();
        String[] stringArray = keva.getStringArray(O.C(sessionStrategyImpl.key, sessionStrategyImpl.itemsSuffix), new String[0]);
        if (stringArray == null) {
            return arrayList;
        }
        int length = stringArray.length;
        SessionStrategyItemImpl sessionStrategyItemImpl = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i3 < length) {
            String str = stringArray[i3];
            int i4 = i2 + 1;
            int i5 = i2 % 4;
            if (i5 != 0) {
                if (i5 != i) {
                    int i6 = -1;
                    if (i5 != 2) {
                        if (i5 == 3) {
                            if (sessionStrategyItemImpl != null) {
                                try {
                                    ScheduleValueParser.Companion companion = ScheduleValueParser.Companion;
                                    if (str != null) {
                                        i6 = Integer.parseInt(str);
                                    }
                                    sessionStrategyItemImpl.setResourceType(companion.resourceType(i6));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.bu.dy.SessionStrategyImpl$items$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    z = true;
                                }
                            }
                            if (!z && sessionStrategyItemImpl != null && (sessionStrategyItemImpl.getScheduleType() != null || sessionStrategyItemImpl.getResourceType() != null)) {
                                arrayList.add(sessionStrategyItemImpl);
                            }
                        }
                    } else if (sessionStrategyItemImpl != null) {
                        try {
                            ScheduleValueParser.Companion companion2 = ScheduleValueParser.Companion;
                            if (str != null) {
                                i6 = Integer.parseInt(str);
                            }
                            sessionStrategyItemImpl.setScheduleType(companion2.scheduleType(i6));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.bu.dy.SessionStrategyImpl$items$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            z = true;
                            i3++;
                            i2 = i4;
                            i = 1;
                        }
                    }
                } else if (sessionStrategyItemImpl != null) {
                    int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
                    if (str != null) {
                        try {
                            int i7 = Integer.parseInt(str);
                            if (i7 > 0) {
                                iIntValue2 = i7;
                            }
                            iIntValue2 = Integer.valueOf(iIntValue2).intValue();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.bu.dy.SessionStrategyImpl$items$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            z = true;
                            i3++;
                            i2 = i4;
                            i = 1;
                        }
                    }
                    sessionStrategyItemImpl.setMaxLevel(iIntValue2);
                }
            } else {
                sessionStrategyItemImpl = new SessionStrategyItemImpl();
                if (str != null) {
                    try {
                        int i8 = Integer.parseInt(str);
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        iIntValue = Integer.valueOf(i8).intValue();
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.bu.dy.SessionStrategyImpl$items$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        z = true;
                        i3++;
                        i2 = i4;
                        i = 1;
                    }
                } else {
                    iIntValue = 0;
                }
                sessionStrategyItemImpl.setMinLevel(iIntValue);
                z = false;
            }
            i3++;
            i2 = i4;
            i = 1;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((TimonBasicTask$initial$1$teenGetter$2) new Function0<Function0<? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.legoImp.task.TimonBasicTask$initial$1$teenGetter$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Function0<? extends Boolean> invoke() {
                return (AnonymousClass1) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.TimonBasicTask$initial$1$teenGetter$2.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        boolean zIsTeenModeON = false;
                        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "timon_basic_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonBasicTask$TimonBasicEnable", "ExpGroup2");
                        IMLog.LIZ("enable_timon_basic_teen_read = " + iLIZJ);
                        if ((iLIZJ & 3) == 3) {
                            zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                        }
                        return Boolean.valueOf(zIsTeenModeON);
                    }
                };
            }
        });
        boolean z = Timon.LIZ;
        if (TMEnv.LIZIZ) {
            C1243720iMR.LIZJ("Timon", "enabelPipeline too late, place call it before Timon.init");
        } else {
            TMEnv.LJIILJJIL = true;
        }
        RulerHardCodeValidatorServiceImpl.LJFF().LIZLLL();
        RulerHardCodeValidatorServiceImpl.LJFF().LIZIZ();
        RulerHardCodeValidatorServiceImpl.LJFF().LIZ(C714702ju.LIZ);
        Function0<Boolean> function0 = (Function0) lazy.getValue();
        Application application = (Application) aLambdaS858S0100000_27.l0;
        AFLambdaS297S0000000_1 aFLambdaS297S0000000_1 = AFLambdaS297S0000000_1.get$arr$(638);
        AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(1244);
        TMEnv.LJ = application;
        TimonBasicModeCenter.LIZ = aFLambdaS325S0000000_27;
        TimonBasicModeCenter.LIZIZ = aFLambdaS297S0000000_1;
        TimonBasicModeCenter.LIZJ = function0;
        TimonBasicModeCenter.LIZLLL = 100L;
        TimonBasicModeCenter.LJI = true;
        Set services = ServiceManager.get().getServices(ITMBasicModeLifecycleService.class);
        Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().get…cycleService::class.java)");
        for (ITMBasicModeLifecycleService iTMBasicModeLifecycleService : CollectionsKt___CollectionsKt.sortedWith(services, new AComparatorS80S0000000_27(17))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iTMBasicModeLifecycleService.getClass());
            sb.append(" init called");
            C1243720iMR.LIZ("Timon", StringBuilderCache.release(sb));
            iTMBasicModeLifecycleService.init();
        }
        TMEnv.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        boolean zLIZLLL;
        ((TimonTask) aLambdaS858S0100000_27.l0).getClass();
        JsonObject jsonObject = (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("timon_douyin_config", "com/ss/android/ugc/aweme/legoImp/task/TimonDouyinServiceConfig", JsonObject.class, null, "ExpGroup2");
        int iLJ = 0;
        if (jsonObject != null) {
            zLIZLLL = JsonObjectExtensionKt.LIZLLL(jsonObject, "enable_location_stay_strategy", false);
            iLJ = JsonObjectExtensionKt.LJ(jsonObject, "location_fuse_type", 0);
        } else {
            zLIZLLL = false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LocationCacheSystem(zLIZLLL, iLJ, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bpea-bdlocation_poll_upload_location", "bpea-locate_after_hot_boot_or_warm_boot", "bpea-try_to_locate_during_cold_boot"}), CollectionsKt__CollectionsJVMKt.listOf(100000), CollectionsKt__CollectionsJVMKt.listOf(101331), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100038, 101329, 101330}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 102300, 100909, 100910, 100011, 102302, 100001, 100911, 100900, 100002}), new C1249000iUx(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 1800000L)));
        C833820Wgb.LIZIZ = arrayList;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        ((SdkImpl) aLambdaS858S0100000_27.l0).getClass();
        String str = C1254210idM.LIZ.read("last_deeplink_update_version_code");
        if (str == null) {
            str = "0";
        }
        NetUtil.addCustomParams("last_deeplink_update_version_code", str);
        ((SdkImpl) aLambdaS858S0100000_27.l0).getClass();
        Keva keva = C1254210idM.LIZIZ;
        long jCurrentTimeMillis = keva.getLong("___keva_key_first_launch_timestamp___", -1L);
        if (jCurrentTimeMillis == -1) {
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
            keva.storeLong("___keva_key_first_launch_timestamp___", jCurrentTimeMillis);
        }
        NetUtil.addCustomParams("first_launch_timestamp", String.valueOf(jCurrentTimeMillis));
        ((SdkImpl) aLambdaS858S0100000_27.l0).getClass();
        C1139350fe6.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()).getClass();
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C1139350fe6.LIZJ, "KEY_NEED_UPLOAD_LAUNCHLOG", 0).edit();
            editorEdit.putInt("json_data", 1);
            editorEdit.commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.launchlog.LaunchLogManager", "setEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1253790icg c1253790icg = C1253790icg.LIZIZ;
        if (!c1253790icg.LIZIZ()) {
            for (Object obj : c1253790icg.LIZJ()) {
                RouteMonitorManager.LJIIJJI.LIZ.getClass();
                List listLJIL = C1252670ias.LJIL();
                if (listLJIL == null) {
                    Intrinsics.throwNpe();
                }
                if (!listLJIL.contains(obj)) {
                    listLJIL.add(obj);
                }
            }
            for (InterfaceC1252720iax interfaceC1252720iax : C1253790icg.LIZIZ.LJIIJ()) {
                RouteMonitorManager.LJIIJJI.LIZ.getClass();
                C1252670ias.LJIIZILJ(interfaceC1252720iax);
            }
        }
        C513801sb.LIZ("sdkImpl", "initSdkImpl", "");
        EventBusWrapper.register((SdkImpl) aLambdaS858S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String[] strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Map<String, ?> all = ((Keva) ((SplashMetaInfoCache) aLambdaS858S0100000_27.l0).LIZ.getValue()).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String[]) {
                strArr = (String[]) value;
            } else {
                strArr = null;
            }
            if (key != null && key.length() != 0 && strArr != null && strArr.length != 0) {
                concurrentHashMap.put(entry.getKey(), C02UT.LIZ(strArr));
            }
        }
        ((SplashMetaInfoCache) aLambdaS858S0100000_27.l0).LIZIZ = true;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load meta info cost: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        splashAdLogger.i("SplashMetaInfoCache", StringBuilderCache.release(sb));
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        CopyOnWriteArrayList<GCRecord> copyOnWriteArrayList;
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1274730jAS c1274730jAS = (C1274730jAS) aLambdaS858S0100000_27.l0;
        long j = c1274730jAS.LIZLLL - c1274730jAS.LIZJ;
        GCRecord.Builder builder = new GCRecord.Builder();
        C1274730jAS c1274730jAS2 = (C1274730jAS) aLambdaS858S0100000_27.l0;
        builder.gc_type = Integer.valueOf(c1274730jAS2.LIZ);
        builder.alloc_size = Long.valueOf(c1274730jAS2.LIZIZ);
        builder.start_time = Long.valueOf(c1274730jAS2.LIZJ);
        builder.end_time = Long.valueOf(c1274730jAS2.LIZLLL);
        TimeStampRange.Builder builder2 = new TimeStampRange.Builder();
        builder2.start_timestamp = Long.valueOf(c1274730jAS2.LIZJ);
        builder2.end_timestamp = Long.valueOf(c1274730jAS2.LIZLLL);
        builder.time_stamp_range = builder2.build();
        TimeInfo.Builder builder3 = new TimeInfo.Builder();
        builder3.end_wall_time = Long.valueOf(jUptimeMillis);
        builder3.end_cpu_time = Long.valueOf(jUptimeMillis);
        long j2 = jUptimeMillis - j;
        builder3.start_wall_time = Long.valueOf(j2);
        builder3.start_cpu_time = Long.valueOf(j2);
        builder.time_info = builder3.build();
        GCRecord gCRecordBuild = builder.build();
        C1274730jAS c1274730jAS3 = (C1274730jAS) aLambdaS858S0100000_27.l0;
        ScalpelBlockGcCollector.LIZIZ.getClass();
        if (j >= ((ScalpelPerfDataConfig) ScalpelBlockGcCollector.LIZJ.getValue()).getMainThreadConfig().getMinWallTime()) {
            while (true) {
                copyOnWriteArrayList = ScalpelBlockGcCollector.LIZLLL;
                if (copyOnWriteArrayList.size() < 64) {
                    break;
                }
                CollectionsKt__MutableCollectionsKt.removeFirstOrNull(copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(gCRecordBuild);
            long j3 = c1274730jAS3.LIZLLL;
            PerfInfoType perfInfoType = PerfInfoType.TypeBlockGc;
            Intrinsics.checkNotNullExpressionValue(gCRecordBuild, "this");
            PerfDataManager.LIZIZ(j3, perfInfoType, gCRecordBuild);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String strLIZJ;
        C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS858S0100000_27.l0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = c1236380iAb.LJIILL;
        if (uri != null) {
            linkedHashMap.put("url", uri.toString());
            linkedHashMap.put("scheme", uri.getScheme());
            linkedHashMap.put("host", C5767026o.LIZIZ(uri));
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getEncodedPath());
            linkedHashMap.put("query", uri.getQuery());
            linkedHashMap.put("data_type", c1236380iAb.LJIIZILJ);
            linkedHashMap.put("category", c1236380iAb.LJIJ);
            linkedHashMap.put("scheme_to_host", new Uri.Builder().scheme((String) linkedHashMap.get("scheme")).authority((String) linkedHashMap.get("host")).toString());
            linkedHashMap.put("scheme_to_path", new Uri.Builder().scheme((String) linkedHashMap.get("scheme")).authority((String) linkedHashMap.get("host")).encodedPath((String) linkedHashMap.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)).toString());
        }
        String str = c1236380iAb.LJIJI;
        if (str != null) {
            linkedHashMap.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
        }
        String str2 = c1236380iAb.LJIILLIIL;
        if (str2 != null) {
            linkedHashMap.put("action", str2);
        }
        String str3 = c1236380iAb.LIZLLL;
        if (str3 != null) {
            linkedHashMap.put("target_pkg", str3);
        }
        linkedHashMap.put("source", c1236380iAb.LJIIL);
        String str4 = c1236380iAb.LJ;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("cert_token", str4);
        C1236740iBB c1236740iBB = c1236380iAb.LJFF;
        if (c1236740iBB != null && (strLIZJ = c1236740iBB.LIZJ()) != null) {
            str5 = strLIZJ;
        }
        linkedHashMap.put("cert_control", str5);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        boolean z;
        C1242350iKE c1242350iKE = new C1242350iKE();
        List<String> listLJIIIIZZ = ((FilterRule) aLambdaS858S0100000_27.l0).LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (String strRelease : listLJIIIIZZ) {
                if (StringsKt__StringsKt.startsWith$default((CharSequence) strRelease, '.', false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("**");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                    z = true;
                } else {
                    z = false;
                }
                C1242340iKD c1242340iKD = c1242350iKE.LIZ;
                for (Object obj : CollectionsKt___CollectionsKt.reversed(StringsKt__StringsKt.split$default((CharSequence) strRelease, new char[]{'.'}, false, 0, 6, (Object) null))) {
                    C1242340iKD c1242340iKD2 = c1242340iKD.LIZ.get(obj);
                    if (c1242340iKD2 == null) {
                        c1242340iKD2 = new C1242340iKD(false, 3);
                        c1242340iKD.LIZ.put(obj, c1242340iKD2);
                    }
                    c1242340iKD = c1242340iKD2;
                }
                c1242340iKD.LIZIZ = true;
                if (!z) {
                    c1242340iKD.LIZ.put("**", new C1242340iKD(true, 1));
                }
            }
        }
        return c1242350iKE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        String strCertToken;
        String strCertToken2;
        int iLIZJ;
        try {
            C1244690iO0 c1244690iO0 = (C1244690iO0) aLambdaS858S0100000_27.l0;
            Cert cert = c1244690iO0.LJIIJ;
            C1244700iO1 c1244700iO1 = c1244690iO0.LIZIZ;
            if (cert != null) {
                strCertToken = cert.certToken();
            } else {
                strCertToken = null;
            }
            c1244700iO1.LJ(strCertToken);
            C1244700iO1 c1244700iO12 = ((C1244690iO0) aLambdaS858S0100000_27.l0).LIZIZ;
            if (cert == null || (strCertToken2 = cert.certToken()) == null) {
                strCertToken2 = "";
            }
            C963260b45 c963260b45LIZJ = C1244740iO5.LIZJ(strCertToken2);
            C1244730iO4 c1244730iO4 = C1244740iO5.LIZJ;
            if (c1244730iO4 != null) {
                iLIZJ = c1244730iO4.LIZJ();
            } else {
                iLIZJ = 0;
            }
            c1244700iO12.LJIJI(c963260b45LIZJ.LJ() | iLIZJ);
            JSONObject jSONObject = new JSONObject(new Gson().toJson(((C1244690iO0) aLambdaS858S0100000_27.l0).LIZIZ));
            TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
            tMDataCollector.reportAppLog("timon_read_pasteboard_event", jSONObject, true, null);
            C1244690iO0 c1244690iO02 = (C1244690iO0) aLambdaS858S0100000_27.l0;
            TimonClipboardSuite.LJIIL.getClass();
            tMDataCollector.reportAppLog("timon_privacy_action_data_log", ReportHelper.LIZ(cert, c1244690iO02, TimonClipboardSuite.LJIIJ), true, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.rep1.ReportHelper$report$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("tm_clipboard_suit_report_helper", e, "建勤上报异常", MapsKt__MapsKt.emptyMap(), false);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$15, reason: not valid java name */
    public static void m3173lambda$semisugar$invoke$lambda0$0$15(final LaunchPerfCollector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIIJJI++;
        this$0.LIZ().LIZLLL(true);
        if (this$0.LJIIJJI < 3) {
            C0ITO.LIZ.LIZ().postDelayed((Runnable) this$0.LJIIL.getValue(), 100L);
            return;
        }
        if (this$0.LJIIJJI != 3) {
            return;
        }
        List<PerfInfoType> stopTypeList = this$0.LIZ;
        Lazy lazy = PerfDataManager.LIZ;
        synchronized (PerfDataManager.class) {
            Intrinsics.checkNotNullParameter(stopTypeList, "stopTypeList");
            Iterator<T> it = stopTypeList.iterator();
            while (it.hasNext()) {
                C1274580jAD c1274580jAD = (C1274580jAD) ((Map) PerfDataManager.LIZIZ.getValue()).get(Integer.valueOf(((PerfInfoType) it.next()).getValue()));
                if (c1274580jAD != null) {
                    c1274580jAD.LJ();
                }
            }
        }
        QmiHandler.removeCallbacks2(C0ITO.LIZ.LIZ(), (Runnable) this$0.LJII.getValue());
        SlowLaunchModel slowLaunchModelLIZ = this$0.LIZ();
        long jLIZLLL = SAppContext.LIZ.LIZLLL();
        InterfaceC1273300j89 interfaceC1273300j89 = new InterfaceC1273300j89() { // from class: X.0jAH
            @Override // X.InterfaceC1273300j89
            public final void onError(String str) {
            }

            @Override // X.InterfaceC1273300j89
            public final void LIZ(C1273200j7z response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this$0.LIZ().getClass();
                SlowLaunchModel.LIZIZ();
            }
        };
        if (((CopyOnWriteArrayList) slowLaunchModelLIZ.LIZJ.getValue()).size() == 0) {
            return;
        }
        ISlowLaunchApi.Companion companion = ISlowLaunchApi.LIZ;
        C1274920jAl c1274920jAlLJ = slowLaunchModelLIZ.LJ(jLIZLLL, true, interfaceC1273300j89);
        companion.getClass();
        ISlowLaunchApi.Companion.LIZ(c1274920jAlLJ);
        slowLaunchModelLIZ.LIZ();
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$20, reason: not valid java name */
    public static void m3188lambda$semisugar$invoke$lambda1$0$20(LightSlowLaunch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LIZJ) {
            if (this$0.LIZIZ < 2) {
                try {
                    StringBuilder sb = new StringBuilder();
                    StackTraceElement[] stackTrace = ((Thread) this$0.LIZLLL.getValue()).getStackTrace();
                    if (stackTrace != null) {
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            sb.append("at " + ((Object) stackTraceElement.getClassName()) + '.' + ((Object) stackTraceElement.getMethodName()) + '(' + ((Object) stackTraceElement.getFileName()) + ':' + stackTraceElement.getLineNumber() + "}\n");
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
                    if (string.length() > 0) {
                        C1273100j7p.LIZ.log("SlowLaunchTracer", string);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sca8.slowlaunch.LightSlowLaunch$dumpStackRunnable$2", "invoke$lambda-1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                Handler handlerLIZ = C0ITO.LIZ.LIZ();
                Runnable runnable = (Runnable) this$0.LJ.getValue();
                InterfaceC1273250j84 interfaceC1273250j84 = this$0.LIZ;
                Intrinsics.checkNotNull(interfaceC1273250j84);
                handlerLIZ.postDelayed(runnable, interfaceC1273250j84.LIZJ());
            }
            this$0.LIZIZ++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$165(kotlin.jvm.internal.ALambdaS858S0100000_27 r18) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS858S0100000_27.invoke$165(kotlin.jvm.internal.ALambdaS858S0100000_27):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS858S0100000_27 aLambdaS858S0100000_27) {
        IJsonApi.Companion companion = IJsonApi.Companion.LIZ;
        List<C1275060jAz> list = (List) aLambdaS858S0100000_27.l0;
        companion.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1275060jAz c1275060jAz : list) {
            JsonParseMsg.Builder builder = new JsonParseMsg.Builder();
            builder.json_length = Integer.valueOf(c1275060jAz.LIZ);
            builder.parse_type = c1275060jAz.LIZJ;
            builder.sub_parse_type = c1275060jAz.LIZLLL;
            builder.parse_duration = Integer.valueOf(c1275060jAz.LIZIZ);
            builder.parse_key = c1275060jAz.LJ;
            builder.is_background = Boolean.valueOf(c1275060jAz.LJIIIIZZ);
            builder.current_time = Long.valueOf(c1275060jAz.LJIIIZ);
            builder.scene = c1275060jAz.LJII;
            builder.stack_trace = c1275060jAz.LJFF;
            builder.current_thread = c1275060jAz.LJI;
            builder.parse_repeat_count = 0;
            builder.cpu_duration = Integer.valueOf(c1275060jAz.LJIIJ);
            builder.json_md5 = c1275060jAz.LJIIJJI;
            arrayList.add(builder.build());
        }
        JsonInfo.Builder builder2 = new JsonInfo.Builder();
        builder2.json_info_list = arrayList;
        JsonInfo jsonInfoBuild = builder2.build();
        PerfData.Builder builder3 = new PerfData.Builder();
        builder3.timestamp = Long.valueOf(System.currentTimeMillis());
        builder3.data_type = Integer.valueOf(PerfInfoType.TypeJsonInfo.getValue());
        ByteString.Companion companion2 = ByteString.Companion;
        byte[] bArrEncode = jsonInfoBuild.encode();
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "jsonInfo.encode()");
        builder3.data = ByteString.Companion.of$default(companion2, bArrEncode, 0, 0, 3, null);
        PerfData perfDataBuild = builder3.build();
        PerfDataRequest.Builder builder4 = new PerfDataRequest.Builder();
        builder4.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        builder4.datas.add(perfDataBuild);
        PerfDataRequest perfDataRequest = builder4.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequest, "perfDataRequest");
        C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequest, new InterfaceC1273300j89() { // from class: X.0jAw
            @Override // X.InterfaceC1273300j89
            public final void LIZ(C1273200j7z response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC1273300j89
            public final void onError(String str) {
            }
        });
        if (c1274920jAl.getRequestData().LIZ != null) {
            IJsonApi.Companion.LIZ.getClass();
            IJsonApi value = IJsonApi.Companion.LIZJ.getValue();
            if (value != null) {
                value.post(new TypedByteArray("application/octet-stream", c1274920jAl.getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ()).subscribe(new AConsumerS114S0100000_27(c1274920jAl, 15), new AConsumerS114S0100000_27(c1274920jAl, 16));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS858S0100000_27 aLambdaS858S0100000_27) throws JSONException {
        String string;
        List<C1236410iAe> list;
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cert_token", ((C1236380iAb) aLambdaS858S0100000_27.l0).LJ);
        Uri uri = ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIILL;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        jSONObject.put("traffic_url", string);
        jSONObject.put("traffic_action", ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIILLIIL);
        jSONObject.put("traffic_data_type", ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIIZILJ);
        jSONObject.put("traffic_category", ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIJ);
        jSONObject.put("perf_global_ct", ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIILIIL);
        C1236200iAJ c1236200iAJ = ((C1236380iAb) aLambdaS858S0100000_27.l0).LJI;
        if (c1236200iAJ != null && (list = c1236200iAJ.LIZJ) != null) {
            for (C1236410iAe c1236410iAe : list) {
                Map<String, Object> map = c1236410iAe.LIZLLL;
                if (map != null) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (key.hashCode() == -269929473 && key.equals("cost_time")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("perf_");
                            sb.append(C1236510iAo.LIZ(c1236410iAe.LIZ));
                            sb.append("_ct");
                            String strRelease = StringBuilderCache.release(sb);
                            Object value = entry.getValue();
                            if (!(value instanceof Long)) {
                                value = null;
                            }
                            Long l = (Long) value;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            jSONObject.put(strRelease, jLongValue);
                        }
                    }
                }
            }
        }
        for (Map.Entry<String, Long> entry2 : ((C1236380iAb) aLambdaS858S0100000_27.l0).LJIJJLI.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("perf_");
            sb2.append(entry2.getKey());
            sb2.append("_cut");
            jSONObject.put(StringBuilderCache.release(sb2), entry2.getValue().longValue());
        }
        return jSONObject;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-2$0$16, reason: not valid java name */
    public static void m3192lambda$semisugar$invoke$lambda2$0$16(LaunchPerfCollector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getMainLooper().thread");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MethodStack.Builder builder = new MethodStack.Builder();
        builder.time = Long.valueOf(jUptimeMillis);
        builder.thread_name = looperThread.getName();
        builder.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
        StackTraceElement[] stackTrace = looperThread.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "thread.stackTrace");
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(ArraysKt___ArraysKt.toList(stackTrace))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StackTraceElement stackTraceElement = (StackTraceElement) obj;
            if (i < 80) {
                String methodName = stackTraceElement.getMethodName();
                if (!TextUtils.equals("getThreadStackTrace", methodName) && !TextUtils.equals("getStackTrace", methodName)) {
                    List<String> list = builder.methods;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) stackTraceElement.getClassName());
                    sb.append('.');
                    sb.append((Object) stackTraceElement.getMethodName());
                    sb.append('(');
                    sb.append((Object) stackTraceElement.getFileName());
                    sb.append(':');
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append(')');
                    list.add(StringBuilderCache.release(sb));
                }
            }
            i = i2;
        }
        MethodStack methodStackBuild = builder.build();
        ((CopyOnWriteArrayList) this$0.LJ.getValue()).add(methodStackBuild);
        ((CopyOnWriteArrayList) this$0.LIZ().LIZJ.getValue()).add(methodStackBuild);
        if (((CopyOnWriteArrayList) this$0.LJ.getValue()).size() < this$0.LJI) {
            C0ITO.LIZ.LIZ().postDelayed((Runnable) this$0.LJII.getValue(), this$0.LJFF);
        } else {
            C0ITO.LIZ.LIZ().post((Runnable) this$0.LJIIIZ.getValue());
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-2$0$23, reason: not valid java name */
    public static void m3193lambda$semisugar$invoke$lambda2$0$23(WeightSlowLaunch this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getMainLooper().thread");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MethodStack.Builder builder = new MethodStack.Builder();
        builder.time = Long.valueOf(jUptimeMillis);
        builder.thread_name = looperThread.getName();
        builder.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
        StackTraceElement[] stackTrace = looperThread.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "thread.stackTrace");
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(ArraysKt___ArraysKt.toList(stackTrace))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StackTraceElement stackTraceElement = (StackTraceElement) obj;
            if (i < 80) {
                String methodName = stackTraceElement.getMethodName();
                if (!TextUtils.equals("getThreadStackTrace", methodName) && !TextUtils.equals("getStackTrace", methodName)) {
                    List<String> list = builder.methods;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) stackTraceElement.getClassName());
                    sb.append('.');
                    sb.append((Object) stackTraceElement.getMethodName());
                    sb.append('(');
                    sb.append((Object) stackTraceElement.getFileName());
                    sb.append(':');
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append(')');
                    list.add(StringBuilderCache.release(sb));
                }
            }
            i = i2;
        }
        ((CopyOnWriteArrayList) this$0.LJI.getValue()).add(builder.build());
        int size = ((CopyOnWriteArrayList) this$0.LJI.getValue()).size();
        InterfaceC1273250j84 interfaceC1273250j84 = this$0.LIZ;
        Intrinsics.checkNotNull(interfaceC1273250j84);
        if (size < interfaceC1273250j84.LIZ()) {
            Handler handlerLIZ = C0ITO.LIZ.LIZ();
            Runnable runnable = (Runnable) this$0.LJII.getValue();
            InterfaceC1273250j84 interfaceC1273250j842 = this$0.LIZ;
            Intrinsics.checkNotNull(interfaceC1273250j842);
            handlerLIZ.postDelayed(runnable, interfaceC1273250j842.LIZJ());
            return;
        }
        C0ITO.LIZ.LIZ().post((Runnable) this$0.LJIIIIZZ.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RedPacketViewModel redPacketViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketViewModel;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$1, reason: not valid java name */
    public static void m3170lambda$semisugar$invoke$lambda0$0$1(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$11, reason: not valid java name */
    public static void m3171lambda$semisugar$invoke$lambda0$0$11(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$13, reason: not valid java name */
    public static void m3172lambda$semisugar$invoke$lambda0$0$13(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$18, reason: not valid java name */
    public static void m3175lambda$semisugar$invoke$lambda0$0$18(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$5, reason: not valid java name */
    public static void m3180lambda$semisugar$invoke$lambda0$0$5(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$7, reason: not valid java name */
    public static void m3181lambda$semisugar$invoke$lambda0$0$7(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$9, reason: not valid java name */
    public static void m3182lambda$semisugar$invoke$lambda0$0$9(InterfaceC1274990jAs session, String str) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.LIZ(new C1273200j7z());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$10, reason: not valid java name */
    public static void m3183lambda$semisugar$invoke$lambda1$0$10(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$12, reason: not valid java name */
    public static void m3184lambda$semisugar$invoke$lambda1$0$12(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$14, reason: not valid java name */
    public static void m3185lambda$semisugar$invoke$lambda1$0$14(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$19, reason: not valid java name */
    public static void m3186lambda$semisugar$invoke$lambda1$0$19(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$2, reason: not valid java name */
    public static void m3187lambda$semisugar$invoke$lambda1$0$2(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$6, reason: not valid java name */
    public static void m3190lambda$semisugar$invoke$lambda1$0$6(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$8, reason: not valid java name */
    public static void m3191lambda$semisugar$invoke$lambda1$0$8(InterfaceC1274990jAs session, Throwable th) {
        Intrinsics.checkNotNullParameter(session, "$session");
        session.onError(th.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1244690iO0 c1244690iO0, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1244690iO0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(UIMessage uIMessage, int i) {
        super(0);
        this.$t = i;
        this.l0 = uIMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(MPFDialogManagerComponent mPFDialogManagerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFDialogManagerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(TeenSearchResultGeneralFragment teenSearchResultGeneralFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenSearchResultGeneralFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(SchedulerBalanceImpl schedulerBalanceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = schedulerBalanceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(RelatedSearchFragment relatedSearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = relatedSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS858S0100000_27(C1239980iGP c1239980iGP, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1239980iGP;
    }
}
