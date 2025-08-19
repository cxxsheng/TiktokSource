package com.ss.android.ugc.aweme.goldbooster;

import X.AbstractC1143580fkv;
import X.C014T;
import X.C01Q1;
import X.C0WDG;
import X.C1103230ehq;
import X.C1107990epW;
import X.C1114100ezN;
import X.C1114170ezU;
import X.C1120510f9i;
import X.C1120570f9o;
import X.C1120800fAB;
import X.C1120950fAQ;
import X.C1122640fD9;
import X.C1126080fIh;
import X.C1126200fIt;
import X.C1126810fJs;
import X.C1133650fUu;
import X.C1133790fV8;
import X.C1133800fV9;
import X.C1134470fWE;
import X.C1137910fbm;
import X.C1138000fbv;
import X.C1138360fcV;
import X.C1138690fd2;
import X.C1138880fdL;
import X.C1138940fdR;
import X.C1138990fdW;
import X.C1139170fdo;
import X.C1139200fdr;
import X.C1139240fdv;
import X.C1139270fdy;
import X.C1139310fe2;
import X.C1139320fe3;
import X.C1139330fe4;
import X.C1139710feg;
import X.C1140810fgS;
import X.C1142460fj7;
import X.C1142560fjH;
import X.C1142800fjf;
import X.C1142830fji;
import X.C1142860fjl;
import X.C1142930fjs;
import X.C1142950fju;
import X.C1142960fjv;
import X.C1143060fk5;
import X.C1143210fkK;
import X.C1143790flG;
import X.C1144100fll;
import X.C1144210flw;
import X.C1144490fmO;
import X.C1144550fmU;
import X.C1144610fma;
import X.C1144680fmh;
import X.C1144740fmn;
import X.C1144800fmt;
import X.C1145170fnU;
import X.C1146310fpK;
import X.C1146370fpQ;
import X.C1146540fph;
import X.C1146650fps;
import X.C1146680fpv;
import X.C1150310fvm;
import X.C1152710fze;
import X.C1155940g4r;
import X.C1157360g79;
import X.C1160410gC4;
import X.C1179530ggu;
import X.C1383480lzr;
import X.C1495600ouh;
import X.C1532150pre;
import X.C19504711Co;
import X.C199400iz;
import X.C19AW;
import X.C2016107oK;
import X.C2016207oL;
import X.C462510HyA;
import X.C462600HyJ;
import X.C462610HyK;
import X.C503630JiI;
import X.C538640Kxf;
import X.C538690Kxk;
import X.C543870LEo;
import X.C779860Ubl;
import X.C835760Wjj;
import X.C963110b3q;
import X.C964440b5z;
import X.C968170bC0;
import X.C968703jm;
import X.C995703o8;
import X.C997103oM;
import X.InterfaceC1114110ezO;
import X.InterfaceC1114200ezX;
import X.InterfaceC1126030fIc;
import X.InterfaceC1131910fS6;
import X.InterfaceC1131980fSD;
import X.InterfaceC1132140fST;
import X.InterfaceC1132220fSb;
import X.InterfaceC1132390fSs;
import X.InterfaceC1138020fbx;
import X.InterfaceC1142650fjQ;
import X.InterfaceC1142790fje;
import X.InterfaceC1142820fjh;
import X.InterfaceC1142870fjm;
import X.InterfaceC1142880fjn;
import X.InterfaceC1142890fjo;
import X.InterfaceC1142920fjr;
import X.InterfaceC1145280fnf;
import X.InterfaceC1146120fp1;
import X.InterfaceC1151290fxM;
import X.InterfaceC1525430pgo;
import X.InterfaceC462620HyL;
import X.InterfaceC518780KGb;
import X.InterfaceC549280LZj;
import X.InterfaceC968180bC1;
import X.RunnableC1146040fot;
import X.RunnableC436420GxB;
import X.ViewOnClickListenerC1143500fkn;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.netx.weaknet.BizErrorMonitorHandler;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcessor;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgePlatformDataProcessorHolder;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePendantReportServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.draw.ab.FixCommentDialogConflictAb;
import com.ss.android.ugc.aweme.experiment.ColdStartGoldBoosterOptExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineWatchTimeTaskExp;
import com.ss.android.ugc.aweme.experiment.PendantSceneInitStrategyExperiment;
import com.ss.android.ugc.aweme.experiment.PendantThreadOptExperiment;
import com.ss.android.ugc.aweme.experiment.RetainDialogFinishOpt;
import com.ss.android.ugc.aweme.experiment.RewardAdPreloadExperiment;
import com.ss.android.ugc.aweme.experiment.TaskPageViewFrameLinkOptExperiment;
import com.ss.android.ugc.aweme.experiment.TaskPageViewFrameOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BubbleInfo;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrPredictExperiment;
import com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardCallback;
import com.ss.android.ugc.aweme.goldbooster.diggtask.DiggTaskManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame;
import com.ss.android.ugc.aweme.goldbooster.entrance.MoneyGrowthEntranceManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.TipsFrame;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.DowngradeEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager;
import com.ss.android.ugc.aweme.goldbooster.feedguide.FeedGuideManager;
import com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushHandler;
import com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushManager;
import com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager;
import com.ss.android.ugc.aweme.goldbooster.newbie.NewbiePopupManager;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupInterceptor;
import com.ss.android.ugc.aweme.goldbooster.red_packet.CloseAlienationPendantDialog;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager;
import com.ss.android.ugc.aweme.goldbooster.runnable.AbsNetworkRequestRunnable;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MFTaskPageComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFPendantGroup;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFTaskPageComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageAnchorManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.goldbooster.taskpage.coldstart.PendantViewPreCreateTask;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.aweme.goldbooster.timertask.WatchTimeTask;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.goldbooster_api.DefaultAdCommentServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService;
import com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.IGoldAbility;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IEntranceDataSource;
import com.ss.android.ugc.aweme.goldbooster_api.experiment.IncentivePopupExperiment;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterModel;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterTextConfig;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterViewContent;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.StationLetterViewContent;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupExperiment;
import com.ss.android.ugc.aweme.jsb.utils.ClearOpenRedPacketUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.luckycat.LuckyCatProxy;
import com.ss.android.ugc.aweme.luckycat.ui.RetainDialog;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import com.ss.android.ugc.aweme.networkpartner.ProbeVersionInterceptor;
import com.ss.android.ugc.aweme.pendant_bubble_tips.PendantBubbleTipsManager;
import com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch;
import com.ss.android.ugc.aweme.service.IToolAB;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.task.UnLoginAwardTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tool.impl.defaultimpl.ToolABDefaultImpl;
import com.ss.android.ugc.aweme.top.right.TopRightEntranceServiceDummy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicFeedModule;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class GoldBoosterServiceImpl implements IGoldBoosterService {
    public static final C1142830fji Companion = new Object() { // from class: X.0fji
    };
    public static final ConcurrentHashMap<Class<? extends IGoldAbility>, IGoldAbility> goldAbilityMap;
    public static boolean isFromMultipleContent;
    public static volatile boolean lastGoldContainerStatus;
    public static final Lazy<MFTaskPageComponent> mfTaskPageComponent$delegate;
    public static final Lazy<MPFGoldBoosterGroup> mpfGoldBoosterGroup$delegate;
    public static final Lazy<MPFPendantGroup> mpfPendantGroup$delegate;
    public final Map<String, String> audioWhiteSet;
    public Disposable createDisposable;
    public Disposable destroyDisposable;
    public volatile boolean hasDoTryInit;
    public volatile int initCount;
    public final Object initLock;
    public boolean isLuckyBagEnableCache;
    public volatile Boolean isRegisterAbilityCache;
    public boolean isRetainDialogFinishActivity;
    public boolean isRetainDialogShouldShow;
    public String launchMethod;
    public ConcurrentHashMap<String, InterfaceC1138020fbx> listenerMap;
    public boolean luckyBagEnableResult;
    public BehaviorSubject<Boolean> luckyCatFragmentSubject;
    public InterfaceC1142920fjr luckyCatScanCallback;
    public BehaviorSubject<Boolean> luckyCatTaskPagePreShowSubject;
    public BehaviorSubject<Boolean> luckyCatVisibleSubject;
    public volatile boolean mIsInit;
    public InterfaceC462620HyL mPraiseDialogCallback;
    public C835760Wjj mRetainDialogModel;
    public final PublishSubject<String> settingSubject;
    public InterfaceC1142820fjh shakeDetector;
    public Disposable stopDisposable;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean enableColdStartLuckyBagEntranceOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public LegoTask getTaskPagePreloadTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isShoppingPendantPerformanceOptExp() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void onBindMobileSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void onModifyMobileSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void registerLuckyCatSDKApplication() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void startTimer() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void stopTimer() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void tryLoadCatPlugin(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void updateAppSettings(JSONObject settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public ICoinAwardExitService getCoinAwardExitService() {
        return CoinAwardExitService.LIZ;
    }

    public final Disposable getCreateDisposable() {
        return this.createDisposable;
    }

    public final Disposable getDestroyDisposable() {
        return this.destroyDisposable;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean getDiggTaskRequestStatus() {
        return DiggTaskManager.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean getDiggTaskToastStatus() {
        return DiggTaskManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean getIsFromMultipleContent() {
        return isFromMultipleContent;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getLaunchMethod() {
        return this.launchMethod;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public InterfaceC1132140fST getPendantBubbleTipsManager() {
        return PendantBubbleTipsManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public InterfaceC1131910fS6 getPlayerStatusProxy() {
        return C968703jm.LIZ;
    }

    public final Disposable getStopDisposable() {
        return this.stopDisposable;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public InterfaceC1126030fIc getToastService() {
        return C1126080fIh.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public InterfaceC1142890fjo getWatchVideoService() {
        return new InterfaceC1142890fjo() { // from class: X.0fjk
            @Override // X.InterfaceC1142890fjo
            public final HomepageWatchVideoManager LIZ() {
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isRetainDialogFinishActivity() {
        return this.isRetainDialogFinishActivity;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isRetainDialogShouldShow() {
        return this.isRetainDialogShouldShow;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public BehaviorSubject<Boolean> luckyCatFragmentChange() {
        return this.luckyCatFragmentSubject;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public BehaviorSubject<Boolean> luckyCatTaskPagePreShowChange() {
        return this.luckyCatTaskPagePreShowSubject;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public BehaviorSubject<Boolean> luckyCatVisibleChange() {
        return this.luckyCatVisibleSubject;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean pendantViewHasPreCreated() {
        return PendantViewPreCreateTask.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setTaskPageOptIsNewUser() {
        TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public PublishSubject<String> settingSubject() {
        return this.settingSubject;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void startAlienationTask() {
        RedPacketForLoginManager.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void tryShowPolarisDialog() {
        LuckyDogSDK.tryShowSDKDialog();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public BehaviorSubject<HashSet<String>> blockedRoomIdChange() {
        C1107990epW.LIZIZ();
        return C1107990epW.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean enableTaskPageViewFrameOpt() {
        return TaskPageViewFrameOptExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getActivityPopupWatchVideoRegistryId() {
        C19504711Co c19504711Co = C19504711Co.LIZ;
        return "ActivityPopupWatchVideoRegistry";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public C1133650fUu getBarResponse() {
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        return ProcessBarManager.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Interceptor getFeedProbeInterceptor() {
        return new ProbeVersionInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getFloatPendantUrl() {
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        return ProcessBarManager.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Gson getLuckyCatGson() {
        Gson gson = C1145170fnU.LIZ;
        Intrinsics.checkNotNullExpressionValue(gson, "<get-luckyGson>(...)");
        return gson;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public ILuckyHostDependApi getLuckyHostDepend() {
        return new C1144100fll();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public C19AW getMainPageChangeProxy() {
        return new C1146540fph();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Interceptor getPopupInterceptor() {
        return new PopupInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public QUIModule getTakeMusicButton() {
        return new TakeMusicFeedModule();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isCanUploadInviteCode() {
        return C1142860fjl.LIZ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isCoinTipsShowing() {
        TransmitHandler transmitHandler = UnLoginAwardTask.LIZ;
        return UnLoginAwardTask.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isLuckyCatEnable() {
        return !TimeLockRuler.isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isUnLoginActive() {
        TransmitHandler transmitHandler = UnLoginAwardTask.LIZ;
        return UnLoginAwardTask.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void onDeviceRegister() {
        DowngradeTriggerServiceImpl.LJI().onDeviceRegister();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void openLoginPage() {
        RedPacketForLoginManager.LJI(null, null);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public PublishSubject<C1139710feg<C1133650fUu>> processBarResponse() {
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        return ProcessBarManager.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public AbsBaseInnerPushHandler provideStationLetterPushHandler() {
        return new StationLetterPushHandler();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean checkTaskPageNotNull() {
        if (getMPFGoldBoosterGroup().f.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean enablePendantThreadOpt() {
        Lazy lazy = PendantThreadOptExperiment.LIZ;
        return ((Boolean) PendantThreadOptExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public View getBottomLuckyEntranceView() {
        return getMPFGoldBoosterGroup().f.d;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getEntranceFrameManagerEnterFrom() {
        ITaskPage taskPage = getTaskPage();
        if (taskPage != null) {
            return taskPage.getEntranceFrameManagerEnterFrom();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getGoldContainerTaskUrl() {
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        return C1139320fe3.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public int[] getLuckyBagLocation() {
        return getMPFGoldBoosterGroup().f.f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Pair<Integer, String> getLuckyCatVersionInfo() {
        return new Pair<>(890100, "8.87.0-rc.5");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public BaseComponent<ViewModel> getMFTaskPageComponent() {
        Companion.getClass();
        return mfTaskPageComponent$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public MPFGoldBoosterGroup getMPFGoldBoosterGroup() {
        Companion.getClass();
        return mpfGoldBoosterGroup$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public MPFPendantGroup getMPFPendantGroup() {
        Companion.getClass();
        return mpfPendantGroup$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public List<String> getOpenRedPacketStoreKeys() {
        return (CopyOnWriteArrayList) ClearOpenRedPacketUtils.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public int getRightTopLuckyBagResource() {
        if (C1139240fdv.LIZ()) {
            return R.drawable.__res_0x7f08233d;
        }
        return R.drawable.__res_0x7f08493c;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public ITaskPage getTaskPage() {
        return getMPFGoldBoosterGroup().f.b;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean hasMotionListener() {
        return !this.listenerMap.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void inactivationContainer() {
        C1143790flG c1143790flG = getMPFGoldBoosterGroup().f.b;
        if (c1143790flG != null) {
            c1143790flG.LJFF = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isGoldContainerOpen() {
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        return C1139320fe3.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isInterceptClickEvent() {
        if (RedPacketForLoginManager.LJFF() && !RedPacketForLoginManager.LJFF) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isShowAlienationPendant() {
        Keva keva = RedPacketForLoginManager.LIZ;
        return !Intrinsics.areEqual(RedPacketForLoginManager.LJII, "online");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isTaskPageRewardAdPreloadEnable() {
        Lazy lazy = RewardAdPreloadExperiment.LIZ;
        return ((Boolean) RewardAdPreloadExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isTaskTabPageVisible() {
        ITaskPage taskPage = getTaskPage();
        if (taskPage != null) {
            return taskPage.isTaskTabVisible();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void stopShakeSensor() {
        InterfaceC1142820fjh interfaceC1142820fjh = this.shakeDetector;
        if (interfaceC1142820fjh != null) {
            interfaceC1142820fjh.stop();
        }
        this.listenerMap.clear();
    }

    private final InterfaceC462620HyL getPraiseDialogActionCallback() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (InterfaceC462620HyL) callScope.getCallResult().value;
    }

    private final InterfaceC1142650fjQ getPraiseDialogConfig() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (InterfaceC1142650fjQ) callScope.getCallResult().value;
    }

    private final void registerAbility() {
        register(InterfaceC1132220fSb.class, new InterfaceC1132220fSb() { // from class: X.0fSO
            public static final Set<Integer> LIZIZ = new LinkedHashSet();
            public static final Set<Integer> LIZJ = new LinkedHashSet();

            @Override // X.InterfaceC1132220fSb
            public final void LIZ(int i) {
                Set<Integer> set = LIZJ;
                if (set.contains(Integer.valueOf(i))) {
                    return;
                }
                set.add(Integer.valueOf(i));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("style", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_video_pendant_widget_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "techMobWidgetShow", "(I)V", "0");
            }

            @Override // X.InterfaceC1132220fSb
            public final void LIZJ(String enterFrom) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
                if (iGoldBoosterService != null && iGoldBoosterService.isLuckyCatEnable()) {
                    if (!iGoldBoosterService.widgetEnable()) {
                        LJ("widget_disable", enterFrom, false);
                        return;
                    } else {
                        LJ("", enterFrom, true);
                        return;
                    }
                }
                LJ("teen_mode", enterFrom, false);
            }

            @Override // X.InterfaceC1132220fSb
            public final void LIZLLL(int i) {
                Set<Integer> set = LIZIZ;
                if (set.contains(Integer.valueOf(i))) {
                    return;
                }
                set.add(Integer.valueOf(i));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("widget_style", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_video_pendant_widget_style", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "techMobWidgetStyle", "(I)V", "0");
            }

            public static void LJ(String str, String str2, boolean z) {
                int i;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("visible", i);
                eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_video_pendant_tech_visible", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.PendantTechMobHelper", "mobPendantShow", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
            }
        });
        register(InterfaceC1131980fSD.class, TaskPageAnchorManager.LIZ);
        register(InterfaceC1132390fSs.class, C1134470fWE.LIZ);
    }

    private final void registerBizProcessor() {
        BizErrorMonitorHandler bizErrorMonitorHandler = BizErrorMonitorHandler.LIZIZ;
        InterfaceC1142790fje<InterfaceC1142880fjn> interfaceC1142790fje = new InterfaceC1142790fje<InterfaceC1142880fjn>() { // from class: X.0fjc
            @Override // X.InterfaceC1142790fje
            public final C1142780fjd LIZ(InterfaceC1142880fjn interfaceC1142880fjn) {
                InterfaceC1142880fjn response = interfaceC1142880fjn;
                Intrinsics.checkNotNullParameter(response, "response");
                return new C1142780fjd(response.getErrorCode(), response.getErrorMsg());
            }
        };
        bizErrorMonitorHandler.getClass();
        ((ConcurrentHashMap) BizErrorMonitorHandler.LIZ.getValue()).put(InterfaceC1142880fjn.class, interfaceC1142790fje);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void clearPendantClientAiKeva() {
        DylitePendantOhrComponent dylitePendantOhrComponentLJ = getMPFPendantGroup().LJ();
        if (((Boolean) dylitePendantOhrComponentLJ.c.getValue()).booleanValue()) {
            dylitePendantOhrComponentLJ.LLI().clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public View getIconFrameView() {
        AbstractC1143580fkv abstractC1143580fkvLIZ;
        ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn = getMPFGoldBoosterGroup().f.c;
        if (viewOnClickListenerC1143500fkn != null && (abstractC1143580fkvLIZ = viewOnClickListenerC1143500fkn.LIZ(IconFrame.class)) != null) {
            return abstractC1143580fkvLIZ.LIZJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean innerPushEnable() {
        int iLIZ;
        C1133800fV9 c1133800fV9LJFF;
        int i = C1133790fV8.LIZ;
        C1133650fUu c1133650fUu = ProcessBarManager.LIZLLL;
        if (c1133650fUu != null && (c1133800fV9LJFF = c1133650fUu.LJFF()) != null) {
            iLIZ = c1133800fV9LJFF.LIZ();
        } else {
            iLIZ = 0;
        }
        return C1133790fV8.LIZ(iLIZ, PolarisKevaHelper.LIZ("key_inner_push_enable", 0));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isHomePageOhrPredict() {
        IPendantConfig iPendantConfig;
        if (!DylitePendantOhrPredictExperiment.LIZIZ() || (iPendantConfig = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class)) == null || iPendantConfig.isPendantFold()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isLuckyBagBubbleShowing() {
        getMPFGoldBoosterGroup().f.getClass();
        C1140810fgS.LIZ.getClass();
        DuxPopover duxPopover = C1140810fgS.LIZIZ;
        if (duxPopover != null) {
            return duxPopover.isShowing();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isMatchPendantDelayStrategy() {
        if (((Number) PendantSceneInitStrategyExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isPendantDelayCreating() {
        if (C995703o8.LIZJ && ((Number) PendantSceneInitStrategyExperiment.LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isPlusEntrance() {
        IToolAB iToolABLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolAB.class, false);
        if (serviceFromMap != null) {
            iToolABLIZ = (IToolAB) serviceFromMap;
        } else {
            iToolABLIZ = ToolABDefaultImpl.LIZ();
        }
        iToolABLIZ.showPlusEntrance();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void mobLuckycatWidgetLaunchShowEvent() {
        if (DylitePendantOhrPredictExperiment.LIZIZ()) {
            DylitePendantOhrComponent dylitePendantOhrComponentLJ = getMPFPendantGroup().LJ();
            dylitePendantOhrComponentLJ.getClass();
            Task.callInBackground(new ACallableS406S0100000_19(dylitePendantOhrComponentLJ, 34));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean mockPoorDevice() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_gold_booster", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("key_gold_mock_poor_device", false);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean needDelayStartCount() {
        VideoCountPresenter videoCountPresenter;
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if ((iVideoPendantLIZIZ instanceof VideoCountPresenter) && (videoCountPresenter = (VideoCountPresenter) iVideoPendantLIZIZ) != null && videoCountPresenter.LLZZ() != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public List<String> provideContainerGeckoChannels() {
        List<String> listLIZ;
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        C1139310fe2 c1139310fe22 = C1139320fe3.LIZ;
        if (c1139310fe22.LIZJ() && (listLIZ = c1139310fe22.LIZ()) != null) {
            return listLIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void registerInviteCodeIDLXBridge() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void startRunningNormalTask() {
        C995703o8.LIZJ = false;
        while (true) {
            Queue<Function0<Unit>> queue = C995703o8.LIZ;
            if (!queue.isEmpty()) {
                Function0 function0 = (Function0) ((LinkedList) queue).poll();
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean tryHideMoneyGrowthFragment() {
        C1143790flG c1143790flG = getMPFGoldBoosterGroup().f.b;
        if (c1143790flG != null) {
            return c1143790flG.tryHideMoneyGrowthFragment();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void tryInit() {
        this.hasDoTryInit = true;
        if (this.mIsInit) {
            return;
        }
        if (C199400iz.LIZ()) {
            initLocked();
        } else {
            init();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean widgetEnable() {
        int iLIZLLL;
        C1133800fV9 c1133800fV9LJFF;
        int i = C1133790fV8.LIZ;
        C1133650fUu c1133650fUu = ProcessBarManager.LIZLLL;
        if (c1133650fUu != null && (c1133800fV9LJFF = c1133650fUu.LJFF()) != null) {
            iLIZLLL = c1133800fV9LJFF.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        return C1133790fV8.LIZ(iLIZLLL, C1133790fV8.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0fji] */
    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        mpfGoldBoosterGroup$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(267));
        mpfPendantGroup$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(268));
        mfTaskPageComponent$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(266));
        goldAbilityMap = new ConcurrentHashMap<>();
    }

    private final void forDebug() {
        Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(365), 52));
    }

    private final void initLocked() {
        if (!this.mIsInit) {
            synchronized (this.initLock) {
                if (!this.mIsInit && this.initCount == 0) {
                    this.initCount++;
                    init();
                    this.initCount--;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void actionAfterAgreePrivacyPolicy() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_agree_privacy_policy", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "actionAfterAgreePrivacyPolicy", "()V", "0");
        DowngradeTriggerServiceImpl.LJI().LJFF();
        InterfaceC1132220fSb interfaceC1132220fSb = (InterfaceC1132220fSb) GoldService.INSTANCE.query(InterfaceC1132220fSb.class);
        if (interfaceC1132220fSb != null) {
            interfaceC1132220fSb.LIZJ("after_privacy");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void doPreloadTask() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadForTaskPageWhenLaunch() called; hasPreloadWhenLaunch = ");
        sb.append(C1142930fjs.LIZ);
        ALog.i("TaskPagePreloadHelper", StringBuilderCache.release(sb));
        if (!C1142930fjs.LIZ) {
            C1142930fjs.LIZ = true;
            Task.callInBackground(new Callable() { // from class: X.0fdS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    bulletSdk.ensureDefaultBidReady(appContextManager.getApplicationContext());
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJIIIZ();
                    PreloadV2.LIZLLL(appContextManager.getApplicationContext());
                    Lazy lazy = TaskPagePrefetch.a;
                    ALog.i("TaskPagePrefetch", "prefetchWhenBoot() called;");
                    if (TaskPagePrefetch.c.length() == 0) {
                        TaskPagePrefetch.LIZ("launch_prefetch");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean enableColdStartGoldBoosterOpt() {
        Lazy lazy = ColdStartGoldBoosterOptExperiment.LIZ;
        if (((Boolean) ColdStartGoldBoosterOptExperiment.LIZ.getValue()).booleanValue() && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && !PendantViewPreCreateTask.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void eraseLuckyBagBottomStyle() {
        TipsFrame tipsFrame;
        IEntranceTaskManager iEntranceTaskManagerLIZ = DowngradeEntranceTaskManager.LIZ();
        if (iEntranceTaskManagerLIZ != null) {
            iEntranceTaskManagerLIZ.updateTask(null, null);
        }
        ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn = getMPFGoldBoosterGroup().f.c;
        if (viewOnClickListenerC1143500fkn != null && (tipsFrame = (TipsFrame) viewOnClickListenerC1143500fkn.LIZ(TipsFrame.class)) != null) {
            tipsFrame.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Bundle getProgressBarClickEventClientAiParams() {
        String str;
        if (DylitePendantOhrPredictExperiment.LIZIZ()) {
            int iLLII = getMPFPendantGroup().LJ().LLII();
            String str2 = ProfileManager.VERSION;
            if (iLLII == 1) {
                str = "0";
            } else if (iLLII != 2) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            Bundle bundle = new Bundle();
            if (!DylitePendantOhrComponent.LLIIJLIL()) {
                str2 = "0";
            }
            bundle.putString("show_side", str2);
            bundle.putString("click_hand", str);
            return bundle;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isLuckyBagVisible() {
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        mPFTaskPageComponent.getClass();
        C1140810fgS c1140810fgS = C1140810fgS.LIZ;
        View btnEntranceInTopRight = mPFTaskPageComponent.d;
        c1140810fgS.getClass();
        if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
            btnEntranceInTopRight = TopRightEntranceServiceDummy.LIZ().getBtnEntranceInTopRight();
        }
        if (btnEntranceInTopRight != null && btnEntranceInTopRight.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean luckyBagEnable() {
        int iLIZIZ;
        C1133800fV9 c1133800fV9LJFF;
        if (this.isLuckyBagEnableCache) {
            return this.luckyBagEnableResult;
        }
        this.isLuckyBagEnableCache = true;
        int i = C1133790fV8.LIZ;
        C1133650fUu c1133650fUu = ProcessBarManager.LIZLLL;
        if (c1133650fUu != null && (c1133800fV9LJFF = c1133650fUu.LJFF()) != null) {
            iLIZIZ = c1133800fV9LJFF.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        boolean zLIZIZ = C1133790fV8.LIZIZ(iLIZIZ);
        this.luckyBagEnableResult = zLIZIZ;
        return zLIZIZ;
    }

    public final void onShake() {
        Iterator<Map.Entry<String, InterfaceC1138020fbx>> it = this.listenerMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onShake();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public float queryInitialPositionY() {
        DylitePendantOhrComponent dylitePendantOhrComponentLJ = getMPFPendantGroup().LJ();
        float fFloatValue = ((Number) dylitePendantOhrComponentLJ.a.getValue()).floatValue();
        if (dylitePendantOhrComponentLJ.LLIIJI()) {
            fFloatValue = dylitePendantOhrComponentLJ.LLI().getFloat("current_y", 0.0f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryInitialPositionY is called, result = ");
        sb.append(fFloatValue);
        ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb));
        return fFloatValue;
    }

    public final void reportRewardCommentPopShowFailedEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", 11);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "lynx failed");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reward_comment_pop_show_failed", jSONObject, "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "reportRewardCommentPopShowFailedEvent", "()V", "0");
    }

    public GoldBoosterServiceImpl() {
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.luckyCatVisibleSubject = behaviorSubjectCreateDefault;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.luckyCatFragmentSubject = behaviorSubjectCreateDefault2;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.luckyCatTaskPagePreShowSubject = behaviorSubjectCreateDefault3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("luckycat_happy_walk", "walk_for_gold");
        linkedHashMap.put("luckycat_happy_meal", "eat_for_gold");
        linkedHashMap.put("aweme_novel", "");
        this.audioWhiteSet = linkedHashMap;
        this.initLock = new Object();
        this.listenerMap = new ConcurrentHashMap<>();
        this.launchMethod = "";
        this.mPraiseDialogCallback = new InterfaceC462620HyL() { // from class: X.0fkB
            /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
            @Override // X.InterfaceC462620HyL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C453170Hj6 r7) throws org.json.JSONException {
                /*
                    r6 = this;
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r1 = r0.getCurrentActivity()
                    r5 = 1
                    r4 = 0
                    if (r1 == 0) goto L18
                    boolean r0 = r1.isFinishing()
                    if (r0 != r5) goto L18
                    com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl r1 = r6.LIZ
                    java.lang.String r0 = "currentActivity is finishing"
                    r1.sendPraiseDialogCallbackEvent(r4, r0)
                    return
                L18:
                    X.0fkC r0 = X.C1143130fkC.LIZ
                    if (r0 != 0) goto L27
                    X.0fkC r0 = new X.0fkC
                    r0.<init>()
                    X.C1143130fkC.LIZ = r0
                    X.0fkC r0 = X.C1143130fkC.LIZ
                    if (r0 == 0) goto L29
                L27:
                    X.C1143130fkC.LIZIZ = r7
                L29:
                    com.ss.android.ugc.aweme.praisedialog.PraiseDialog r3 = new com.ss.android.ugc.aweme.praisedialog.PraiseDialog
                    r3.<init>()
                    r2 = 0
                    if (r1 == 0) goto L46
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity
                    if (r0 == 0) goto L46
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto L46
                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                    if (r1 == 0) goto L46
                    androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
                    java.lang.String r0 = "PraiseDialog"
                    r3.showNow(r1, r0)
                L46:
                    android.app.Dialog r0 = r3.getDialog()
                    if (r0 == 0) goto L58
                    boolean r0 = r0.isShowing()
                    if (r0 != r5) goto L58
                    com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl r0 = r6.LIZ
                    r0.sendPraiseDialogCallbackEvent(r5, r2)
                    return
                L58:
                    com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl r1 = r6.LIZ
                    java.lang.String r0 = "tryShowPraiseDialog fail"
                    r1.sendPraiseDialogCallbackEvent(r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1143120fkB.LIZ(X.0Hj6):void");
            }
        };
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.settingSubject = publishSubjectCreate;
        this.isRetainDialogShouldShow = true;
        this.luckyBagEnableResult = true;
    }

    private final void addPrefetchProcessor() {
        PrefetchProcessor.EnvConfigurator envConfiguratorInitWith = PrefetchProcessor.Companion.initWith("lucky_page");
        envConfiguratorInitWith.setConfigProvider(new IConfigProvider() { // from class: X.02kF
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                boolean z;
                String strLIZ;
                synchronized (C716702kE.LIZ) {
                    String str = C716702kE.LIZIZ;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        strLIZ = C716702kE.LIZIZ;
                    } else {
                        strLIZ = C716702kE.LIZ();
                    }
                }
                if (strLIZ != null) {
                    return CollectionsKt__CollectionsJVMKt.listOf(strLIZ);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        envConfiguratorInitWith.setNetworkExecutor(new INetworkExecutor() { // from class: X.0I7u
            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void get(String url, Map<String, String> headers, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                c465650I7s.get(strAddCommonParams, headers, callback);
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void get(String url, Map<String, String> headers, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                c465650I7s.getClass();
                INetworkExecutor.DefaultImpls.get(c465650I7s, strAddCommonParams, headers, true, map, callback);
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                c465650I7s.post(strAddCommonParams, headers, mimeType, body, callback);
            }

            @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
            public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                c465650I7s.getClass();
                INetworkExecutor.DefaultImpls.post(c465650I7s, strAddCommonParams, headers, mimeType, body, true, map, callback);
            }
        });
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        envConfiguratorInitWith.setWorkerExecutor((Executor) iOExecutor);
        PrefetchProcessor processor = envConfiguratorInitWith.apply();
        Intrinsics.checkNotNullParameter(processor, "processor");
        C1143060fk5.LIZ.put("lucky_page", processor);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Register Processor: ");
        sb.append(processor);
        sb.append(" For Business: ");
        sb.append("lucky_page");
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean checkAndTryInit() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAndTryInit() 执行，hasDoTryInit = ");
        sb.append(this.hasDoTryInit);
        sb.append(' ');
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
        if (C199400iz.LIZ() && this.hasDoTryInit) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAndTryInit() 尝试执行初始化，mIsInit = ");
            sb2.append(this.mIsInit);
            sb2.append(' ');
            ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb2));
            initLocked();
        }
        return this.mIsInit;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getPendantClientAiInfo() {
        DylitePendantOhrComponent dylitePendantOhrComponentLJ = getMPFPendantGroup().LJ();
        dylitePendantOhrComponentLJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n 实验命中情况：dylite_home_page_ohr_predict = ");
        sb.append(DylitePendantOhrPredictExperiment.LIZ());
        sb.append("\n\n 用户是否拖拽 isDragUp = ");
        sb.append(dylitePendantOhrComponentLJ.LLIIJI());
        sb.append("\n 挂件是否在右侧：realStayOnRight = ");
        sb.append(DylitePendantOhrComponent.LLIIJLIL());
        sb.append("\n【端智能服务】 \n 实时手：lastPredictResult = ");
        sb.append(dylitePendantOhrComponentLJ.LLII());
        sb.append("\n\n 惯用手：mostUsedHand = ");
        sb.append(dylitePendantOhrComponentLJ.LLIIIL());
        sb.append("\n\n 方便手：recentlyUsedHand = ");
        sb.append(dylitePendantOhrComponentLJ.LLI().getInt("recentlyUsedHand", 0));
        sb.append("+ \n 上个app生命周期内最频繁使用的手：lastSessionMostUserHand = ");
        sb.append(dylitePendantOhrComponentLJ.LLIIII());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void preloadInstance() {
        IPendantReportService iPendantReportServiceLIZ;
        Integer numLIZ;
        getCoinAwardExitService().LIZIZ();
        IPendantGrayService iPendantGrayService = (IPendantGrayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPendantGrayService.class));
        if (iPendantGrayService != null) {
            iPendantGrayService.isPendantSetGray();
        }
        if (!C1138880fdL.LIZIZ.LIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantReportService.class, false);
            if (serviceFromMap != null) {
                iPendantReportServiceLIZ = (IPendantReportService) serviceFromMap;
            } else {
                iPendantReportServiceLIZ = DowngradePendantReportServiceImpl.LIZ();
            }
            IPendantTypeService iPendantTypeService = (IPendantTypeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPendantTypeService.class));
            if (iPendantTypeService != null) {
                numLIZ = iPendantTypeService.LIZ();
            } else {
                numLIZ = null;
            }
            iPendantReportServiceLIZ.setEarnEcomCoinStatus(numLIZ);
            IPendantTypeService iPendantTypeService2 = (IPendantTypeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPendantTypeService.class));
            if (iPendantTypeService2 != null) {
                iPendantTypeService2.LJIIIZ();
            }
        }
        InterfaceC518780KGb.LIZ.getClass();
        InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
        if (interfaceC518780KGbLIZ != null) {
            ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ("client_local_cache");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void storeLuckyBagLocation() {
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        mPFTaskPageComponent.getClass();
        C1140810fgS c1140810fgS = C1140810fgS.LIZ;
        View btnEntranceInTopRight = mPFTaskPageComponent.d;
        c1140810fgS.getClass();
        if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
            btnEntranceInTopRight = TopRightEntranceServiceDummy.LIZ().getBtnEntranceInTopRight();
        }
        int[] iArr = new int[2];
        if (btnEntranceInTopRight != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(btnEntranceInTopRight, iArr);
            iArr[0] = iArr[0] + (btnEntranceInTopRight.getWidth() / 2);
            iArr[1] = iArr[1] + (btnEntranceInTopRight.getHeight() / 2);
        }
        mPFTaskPageComponent.f = iArr;
    }

    private final void initNovelAudioPageChange() {
        Disposable disposable = this.createDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        this.createDisposable = appMonitor.getActivityCreatedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 89), 52));
        this.createDisposable = appMonitor.getActivityStartedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 90), 52));
        Disposable disposable2 = this.stopDisposable;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
        this.stopDisposable = appMonitor.getActivityStoppedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 91), 52));
        Disposable disposable3 = this.destroyDisposable;
        if (disposable3 != null && (!disposable3.isDisposed())) {
            disposable3.dispose();
        }
        this.destroyDisposable = appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 92), 52));
    }

    private final void registerIDLXBridge() {
        ALog.w("GoldBoosterServiceImpl", "registerIDLXBridge");
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerIDLMethod(C1146310fpK.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1138360fcV.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1146370fpQ.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1144610fma.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C538690Kxk.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C538640Kxf.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1120950fAQ.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1142460fj7.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1144550fmU.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1495600ouh.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1126200fIt.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1144490fmO.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1138990fdW.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1139200fdr.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1144800fmt.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1144740fmn.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1138690fd2.class, XBridgePlatformType.ALL, "DEFAULT");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String clearBigRedPacketSP() {
        C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", false);
        C1150310fvm.LIZ().LJII("is_first_compensate_big_red_packet", true);
        StringBuilder sb = new StringBuilder("客户端频控：\n");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_had_try_show_big_red_packet = ");
        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
        Boolean bool = Boolean.FALSE;
        sb2.append(c1150310fvmLIZ.LIZLLL("key_had_try_show_big_red_packet", bool));
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("is_first_compensate_big_red_packet = ");
        sb3.append(C1150310fvm.LIZ().LIZLLL("is_first_compensate_big_red_packet", bool));
        sb3.append('\n');
        sb.append(StringBuilderCache.release(sb3));
        List<String> openRedPacketStoreKeys = GoldBoosterDowngradeImpl.LIZ().getOpenRedPacketStoreKeys();
        if (openRedPacketStoreKeys != null && (!openRedPacketStoreKeys.isEmpty())) {
            sb.append("\n任务页频控：\n");
            for (String str : openRedPacketStoreKeys) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("清空前：");
                sb4.append(str);
                sb4.append(" = ：");
                C1150310fvm c1150310fvmLIZ2 = C1150310fvm.LIZ();
                Boolean bool2 = Boolean.FALSE;
                sb4.append(c1150310fvmLIZ2.LIZLLL(str, bool2));
                sb4.append('\n');
                sb.append(StringBuilderCache.release(sb4));
                C1150310fvm.LIZ().LJII(str, false);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("清空后：");
                sb5.append(str);
                sb5.append(" = ：");
                sb5.append(C1150310fvm.LIZ().LIZLLL(str, bool2));
                sb5.append('\n');
                sb.append(StringBuilderCache.release(sb5));
            }
        }
        sb.append("\n清除成功\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float queryInitialPositionX() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.goldbooster.taskpage.MPFPendantGroup r0 = r4.getMPFPendantGroup()
            com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent r3 = r0.LJ()
            r3.getClass()
            int r0 = com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrPredictExperiment.LIZ()
            r2 = 1
            if (r0 != r2) goto L32
            boolean r0 = r3.LLIIJI()
            if (r0 == 0) goto L88
            float r2 = r3.LLFZ()
        L1c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "queryInitialPositionX is called, result = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DylitePendantOhrComponent"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r2
        L32:
            int r1 = com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrPredictExperiment.LIZ()
            r0 = 2
            if (r1 != r0) goto L5d
            boolean r0 = r3.LLIIJI()
            if (r0 == 0) goto L44
            float r2 = r3.LLFZ()
            goto L1c
        L44:
            int r0 = r3.LLIIIL()
            if (r0 == 0) goto L88
            int r0 = r3.LLIIIL()
            if (r0 != r2) goto L88
            kotlin.Lazy r0 = r3.f
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            goto L1c
        L5d:
            int r1 = com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrPredictExperiment.LIZ()
            r0 = 3
            if (r1 != r0) goto L88
            boolean r0 = r3.LLIIJI()
            if (r0 == 0) goto L6f
            float r2 = r3.LLFZ()
            goto L1c
        L6f:
            int r0 = r3.LLIIII()
            if (r0 == 0) goto L88
            int r0 = r3.LLIIII()
            if (r0 != r2) goto L88
            kotlin.Lazy r0 = r3.f
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            goto L1c
        L88:
            r2 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl.queryInitialPositionX():float");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void playLuckyBagAni() {
        C1146650fps c1146650fpsLIZ;
        BubbleInfo bubbleInfoLIZ;
        String text;
        float f;
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        BubbleInfo bubbleInfo;
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        mPFTaskPageComponent.getClass();
        C1140810fgS c1140810fgS = C1140810fgS.LIZ;
        final View btnEntranceInTopRight = mPFTaskPageComponent.d;
        final FragmentActivity activity = mPFTaskPageComponent.getActivity();
        c1140810fgS.getClass();
        if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
            btnEntranceInTopRight = TopRightEntranceServiceDummy.LIZ().getBtnEntranceInTopRight();
        }
        if (btnEntranceInTopRight != null && activity != null && btnEntranceInTopRight.getVisibility() == 0) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                Aweme aweme = FeedTaskCardCallback.j;
                if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && (bubbleInfo = feedEventCardClientData.getBubbleInfo()) != null) {
                    text = bubbleInfo.getText();
                    if (text == null) {
                    }
                }
                text = "更多金币任务可进入【福袋】参加哦";
            } else {
                C1146680fpv c1146680fpv = FeedTaskGuideCardManager.LJIIJJI;
                if (c1146680fpv != null && (c1146650fpsLIZ = c1146680fpv.LIZ()) != null && (bubbleInfoLIZ = c1146650fpsLIZ.LIZ()) != null) {
                    text = bubbleInfoLIZ.getText();
                    if (text == null) {
                    }
                }
                text = "更多金币任务可进入【福袋】参加哦";
            }
            builder.setBubbleText(text);
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
            builder.getClass();
            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fd8
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                public final void clickBubble() {
                    if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                        GoldBoosterDowngradeImpl.LIZ().onMoneyEntranceClick(btnEntranceInTopRight);
                    }
                }
            });
            final DuxPopover duxPopoverBuild = builder.build();
            C1140810fgS.LIZIZ = duxPopoverBuild;
            if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
                f = 1.4f;
            } else {
                f = 1.35f;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_X, 1.0f, f);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_Y, 1.0f, f);
            objectAnimatorOfFloat2.setDuration(300L);
            AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfFloat);
            if (builderPlay != null) {
                builderPlay.with(objectAnimatorOfFloat2);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_X, f, 1.0f);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_Y, f, 1.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            AnimatorSet.Builder builderPlay2 = animatorSet2.play(objectAnimatorOfFloat3);
            if (builderPlay2 != null) {
                builderPlay2.with(objectAnimatorOfFloat4);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_X, 1.0f, 0.8f);
            objectAnimatorOfFloat5.setDuration(50L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.8f);
            objectAnimatorOfFloat6.setDuration(50L);
            AnimatorSet.Builder builderPlay3 = animatorSet3.play(objectAnimatorOfFloat5);
            if (builderPlay3 != null) {
                builderPlay3.with(objectAnimatorOfFloat6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_X, 0.8f, 1.0f);
            objectAnimatorOfFloat7.setDuration(50L);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(btnEntranceInTopRight, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.0f);
            objectAnimatorOfFloat8.setDuration(50L);
            AnimatorSet.Builder builderPlay4 = animatorSet4.play(objectAnimatorOfFloat7);
            if (builderPlay4 != null) {
                builderPlay4.with(objectAnimatorOfFloat8);
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.playSequentially(animatorSet, animatorSet2, animatorSet3, animatorSet4);
            animatorSet5.setInterpolator(new C1383480lzr());
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0fgR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1140810fgS c1140810fgS2 = C1140810fgS.LIZ;
                    DuxPopover duxPopover = duxPopoverBuild;
                    View view = btnEntranceInTopRight;
                    Activity activity2 = activity;
                    c1140810fgS2.getClass();
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        mPFHomeTabBubbleAbility.df0("dylite_feed_task_bubble");
                    }
                    if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
                        int bubbledWidth = duxPopover.getBubbledWidth();
                        int measuredWidth = view.getMeasuredWidth();
                        int i = bubbledWidth / 2;
                        duxPopover.show(view, 80, true, (int) (i + UIUtils.dip2Px(activity2, 22.0f)), -((i - (measuredWidth / 2)) - ((int) UIUtils.dip2Px(activity2, 2.0f))), (int) UIUtils.dip2Px(activity2, 4.0f));
                        return;
                    }
                    PopoverHelper.LIZ.showPopoverSmartly(duxPopover, view, 48, true, 0.0f, 0, -((int) UIUtils.dip2Px(activity2, 8.0f)), false);
                }
            });
            animatorSet5.start();
        }
    }

    private final void init() {
        String str;
        String str2;
        ALog.i("GoldBoosterServiceImpl", "init");
        ServiceManager.get().bind(IGoldBoosterService.class, new ServiceProvider() { // from class: X.0fjZ
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return this.LIZ;
            }
        }).asSingleton();
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        if (c1139310fe2.LIZJ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        NetUtil.addCustomParamsWithLevel("gold_container", str, Level.L1);
        registerBizProcessor();
        DowngradeServerTimeServiceImpl.LIZJ().LIZIZ();
        ((IEntranceDataSource) ServiceManager.get().getService(IEntranceDataSource.class)).start();
        LuckyCatProxy luckyCatProxy = C1142860fjl.LIZ;
        luckyCatProxy.LIZIZ();
        C1139270fdy.LIZIZ();
        Lazy lazy = TaskPagePrefetch.a;
        ALog.i("TaskPagePrefetch", "tryInit() called; 触发构造方法的init{}");
        PendantConfigImpl.LIZ().init();
        MoneyGrowthEntranceManager.LIZ.LIZLLL();
        DowngradeActivitySettingsManager.LIZIZ().start();
        DowngradeTriggerServiceImpl.LJI().init();
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        ProcessBarManager.LIZ(true, "cold_launch");
        NewbiePopupManager.LIZ();
        UnLoginAwardTask.LIZ();
        ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).init();
        ((ITimerTaskService) ServiceManager.get().getService(ITimerTaskService.class)).init();
        C968170bC0.LIZ(new InterfaceC968180bC1() { // from class: X.0fjS
            @Override // X.InterfaceC968180bC1
            public final List getSettings() {
                return new ArrayList();
            }

            @Override // X.InterfaceC968180bC1
            public final void LIZ(String str3) {
                PublishSubject<String> publishSubject = this.LIZ.settingSubject;
                if (str3 == null) {
                    str3 = "";
                }
                publishSubject.onNext(str3);
            }
        });
        lastGoldContainerStatus = c1139310fe2.LIZJ();
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0fjO
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                String str3;
                C1139310fe2 c1139310fe22 = C1139320fe3.LIZ;
                if (C1139320fe3.LIZ.LIZJ()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                NetUtil.addCustomParamsWithLevel("gold_container", str3, Level.L1);
            }
        });
        if (!((Boolean) OfflineWatchTimeTaskExp.LIZ.getValue()).booleanValue()) {
            Map<String, Integer> map = WatchTimeTask.LJI;
            WatchTimeTask.Companion.LIZ();
        }
        addPrefetchProcessor();
        Task.callInBackground(new Callable() { // from class: X.0fjP
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1521810pay.LIZ(false);
                BulletSdk.INSTANCE.ensureDefaultBidReady(AppContextManager.INSTANCE.getApplicationContext());
                return Unit.INSTANCE;
            }
        });
        this.mIsInit = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePendingSchema() 执行 mPendingSchema = ");
        sb.append(luckyCatProxy.LIZLLL);
        ALog.i("LuckyCatProxy", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(luckyCatProxy.LIZLLL)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("处理pendingSchema() mPendingSchema = ");
            sb2.append(luckyCatProxy.LIZLLL);
            ALog.i("LuckyCatProxy", StringBuilderCache.release(sb2));
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                ALog.i("LuckyCatProxy", "handlePendingSchema() 执行open ");
                iGoldBoosterServiceLIZ.startPolaris(luckyCatProxy.LIZLLL);
                luckyCatProxy.LIZLLL = "";
            }
        }
        TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("任务页优化初始化距离冷启时间：");
        sb3.append(SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI);
        ALog.d("TaskPageOptimize", StringBuilderCache.release(sb3));
        AccountProxyService.get().addLoginOrLogoutListener(taskPageOptimize);
        if (((Keva) TaskPageOptimize.c.getValue()).getBoolean("unlogin_opt_status", false)) {
            ALog.i("TaskPageOptimize", "走未登录体验优化补偿策略");
            BigRedPacketDialogTask.Companion.LIZ(false);
        }
        C779860Ubl.LIZJ("IntelligentPopupConfigManager", "init");
        C779860Ubl.LIZJ("IntelligentPopupConfigManager", "start register config");
        List<C2016107oK> listLIZJ = ((C1103230ehq) IntelligentPopupExperiment.LIZIZ.getValue()).LIZJ();
        if (listLIZJ != null) {
            for (C2016107oK c2016107oK : listLIZJ) {
                String strLIZJ = c2016107oK.LIZJ();
                if (strLIZJ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("key:");
                    sb4.append(strLIZJ);
                    sb4.append(", popupConfig:");
                    sb4.append(FormatExtensionKtKt.toJSONString(c2016107oK));
                    C779860Ubl.LIZJ("IntelligentPopupConfigManager", StringBuilderCache.release(sb4));
                    C2016207oL c2016207oL = new C2016207oL(c2016107oK);
                    Map<String, InterfaceC1114110ezO> map2 = C1114100ezN.LIZ;
                    if (!map2.containsKey(strLIZJ)) {
                        map2.put(strLIZJ, c2016207oL);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("key:");
                    sb5.append(strLIZJ);
                    sb5.append(", config:");
                    List<String> list = c2016207oL.LIZ;
                    if (list != null) {
                        str2 = list.get(0);
                    } else {
                        str2 = null;
                    }
                    sb5.append(str2);
                    C779860Ubl.LIZJ("IntelligentPopupConfigManager", StringBuilderCache.release(sb5));
                }
            }
        }
        C1114170ezU c1114170ezU = C1114170ezU.LIZIZ;
        c1114170ezU.LIZIZ("big_red_packet", new InterfaceC1114200ezX() { // from class: com.ss.android.ugc.aweme.intelligentpopup.IncentivePopupCompensateManager$compensateBigRedPacket$1
            @Override // X.InterfaceC1114200ezX
            public final void LIZ(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                TransmitHandler transmitHandler = C503630JiI.LIZ;
                C503630JiI.LIZJ(this, 0L, new ALambdaS120S1000000_25(scene, 1));
            }
        });
        c1114170ezU.LIZIZ("lost_user_red_packet", new InterfaceC1114200ezX() { // from class: com.ss.android.ugc.aweme.intelligentpopup.IncentivePopupCompensateManager$compensateLostUserRedPacket$1
            @Override // X.InterfaceC1114200ezX
            public final void LIZ(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                TransmitHandler transmitHandler = C503630JiI.LIZ;
                C503630JiI.LIZJ(this, 0L, new ALambdaS120S1000000_25(scene, 2));
            }
        });
        c1114170ezU.LIZIZ("sign_in_feed", new InterfaceC1114200ezX() { // from class: com.ss.android.ugc.aweme.intelligentpopup.IncentivePopupCompensateManager$compensateSignInFeed$1
            @Override // X.InterfaceC1114200ezX
            public final void LIZ(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (C1142950fju.LIZ) {
                    TransmitHandler transmitHandler = C503630JiI.LIZ;
                    C503630JiI.LIZJ(this, 0L, new ALambdaS120S1000000_25(scene, 3));
                }
            }
        });
        if (IncentivePopupExperiment.LIZ()) {
            C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
            C1160410gC4.LIZJ("FeedPopupManager", "开始初始化...");
            if (TTNetInitMetrics.LJFF()) {
                C1160410gC4.LIZJ("FeedPopupManager", "网络库已经初始化成功了");
                IncentiveFeedPopupManager.LIZ();
            } else {
                TTNetInitMetrics.LJJJLL.add(new InterfaceC1145280fnf() { // from class: X.0fjX
                    @Override // X.InterfaceC1145280fnf
                    public final void LIZ() {
                        C1160410gC4.LIZJ("FeedPopupManager", "监听到网络库初始化成功");
                        IncentiveFeedPopupManager.LIZ();
                    }
                });
            }
        }
    }

    public final void setCreateDisposable(Disposable disposable) {
        this.createDisposable = disposable;
    }

    public final void setDestroyDisposable(Disposable disposable) {
        this.destroyDisposable = disposable;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setIsFromMultipleContent(boolean z) {
        isFromMultipleContent = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setLuckyCatScanCallback(InterfaceC1142920fjr interfaceC1142920fjr) {
        this.luckyCatScanCallback = interfaceC1142920fjr;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setRetainDialogInfo(C835760Wjj c835760Wjj) {
        this.mRetainDialogModel = c835760Wjj;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setRetainDialogShouldShow(boolean z) {
        this.isRetainDialogShouldShow = z;
    }

    public final void setStopDisposable(Disposable disposable) {
        this.stopDisposable = disposable;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void updateDiggTaskRequestStatus(boolean z) {
        DiggTaskManager.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void updateDiggTaskToastStatus(boolean z) {
        DiggTaskManager.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void updatePendantCreateStatus(boolean z) {
        C995703o8.LIZJ = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getCurrentLuckyCatUrl(Activity activity) {
        return C1152710fze.LIZ.getCurrentLuckyCatUrl(activity);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setLaunchMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.launchMethod = method;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String appendBulletParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return C1138940fdR.LIZIZ(url, false);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean canStartAlienationTask(C1137910fbm c1137910fbm) {
        Keva keva = RedPacketForLoginManager.LIZ;
        if (c1137910fbm == null) {
            return false;
        }
        RedPacketForLoginManager.LJIIIZ = c1137910fbm;
        return RedPacketForLoginManager.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean putPendantTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        ((LinkedList) C995703o8.LIZIZ).offer(cb);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void taskPageAnchorOnClickView(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TaskPageAnchorManager.LIZ.LIZIZ(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean unRegisterMotionListener(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.listenerMap.remove(key);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean addNormalPendantDelayTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (isPendantDelayCreating()) {
            if (C995703o8.LIZJ) {
                ((LinkedList) C995703o8.LIZ).offer(cb);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean addPendantDelayTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (enableColdStartGoldBoosterOpt()) {
            ((LinkedList) C995703o8.LIZIZ).offer(cb);
            return true;
        }
        return false;
    }

    public final void doFakeQuit(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void handleLuckyDogSchema(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1157360g79.LIZ().openSchema(AppContextManager.INSTANCE.getApplicationContext(), schema);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isDyliteInspireFeedCard(Aweme aweme) {
        String aid;
        Aweme aweme2 = FeedGuideManager.LIZ;
        Aweme aweme3 = FeedGuideManager.LIZ;
        if (aweme3 != null) {
            String aid2 = aweme3.getAid();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void mockToPoorDevice(boolean z) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_gold_booster", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("key_gold_mock_poor_device", z);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void onMoneyEntranceClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn = getMPFGoldBoosterGroup().f.c;
        if (viewOnClickListenerC1143500fkn != null) {
            viewOnClickListenerC1143500fkn.onClick(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public <T extends IGoldAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.isRegisterAbilityCache == null) {
            registerAbility();
            this.isRegisterAbilityCache = Boolean.TRUE;
        }
        IGoldAbility iGoldAbility = goldAbilityMap.get(clazz);
        if (iGoldAbility instanceof IGoldAbility) {
            return (T) iGoldAbility;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void runPendantInitTask(final String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LuckyBirdServiceImpl.LIZ().init(2);
        C1179530ggu.LIZ.post(new Runnable() { // from class: X.03oo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PendantViewPreCreateTask.Companion.LIZ(from);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showClosingAlienationPendantDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Keva keva = RedPacketForLoginManager.LIZ;
        ALog.i("RedPacketForLoginManager", "showClosingAlienationPendantDialog");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CloseAlienationPendantDialog(context));
        RedPacketForLoginManager.LJIIIIZZ("close");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean startPolarisIgnoreTeenMode(String str) {
        if (checkAndTryInit()) {
            C1155940g4r.LJII(AppContextManager.INSTANCE.getApplicationContext(), str);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isAvoidLiveRoom(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L1b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.getOwnerUserIdString()     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L1d
            goto L1b
        Lf:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.go.gol8"
            java.lang.String r2 = "isAvoidLiveRoom"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L1b:
            java.lang.String r1 = ""
        L1d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L25
            r0 = 0
            return r0
        L25:
            boolean r0 = X.C1107990epW.LIZJ(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl.isAvoidLiveRoom(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isLuckyDogSchema(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        return iLuckyBaseServiceLIZ.isLuckySchema(schema, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setTaskPageEntranceAlpha(float f) {
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        mPFTaskPageComponent.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTaskPageEntranceAlpha is called, alpha=");
        sb.append(f);
        sb.append('.');
        ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
        FrameLayout frameLayout = mPFTaskPageComponent.d;
        if (frameLayout != null) {
            frameLayout.setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void setTaskPageEntranceVisibility(int i) {
        FrameLayout frameLayout;
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        boolean zLLFZ = mPFTaskPageComponent.LLFZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTaskPageEntranceVisibility is called, isShow=");
        sb.append(zLLFZ);
        sb.append(", visible is ");
        sb.append(i);
        ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
        if (zLLFZ && (frameLayout = mPFTaskPageComponent.d) != null) {
            frameLayout.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void startShakeSensor(SensorManager sensorManager) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        ALog.i("GoldBoosterServiceImpl", "startShakeSensor() on call");
        if (this.shakeDetector == null) {
            this.shakeDetector = RelationService.INSTANCE.shakeService().LIZIZ(new ALambdaS856S0100000_25(this, 186));
        }
        this.listenerMap.clear();
        InterfaceC1142820fjh interfaceC1142820fjh = this.shakeDetector;
        if (interfaceC1142820fjh != null) {
            interfaceC1142820fjh.LIZ(sensorManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void initPraiseSDK(Application application) {
        if (application == null) {
            return;
        }
        InterfaceC1142650fjQ praiseDialogConfig = getPraiseDialogConfig();
        InterfaceC462620HyL praiseDialogActionCallback = getPraiseDialogActionCallback();
        if (praiseDialogConfig != null) {
            C462610HyK.LIZ.LIZ = application;
            C462510HyA c462510HyA = C462600HyJ.LIZ;
            praiseDialogConfig.LIZ();
            c462510HyA.getClass();
            c462510HyA.LIZ = praiseDialogConfig.getAppConfig();
            praiseDialogConfig.getUiConfig();
            c462510HyA.getClass();
            praiseDialogConfig.LIZIZ();
            c462510HyA.getClass();
            praiseDialogConfig.LIZJ();
            c462510HyA.getClass();
            praiseDialogConfig.LIZLLL();
            c462510HyA.getClass();
            c462510HyA.LJFF = praiseDialogActionCallback;
            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(C014T.LIZ());
            if (jSONObject != null) {
                c462510HyA.LIZIZ = jSONObject.optString("app_market_order", "");
                boolean z = false;
                if (jSONObject.optInt("market_feedback_dialog_enable", 0) > 0) {
                    z = true;
                }
                c462510HyA.LIZJ = z;
                jSONObject.optString("market_feedback_url", "");
                c462510HyA.getClass();
                c462510HyA.LIZLLL = jSONObject.optString("guide_style_1_market_list", "");
                c462510HyA.LJ = jSONObject.optString("guide_style_2_market_list", "");
                jSONObject.optString("guide_style_3_market_list", "");
            }
            ALog.i("GoldBoosterServiceImpl", "PraiseSDK is init");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean isPolarisUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        iLuckyBaseServiceLIZ.setAppId(String.valueOf(appContextManager.getAppId()));
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        ILuckyBaseService iLuckyBaseServiceLIZ2 = C1157360g79.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(appContextManager.getAppId());
        if (!iLuckyBaseServiceLIZ2.isLuckySchema(url, StringBuilderCache.release(sb)) && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "luckycat/aweme_fission", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean startPolaris(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPolaris() called; url = ");
        sb.append(str);
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//polaris/webview_popup", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//polaris/lynxview_popup", false, 2, (Object) null)) {
                ALog.i("GoldBoosterServiceImpl", "startPolaris() called; 为webview_popup的schema，使用当前activity来进行跳转");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startPolaris() called; 当前activity不为空，执行open; activity = ");
                    sb2.append(currentActivity.getLocalClassName());
                    ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb2));
                    applicationContext = currentActivity;
                }
            }
        }
        return doStartPolaris(applicationContext, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean tryShowRetainDialog(final Activity activity) {
        String strLJ;
        final Keva repo = Keva.getRepo("crossPlatformStorageItem");
        if (Intrinsics.areEqual(repo.getString("bonus_read", "0"), ProfileManager.VERSION)) {
            return false;
        }
        this.isRetainDialogFinishActivity = false;
        if (activity == null) {
            return false;
        }
        C835760Wjj c835760Wjj = this.mRetainDialogModel;
        if (c835760Wjj != null) {
            strLJ = c835760Wjj.LJ();
        } else {
            strLJ = null;
        }
        if (TextUtils.isEmpty(strLJ)) {
            if (((Boolean) RetainDialogFinishOpt.LIZ.getValue()).booleanValue()) {
                return false;
            }
            if (BackFakeQuitExp.LIZ()) {
                doFakeQuit(activity);
            } else {
                activity.finish();
            }
            this.isRetainDialogFinishActivity = true;
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RetainDialog(activity, this.mRetainDialogModel, new InterfaceC549280LZj() { // from class: X.0fjG
            @Override // X.InterfaceC549280LZj
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                repo.storeLong("retain_dialog_close_time", System.currentTimeMillis());
            }

            @Override // X.InterfaceC549280LZj
            public final void LIZJ(Dialog dialog) throws JSONException {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "feed");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("detain_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl$tryShowRetainDialog$1$retainDialog$1", "onShow", "(Landroid/app/Dialog;)V", "0");
                this.LIZ.setRetainDialogShouldShow(false);
                repo.storeString("bonus_read", ProfileManager.VERSION);
                JSONObject jSONObject = new JSONObject();
                C835760Wjj c835760Wjj2 = this.LIZ.mRetainDialogModel;
                if (c835760Wjj2 != null) {
                    strLIZJ = c835760Wjj2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                jSONObject.put("update_url", strLIZJ);
                Worker.postWorker(new AbsNetworkRequestRunnable(jSONObject) { // from class: X.0HnO
                    public CallbackRunnable _d_p;
                    public final JSONObject c;
                    public String d;

                    @Override // com.ss.android.ugc.aweme.goldbooster.runnable.AbsNetworkRequestRunnable
                    public final JSONObject LIZIZ() {
                        return new JSONObject();
                    }

                    @Override // com.ss.android.ugc.aweme.goldbooster.runnable.AbsNetworkRequestRunnable
                    public final String LIZJ() {
                        JSONObject jSONObject2 = this.c;
                        if (jSONObject2 != null) {
                            this.d = jSONObject2.optString("update_url");
                        }
                        return LuckyCatConfigManager.getInstance().addCommonParams(this.d, true);
                    }

                    {
                        super(AbsNetworkRequestRunnable.NetworkRequestType.POST);
                        this.c = jSONObject;
                    }
                });
            }

            @Override // X.InterfaceC549280LZj
            public final void LIZIZ(TextView view, RetainDialog dialog) {
                String strLIZIZ;
                IAdsUriJumperService iAdsUriJumperServiceLIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "feed");
                eventMapBuilderNewBuilder.appendParam("button", "yes");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("detain_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl$tryShowRetainDialog$1$retainDialog$1", "onAcceptClick", "(Landroid/widget/TextView;Landroid/app/Dialog;)V", "0");
                dialog.dismiss();
                C835760Wjj c835760Wjj2 = this.LIZ.mRetainDialogModel;
                if (c835760Wjj2 == null || (strLIZIZ = c835760Wjj2.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                if (!TextUtils.isEmpty(strLIZIZ) && (iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ()) != null) {
                    iAdsUriJumperServiceLIZ.startAdsAppActivity(activity, strLIZIZ, null);
                }
            }

            @Override // X.InterfaceC549280LZj
            public final void LIZLLL(TextView view, RetainDialog dialog) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "feed");
                eventMapBuilderNewBuilder.appendParam("button", "refuse");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("detain_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl", "com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl$tryShowRetainDialog$1$retainDialog$1", "onCancelClick", "(Landroid/widget/TextView;Landroid/app/Dialog;)V", "0");
                dialog.dismiss();
                if (BackFakeQuitExp.LIZ()) {
                    this.LIZ.doFakeQuit(activity);
                } else {
                    activity.finish();
                }
                this.LIZ.isRetainDialogFinishActivity = true;
            }
        }));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public String getGeckoOfflinePath(String str) {
        String strGroup;
        String strLIZIZ = C1155940g4r.LIZIZ(str);
        if (strLIZIZ == null) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String path = Uri.parse(str).getPath();
            if (TextUtils.isEmpty(path)) {
                return null;
            }
            C1532150pre.LJ.getClass();
            List listLIZJ = C1532150pre.LIZJ();
            if (listLIZJ == null || listLIZJ.isEmpty()) {
                return null;
            }
            Iterator it = listLIZJ.iterator();
            String strGroup2 = null;
            while (true) {
                if (it.hasNext()) {
                    Pattern pattern = (Pattern) it.next();
                    if (pattern != null && !TextUtils.isEmpty(pattern.pattern())) {
                        String strPattern = pattern.pattern();
                        Intrinsics.checkNotNullExpressionValue(strPattern, "pattern(...)");
                        String string = StringsKt__StringsKt.trim((CharSequence) strPattern).toString();
                        if (TextUtils.isEmpty(string)) {
                            continue;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(string);
                            String str2 = "/";
                            if (StringsKt__StringsJVMKt.endsWith$default(string, "/", false, 2, null)) {
                                str2 = "";
                            }
                            sb.append(str2);
                            String strRelease = StringBuilderCache.release(sb);
                            try {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease);
                                sb2.append("(([^/]+)/([^?]*))");
                                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb2)).matcher(path);
                                if (matcher.find() && matcher.groupCount() == 3) {
                                    strGroup2 = matcher.group(2);
                                    strGroup = matcher.group(3);
                                    break;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.gec17", "ggecoffpat", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getGeckoOfflinePath failed, t=");
                                sb3.append(th);
                                ALog.e("GeckoHelper", StringBuilderCache.release(sb3));
                            }
                        }
                    }
                } else {
                    strGroup = null;
                    break;
                }
            }
            if (TextUtils.isEmpty(strGroup2) || TextUtils.isEmpty(strGroup)) {
                return null;
            }
            C1532150pre c1532150pre = C1532150pre.LJ;
            String channelPath = ResLoadUtils.getChannelPath(c1532150pre.LJI(), c1532150pre.LIZ(), strGroup2);
            if (TextUtils.isEmpty(channelPath)) {
                return null;
            }
            File file = new File(channelPath, strGroup);
            if (!file.exists()) {
                return null;
            }
            return file.getAbsolutePath();
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public List<IBridgeMethod> getGoldBoosterBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGoldBoosterBridges() pwt1_ getLuckyCatXBridges的大小 ");
        sb.append(Integer.valueOf(C1155940g4r.LIZJ(false).size()));
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
        List<Class<? extends XBridgeMethod>> listLIZJ = C1155940g4r.LIZJ(false);
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getLuckyCatXBridges(...)");
        Iterator<T> it = listLIZJ.iterator();
        while (it.hasNext()) {
            XBridge.INSTANCE.registerMethod((Class) it.next(), XBridgePlatformType.ALL, "LuckyCat");
        }
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerIDLMethod(C1144680fmh.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1120800fAB.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1120510f9i.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1120570f9o.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1122640fD9.class, XBridgePlatformType.ALL, "DEFAULT");
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, providerFactory.provideInstance(Context.class));
        xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, providerFactory);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0fjj
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "LuckyCat";
            }
        });
        registerDownloadManager(providerFactory, xContextProviderFactory);
        XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(XBridgePlatformType.WEB, new WebPlatformDataProcessor());
        registerIDLXBridge();
        return XBridgeBulletStarter.registerXBridgeModuleDynamicBridge(xContextProviderFactory, providerFactory, "LuckyCat");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showStationLetterNotification(C1142560fjH c1142560fjH) {
        if (c1142560fjH != null) {
            StationLetterViewContent stationLetterViewContent = new StationLetterViewContent(null, null, 5000L, null, null, null, null, null, null, null);
            stationLetterViewContent.setTitle(c1142560fjH.LJIIIIZZ());
            stationLetterViewContent.setBtnText(c1142560fjH.LIZIZ());
            stationLetterViewContent.setDuration(Long.valueOf(c1142560fjH.LJ()));
            stationLetterViewContent.setContentText(c1142560fjH.LIZJ());
            stationLetterViewContent.setIconUri(c1142560fjH.LJFF());
            stationLetterViewContent.setSchema(c1142560fjH.LJII());
            stationLetterViewContent.setActivityName(c1142560fjH.LIZ());
            stationLetterViewContent.setPosition(c1142560fjH.LJI());
            stationLetterViewContent.setTitleConfig(new LinkedHashMap());
            stationLetterViewContent.setContentTextConfig(new LinkedHashMap());
            Map<String, C01Q1> mapLJIIIZ = c1142560fjH.LJIIIZ();
            if (mapLJIIIZ != null) {
                for (Map.Entry<String, C01Q1> entry : mapLJIIIZ.entrySet()) {
                    C01Q1 value = entry.getValue();
                    Map<String, C964440b5z> titleConfig = stationLetterViewContent.getTitleConfig();
                    if (titleConfig != null) {
                        String key = entry.getKey();
                        String strLIZIZ = value.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        String strLIZ = value.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        titleConfig.put(key, new C964440b5z(strLIZIZ, strLIZ));
                    }
                }
            }
            Map<String, C01Q1> mapLIZLLL = c1142560fjH.LIZLLL();
            if (mapLIZLLL != null) {
                for (Map.Entry<String, C01Q1> entry2 : mapLIZLLL.entrySet()) {
                    C01Q1 value2 = entry2.getValue();
                    Map<String, C964440b5z> contentTextConfig = stationLetterViewContent.getContentTextConfig();
                    if (contentTextConfig != null) {
                        String key2 = entry2.getKey();
                        String strLIZIZ2 = value2.LIZIZ();
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        String strLIZ2 = value2.LIZ();
                        if (strLIZ2 == null) {
                            strLIZ2 = "";
                        }
                        contentTextConfig.put(key2, new C964440b5z(strLIZIZ2, strLIZ2));
                    }
                }
            }
            StationLetterPushManager.showStationLetterPushInner(stationLetterViewContent);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showLongLinkStationLetter(LongLinkStationLetterModel longLinkStationLetterModel) {
        if (longLinkStationLetterModel != null) {
            LongLinkStationLetterViewContent longLinkStationLetterViewContent = new LongLinkStationLetterViewContent(0, null, null, null, 5000L, null, null, null, null, null, null, null, null, null, null, 0, false);
            longLinkStationLetterViewContent.setMessage(longLinkStationLetterModel.getMessage());
            longLinkStationLetterViewContent.setUserPsortParams(longLinkStationLetterModel.getUserPsortParams());
            longLinkStationLetterViewContent.setSyncType(longLinkStationLetterModel.getSyncType());
            if (longLinkStationLetterModel.getUserPsortParams()) {
                longLinkStationLetterViewContent.setTitle(longLinkStationLetterModel.getPsortTitle());
                longLinkStationLetterViewContent.setContentText(longLinkStationLetterModel.getPsortText());
                longLinkStationLetterViewContent.setIconUri(longLinkStationLetterModel.getPsortImageUrl());
                longLinkStationLetterViewContent.setSchema(longLinkStationLetterModel.getPsortOpenUrl());
            } else {
                longLinkStationLetterViewContent.setTitle(longLinkStationLetterModel.getTitle());
                longLinkStationLetterViewContent.setContentText(longLinkStationLetterModel.getContentText());
                longLinkStationLetterViewContent.setIconUri(longLinkStationLetterModel.getIconUri());
                longLinkStationLetterViewContent.setSchema(longLinkStationLetterModel.getSchema());
            }
            longLinkStationLetterViewContent.setBtnText(longLinkStationLetterModel.getBtnText());
            longLinkStationLetterViewContent.setDuration(longLinkStationLetterModel.getDuration());
            longLinkStationLetterViewContent.setActivityName(longLinkStationLetterModel.getActivityName());
            longLinkStationLetterViewContent.setPosition(longLinkStationLetterModel.getPosition());
            longLinkStationLetterViewContent.setTitleConfig(new LinkedHashMap());
            longLinkStationLetterViewContent.setContentTextConfig(new LinkedHashMap());
            longLinkStationLetterViewContent.setLogEventInfo(longLinkStationLetterModel.getLogEventInfo());
            Map<String, LongLinkStationLetterTextConfig> titleConfig = longLinkStationLetterModel.getTitleConfig();
            if (titleConfig != null) {
                for (Map.Entry<String, LongLinkStationLetterTextConfig> entry : titleConfig.entrySet()) {
                    LongLinkStationLetterTextConfig value = entry.getValue();
                    Map<String, LongLinkStationLetterTextConfig> titleConfig2 = longLinkStationLetterViewContent.getTitleConfig();
                    if (titleConfig2 != null) {
                        titleConfig2.put(entry.getKey(), new LongLinkStationLetterTextConfig(value.getValue(), value.getColor()));
                    }
                }
            }
            Map<String, LongLinkStationLetterTextConfig> contentTextConfig = longLinkStationLetterModel.getContentTextConfig();
            if (contentTextConfig != null) {
                for (Map.Entry<String, LongLinkStationLetterTextConfig> entry2 : contentTextConfig.entrySet()) {
                    LongLinkStationLetterTextConfig value2 = entry2.getValue();
                    Map<String, LongLinkStationLetterTextConfig> contentTextConfig2 = longLinkStationLetterViewContent.getContentTextConfig();
                    if (contentTextConfig2 != null) {
                        contentTextConfig2.put(entry2.getKey(), new LongLinkStationLetterTextConfig(value2.getValue(), value2.getColor()));
                    }
                }
            }
            StationLetterPushManager.showLongLinkStationLetter(longLinkStationLetterViewContent);
        }
    }

    private final <T extends IGoldAbility> void register(Class<T> cls, T t2) {
        goldAbilityMap.put(cls, t2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
        C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void sendEventToLynxView(String str, JSONObject jSONObject) {
        C1152710fze.LIZ.sendEventToLynxView(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Boolean handleLuckySchema(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(C1142960fjv.LIZ(context, str, "GoldBoosterServiceImpl"));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void initPolarisSDK(String enterFrom, String extra) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LuckyCatProxy.LIZJ(enterFrom, extra);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void requestProcessBar(boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        ProcessBarManager.LIZ(z, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showLongToast(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            PolarisToastUtils.LJ(context, str);
        }
    }

    private final void registerDownloadManager(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        ALog.i("GoldBoosterServiceImpl", "registerDownloadManager() called;");
        final WeakReference weakReference = new WeakReference(contextProviderFactory);
        xContextProviderFactory.registerWeakHolder(InterfaceC1151290fxM.class, LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0fjM
            @Override // X.InterfaceC1525430pgo
            public final void LIZ(final JSONObject jSONObject) {
                ContextProviderFactory contextProviderFactory2;
                ALog.i("GoldBoosterServiceImpl", "registerDownloadManager() notifyDownloadEvent 回调执行");
                WeakReference<ContextProviderFactory> weakReference2 = weakReference;
                if (weakReference2 != null && (contextProviderFactory2 = weakReference2.get()) != null) {
                    ALog.i("GoldBoosterServiceImpl", "registerDownloadManager() 不为空，发送下载进度更新事件。");
                    IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class);
                    if (iBulletContainer != null) {
                        iBulletContainer.onEvent(new IEvent(jSONObject) { // from class: X.0fjW
                            public final String LIZ;
                            public final JSONObject LIZIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return this.LIZ;
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZIZ;
                            }

                            {
                                this.LIZ = TextUtils.equals("luckycatEventDownloadStatus", "luckycatEventDownloadStatus") ? "luckycatOnDownloadStatusChange" : "luckycatEventDownloadStatus";
                                this.LIZIZ = jSONObject;
                            }
                        });
                    }
                }
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void notifyScanResult(boolean z, String str) {
        InterfaceC1142920fjr interfaceC1142920fjr;
        if (isLuckyCatEnable() && checkAndTryInit() && (interfaceC1142920fjr = this.luckyCatScanCallback) != null) {
            interfaceC1142920fjr.LIZ(str, z);
            this.luckyCatScanCallback = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean registerMotionListener(C1138000fbv config, String key) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        this.listenerMap.put(key, config.LIZ);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showGoldToast(Context context, String str) {
        if (context != null && str != null) {
            PolarisToastUtils.LIZJ(0, context, str);
        } else {
            CrashlyticsWrapper.log("GoldBoosterServiceImpl", "context == null || msg == null");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public List<Class<? extends XBridgeMethod>> getGoldBoosterXBridges(ContextProviderFactory providerFactory, XContextProviderFactory contextProvider) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        registerDownloadManager(providerFactory, contextProvider);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGoldBoosterXBridges() pwt1_ getLuckyCatXBridges的大小 ");
        sb.append(Integer.valueOf(C1155940g4r.LIZJ(false).size()));
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
        return C1155940g4r.LIZJ(false);
    }

    public final String getIdFromSchema(Activity activity, boolean z) {
        String queryParameter;
        Intent intent;
        Uri data;
        Intent intent2;
        Uri data2;
        if (activity != null && (intent2 = activity.getIntent()) != null && (data2 = intent2.getData()) != null) {
            queryParameter = data2.getQueryParameter("_proxy_redef_id_");
        } else {
            queryParameter = null;
        }
        if (z && (queryParameter == null || queryParameter.length() == 0)) {
            if (activity == null || (intent = activity.getIntent()) == null || (data = intent.getData()) == null) {
                return null;
            }
            return data.getQueryParameter("bid");
        }
        return queryParameter;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Observable<C1143210fkK> requestActivityPopup(String str, IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        android.util.Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(provider);
        C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
        Observable<C1143210fkK> map = IncentiveFeedPopupManager.LIZIZ(str, (String) pairBuildBDNetworkTag.second).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(366), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void sendPraiseDialogCallbackEvent(int i, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i);
        if (str != null && str.length() != 0) {
            jSONObject.put("err_msg", str);
        }
        EventCenter.enqueueEvent(new Event("onPraiseDialogEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void sendPushGuidePopupCallbackEvent(int i, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i);
        if (str != null && str.length() != 0) {
            jSONObject.put("err_msg", str);
        }
        EventCenter.enqueueEvent(new Event("onPushGuideCallback", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showMoneyGrowthFragment(String str, Map<String, String> map) {
        C1143790flG c1143790flG = getMPFGoldBoosterGroup().f.b;
        if (c1143790flG != null) {
            c1143790flG.showMoneyGrowthFragment(str, map);
            return;
        }
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        String strLJ = C1139270fdy.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMPFGoldBoosterGroup().taskPageComponent.getTaskPage() is null,method=showMoneyGrowthFragment,enterFrom=");
        sb.append(str);
        uGAllLinksManager.reportError(strLJ, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean startPolaris(Activity activity, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPolaris2() called; url = ");
        sb.append(str);
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
        Context applicationContext = activity;
        if (activity == null) {
            ALog.i("GoldBoosterServiceImpl", "startPolaris2() activity为空了，走栈顶");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            applicationContext = currentActivity;
            if (currentActivity == null) {
                ALog.i("GoldBoosterServiceImpl", "startPolaris2() activity 走栈顶也为空了，走applicationContext");
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
        }
        return doStartPolaris(applicationContext, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void startRedPacketResult(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent(context, (Class<?>) RedPacketActivity.class);
        String queryParameter = uri.getQueryParameter("is_from_jsb");
        if (queryParameter != null) {
            intent.putExtra("is_from_jsb", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("from");
        if (queryParameter2 != null) {
            intent.putExtra("from", queryParameter2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    private final boolean doStartPolaris(Context context, String str) {
        if (isLuckyCatEnable() && checkAndTryInit()) {
            if (str != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "luckycat/aweme_fission", false, 2, (Object) null)) {
                    str = new Uri.Builder().scheme("sslocal").authority("polaris").appendQueryParameter("url", str).toString();
                }
                String strLIZIZ = C1138940fdR.LIZIZ(str, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPolaris() cat和lynx已经ready,执行LuckyCatSDK.openSchema, schema = ");
                sb.append(strLIZIZ);
                ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
                C1157360g79.LIZ().openSchema(context, strLIZIZ);
                return true;
            }
            return true;
        }
        ALog.i("GoldBoosterServiceImpl", "doStartPolaris() 不能用或者没有初始化, 设置schema进行pending");
        C1142860fjl.LIZ.LIZLLL = str;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean dealTaskPageLinkSchema(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!((Boolean) TaskPageViewFrameLinkOptExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        try {
            String queryParameter = Uri.parse(url).getQueryParameter("_proxy_redef_id_");
            if (queryParameter != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "luckycat_task_page", false, 2, (Object) null)) {
                    LynxViewContainerManager.LJIIIZ(context, url, "from_out_link");
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.gol8", "deatapaglinsc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("dealTaskPageLinkSchema", e.getMessage());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Object obj;
        InterfaceC1142870fjm interfaceC1142870fjm;
        MPFTaskPageComponent mPFTaskPageComponent = getMPFGoldBoosterGroup().f;
        if (i == 4) {
            final C1143790flG c1143790flG = mPFTaskPageComponent.b;
            if (c1143790flG == null) {
                return false;
            }
            android.util.Pair<Fragment, Fragment> pairLIZ = c1143790flG.LIZ();
            Fragment fragment = (Fragment) pairLIZ.second;
            if (fragment != null && fragment.isVisible()) {
                obj = pairLIZ.second;
            } else {
                obj = pairLIZ.first;
            }
            ActivityResultCaller activityResultCaller = (Fragment) obj;
            if ((activityResultCaller instanceof InterfaceC1142870fjm) && (interfaceC1142870fjm = (InterfaceC1142870fjm) activityResultCaller) != null && interfaceC1142870fjm.bi()) {
                if (interfaceC1142870fjm != null) {
                    interfaceC1142870fjm.A9();
                }
            } else {
                mPFTaskPageComponent.e.postDelayed(new Runnable() { // from class: X.0fja
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1143790flG.tryHideMoneyGrowthFragment();
                    }
                }, c1143790flG.getHideMoneyGrowthTimeoutDuration());
            }
            if (!c1143790flG.isTaskTabVisible()) {
                return false;
            }
            return true;
        }
        mPFTaskPageComponent.getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showLynxPopup(Context context, String str) {
        String stringValue = SettingsManager.getInstance().getStringValue("lite_ad_reward_video_comment_schema", "aweme://lynxview_popup/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Feden%2Freact_lynx%2Faweme_lite%2Faweme_lite_main_frame%2Fpages%2Finspire-ads-evaluation_speedy%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (StringUtilsKt.isNonNullOrEmpty(stringValue) && context != null) {
            Uri.Builder builderBuildUpon = Uri.parse(stringValue).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            builderBuildUpon.appendQueryParameter("initial_data", str);
            Uri uriBuild = builderBuildUpon.build();
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Intrinsics.checkNotNull(uriBuild);
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            final IRewardedAdCommentService iRewardedAdCommentServiceLJII = DefaultAdCommentServiceImpl.LJII();
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fjJ
                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    IRewardedAdCommentService iRewardedAdCommentService;
                    Intrinsics.checkNotNullParameter(component, "component");
                    IRewardedAdCommentService iRewardedAdCommentService2 = iRewardedAdCommentServiceLJII;
                    if (iRewardedAdCommentService2 != null) {
                        iRewardedAdCommentService2.LJ();
                    }
                    if (((Boolean) FixCommentDialogConflictAb.LIZ.getValue()).booleanValue() && (iRewardedAdCommentService = iRewardedAdCommentServiceLJII) != null) {
                        iRewardedAdCommentService.LIZ();
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) throws JSONException {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.a.reportRewardCommentPopShowFailedEvent();
                    IRewardedAdCommentService iRewardedAdCommentService = iRewardedAdCommentServiceLJII;
                    if (iRewardedAdCommentService != null) {
                        iRewardedAdCommentService.LJ();
                    }
                    if (((Boolean) FixCommentDialogConflictAb.LIZ.getValue()).booleanValue()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "failed");
                        EventCenter.enqueueEvent(new Event("ads_inspire_callback", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        IRewardedAdCommentService iRewardedAdCommentService2 = iRewardedAdCommentServiceLJII;
                        if (iRewardedAdCommentService2 != null) {
                            iRewardedAdCommentService2.LIZ();
                        }
                    }
                }
            });
            bulletSdk.open(context, uriBuild, routerOpenConfig, "default_bid");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showRewardToast(Context context, String str) {
        if (str != null && str.length() != 0) {
            if (context == null) {
                try {
                    context = LuckyCatConfigManager.getInstance().getApplication();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.gol8", "srewtoa", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject(str);
            if (C1142800fjf.LIZ(jSONObject)) {
                LuckyCatConfigManager.getInstance().showRewardToast(context, LuckyCatUtils.LIZIZ(jSONObject.optJSONObject("data")));
                return;
            }
            String strOptString = jSONObject.optString("err_tips");
            if (strOptString != null && strOptString.length() > 0) {
                PolarisToastUtils.LJ(context, strOptString);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showTaskPage(String enterFrom, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTaskPage. enterFrom ");
        sb.append(enterFrom);
        C1139330fe4.LIZIZ("task_page_prepare", StringBuilderCache.release(sb), "GoldBoosterServiceImpl");
        C1143790flG c1143790flG = getMPFGoldBoosterGroup().f.b;
        if (c1143790flG != null) {
            c1143790flG.showMoneyGrowthFragment(enterFrom, map);
            return;
        }
        C1139330fe4.LIZJ("task_page_prepare", "showTaskPage FAILED. TaskPageService is null", "GoldBoosterServiceImpl");
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        String strLJ = C1139270fdy.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMPFGoldBoosterGroup().taskPageComponent.getTaskPage() is null,method=showTaskPage,enterFrom=");
        sb2.append(enterFrom);
        uGAllLinksManager.reportError(strLJ, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void reportFeedCardNovelClickEvent(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r6 = com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager.LIZ()
            java.lang.String r0 = "click_homepage_novel_lite"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L73
            java.lang.String r5 = "click"
        L18:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardCallback.j
            java.lang.String r3 = "novel_book_continue_read_info"
            java.lang.String r7 = "novel_book_update_info"
            java.lang.String r8 = "novel_multi_book_info"
            java.lang.String r9 = "novel_more_content"
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L54
            java.lang.String r2 = X.C1030560cod.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 == 0) goto L54
        L42:
            r0 = 1
        L43:
            java.lang.String r6 = "homepage_novel_lite"
            if (r0 == 0) goto L75
            com.bytedance.novel.open_novel_api.service.INovelHomepageService r0 = com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault.LIZ()
            r0.goTab(r6, r11, r1)
            java.lang.String r0 = "feed_novel_card_revisit_recommendation"
            X.C1146630fpq.LJII(r5, r0)
            return
        L54:
            boolean r0 = X.C1146620fpp.d
            if (r0 == 0) goto L71
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r6)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 != 0) goto L42
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r0 == 0) goto L71
            goto L42
        L71:
            r0 = 0
            goto L43
        L73:
            r5 = r11
            goto L18
        L75:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.goldbooster.taskguidecard.TabBubbleManager.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.goldbooster.taskguidecard.TabBubbleManager.LIZ
            java.lang.Object r3 = r0.getValue()
            com.bytedance.keva.Keva r3 = (com.bytedance.keva.Keva) r3
            java.lang.String r0 = "tab_click"
            java.lang.String r2 = com.ss.android.ugc.aweme.goldbooster.taskguidecard.TabBubbleManager.LIZIZ(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r3.storeLong(r2, r0)
            com.bytedance.novel.open_novel_api.service.INovelHomepageService r0 = com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault.LIZ()
            r0.goTab(r6, r11, r4)
            X.C1146630fpq.LJII(r5, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl.reportFeedCardNovelClickEvent(java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void openLynxSchema(Context context, String lynxSchema, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        C1144210flw.LIZ(context, lynxSchema, jSONObject, null);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void deleteCalendarEvent(Activity activity, String str, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RunnableC436420GxB.LIZ(new RunnableC1146040fot(new CalendarReminderManagerProxyNew(activity), activity, str, new InterfaceC1146120fp1() { // from class: X.0fjT
            @Override // X.InterfaceC1146120fp1
            public final void onResult(int i) {
                Function1<Boolean, Unit> function1 = callback;
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                function1.invoke(Boolean.valueOf(z));
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showCustomizeGoldToast(Context context, CharSequence charSequence, CharSequence charSequence2) {
        if (context == null) {
            CrashlyticsWrapper.log("GoldBoosterServiceImpl", "context == null");
            return;
        }
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastGoldFlexibility);
        c1139170fdo.LIZIZ = charSequence;
        c1139170fdo.LIZJ = charSequence2;
        c1139170fdo.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void updatePendantPosition(float f, float f2, boolean z) {
        if (DylitePendantOhrPredictExperiment.LIZIZ()) {
            getMPFPendantGroup().LJ().LLIILZL(f, f2, z);
        }
    }

    private final void openTaskPage(Context context, String str, String str2) {
        InterfaceC1142890fjo watchVideoService;
        HomepageWatchVideoManager homepageWatchVideoManagerLIZ;
        String strLIZ = C1138940fdR.LIZ(str, str2);
        if (!TextUtils.isEmpty(strLIZ)) {
            strLIZ = C1139270fdy.LIZ(strLIZ);
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
            if (iAdsUriJumperServiceLIZ != null) {
                iAdsUriJumperServiceLIZ.startAdsAppActivity(context, strLIZ, null);
            }
            IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
            if (iGoldBoosterService != null && (watchVideoService = iGoldBoosterService.getWatchVideoService()) != null && (homepageWatchVideoManagerLIZ = watchVideoService.LIZ()) != null) {
                homepageWatchVideoManagerLIZ.LIZIZ(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void notifyIsDragUp(float f, float f2, boolean z) {
        if (DylitePendantOhrPredictExperiment.LIZIZ()) {
            DylitePendantOhrComponent dylitePendantOhrComponentLJ = getMPFPendantGroup().LJ();
            dylitePendantOhrComponentLJ.LLI().storeBoolean("is_drag_up", true);
            dylitePendantOhrComponentLJ.LLIILZL(f, f2, z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyIsDragUp is called, realStayOnRight = ");
            sb.append(z);
            sb.append(", x = ");
            sb.append(f);
            sb.append(", y = ");
            sb.append(f2);
            sb.append(", currentPosX = ");
            sb.append(dylitePendantOhrComponentLJ.LLFZ());
            sb.append(", currentPosY = ");
            sb.append(dylitePendantOhrComponentLJ.LLI().getFloat("current_y", 0.0f));
            ALog.i("DylitePendantOhrComponent", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void jumpToTaskPage(java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12, X.C1133120fU3 r13) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.GoldBoosterServiceImpl.jumpToTaskPage(java.lang.String, java.util.Map, X.0fU3):void");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void onRequestPermissionsResult(FragmentActivity activity, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        LuckyCatConfigManager.getInstance().onRequestPermissionsResult(ActivityStack.getTopActivity(), permissions, grantResults, true);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public Disposable requestDiggTask(Aweme aweme, String token, Context context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return DiggTaskManager.LIZ(aweme, token, context, callback);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showIconToast(Context context, String str, int i, int i2) {
        if (context != null && str != null && str.length() != 0) {
            if (i == R.drawable.__res_0x7f08239f) {
                PolarisToastUtils.LIZJ(i2, context, str);
            } else {
                PolarisToastUtils.LIZLLL(i, str, R.color.__res_0x7f060d3b, context, i2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void showLynxPopupWithShowOnSuccess(Context context, String str, boolean z, final Function1<? super Boolean, Unit> callback) {
        LynxInitDataWrapper lynxInitDataWrapperFromString;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String stringValue = SettingsManager.getInstance().getStringValue("lite_ad_reward_video_comment_schema", "aweme://lynxview_popup/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Feden%2Freact_lynx%2Faweme_lite%2Faweme_lite_main_frame%2Fpages%2Finspire-ads-evaluation_speedy%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (StringUtilsKt.isNonNullOrEmpty(stringValue) && context != null) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(stringValue).buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                if (z) {
                    builderBuildUpon.appendQueryParameter("show_on_success", ProfileManager.VERSION);
                }
                Uri uriBuild = builderBuildUpon.build();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showLynxPopupWithShowOnSuccess is called. feData = ");
                sb.append(str);
                ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb));
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Intrinsics.checkNotNull(uriBuild);
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                if (str == null) {
                    lynxInitDataWrapperFromString = null;
                } else {
                    lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(str);
                }
                routerOpenConfig.setLynxInitData(lynxInitDataWrapperFromString);
                routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fjL
                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadSuccess(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        ALog.i("GoldBoosterServiceImpl", "showLynxPopupWithShowOnSuccess#onLoadSuccess");
                        callback.invoke(Boolean.TRUE);
                    }

                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) throws JSONException {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        this.reportRewardCommentPopShowFailedEvent();
                        ALog.e("GoldBoosterServiceImpl", "showLynxPopupWithShowOnSuccess#onLoadFailed");
                        callback.invoke(Boolean.FALSE);
                    }
                });
                bulletSdk.open(context, uriBuild, routerOpenConfig, "default_bid");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.gol8", "slypopwsosu", "java/lang/Exception", ProfileManager.VERSION);
                callback.invoke(Boolean.FALSE);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorMsg = ");
                sb2.append(e.getMessage());
                ALog.e("GoldBoosterServiceImpl", StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("schema = ");
        sb3.append(stringValue);
        sb3.append(", context = ");
        sb3.append(context);
        ALog.i("GoldBoosterServiceImpl", StringBuilderCache.release(sb3));
        callback.invoke(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void doActionWithToken(String token, String uniqueId, String str, JSONObject jSONObject, IDoActionRequestCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1157360g79.LIZ().doActionWithToken(token, uniqueId, str, jSONObject, callback);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public void tryAddCalendarReminder(Activity activity, String str, String str2, String str3, long j, int i, int i2, int i3, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new CalendarReminderManagerProxyNew(activity).LIZLLL(activity, str, str2, str3, j, i, i2, i3, new InterfaceC1146120fp1() { // from class: X.0fjU
            @Override // X.InterfaceC1146120fp1
            public final void onResult(int i4) {
                Function1<Boolean, Unit> function1 = callback;
                boolean z = true;
                if (i4 != 1) {
                    z = false;
                }
                function1.invoke(Boolean.valueOf(z));
            }
        });
    }
}
