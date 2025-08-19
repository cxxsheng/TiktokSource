package kotlin.jvm.internal;

import X.AbstractC1242970iLE;
import X.AbstractC1242980iLF;
import X.AbstractC1268260j01;
import X.C025W;
import X.C0HA7;
import X.C1139710feg;
import X.C1233710i6I;
import X.C1234160i71;
import X.C1235960i9v;
import X.C1240030iGU;
import X.C1243010iLI;
import X.C1243090iLQ;
import X.C1243160iLX;
import X.C1244540iNl;
import X.C1244830iOE;
import X.C1245060iOb;
import X.C1246140iQL;
import X.C1249370iVY;
import X.C1250890iY0;
import X.C1254150idG;
import X.C1256520ih5;
import X.C1268670j0g;
import X.C1270060j2v;
import X.C1271580j5N;
import X.C1273400j8J;
import X.C1277850jFU;
import X.C1294840jgt;
import X.C1295070jhG;
import X.C19AO;
import X.C1D5T;
import X.C2052107u8;
import X.C2188271Adq;
import X.C800630VMc;
import X.C963150b3u;
import X.InterfaceC1240020iGT;
import X.InterfaceC1254460idl;
import X.InterfaceC1259680imB;
import X.RunnableC1240500iHF;
import Y.ACallableS122S0200000_27;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.crash.Ensure;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.security.traffic.SecJumpControllerImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.slides.repository.SlidesClipsRepository;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.bytedance.timon.douyin.ALogSystem;
import com.bytedance.timon.douyin.netransdetect.NetSensitiveContentCacheSystem;
import com.bytedance.timon.log.TMCombineLogLifecycleService;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_impl.pipeline.AsyncReportPipeline;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.TimonCombineLog;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.application.MutableTaskList;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter;
import com.ss.android.ugc.aweme.download.component_api.utils.SicilyGreyDownloadBean;
import com.ss.android.ugc.aweme.download.component_api.utils.SicilyNewUserGreyManager;
import com.ss.android.ugc.aweme.dpf.scenario.LiveScenario;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveScenario;
import com.ss.android.ugc.aweme.dpf.scenario.LynxScenario;
import com.ss.android.ugc.aweme.dpf.session.ExpMapSession;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.PlayQueueDialogViewModel;
import com.ss.android.ugc.aweme.experiment.AotInAppBackgroundAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LegoTaskAddOptExperiment;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheFrontSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnreadCacheChooseFirst;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.ILuckAutoWithDraw;
import com.ss.android.ugc.aweme.goldbooster.api.LuckyAuthAndWithDrawApi;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceInviteUser;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceNotice;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.KeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.legoImp.inflate.SplashBgInflate;
import com.ss.android.ugc.aweme.legoImp.task.AdjustAppThreadPoolTask;
import com.ss.android.ugc.aweme.legoImp.task.RxSchedulerPurgeOptimizeTask;
import com.ss.android.ugc.aweme.legoImp.task.TimonTask;
import com.ss.android.ugc.aweme.legoImp.task.UnConsumedFeedOptTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import com.ss.android.ugc.aweme.miniluna.collection.LunaOtherCollectViewModel;
import com.ss.android.ugc.aweme.net.NetworkInitTask;
import com.ss.android.ugc.aweme.network.INetwork;
import com.ss.android.ugc.aweme.playlet.center.preload.PlayletCenterHighDiggUtils;
import com.ss.android.ugc.aweme.playlet.setting.PlayletOfflineCacheSetting;
import com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requesttask.p0.FetchAbTestRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchAwemeSettingRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchPluginConfigRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.StackManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IRunnableWrapperCreator;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxy;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.internal.schedulers.SchedulerPoolFactory;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS911S0100000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1233710i6I c1233710i6I, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1233710i6I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1234160i71 c1234160i71, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1234160i71;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1243090iLQ c1243090iLQ, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1243090iLQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(InterfaceC1259680imB interfaceC1259680imB, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1259680imB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AbstractC1268260j01 abstractC1268260j01, int i) {
        super(1);
        this.$t = i;
        this.l0 = abstractC1268260j01;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1273400j8J c1273400j8J, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1273400j8J;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Application application, int i) {
        super(1);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(SlidesClipsRepository slidesClipsRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = slidesClipsRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(UIMessage uIMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = uIMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(TMCombineLogLifecycleService tMCombineLogLifecycleService, int i) {
        super(1);
        this.$t = i;
        this.l0 = tMCombineLogLifecycleService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AsyncReportPipeline.AnonymousClass1 anonymousClass1, int i) {
        super(1);
        this.$t = i;
        this.l0 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AsyncReportPipeline.RunnableC2429771 runnableC2429771, int i) {
        super(1);
        this.$t = i;
        this.l0 = runnableC2429771;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(StoryFeedViewModel storyFeedViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyFeedViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(MutableTaskList mutableTaskList, int i) {
        super(1);
        this.$t = i;
        this.l0 = mutableTaskList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(BaseDetailRootPresenter baseDetailRootPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseDetailRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(LiveScenario liveScenario, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveScenario;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(LowInteractiveScenario lowInteractiveScenario, int i) {
        super(1);
        this.$t = i;
        this.l0 = lowInteractiveScenario;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(LynxScenario lynxScenario, int i) {
        super(1);
        this.$t = i;
        this.l0 = lynxScenario;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(ExpMapSession expMapSession, int i) {
        super(1);
        this.$t = i;
        this.l0 = expMapSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(MusicPlaylistDetailViewModel musicPlaylistDetailViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPlaylistDetailViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPlaylistDetailPreviewViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(PlayQueueDialogViewModel playQueueDialogViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = playQueueDialogViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(CacheLoaderV2 cacheLoaderV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = cacheLoaderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(MABaseOptimizeComponent mABaseOptimizeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mABaseOptimizeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(MALegoTaskComponent mALegoTaskComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mALegoTaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(F2fGroupEnterFragment f2fGroupEnterFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = f2fGroupEnterFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AddKeyWordReplyActivity addKeyWordReplyActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = addKeyWordReplyActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(KeyWordReplyActivity keyWordReplyActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = keyWordReplyActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AdjustAppThreadPoolTask adjustAppThreadPoolTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = adjustAppThreadPoolTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(RxSchedulerPurgeOptimizeTask rxSchedulerPurgeOptimizeTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = rxSchedulerPurgeOptimizeTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(TimonTask timonTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = timonTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(BaseManager baseManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(LunaOtherCollectViewModel lunaOtherCollectViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = lunaOtherCollectViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(NetworkInitTask networkInitTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = networkInitTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(PlayletTabTestActivity playletTabTestActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = playletTabTestActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(FetchUnifiedSettingRequest fetchUnifiedSettingRequest, int i) {
        super(1);
        this.$t = i;
        this.l0 = fetchUnifiedSettingRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(RealFpsMonitor realFpsMonitor, int i) {
        super(1);
        this.$t = i;
        this.l0 = realFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(File file, int i) {
        super(1);
        this.$t = i;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(StringBuilder sb, int i) {
        super(1);
        this.$t = i;
        this.l0 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(DateFormat dateFormat, int i) {
        super(1);
        this.$t = i;
        this.l0 = dateFormat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS911S0100000_27(List list, List<String> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS911S0100000_27(Map map, Map<String, SettingCombineModel> map2) {
        super(1);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS911S0100000_27(Function1 function1, Function1<? super String, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(ALambdaS552S0200000_27 aLambdaS552S0200000_27, int i) {
        super(1);
        this.$t = i;
        this.l0 = aLambdaS552S0200000_27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(AbsNetworkHookApi absNetworkHookApi, int i) {
        super(1);
        this.$t = i;
        this.l0 = absNetworkHookApi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((Function1) aLambdaS911S0100000_27.l0).invoke(((TriggerEvent) obj).name());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((View) aLambdaS911S0100000_27.l0).setContentDescription((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Integer.valueOf(C1244830iOE.LIZ((Application) aLambdaS911S0100000_27.l0, (String) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((StoryFeedViewModel) aLambdaS911S0100000_27.l0).Q.postValue((Triple) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Ensure.ensureNotReachHere((Throwable) obj, "registerFlatSignals onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((PlayQueueDialogViewModel) aLambdaS911S0100000_27.l0).i.postValue(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((Callback) aLambdaS911S0100000_27.l0).onResponse(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((Callback) aLambdaS911S0100000_27.l0).onFailure(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((LunaOtherCollectViewModel) aLambdaS911S0100000_27.l0).p.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((LunaOtherCollectViewModel) aLambdaS911S0100000_27.l0).p.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C19AO c19ao, int i) {
        super(1);
        this.$t = i;
        this.l0 = c19ao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1243090iLQ) aLambdaS911S0100000_27.l0).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        long jLIZLLL;
        if (((Number) obj).intValue() >= 3) {
            jLIZLLL = ((C1243160iLX) aLambdaS911S0100000_27.l0).LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        return Long.valueOf(jLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        C1243010iLI c1243010iLI = (C1243010iLI) obj;
        String str = c1243010iLI.LIZLLL;
        if (str != null && str.length() > 0) {
            ((AbstractC1242980iLF) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).replaceResponseBody(c1243010iLI.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(((TimonSystem) obj).postInvoke((TimonEntity) ((ALambdaS552S0200000_27) aLambdaS911S0100000_27.l0).l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(((TimonSystem) obj).preInvoke((TimonEntity) ((ALambdaS552S0200000_27) aLambdaS911S0100000_27.l0).l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(((TimonSystem) obj).postInvoke(((AsyncReportPipeline.AnonymousClass1) aLambdaS911S0100000_27.l0).a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(((TimonSystem) obj).preInvoke(((AsyncReportPipeline.RunnableC2429771) aLambdaS911S0100000_27.l0).a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
        requestTransaction.addRequest((LegoRequest) new FetchPluginConfigRequest());
        requestTransaction.commit();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Date it = (Date) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((DateFormat) aLambdaS911S0100000_27.l0).format(it);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Date it = (Date) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((DateFormat) aLambdaS911S0100000_27.l0).format(it);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((LiveScenario) aLambdaS911S0100000_27.l0).LJJJIL().LJ("on_live_slide_stop", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        LynxScenario lynxScenario = (LynxScenario) aLambdaS911S0100000_27.l0;
        lynxScenario.b = false;
        lynxScenario.LJJJIL().LJ("on_lynx_page_start_release_boost", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((MusicPlaylistDetailViewModel) aLambdaS911S0100000_27.l0).r.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116074));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((MusicPlaylistDetailPreviewViewModel) aLambdaS911S0100000_27.l0).q.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116074));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((PlayQueueDialogViewModel) aLambdaS911S0100000_27.l0).g.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((Pair) obj).getSecond(), (C1233710i6I) aLambdaS911S0100000_27.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CacheLoaderV2) aLambdaS911S0100000_27.l0).LJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((C1270060j2v) obj).LIZ) {
            C1256520ih5.LJ = false;
            MABaseOptimizeComponent mABaseOptimizeComponent = (MABaseOptimizeComponent) aLambdaS911S0100000_27.l0;
            boolean z = MABaseOptimizeComponent.b;
            mABaseOptimizeComponent.LLII(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadExtensionKt.LIZLLL(1L, new ALambdaS552S0200000_27((MALegoTaskComponent) aLambdaS911S0100000_27.l0, it, 32));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((Pair) obj).getSecond(), (C1233710i6I) aLambdaS911S0100000_27.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        final Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AdjustAppThreadPoolTask) aLambdaS911S0100000_27.l0).getClass();
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL != null) {
            iRouteMonitorApiLJJJJLL.LJJJJIZL(new InterfaceC1254460idl() { // from class: X.0iZs
                @Override // X.InterfaceC1254460idl
                public final void LIZ(String activityClassName) {
                    Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
                    Log.INSTANCE.d("PrestartThread", "onActivityBeCreating");
                    it.invoke();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((TimonTask) aLambdaS911S0100000_27.l0).a = false;
        Lazy lazy = TimonCombineLog.LIZ;
        TimonCombineLog.LIZ("exit_splash_time", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        HprofUploadImpl.LIZJ.decrementAndGet();
        FileUtils.LJIIZILJ((File) aLambdaS911S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        SceneInterface sceneInterface;
        ActivityResultCaller it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1273400j8J c1273400j8J = (C1273400j8J) aLambdaS911S0100000_27.l0;
        String sceneFullName = null;
        if ((it instanceof SceneInterface) && (sceneInterface = (SceneInterface) it) != null) {
            sceneFullName = sceneInterface.getSceneFullName();
        }
        return c1273400j8J.LIZ(sceneFullName, "Fragment");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BaseManager) aLambdaS911S0100000_27.l0).getClass();
        } else {
            ((BaseManager) aLambdaS911S0100000_27.l0).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1259680imB interfaceC1259680imB = (InterfaceC1259680imB) aLambdaS911S0100000_27.l0;
        if (interfaceC1259680imB != null) {
            interfaceC1259680imB.onFailed(it.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Throwable th = (Throwable) obj;
        NetworkInitTask networkInitTask = (NetworkInitTask) aLambdaS911S0100000_27.l0;
        Intrinsics.checkNotNull(th);
        networkInitTask.getClass();
        NetworkInitTask.LIZIZ("RxJavaPlugins.ErrorHandler caught!", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        SceneInterface sceneInterface;
        ActivityResultCaller it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1273400j8J c1273400j8J = (C1273400j8J) aLambdaS911S0100000_27.l0;
        String sceneSimpleName = null;
        if ((it instanceof SceneInterface) && (sceneInterface = (SceneInterface) it) != null) {
            sceneSimpleName = sceneInterface.getSceneSimpleName();
        }
        return c1273400j8J.LIZ(sceneSimpleName, "Fragment");
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        C1294840jgt it = (C1294840jgt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ.LIZ()) {
            it.LIZ((SettingCombineModel) ((Map) aLambdaS911S0100000_27.l0).get(it.LIZ));
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        AtomicReference<Boolean> atomicReference = ((C19AO) aLambdaS911S0100000_27.l0).f;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        while (!atomicReference.compareAndSet(bool, bool2) && atomicReference.get() == bool) {
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS911S0100000_27.l0, (String) obj);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        C1271580j5N.LIZ(smartRouteBuildRoute, (Activity) aLambdaS911S0100000_27.l0);
        return smartRouteBuildRoute;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (obj != null) {
            if (obj instanceof BaseResponse) {
                ((ModelChecker) obj).checkValid();
            }
            Function1 function1 = (Function1) aLambdaS911S0100000_27.l0;
            if (function1 != null) {
                function1.invoke(obj);
            }
            return Unit.INSTANCE;
        }
        throw new ApiException(-1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Object extra = ((RealFpsMonitor) aLambdaS911S0100000_27.l0).getExtra(key);
        if (extra instanceof String) {
            return (String) extra;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Intrinsics.checkNotNullParameter((HashMap) obj, "<unused var>");
        C1234160i71 c1234160i71 = (C1234160i71) aLambdaS911S0100000_27.l0;
        if (!c1234160i71.LJFF) {
            c1234160i71.LJFF = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1<? super Boolean, Unit> function1 = ((UIMessage) aLambdaS911S0100000_27.l0).LJI;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        boolean z;
        if (((C1254150idG) obj).LIZJ == ((Activity) aLambdaS911S0100000_27.l0).hashCode()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        boolean z;
        if (((C1254150idG) obj).LIZJ == ((Activity) aLambdaS911S0100000_27.l0).hashCode()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1240030iGU c1240030iGU, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1240030iGU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Lazy lazy = TimonCombineLog.LIZ;
        if (zBooleanValue) {
            str = "background";
        } else {
            str = "foreground";
        }
        TimonCombineLog.LIZ("app_status", str);
        if (zBooleanValue) {
            TimonCombineLog.LJI("enterBackground");
        } else if (!((TMCombineLogLifecycleService) aLambdaS911S0100000_27.l0).LIZ) {
            ((TMCombineLogLifecycleService) aLambdaS911S0100000_27.l0).LIZ = true;
            TimonCombineLog.LIZ("is_hot_launch", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String strLIZIZ = C0HA7.LIZIZ((Context) aLambdaS911S0100000_27.l0, intent);
        SecJumpControllerImpl secJumpControllerImpl = SecJumpControllerImpl.LIZ;
        if (!Intrinsics.areEqual(strLIZIZ, SecJumpControllerImpl.LIZ())) {
            return TuplesKt.to(strLIZIZ, intent);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C800630VMc.LIZ.getClass();
        if ((C800630VMc.LIZIZ & 2) != 2) {
            ((MutableTaskList) aLambdaS911S0100000_27.l0).add(new SplashBgInflate());
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((SlidesClipsRepository) aLambdaS911S0100000_27.l0).LIZLLL = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore failed: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "SlidesClipsRepository", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Object objRemove;
        if ((!((LowInteractiveScenario) aLambdaS911S0100000_27.l0).k.isEmpty()) && (objRemove = ((ArrayList) ((LowInteractiveScenario) aLambdaS911S0100000_27.l0).k).remove(0)) != null) {
            ((LowInteractiveScenario) aLambdaS911S0100000_27.l0).LJJJI(CollectionsKt__CollectionsKt.mutableListOf(objRemove));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116072);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ((MusicPlaylistDetailViewModel) aLambdaS911S0100000_27.l0).f9615t.postValue(Boolean.FALSE);
        ((MusicPlaylistDetailViewModel) aLambdaS911S0100000_27.l0).r.postValue(C2188271Adq.LIZIZ(string, (Throwable) obj));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.ALambdaS911S0100000_27 r2, java.lang.Object r3) {
        /*
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel r0 = (com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.f9615t
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel r0 = (com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel) r0
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r0.r
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r3 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r3
            java.lang.String r0 = r3.getErrorMsg()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L2d
            java.lang.String r0 = r3.getErrorMsg()
        L27:
            r2.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131842872(0x7f115738, float:1.9319093E38)
            java.lang.String r0 = r1.getString(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS911S0100000_27.invoke$36(kotlin.jvm.internal.ALambdaS911S0100000_27, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (!((Boolean) AotInAppBackgroundAB.LIZ.getValue()).booleanValue()) {
            ((Runnable) aLambdaS911S0100000_27.l0).run();
        } else {
            ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
            final Runnable runnable = (Runnable) aLambdaS911S0100000_27.l0;
            scheduledExecutor.schedule(new Runnable() { // from class: X.0ihG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (AotInAppBackgroundAB.LIZIZ()) {
                        runnable.run();
                    }
                }
            }, 15000L, TimeUnit.MILLISECONDS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Aweme item = (Aweme) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (NetworkStateManager.getInstance().LIZ()) {
            Iterator<T> it = ((C1240030iGU) aLambdaS911S0100000_27.l0).LIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC1240020iGT) it.next()).LL(item.getAid());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((DmtStatusView) ((RedPacketOverDuePanel) aLambdaS911S0100000_27.l0).l.getValue()).showLoading();
        } else {
            ((DmtStatusView) ((RedPacketOverDuePanel) aLambdaS911S0100000_27.l0).l.getValue()).reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) LegoTaskAddOptExperiment.LIZJ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS122S0200000_27(it, (MALegoTaskComponent) aLambdaS911S0100000_27.l0, 5));
        } else {
            ((MALegoTaskComponent) aLambdaS911S0100000_27.l0).getClass();
            MALegoTaskComponent.LLFZ(2, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((DmtStatusView) ((AddKeyWordReplyActivity) aLambdaS911S0100000_27.l0).p.getValue()).showLoading();
        } else {
            ((DmtStatusView) ((AddKeyWordReplyActivity) aLambdaS911S0100000_27.l0).p.getValue()).reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((DmtStatusView) ((KeyWordReplyActivity) aLambdaS911S0100000_27.l0).f.getValue()).showLoading();
        } else {
            ((DmtStatusView) ((KeyWordReplyActivity) aLambdaS911S0100000_27.l0).f.getValue()).reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((RxSchedulerPurgeOptimizeTask) aLambdaS911S0100000_27.l0).getClass();
            LegoExecutor.INSTANCE.workExecutor(true).execute(new Runnable() { // from class: X.0iDr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ScheduledThreadPoolExecutor andSet;
                    try {
                        if (RxSchedulerPurgeOptimizeTask.a == null) {
                            RxSchedulerPurgeOptimizeTask.a = (AtomicReference) Reflect.on((Class<?>) SchedulerPoolFactory.class).get("PURGE_THREAD", new Class[0]);
                        }
                        AtomicReference<ScheduledThreadPoolExecutor> atomicReference = RxSchedulerPurgeOptimizeTask.a;
                        if (atomicReference != null && (andSet = atomicReference.getAndSet(null)) != null) {
                            andSet.shutdownNow();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.RxSchedulerPurgeOptimizeTask$stopPurge$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getMessage();
                    }
                }
            });
        } else {
            ((RxSchedulerPurgeOptimizeTask) aLambdaS911S0100000_27.l0).getClass();
            LegoExecutor.INSTANCE.workExecutor(true).execute(new Runnable() { // from class: X.0iDp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SchedulerPoolFactory.start();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115738);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ((LunaOtherCollectViewModel) aLambdaS911S0100000_27.l0).w.postValue(C2188271Adq.LIZIZ(string, (Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String str = (String) ((List) aLambdaS911S0100000_27.l0).get(0);
        SharedPreferences.Editor editorEdit = C1295070jhG.LIZ.edit();
        editorEdit.putLong("ai_music_time", System.currentTimeMillis());
        editorEdit.putString("ai_music_list", (String) obj);
        editorEdit.putString("ai_music_url", str);
        editorEdit.apply();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Runnable] */
    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        IRunnableWrapperCreator wrapperCreator;
        ?? Wrap;
        Thread thread = (Thread) obj;
        ((ThreadProxy) aLambdaS911S0100000_27.l0).mRunState.set(2);
        ((ThreadProxy) aLambdaS911S0100000_27.l0).checkAttachThread(thread);
        ((ThreadProxy) aLambdaS911S0100000_27.l0).mAttachThread = thread;
        ThreadProxy threadProxy = (ThreadProxy) aLambdaS911S0100000_27.l0;
        Thread thread2 = threadProxy.mDelegate;
        if ((threadProxy.mThreadType & 10) == 0 && (wrapperCreator = SuperThreadPool.INSTANCE.getWrapperCreator()) != null && (Wrap = wrapperCreator.wrap(thread2, ((ThreadProxy) aLambdaS911S0100000_27.l0).mThreadType)) != 0) {
            thread2 = Wrap;
        }
        thread2.run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(ThreadProxy threadProxy, int i) {
        super(1);
        this.$t = i;
        this.l0 = threadProxy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        C1243010iLI c1243010iLI = (C1243010iLI) obj;
        if (c1243010iLI.LJ) {
            ((AbstractC1242970iLE) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).LIZLLL();
        }
        if (!c1243010iLI.LIZJ.isEmpty()) {
            ((AbstractC1242970iLE) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).LJFF(CollectionsKt___CollectionsKt.toSet(c1243010iLI.LIZJ));
        }
        if (!c1243010iLI.LIZ.isEmpty()) {
            ((AbstractC1242970iLE) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).LIZJ(c1243010iLI.LIZ);
        }
        if (!c1243010iLI.LIZIZ.isEmpty()) {
            ((AbstractC1242970iLE) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).LJ(c1243010iLI.LIZIZ);
        }
        if (c1243010iLI.LJFF) {
            ((AbstractC1242970iLE) ((AbsNetworkHookApi) aLambdaS911S0100000_27.l0)).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        String str = (String) obj;
        if (!TextUtils.equals(DeviceIdChangedRegisterKt.LIZ, str)) {
            DeviceIdChangedRegisterKt.LIZ = str;
            TTNetInit.trigerGetDomain((Context) aLambdaS911S0100000_27.l0);
            C1D5T.LIZ("onDeviceChanged", false);
            DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
            String strTryGetInstallId = deviceidManager.tryGetInstallId();
            String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
            if (!TextUtils.isEmpty(strTryGetInstallId) && !TextUtils.isEmpty(strTryGetDeviceId)) {
                ISecApi iSecApiLIZ = SecApiImpl.LIZ();
                Intrinsics.checkNotNull(strTryGetDeviceId);
                Intrinsics.checkNotNull(strTryGetInstallId);
                iSecApiLIZ.updateDeviceIdAndInstallId(strTryGetDeviceId, strTryGetInstallId);
                if (C1268670j0g.LIZ() != ((int) AppContextManager.INSTANCE.getBussinessVersionCode())) {
                    SecApiImpl.LIZ().reportData("install");
                }
            }
            MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 5, null);
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                iGoldBoosterServiceLIZ.onDeviceRegister();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.ALambdaS911S0100000_27 r2, java.lang.Object r3) {
        /*
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter r0 = (com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.V()
            r0.reset()
            if (r3 == 0) goto L49
            int r0 = r3.intValue()
            if (r0 != 0) goto L23
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter r0 = (com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.V()
            r0.showLoading()
        L20:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L23:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L36
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter r0 = (com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.V()
            r0.showEmpty()
            goto L20
        L36:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L49
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter r0 = (com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.V()
            r0.showError()
            goto L20
        L49:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter r0 = (com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.V()
            r0.reset()
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS911S0100000_27.invoke$26(kotlin.jvm.internal.ALambdaS911S0100000_27, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Object objCreateFailure;
        int newApkUpdateVersionCode;
        Response response = (Response) obj;
        if (response != null && ((StringBuilder) aLambdaS911S0100000_27.l0).length() <= 0 && response.isSuccessful() && response.body() != null) {
            ResponseBody responseBodyBody = response.body();
            Intrinsics.checkNotNull(responseBodyBody);
            try {
                objCreateFailure = (SicilyGreyDownloadBean) SicilyNewUserGreyManager.LIZIZ.fromJson(responseBodyBody.string(), SicilyGreyDownloadBean.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.com45.ut.SicilyNewUserGreyManager$requestPatchInfoSync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            SicilyGreyDownloadBean sicilyGreyDownloadBean = (SicilyGreyDownloadBean) objCreateFailure;
            if (sicilyGreyDownloadBean == null) {
                SicilyNewUserGreyManager.LIZ.getClass();
                SicilyNewUserGreyManager.LIZJ(1, -1);
            } else {
                SicilyNewUserGreyManager sicilyNewUserGreyManager = SicilyNewUserGreyManager.LIZ;
                SicilyGreyDownloadBean.Data data = sicilyGreyDownloadBean.getData();
                if (data != null) {
                    newApkUpdateVersionCode = data.getNewApkUpdateVersionCode();
                } else {
                    newApkUpdateVersionCode = -2;
                }
                sicilyNewUserGreyManager.getClass();
                SicilyNewUserGreyManager.LIZJ(1, newApkUpdateVersionCode);
                sicilyGreyDownloadBean.setLogId(response.header("x-tt-logid"));
                SicilyNewUserGreyManager.LIZLLL = sicilyGreyDownloadBean;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        List<C1277850jFU> list = (List) obj;
        Integer[] numArr = {-100, -100, -100};
        Intrinsics.checkNotNull(list);
        for (C1277850jFU c1277850jFU : list) {
            if (Intrinsics.areEqual(c1277850jFU.LIZIZ, "ChromiumNet")) {
                numArr[0] = Integer.valueOf(c1277850jFU.LIZLLL);
            } else if (Intrinsics.areEqual(c1277850jFU.LIZIZ, "ChromiumIO")) {
                numArr[1] = Integer.valueOf(c1277850jFU.LIZLLL);
            } else if (Intrinsics.areEqual(c1277850jFU.LIZIZ, "CronetInit")) {
                numArr[2] = Integer.valueOf(c1277850jFU.LIZLLL);
            }
        }
        ((INetwork) aLambdaS911S0100000_27.l0).LJ(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ((ExpMapSession) aLambdaS911S0100000_27.l0).LIZ().LJFF(new ArrayList(((ExpMapSession) aLambdaS911S0100000_27.l0).b), "visible_fragment");
        if (((ExpMapSession) aLambdaS911S0100000_27.l0).b.isEmpty()) {
            ((ExpMapSession) aLambdaS911S0100000_27.l0).LIZ().LJFF("", "top_fragment");
        } else {
            ((ExpMapSession) aLambdaS911S0100000_27.l0).LIZ().LJFF(CollectionsKt___CollectionsKt.last((List) ((ExpMapSession) aLambdaS911S0100000_27.l0).b), "top_fragment");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        C1139710feg response = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LIZLLL()) {
            ALog.i("RedPacketActivity", "bindAliPayAuthAccount request success");
            Lazy lazy = LuckyAuthAndWithDrawApi.LIZ;
            return ((ILuckAutoWithDraw) LuckyAuthAndWithDrawApi.LIZIZ.getValue()).getLuckAutoWithDraw(new C025W(0, "alipay"));
        }
        DmtToast.makeNegativeToast((Activity) aLambdaS911S0100000_27.l0, R.string.__res_0x7f113654).show();
        ALog.i("RedPacketActivity", "bindAliPayAuthAccount request failed.");
        Observable observableError = Observable.error(new Exception(response.LIZJ()));
        Intrinsics.checkNotNull(observableError);
        return observableError;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Integer[] numArr = C1249370iVY.LIZ;
        Context context = (Context) aLambdaS911S0100000_27.l0;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkExpressionValueIsNotNull(contentResolver, "context.contentResolver");
        contentResolver.unregisterContentObserver(C1249370iVY.LJIIIIZZ);
        ContentResolver contentResolver2 = context.getContentResolver();
        Intrinsics.checkExpressionValueIsNotNull(contentResolver2, "context.contentResolver");
        contentResolver2.unregisterContentObserver(C1249370iVY.LJIIJJI);
        ContentResolver contentResolver3 = context.getContentResolver();
        Intrinsics.checkExpressionValueIsNotNull(contentResolver3, "context.contentResolver");
        contentResolver3.unregisterContentObserver(C1249370iVY.LJIIIZ);
        ContentResolver contentResolver4 = context.getContentResolver();
        Intrinsics.checkExpressionValueIsNotNull(contentResolver4, "context.contentResolver");
        contentResolver4.unregisterContentObserver(C1249370iVY.LJIIL);
        if (C1249370iVY.LJI) {
            ContentResolver contentResolver5 = context.getContentResolver();
            Intrinsics.checkExpressionValueIsNotNull(contentResolver5, "context.contentResolver");
            contentResolver5.unregisterContentObserver(C1249370iVY.LJIIJ);
            ContentResolver contentResolver6 = context.getContentResolver();
            Intrinsics.checkExpressionValueIsNotNull(contentResolver6, "context.contentResolver");
            contentResolver6.unregisterContentObserver(C1249370iVY.LJIILIIL);
        }
        if (C1249370iVY.LJII) {
            ContentResolver contentResolver7 = context.getContentResolver();
            Intrinsics.checkExpressionValueIsNotNull(contentResolver7, "context.contentResolver");
            contentResolver7.unregisterContentObserver(C1249370iVY.LJIILJJIL);
            ContentResolver contentResolver8 = context.getContentResolver();
            Intrinsics.checkExpressionValueIsNotNull(contentResolver8, "context.contentResolver");
            contentResolver8.unregisterContentObserver(C1249370iVY.LJIILL);
        }
        C1249370iVY.LIZIZ.set(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$70(kotlin.jvm.internal.ALambdaS911S0100000_27 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.feed.model.FeedItemList r5 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r5
            java.util.List r0 = r5.getItems()
            java.lang.String r3 = "PlayletTabTestActivity$handleInsertAweme$2_invoke"
            if (r0 == 0) goto L40
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.util.List r0 = r5.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L40
            X.02xT r1 = new X.02xT
            java.util.List r0 = r5.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r2.<init>()
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r3)
            X.0i8D r1 = new X.0i8D
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity r0 = (com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity) r0
            r1.<init>()
            r2.post(r1)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r2.<init>()
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r3)
            X.0i8E r1 = new X.0i8E
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity r0 = (com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity) r0
            r1.<init>()
            r2.post(r1)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS911S0100000_27.invoke$70(kotlin.jvm.internal.ALambdaS911S0100000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$71(kotlin.jvm.internal.ALambdaS911S0100000_27 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse r5 = (com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse) r5
            java.util.List r0 = r5.getCardList()
            java.lang.String r3 = "PlayletTabTestActivity$handleInsertSeries$2_invoke"
            if (r0 == 0) goto L40
            java.util.List r0 = r5.getCardList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L40
            X.032J r2 = new X.032J
            java.util.List r1 = r5.getCardList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 0
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r2)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r2.<init>()
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r3)
            X.0i8F r1 = new X.0i8F
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity r0 = (com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity) r0
            r1.<init>()
            r2.post(r1)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r2.<init>()
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r3)
            X.0i8G r1 = new X.0i8G
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity r0 = (com.ss.android.ugc.aweme.playlet.test.PlayletTabTestActivity) r0
            r1.<init>()
            r2.post(r1)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS911S0100000_27.invoke$71(kotlin.jvm.internal.ALambdaS911S0100000_27, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) throws JSONException {
        String message;
        Throwable th = (Throwable) obj;
        FetchUnifiedSettingRequest fetchUnifiedSettingRequest = (FetchUnifiedSettingRequest) aLambdaS911S0100000_27.l0;
        fetchUnifiedSettingRequest.getClass();
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoRequest) new FetchAbTestRequest());
        transaction.add((LegoRequest) new FetchAwemeSettingRequest());
        transaction.commit();
        JSONObject jSONObject = new JSONObject();
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        jSONObject.put("errorMsg", message);
        ApmAgent.monitorStatusRate("settings_v3_result", 1, jSONObject);
        FetchUnifiedSettingRequest.LIZJ(fetchUnifiedSettingRequest.a, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.route_monitor.ComponentType] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.route_monitor.ComponentType] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.route_monitor.ComponentType] */
    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Message message = (Message) obj;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 28 ? message.what == 100 : !(message.what != 159 || C1250890iY0.LIZLLL(message) == null)) {
            ((Ref.ObjectRef) aLambdaS911S0100000_27.l0).element = ComponentType.ACTIVITY;
        } else {
            int i = message.what;
            if (i == 115) {
                ((Ref.ObjectRef) aLambdaS911S0100000_27.l0).element = ComponentType.SERVICE;
            } else {
                if (i == 113) {
                    ((Ref.ObjectRef) aLambdaS911S0100000_27.l0).element = ComponentType.RECEIVER;
                }
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(INetwork iNetwork, int i) {
        super(1);
        this.$t = i;
        this.l0 = iNetwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ?? EmptyList;
        String uId;
        List list = (List) obj;
        FragmentActivity activity = ((F2fGroupEnterFragment) aLambdaS911S0100000_27.l0).getActivity();
        if (activity != null) {
            C1235960i9v c1235960i9v = (C1235960i9v) ViewModelProviders.of(activity).get(C1235960i9v.class);
            c1235960i9v.getClass();
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Face2FaceNotice face2FaceNotice = (Face2FaceNotice) obj2;
                    Intrinsics.checkNotNullParameter(face2FaceNotice, "<this>");
                    if (face2FaceNotice.getCouponStatus() == 0) {
                        arrayList2.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                EmptyList = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Face2FaceInviteUser froInviteUser = ((Face2FaceNotice) next).getFroInviteUser();
                    if (froInviteUser != null) {
                        uId = froInviteUser.getUId();
                    } else {
                        uId = null;
                    }
                    if (hashSet.add(uId)) {
                        EmptyList.add(next);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!EmptyList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
                Iterator it2 = EmptyList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(TuplesKt.to(it2.next(), Long.valueOf(jCurrentTimeMillis)));
                }
                arrayList.addAll(arrayList3);
            }
            List<Pair<Face2FaceNotice, Long>> list2 = c1235960i9v.a;
            if (list2 != null && !list2.isEmpty()) {
                synchronized (c1235960i9v.c) {
                    List<Pair<Face2FaceNotice, Long>> list3 = c1235960i9v.a;
                    if (list3 != null) {
                        list3.clear();
                    }
                }
            }
            c1235960i9v.a = arrayList;
            ((CopyOnWriteArrayList) c1235960i9v.b).addAll(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        List<String> listLIZJ;
        if (((Boolean) obj).booleanValue()) {
            ((UnConsumedFeedOptTask) aLambdaS911S0100000_27.l0).getClass();
            CacheEvaluator.LIZ.getClass();
            if (((Boolean) CacheEvaluator.LIZLLL.getValue()).booleanValue() && (listLIZJ = CacheEvaluator.LIZJ().LIZJ()) != null) {
                for (String str : listLIZJ) {
                    if (str.length() != 0) {
                        CacheEvaluator.LIZ.getClass();
                        if (CacheEvaluator.LIZJ().LIZLLL(str) <= System.currentTimeMillis()) {
                            CacheEvaluator.LIZJ().remove(str);
                        }
                    }
                }
            }
            if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
                ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0iH2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecommendFeedListRestoreService.LJIIIZ().LJIIIIZZ();
                    }
                });
                CommonFeedServiceImpl.LJJJ().LJIIIZ().LIZ(1);
            } else {
                CommonFeedServiceImpl.LJJJ().LJI().LIZ(1);
            }
            if (((Boolean) UnreadCacheChooseFirst.LIZ.getValue()).booleanValue()) {
                CommonFeedServiceImpl.LJJJ().LJIILL().LIZ(1);
            }
        } else {
            UnConsumedFeedOptTask unConsumedFeedOptTask = (UnConsumedFeedOptTask) aLambdaS911S0100000_27.l0;
            unConsumedFeedOptTask.getClass();
            if (UnConsumedFeedCacheSaveConfig.LIZ(32) && !unConsumedFeedOptTask.a) {
                unConsumedFeedOptTask.a = true;
                ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
                RunnableC1240500iHF runnableC1240500iHF = new Runnable() { // from class: X.0iHF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
                                CommonFeedServiceImpl.LJJJ().LJIIIZ().LIZ(32);
                            } else {
                                CommonFeedServiceImpl.LJJJ().LJI().LIZ(32);
                            }
                        }
                    }
                };
                Lazy lazy = UnConsumedFeedCacheFrontSaveConfig.LIZIZ;
                scheduledExecutor.scheduleWithFixedDelay(runnableC1240500iHF, ((C963150b3u) lazy.getValue()).LIZ(), ((C963150b3u) lazy.getValue()).LIZJ(), TimeUnit.SECONDS);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        ByteArrayOutputStream byteArrayOutputStream;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        File fileProvideFile = it.provideFile(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()));
        if (fileProvideFile.exists()) {
            InterfaceC1259680imB interfaceC1259680imB = (InterfaceC1259680imB) aLambdaS911S0100000_27.l0;
            FileInputStream fileInputStream = new FileInputStream(fileProvideFile);
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream, byteArrayOutputStream, 0, 2, null);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                        if (byteArray != null && interfaceC1259680imB != null) {
                            interfaceC1259680imB.onSuccess(byteArray);
                        }
                    } finally {
                        th = th;
                    }
                } finally {
                    th = th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.HostTemplateProviderHelper$loadTemplate$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                RuntimeException runtimeException = new RuntimeException("Script decode error!", e);
                if (interfaceC1259680imB != null) {
                    interfaceC1259680imB.onFailed(runtimeException.getMessage());
                }
            }
        } else if (it.getFileStream() != null) {
            InputStream fileStream = it.getFileStream();
            Intrinsics.checkNotNull(fileStream);
            InterfaceC1259680imB interfaceC1259680imB2 = (InterfaceC1259680imB) aLambdaS911S0100000_27.l0;
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(fileStream, byteArrayOutputStream, 0, 2, null);
                        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(fileStream, null);
                        if (byteArray2 != null && interfaceC1259680imB2 != null) {
                            interfaceC1259680imB2.onSuccess(byteArray2);
                        }
                    } finally {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.hos2.HostTemplateProviderHelper$loadTemplate$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                th = th;
                                CloseableKt.closeFinally(byteArrayOutputStream, th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = null;
                        }
                    }
                } finally {
                    th = th;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.hos2.HostTemplateProviderHelper$loadTemplate$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                RuntimeException runtimeException2 = new RuntimeException("Script decode error!", e2);
                if (interfaceC1259680imB2 != null) {
                    interfaceC1259680imB2.onFailed(runtimeException2.getMessage());
                }
            }
        } else {
            InterfaceC1259680imB interfaceC1259680imB3 = (InterfaceC1259680imB) aLambdaS911S0100000_27.l0;
            if (interfaceC1259680imB3 != null) {
                interfaceC1259680imB3.onFailed("file not find");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        long jCurrentTimeMillis = System.currentTimeMillis() + (((C2052107u8) PlayletOfflineCacheSetting.LIZIZ.getValue()).LIZIZ() * 1000);
        Aweme aweme = (Aweme) aLambdaS911S0100000_27.l0;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        boolean z = false;
        if (absolutePath != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            String str = File.separator;
            sb.append(str);
            sb.append("playlet_high_digg_restore");
            String string = sb.toString();
            File file = new File(string);
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(string + str + PlayletCenterHighDiggUtils.LIZIZ());
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                    fileOutputStream = null;
                    try {
                        try {
                            fileOutputStream2 = new FileOutputStream(file2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggUtils", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PlayletCenterHighDiggUtils", "createFile: " + e2.getMessage());
                }
                try {
                    Aweme.ADAPTER.encode((OutputStream) fileOutputStream2, (FileOutputStream) aweme);
                    com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(fileOutputStream2);
                    z = true;
                    PlayletCenterHighDiggUtils.LIZ().storeLong("high_digg_data_expire_time", jCurrentTimeMillis);
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggUtils", "cares7pla4", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PlayletCenterHighDiggUtils", "cacheRestorePlaylet: " + e.getMessage());
                    com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(fileOutputStream);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("storeAweme result: ");
                    sb2.append(z);
                    ALog.e("PlayletCenterHighDiggUtils", StringBuilderCache.release(sb2));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(fileOutputStream);
                    throw th;
                }
            } else {
                fileOutputStream = null;
                fileOutputStream2 = new FileOutputStream(file2);
                Aweme.ADAPTER.encode((OutputStream) fileOutputStream2, (FileOutputStream) aweme);
                com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(fileOutputStream2);
                z = true;
                PlayletCenterHighDiggUtils.LIZ().storeLong("high_digg_data_expire_time", jCurrentTimeMillis);
            }
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("storeAweme result: ");
        sb22.append(z);
        ALog.e("PlayletCenterHighDiggUtils", StringBuilderCache.release(sb22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS911S0100000_27 aLambdaS911S0100000_27, Object obj) {
        Function0 function0;
        int i;
        TimonPipeline timonPipeline = (TimonPipeline) obj;
        int i2 = 0;
        TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new ALogSystem((Application) aLambdaS911S0100000_27.l0), "SamplerSystem", false, (Function0) null, 12, (Object) null);
        int i3 = 0;
        if (C1244540iNl.LIZ && C1244540iNl.LIZJ) {
            timonPipeline.addSystem(CollectionsKt__CollectionsJVMKt.listOf(new NetSensitiveContentCacheSystem("NetSensitiveContentCacheSystem_Net_Detect")), "pipeline_root", false, (TimonSystem) new C1246140iQL("net_detect"));
            function0 = null;
            i = 12;
            TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new NetSensitiveContentCacheSystem(i3), "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        } else {
            function0 = null;
            i = 12;
            TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new NetSensitiveContentCacheSystem(i2), "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        }
        TimonPipeline.addSystem$default(timonPipeline, new TimonSystem() { // from class: X.0iOt
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "AsyncStackListSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                return true;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                if (!ConfigCenter.enable || !ConfigCenter.enableStack) {
                    return false;
                }
                C1245030iOY c1245030iOY = new C1245030iOY(StackManager.INSTANCE.getStackList());
                timonEntity.getClass();
                timonEntity.LIZ(C1245030iOY.class, c1245030iOY);
                return true;
            }
        }, "MakePrivacyEvent", false, function0, i, (Object) function0);
        if (C1244540iNl.LJ) {
            Function0 function02 = function0;
            TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new C1245060iOb((Application) aLambdaS911S0100000_27.l0), "MakePrivacyEvent", true, function02, 8, (Object) function02);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(C1243160iLX c1243160iLX, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1243160iLX;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$51(kotlin.jvm.internal.ALambdaS911S0100000_27 r13, java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS911S0100000_27.invoke$51(kotlin.jvm.internal.ALambdaS911S0100000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(RedPacketOverDuePanel redPacketOverDuePanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = redPacketOverDuePanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS911S0100000_27(UnConsumedFeedOptTask unConsumedFeedOptTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = unConsumedFeedOptTask;
    }
}
