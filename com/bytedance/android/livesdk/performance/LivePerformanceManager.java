package com.bytedance.android.livesdk.performance;

import O.O;
import X.AnonymousClass1373;
import X.C04OR;
import X.C04QF;
import X.C1161904Zq;
import X.C1289940jYz;
import X.C137I;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C17NH;
import X.C18CV;
import X.C199997136y;
import X.C1GVX;
import X.C2359291HGy;
import X.C2370471Hk2;
import X.C2378081HwJ;
import X.C2378161HwR;
import X.C274780Aj3;
import X.C282260Av7;
import X.C437630Gz8;
import X.C442650HHg;
import X.C639660OwD;
import X.C788250UpI;
import X.C790740UtJ;
import X.C790770UtM;
import X.C914950ZoA;
import X.C929610aBo;
import X.C934890aKK;
import X.C934960aKR;
import X.C935050aKa;
import X.C935100aKf;
import X.C935140aKj;
import X.C935160aKl;
import X.C935170aKm;
import X.C935200aKp;
import X.C935220aKr;
import X.C935230aKs;
import X.C935260aKv;
import X.C935270aKw;
import X.C935280aKx;
import X.C935290aKy;
import X.C935310aL0;
import X.C935320aL1;
import X.C935330aL2;
import X.C935360aL5;
import X.C935410aLA;
import X.C935480aLH;
import X.C935510aLK;
import X.C935520aLL;
import X.C935570aLQ;
import X.C935590aLS;
import X.C935600aLT;
import X.C935610aLU;
import X.C935670aLa;
import X.C935710aLe;
import X.C935770aLk;
import X.C935780aLl;
import X.C935790aLm;
import X.C935800aLn;
import X.C935850aLs;
import X.C935940aM1;
import X.C936910aNa;
import X.C936980aNh;
import X.InterfaceC1288380jWT;
import X.InterfaceC212618182j;
import X.InterfaceC282270Av8;
import X.InterfaceC789240Uqt;
import X.InterfaceC935240aKt;
import X.InterfaceC935650aLY;
import X.InterfaceC935840aLr;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS184S0000000_22;
import Y.ARunnableS358S0100000_22;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.apm.ILiveMkStallManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.diagnose.DiagnoseEngine;
import com.bytedance.android.livesdk.diagnose.DiagnoseResult;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.battery.LivePerformancePowerHelper;
import com.bytedance.android.livesdk.performance.config.LivePerformanceStrategyConfig;
import com.bytedance.android.livesdk.performance.degrade.LivePerformanceStrategyManager;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptManager;
import com.bytedance.android.livesdk.performance.fwatchdog.RenderFrameOptScene;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallMonitor;
import com.bytedance.android.livesdk.utils.AbiHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasCoreScene;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasLiveScene;
import com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService;
import com.bytedance.android.livesdkapi.performance.IPerformanceCacheData;
import com.bytedance.android.livesdkapi.performance.IPowerPerfManager;
import com.bytedance.android.livesdkapi.performance.Performance;
import com.bytedance.android.livesdkapi.service.IDiagnoseDataManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.perf.WidgetPerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LivePerformanceManager implements IPerformanceManager {
    public Disposable configObservable;
    public Boolean enableInstantCpuRate;
    public boolean enablePythiaMonitor;
    public final InterfaceC1288380jWT fpsMonitorCallback;
    public final Runnable fpsRunnable;
    public boolean hasTryPythia;
    public C935940aM1 hotRoomSetting;
    public AtomicBoolean initPythia;
    public boolean isCpuCapturing;
    public volatile boolean isFPSMonitoring;
    public volatile boolean isPerformanceMonitoring;
    public boolean isResident;
    public volatile boolean isTimerMonitoring;
    public long lastCacheRateReportTime;
    public final LifecycleObserver lifeCycleObserver;
    public final ComponentCallbacks2 lowMemObserver;
    public final Runnable mBasePerformanceRunnable;
    public final Runnable mCpuPerfRunnable;
    public long mEnterOnePlayRoomTime;
    public C935160aKl mExGcInfo;
    public final C935330aL2 mGcMonitor;
    public IHostPerformanceHelper mHostPerformanceHelper;
    public C790770UtM mJsonPerformanceReporter;
    public long mLastAppCpuTime;
    public long mLastCpuCaptureTime;
    public long mLastMonitorTimestamp;
    public long mLastSysCpuTime;
    public ILiveMkStallManager mLiveMkStallManager;
    public ILiveMkStallManager mLiveMkStallManagerForAnchor;
    public final LivePerformancePowerHelper mLivePerformancePowerHelper;
    public final LivePlayerStallManager mLivePlayerStallManager;
    public C935100aKf mLoadStallManager;
    public Handler mMainHandler;
    public HashSet<String> mModuleStartSet;
    public HashSet<String> mModuleStopSet;
    public final C790740UtJ mModulesManager;
    public final C935230aKs mNetworkManager;
    public C935050aKa mOpenLiveManager;
    public final C934960aKR mPerformanceCacheData;
    public IHostPerformanceMonitor mPerformanceMonitor;
    public C934890aKK mPerformanceReporterV2;
    public final LivePerformanceStrategyManager mPerformanceStrategyManager;
    public LivePlayerStallMonitor mPlayerStallMonitor;
    public long mStartFpsMonitorTime;
    public int mTimerCollectionTag;
    public Handler mWorkHandler;
    public HandlerThread mWorkThread;
    public C935590aLS mainThreadScheduleConfig;
    public IPowerPerfManager perfJatoManager;
    public C935670aLa performanceResourceConfig;
    public C935360aL5 performanceSetting;
    public C137I profilePythiaObserver;
    public C935610aLU settingReportConfig;
    public boolean shouldReadConfig;
    public final Runnable spRunnable;
    public final Runnable startGcMonitorRunnable;
    public final Runnable stopGcMonitorRunnable;
    public final Runnable timerMonitorRunnable;
    public int trimLevel;

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getFrameIntervalMillis() {
        return C1289940jYz.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public boolean hasDegrade() {
        return C2370471Hk2.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public IPerformanceCacheData createPerformanceCacheData() {
        return new C934960aKR();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public int getBatteryChange() {
        return this.mPerformanceCacheData.LJJLI;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public double getBatteryCurrent() {
        return this.mPerformanceCacheData.LJJLIIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public int getBatteryLevel() {
        return this.mPerformanceCacheData.LJJJLIIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public double getCpuRate() {
        return this.mPerformanceCacheData.LJIIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getCpuSpeed() {
        return this.mPerformanceCacheData.LJIILIIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public int getCurrentMusicVolume() {
        Lazy lazy = LiveSystemVolumeManager.LIZ;
        return LiveSystemVolumeManager.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getDeviceAvailable() {
        return this.mPerformanceCacheData.LJJIJL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getDeviceThreshold() {
        return this.mPerformanceCacheData.LJJIJLIJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getDeviceTotal() {
        return this.mPerformanceCacheData.LJJIJIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getEffectProcessTextureTime() {
        return this.mPerformanceCacheData.LJLLJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getEffectPureAlgorithmTime() {
        return this.mPerformanceCacheData.LJLLLLLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getEffectPureRenderTime() {
        return this.mPerformanceCacheData.LJLLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getEffectWaitAlgorithmTime() {
        return this.mPerformanceCacheData.LJLLLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getFps() {
        return this.mPerformanceCacheData.LJJLIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getFpsInMin() {
        return this.mPerformanceCacheData.LJJLJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public double getGpuUsed() {
        return this.mPerformanceCacheData.LJIIZILJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getGraphics() {
        return this.mPerformanceCacheData.LJJIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getJavaHeapFree() {
        return this.mPerformanceCacheData.LJJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public long getJavaHeapLeave() {
        return this.mPerformanceCacheData.LJJII;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public long getJavaHeapSum() {
        return this.mPerformanceCacheData.LJJIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getJavaHeapTotal() {
        return this.mPerformanceCacheData.LJIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public int getMaxMusicVolume() {
        Lazy lazy = LiveSystemVolumeManager.LIZ;
        return LiveSystemVolumeManager.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public long getNativeHeapLeave() {
        return this.mPerformanceCacheData.LJJIII;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public long getNativeHeapSum() {
        return this.mPerformanceCacheData.LJJIIJZLJL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public int getNetQuality() {
        return this.mPerformanceCacheData.LJJLIIIJL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getPssDalvik() {
        return this.mPerformanceCacheData.LJIJI;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getPssTotal() {
        return this.mPerformanceCacheData.LJIJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getStreamRealFps() {
        return this.mPerformanceCacheData.LJJJJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getStreamRenderFps() {
        return this.mPerformanceCacheData.LJJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public float getTemperature() {
        return this.mPerformanceCacheData.LJJJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getUIStallDuration() {
        return this.mPerformanceCacheData.LJLJLJ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager, com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager
    public float getUIStallRate() {
        return this.mPerformanceCacheData.LJJLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getVideoCaptureFps() {
        return this.mPerformanceCacheData.LJJJJLL;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public boolean isDeviceMemLow() {
        return this.mPerformanceCacheData.LJJIL;
    }

    public void threadPerfStart() {
        IPowerPerfManager iPowerPerfManager = this.perfJatoManager;
        if (iPowerPerfManager != null) {
            iPowerPerfManager.threadPerfStart();
        }
    }

    private boolean checkAnchorValid() {
        if (this.mPerformanceCacheData.LIZ && this.mLiveMkStallManagerForAnchor != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public Set<String> getModulesInfo() {
        return this.mModulesManager.LIZ.keySet();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public String getScene() {
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        if (c934960aKR == null) {
            return "";
        }
        return c934960aKR.LJI;
    }

    public void notifyCpuCaptureFinish() {
        runOnUIThread(new ARunnableS358S0100000_22(this, 2));
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onEnterFullScreenClean() {
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onEnterFullScreenClean();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onLeaveFullScreenClean() {
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLeaveFullScreenClean();
        }
    }

    public void updateLastMonitorTime() {
        if (!this.isPerformanceMonitoring && !this.isFPSMonitoring) {
            this.mLastMonitorTimestamp = System.currentTimeMillis();
        }
    }

    private boolean checkMinInterval() {
        if (System.currentTimeMillis() - this.mLastMonitorTimestamp > getDuration(2)) {
            return true;
        }
        return false;
    }

    private boolean enableGpu() {
        if (C935570aLQ.LIZ.getValue().LIZ() && C282260Av7.LIZ()) {
            return true;
        }
        return false;
    }

    private void initGpuMonitor() {
        if (enableGpu()) {
            this.mWorkHandler.post(new Runnable() { // from class: X.0aLD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IHostPerformanceMonitor iHostPerformanceMonitor = this.a.mPerformanceMonitor;
                    if (iHostPerformanceMonitor != null) {
                        iHostPerformanceMonitor.initGpuMonitor();
                    }
                }
            });
        }
    }

    private void initPythiaMonitor() {
        if (!this.initPythia.get()) {
            C137I c137i = new C137I() { // from class: X.0aL9
                @Override // X.C137I
                public final void LIZIZ(C987680bhT c987680bhT) {
                    float fLIZJ = c987680bhT.LIZ.LIZJ();
                    float fLIZ = c987680bhT.LIZ.LIZ();
                    LivePerformanceManager livePerformanceManager = this.a;
                    C934960aKR c934960aKR = livePerformanceManager.mPerformanceCacheData;
                    c934960aKR.LJJLIIIJLJLI = fLIZJ;
                    c934960aKR.LJJLIIIJLLLLLLLZ = fLIZ;
                    LivePerformanceStrategyManager livePerformanceStrategyManager = livePerformanceManager.mPerformanceStrategyManager;
                    if (livePerformanceStrategyManager != null) {
                        livePerformanceStrategyManager.onPythiaDataReady(fLIZJ, fLIZ);
                    }
                }
            };
            this.profilePythiaObserver = c137i;
            AnonymousClass1373.LIZJ(c137i);
            this.initPythia.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: stopGpuMonitor, reason: merged with bridge method [inline-methods] */
    public void lambda$startGpuMonitor$3() {
        Handler handler;
        if (enableGpu() && (handler = this.mWorkHandler) != null) {
            handler.post(new Runnable() { // from class: X.0aLF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IHostPerformanceMonitor iHostPerformanceMonitor = this.a.mPerformanceMonitor;
                    if (iHostPerformanceMonitor != null) {
                        iHostPerformanceMonitor.stopGpuMonitor();
                    }
                }
            });
            ALogger.d("LivePerformanceManager", "stopGpuMonitor");
        }
    }

    private void tryPythiaOnce() {
        if (!this.hasTryPythia) {
            boolean zBooleanValue = new SSettingKey<Boolean>() { // from class: X.0Onq
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue();
            this.enablePythiaMonitor = zBooleanValue;
            if (zBooleanValue) {
                C199997136y.LIZJ(C442650HHg.LIZ());
            }
            this.hasTryPythia = true;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onStreamNetStallEnd() {
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            C935260aKv.LJIILIIL = false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onStreamNetStallStart() {
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            C935260aKv.LJIILIIL = true;
            C935260aKv.LJIIJ = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void releaseVideoPlayer() {
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.releaseVideoPlayer();
            ALogger.i("【StartLive】", "releaseVideoPlayer");
        }
    }

    public HashMap<String, Double> threadPerfStop() {
        IPowerPerfManager iPowerPerfManager = this.perfJatoManager;
        if (iPowerPerfManager != null) {
            return iPowerPerfManager.threadPerfStop(new HashMap<>());
        }
        return new HashMap<>();
    }

    private Performance assemblePerformanceData() {
        String strValueOf = String.valueOf(((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom().getRoomId());
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        return new Performance(strValueOf, c934960aKR.LJLILLLLZI, c934960aKR.LJLIIL, c934960aKR.LJLI, c934960aKR.LJJLIIJ, c934960aKR.LJJZZI);
    }

    private boolean checkValid() {
        if (this.mLiveMkStallManager == null && C04OR.LIZ.getValue().LIZ) {
            this.mLiveMkStallManager = new C935520aLL();
        }
        if (this.mLiveMkStallManager == null && ServiceManager.getService(IRoomModuleService.class) != null) {
            this.mLiveMkStallManager = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveMkStallManager(this, new LivePlayerStallManager());
        }
        if (this.mLiveMkStallManager != null) {
            return true;
        }
        return false;
    }

    private void monitorFps() {
        if (check() && !this.isFPSMonitoring) {
            this.isFPSMonitoring = true;
            this.mPerformanceMonitor.startFpsTracer();
            this.mPlayerStallMonitor.start();
            this.mStartFpsMonitorTime = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(this.mMainHandler, this.fpsRunnable);
            this.mMainHandler.postDelayed(this.fpsRunnable, getDuration(4));
        }
    }

    private void startGpuMonitor() {
        if (enableGpu()) {
            InterfaceC282270Av8 interfaceC282270Av8 = new InterfaceC282270Av8() { // from class: X.0aLb
                @Override // X.InterfaceC282270Av8
                public final void LIZ() {
                    this.LIZ.lambda$startGpuMonitor$3();
                }
            };
            if (C935510aLK.LIZ.getValue().booleanValue()) {
                C282260Av7.d.put("gpu_monitor_schedule_ability", interfaceC282270Av8);
                ALogger.d("LivePerformanceScheduleAtomicAbility", new InterfaceC212618182j() { // from class: X.0aLI
                    public final /* synthetic */ String LIZ = "gpu_monitor_schedule_ability";

                    @Override // X.InterfaceC212618182j
                    public final String generate() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setPerformanceAtomicAbilityCallback ");
                        sb.append(this.LIZ);
                        return StringBuilderCache.release(sb);
                    }
                });
            }
            this.mWorkHandler.post(new Runnable() { // from class: X.0aLE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IHostPerformanceMonitor iHostPerformanceMonitor = this.a.mPerformanceMonitor;
                    if (iHostPerformanceMonitor != null) {
                        iHostPerformanceMonitor.startGpuMonitor();
                    }
                }
            });
            ALogger.d("LivePerformanceManager", "startGpuMonitor");
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public String getModule() throws JSONException {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            for (C788250UpI c788250UpI : c790740UtJ.LIZ.values()) {
                jSONObject.put(c788250UpI.LIZ, c788250UpI.LIZIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.mod13", "gmod9str2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getPoorNet() {
        /*
            r8 = this;
            X.0aKp r7 = X.C935200aKp.LIZ
            java.lang.Object r0 = r7.getValue()
            X.0aKq r0 = (X.C935210aKq) r0
            boolean r0 = r0.LIZ()
            r5 = 0
            if (r0 == 0) goto L37
            X.0aKs r4 = r8.mNetworkManager
            r4.getClass()
            java.lang.Object r0 = r7.getValue()
            X.0aKq r0 = (X.C935210aKq) r0
            int r0 = r0.LIZLLL()
            r3 = -1
            r2 = 2
            r1 = 1
            if (r0 != r1) goto L38
            int r0 = r4.LIZLLL
            if (r0 == r2) goto L2c
            if (r0 == r1) goto L2c
            if (r0 != r3) goto L53
        L2c:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LJ
        L32:
            long r2 = r2 - r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 >= 0) goto L55
        L37:
            return r5
        L38:
            java.lang.Object r0 = r7.getValue()
            X.0aKq r0 = (X.C935210aKq) r0
            int r0 = r0.LIZLLL()
            if (r0 != r2) goto L53
            int r0 = r4.LJFF
            if (r0 == r2) goto L4c
            if (r0 == r1) goto L4c
            if (r0 != r3) goto L53
        L4c:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LJ
            goto L32
        L53:
            r2 = 0
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.LivePerformanceManager.getPoorNet():long");
    }

    public void notifyBaseDataReady() {
        runOnUIThread(new ARunnableS358S0100000_22(this, 0));
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLiveCommonPerformanceDataUpdate();
        }
        try {
            if (this.settingReportConfig.LIZ) {
                String cacheRate = SettingCacheV2.LIZ.getCacheRate();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!TextUtils.equals(cacheRate, GeckoXAdapter.INVALID_BUCKET_ID) && jCurrentTimeMillis - this.lastCacheRateReportTime > 60000) {
                    HashMap map = new HashMap();
                    map.put("cache_rate", cacheRate);
                    C2359291HGy.LIZLLL().sendLog("livesdk_setting_sdk_monitor", map, new Object[0]);
                    this.lastCacheRateReportTime = jCurrentTimeMillis;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv124", "nobasdrea2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onEnterPlay() {
        this.mEnterOnePlayRoomTime = System.currentTimeMillis();
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onEnterPlay();
            if (!this.mHostPerformanceHelper.getHostSettings().isEmpty()) {
                Map<String, String> hostSettings = this.mHostPerformanceHelper.getHostSettings();
                if (hostSettings.containsKey("host_abi")) {
                    AbiHelper.inst().setHostAbi(hostSettings.get("host_abi"));
                }
            }
        }
        LivePerformanceStrategyManager livePerformanceStrategyManager = this.mPerformanceStrategyManager;
        if (livePerformanceStrategyManager != null) {
            livePerformanceStrategyManager.onEnterPlay();
        }
        C935270aKw.LIZ.getValue().booleanValue();
    }

    public LivePerformanceManager() {
        LivePlayerStallManager livePlayerStallManager = new LivePlayerStallManager();
        this.mLivePlayerStallManager = livePlayerStallManager;
        this.mPerformanceStrategyManager = new LivePerformanceStrategyManager();
        this.mNetworkManager = new C935230aKs();
        this.mLivePerformancePowerHelper = new LivePerformancePowerHelper();
        this.mGcMonitor = new C935330aL2();
        this.configObservable = null;
        this.shouldReadConfig = true;
        C790740UtJ c790740UtJ = new C790740UtJ();
        this.mModulesManager = c790740UtJ;
        this.mLoadStallManager = new C935100aKf(this, livePlayerStallManager);
        this.mOpenLiveManager = new C935050aKa(this, new LivePlayerStallManager());
        this.mPerformanceCacheData = new C934960aKR();
        this.mTimerCollectionTag = -1;
        this.mStartFpsMonitorTime = -1L;
        this.mEnterOnePlayRoomTime = -1L;
        this.mJsonPerformanceReporter = new C790770UtM(c790740UtJ);
        this.mPerformanceReporterV2 = new C934890aKK(c790740UtJ);
        this.perfJatoManager = null;
        this.performanceSetting = null;
        this.settingReportConfig = new SettingKey<C935610aLU>() { // from class: X.0aLN
            {
                new C935610aLU();
                new C935610aLU();
            }
        }.getValue();
        this.mainThreadScheduleConfig = new SSettingKey<C935590aLS>() { // from class: X.0aLR
            {
                new C935590aLS();
                new C935590aLS();
            }
        }.getValue();
        this.performanceResourceConfig = null;
        this.hotRoomSetting = null;
        this.isResident = false;
        this.enableInstantCpuRate = null;
        this.mLastCpuCaptureTime = -1L;
        this.mLastAppCpuTime = -1L;
        this.mLastSysCpuTime = -1L;
        this.isCpuCapturing = false;
        this.mModuleStartSet = new HashSet<>();
        this.mModuleStopSet = new HashSet<>();
        this.profilePythiaObserver = null;
        this.enablePythiaMonitor = false;
        this.hasTryPythia = false;
        this.initPythia = new AtomicBoolean(false);
        this.mBasePerformanceRunnable = new Runnable() { // from class: X.0aKZ
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1627
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC935040aKZ.run():void");
            }
        };
        this.mCpuPerfRunnable = new Runnable() { // from class: X.0aKz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                LivePerformanceManager livePerformanceManager = this.a;
                if (livePerformanceManager.mPerformanceMonitor != null) {
                    if (!livePerformanceManager.mModuleStartSet.isEmpty() || !this.a.mModuleStopSet.isEmpty()) {
                        LivePerformanceManager livePerformanceManager2 = this.a;
                        livePerformanceManager2.isCpuCapturing = true;
                        Map<String, Long> sceneCpuTime = livePerformanceManager2.mPerformanceMonitor.getSceneCpuTime();
                        if (sceneCpuTime != null && !sceneCpuTime.isEmpty()) {
                            LivePerformanceManager livePerformanceManager3 = this.a;
                            long jLongValue2 = -1;
                            if (sceneCpuTime.get("cpu_time_app") != null) {
                                jLongValue = sceneCpuTime.get("cpu_time_app").longValue();
                            } else {
                                jLongValue = -1;
                            }
                            livePerformanceManager3.mLastAppCpuTime = jLongValue;
                            LivePerformanceManager livePerformanceManager4 = this.a;
                            if (sceneCpuTime.get("cpu_time_app") != null) {
                                jLongValue2 = sceneCpuTime.get("cpu_time_sys").longValue();
                            }
                            livePerformanceManager4.mLastSysCpuTime = jLongValue2;
                        }
                        this.a.notifyCpuCaptureFinish();
                    }
                }
            }
        };
        this.fpsMonitorCallback = new InterfaceC1288380jWT() { // from class: X.0aKd
            @Override // X.InterfaceC1288380jWT
            public final void LIZ(double d, JSONObject jSONObject) throws JSONException, NumberFormatException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LivePerformanceManager livePerformanceManager = this.LIZ;
                long j = jCurrentTimeMillis - livePerformanceManager.mStartFpsMonitorTime;
                livePerformanceManager.mStartFpsMonitorTime = -1L;
                livePerformanceManager.mPerformanceCacheData.LJIIIIZZ(d, jSONObject);
                LivePerformanceManager livePerformanceManager2 = this.LIZ;
                livePerformanceManager2.mPerformanceCacheData.LJLJL = livePerformanceManager2.mPlayerStallMonitor.getVideoOriginInfo();
                LivePerformanceManager livePerformanceManager3 = this.LIZ;
                livePerformanceManager3.mPerformanceCacheData.LJI(livePerformanceManager3.mPlayerStallMonitor.stop());
                this.LIZ.mPerformanceCacheData.LJII(j);
                ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).updateHotRoomInfo(-1.0f, d, -1.0d);
                if (!C785700UlB.LIZ.getValue().booleanValue()) {
                    this.LIZ.isFPSMonitoring = false;
                }
                this.LIZ.updateLastMonitorTime();
                this.LIZ.notifyFpsDataReady();
            }
        };
        this.fpsRunnable = new Runnable() { // from class: X.0aKg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LivePerformanceManager livePerformanceManager = this.a;
                IHostPerformanceMonitor iHostPerformanceMonitor = livePerformanceManager.mPerformanceMonitor;
                if (iHostPerformanceMonitor != null) {
                    iHostPerformanceMonitor.stopFpsTracer(livePerformanceManager.fpsMonitorCallback);
                    if (C785700UlB.LIZ.getValue().booleanValue()) {
                        this.a.isFPSMonitoring = false;
                    }
                }
            }
        };
        this.spRunnable = new Runnable() { // from class: X.0aLW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application applicationLIZ = C442650HHg.LIZ();
                if (applicationLIZ != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = C935700aLd.LIZ;
                    if (j == 0 || jCurrentTimeMillis - j > 86400000) {
                        KevaSpAopHook.getSharedPreferences(applicationLIZ.getApplicationContext(), "clean_storage_pref", 0).edit().putLong("live_enter_date", jCurrentTimeMillis).apply();
                        C935700aLd.LIZ = jCurrentTimeMillis;
                    }
                }
            }
        };
        this.timerMonitorRunnable = new Runnable() { // from class: X.0aL6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.monitorPerformance("resident");
                if (this.a.isTimerMonitoring) {
                    LivePerformanceManager livePerformanceManager = this.a;
                    livePerformanceManager.mWorkHandler.postDelayed(livePerformanceManager.timerMonitorRunnable, livePerformanceManager.getDuration(1));
                }
            }
        };
        this.trimLevel = 0;
        this.lowMemObserver = new ComponentCallbacks2() { // from class: X.0aLM
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i) {
                this.a.trimLevel = i;
            }
        };
        this.lifeCycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0aKi
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackgrounded();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public void onAppBackgrounded() {
                ALogger.d("LivePerformanceManager", "onAppBackgrounded");
                this.a.mPerformanceCacheData.LLIIJI = true;
            }
        };
        this.startGcMonitorRunnable = new Runnable() { // from class: X.0aLG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.mGcMonitor.LIZLLL();
            }
        };
        this.stopGcMonitorRunnable = new Runnable() { // from class: X.0aLC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.mGcMonitor.LIZ();
            }
        };
        this.lastCacheRateReportTime = -1L;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$notifyBaseDataReady$1() {
        C790770UtM c790770UtM = this.mJsonPerformanceReporter;
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        c790770UtM.getClass();
        if (LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().LJIIIIZZ) {
            HashMap map = new HashMap();
            Iterator<InterfaceC789240Uqt> it = c790770UtM.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(map, c934960aKR);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_monitor_base", map, Room.class);
            C929610aBo c929610aBo = c790770UtM.LIZJ;
            boolean z = c934960aKR.LIZ;
            c929610aBo.LIZ++;
            if (c929610aBo.LIZ(map, false, z)) {
                map.put("base_collection_count", String.valueOf(c929610aBo.LIZ));
                if (z) {
                    C936910aNa.LJII("ttlive_performance_monitor_base_anchor", 0, new HashMap(map));
                } else {
                    C936910aNa.LJII("ttlive_performance_monitor_base_audience", 0, new HashMap(map));
                }
                c929610aBo.LIZJ = System.currentTimeMillis();
            }
        }
        C934890aKK c934890aKK = this.mPerformanceReporterV2;
        C934960aKR c934960aKR2 = this.mPerformanceCacheData;
        c934890aKK.getClass();
        if (LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().LJIIIZ) {
            c934890aKK.LIZJ = true;
            if (ServiceManager.getService(IFeatureService.class) != null) {
                ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager().LJIILL("livesdk_performance_base_data_ready", Boolean.TRUE, FeatureType.DYNAMIC_MONITOR);
            }
            c934890aKK.LIZ(c934960aKR2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$notifyCpuCaptureFinish$0() {
        boolean z;
        C788250UpI c788250UpILIZIZ;
        Map<String, String> map;
        C788250UpI c788250UpILIZIZ2;
        Map<String, String> map2;
        if (this.mLastSysCpuTime > 0 && this.mLastAppCpuTime > 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator<String> it = this.mModuleStartSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next) && (c788250UpILIZIZ2 = this.mModulesManager.LIZIZ(next)) != null && (map2 = c788250UpILIZIZ2.LIZIZ) != null) {
                if (z) {
                    map2.put("cpu_time_app_on_module_start", String.valueOf(this.mLastAppCpuTime));
                    c788250UpILIZIZ2.LIZIZ.put("cpu_time_sys_on_module_start", String.valueOf(this.mLastSysCpuTime));
                } else {
                    map2.put("cpu_rate_for_module_available", "true");
                }
            }
        }
        Iterator<String> it2 = this.mModuleStopSet.iterator();
        while (it2.hasNext()) {
            String next2 = it2.next();
            if (!TextUtils.isEmpty(next2) && (c788250UpILIZIZ = this.mModulesManager.LIZIZ(next2)) != null && (map = c788250UpILIZIZ.LIZIZ) != null) {
                if (z) {
                    map.put("cpu_time_app_on_module_stop", String.valueOf(this.mLastAppCpuTime));
                    c788250UpILIZIZ.LIZIZ.put("cpu_time_sys_on_module_stop", String.valueOf(this.mLastSysCpuTime));
                    this.mModulesManager.LIZ(next2);
                } else {
                    map.put("cpu_rate_for_module_available", "true");
                }
            }
        }
        this.mModuleStartSet.clear();
        this.mModuleStopSet.clear();
        this.isCpuCapturing = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$notifyFpsDataReady$2() {
        C790770UtM c790770UtM = this.mJsonPerformanceReporter;
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        c790770UtM.getClass();
        if (LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().LJIIIIZZ) {
            HashMap map = new HashMap();
            Iterator<InterfaceC789240Uqt> it = c790770UtM.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(map, c934960aKR);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_monitor_fps", map, Room.class);
            C929610aBo c929610aBo = c790770UtM.LIZJ;
            boolean z = c934960aKR.LIZ;
            c929610aBo.LIZIZ++;
            if (c929610aBo.LIZ(map, true, z)) {
                map.put("fps_collection_count", String.valueOf(c929610aBo.LIZIZ));
                if (z) {
                    C936910aNa.LJII("ttlive_performance_monitor_fps_anchor", 0, new HashMap(map));
                } else {
                    C936910aNa.LJII("ttlive_performance_monitor_fps_audience", 0, new HashMap(map));
                }
                c929610aBo.LIZLLL = System.currentTimeMillis();
            }
        }
        C934890aKK c934890aKK = this.mPerformanceReporterV2;
        C934960aKR c934960aKR2 = this.mPerformanceCacheData;
        c934890aKK.getClass();
        if (LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().LJIIIZ) {
            c934890aKK.LIZLLL = true;
            if (ServiceManager.getService(IFeatureService.class) != null) {
                ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager().LJIILL("livesdk_performance_fps_data_ready", Boolean.TRUE, FeatureType.DYNAMIC_MONITOR);
            }
            c934890aKK.LIZ(c934960aKR2);
        }
    }

    public void init() {
        ServiceManager.registerService(IPerformanceManager.class, this);
        if (this.performanceSetting == null) {
            this.performanceSetting = LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING();
        }
        C935360aL5 c935360aL5 = this.performanceSetting;
        if (c935360aL5 != null && c935360aL5.LIZ) {
            if (this.performanceResourceConfig == null) {
                C935670aLa _live_performance_resource_config = LiveInitSettingKeys.get_LIVE_PERFORMANCE_RESOURCE_CONFIG();
                this.performanceResourceConfig = _live_performance_resource_config;
                if (_live_performance_resource_config.LIZ) {
                    this.mModulesManager.LIZJ = true;
                }
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LivePerformanceManagerThread", 0);
            this.mWorkThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mWorkThread.getLooper());
            QmiHandler.setName2(transmitHandler, "LivePerformanceManager_init_mWorkHandler");
            this.mWorkHandler = transmitHandler;
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LivePerformanceManager_init_mMainHandler");
            this.mMainHandler = transmitHandler2;
            CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
            Handler handler = this.mWorkHandler;
            Intrinsics.checkNotNullParameter(handler, "handler");
            C2378081HwJ.LJ = handler;
            Context contextLJI = C1621630sBy.LJI();
            if (contextLJI != null) {
                this.trimLevel = 1;
                contextLJI.registerComponentCallbacks(this.lowMemObserver);
            }
            if (this.mLiveMkStallManager == null && ServiceManager.getService(IRoomModuleService.class) != null) {
                if (C04OR.LIZ.getValue().LIZ) {
                    this.mLiveMkStallManager = new C935520aLL();
                } else {
                    this.mLiveMkStallManager = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveMkStallManager(this, new LivePlayerStallManager());
                }
            }
        }
    }

    public void notifyFpsDataReady() throws JSONException {
        IDiagnoseDataManager iDiagnoseDataManager;
        IHotRoomLogCollectService iHotRoomLogCollectService = (IHotRoomLogCollectService) ServiceManager.getService(IHotRoomLogCollectService.class);
        if (iHotRoomLogCollectService != null) {
            iHotRoomLogCollectService.collectPerformance(assemblePerformanceData());
        }
        this.mPerformanceStrategyManager.onPerformanceDataReady(this.mPerformanceCacheData);
        this.mPerformanceCacheData.LJZ = this.mPerformanceStrategyManager.getCurrentPerformanceLevel();
        runOnUIThread(new ARunnableS358S0100000_22(this, 1));
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLiveFpsPerformanceDataUpdate();
        }
        try {
            C935310aL0.LIZ().getClass();
            if (C935320aL1.LIZIZ().a && (iDiagnoseDataManager = (IDiagnoseDataManager) ServiceManager.getService(IDiagnoseDataManager.class)) != null && iDiagnoseDataManager.isInit()) {
                C934890aKK c934890aKK = this.mPerformanceReporterV2;
                C934960aKR c934960aKR = this.mPerformanceCacheData;
                c934890aKK.getClass();
                HashMap map = new HashMap();
                if (c934960aKR != null) {
                    Iterator<InterfaceC789240Uqt> it = c934890aKK.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(map, c934960aKR);
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("diagnoseDataType", 0);
                jSONObject.put("diagnoseDataBasicPerformance", map);
                iDiagnoseDataManager.addDiagnoseData(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv124", "nofpdrea2", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("Diagnose", e);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onExitPlay() {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onExitPlay();
        }
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            HashMap map = new HashMap();
            map.put("enter_from_merge", C935260aKv.LIZ);
            map.put("enter_method", C935260aKv.LIZIZ);
            map.put("room_id", C935260aKv.LIZJ);
            map.put("stop_type", "leave");
            map.put("stall_duration", String.valueOf(C935260aKv.LJIIL));
            map.put("stall_cnt", String.valueOf(C935260aKv.LJIIIZ));
            if (C935260aKv.LJIILIIL) {
                jCurrentTimeMillis = System.currentTimeMillis() - C935260aKv.LJIIJ;
            } else {
                jCurrentTimeMillis = C935260aKv.LJIIJJI;
            }
            map.put("last_stall_duration", String.valueOf(jCurrentTimeMillis));
            if (C935260aKv.LJIILIIL) {
                jCurrentTimeMillis2 = 0;
            } else {
                jCurrentTimeMillis2 = System.currentTimeMillis() - C935260aKv.LJIIJ;
            }
            map.put("last_stall_gap", String.valueOf(jCurrentTimeMillis2));
            C04QF c04qfLJI = C936980aNh.LJI();
            if (c04qfLJI != null) {
                c04qfLJI.sendLog("livesdk_live_videostall_stop", map, new Object[0]);
            }
            C935260aKv.LJIIL = 0L;
            C935260aKv.LJIILIIL = false;
            C935260aKv.LJIIIZ = 0;
            C935260aKv.LJIIJJI = 0L;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onExitRoom() {
        C137I c137i;
        ProcessLifecycleOwner.get().getLifecycle().removeObserver(this.lifeCycleObserver);
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLeaveRoom();
        }
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.stopGcMonitorRunnable);
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.startGcMonitorRunnable);
            this.mWorkHandler.post(this.stopGcMonitorRunnable);
        }
        this.mGcMonitor.LIZ();
        if (this.settingReportConfig.LIZIZ) {
            SettingCacheV2.LIZ.stopCalculateCacheRate();
        }
        LivePerformanceStrategyManager livePerformanceStrategyManager = this.mPerformanceStrategyManager;
        if (livePerformanceStrategyManager != null) {
            livePerformanceStrategyManager.onLeaveRoom();
        }
        boolean z = true;
        if (this.enablePythiaMonitor && (c137i = this.profilePythiaObserver) != null) {
            AnonymousClass1373.LIZLLL(c137i);
            this.profilePythiaObserver = null;
            this.initPythia.compareAndSet(true, false);
        }
        if (this.mainThreadScheduleConfig.LIZ()) {
            try {
                IPowerPerfManager iPowerPerfManager = (IPowerPerfManager) ServiceManager.getService(IPowerPerfManager.class);
                if (iPowerPerfManager != null) {
                    iPowerPerfManager.doJatoRestCore();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv124", "oexiro", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LivePerformanceManager", O.C("Jato ", e.getMessage()));
            }
        }
        if (C935600aLT.LIZ.getValue().getEnable()) {
            C935280aKx c935280aKx = C935280aKx.LIZ;
            C935280aKx.LIZJ();
        }
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            if (C935260aKv.LJFF) {
                C935260aKv.LIZ("leave");
            }
            if (C935260aKv.LJII) {
                C935260aKv.LIZIZ("leave");
            }
            C935260aKv.LJIIL = 0L;
            C935260aKv.LJIILIIL = false;
            C935260aKv.LJIIIZ = 0;
            C935260aKv.LJIIJJI = 0L;
        }
        C935710aLe.LIZ = 0;
        LivePerformancePowerHelper livePerformancePowerHelper = this.mLivePerformancePowerHelper;
        if (((Boolean) livePerformancePowerHelper.LIZJ.getValue()).booleanValue()) {
            try {
                livePerformancePowerHelper.LIZIZ.LJII = System.currentTimeMillis();
                livePerformancePowerHelper.LIZIZ.LJ = C935850aLs.LJ(C1621630sBy.LJI());
                livePerformancePowerHelper.LIZIZ.LJFF = C935850aLs.LIZIZ(C1621630sBy.LJI());
                C935410aLA c935410aLA = livePerformancePowerHelper.LIZIZ;
                c935410aLA.LIZ = livePerformancePowerHelper.LIZ;
                if (!c935410aLA.LJIIIIZZ) {
                    boolean z2 = LivePerformancePowerHelper.LIZLLL;
                    if (!z2) {
                        int iLIZLLL = C935850aLs.LIZLLL(C1621630sBy.LJI());
                        if (iLIZLLL != 2 && iLIZLLL != 4 && iLIZLLL != 5) {
                            z = false;
                        }
                        z2 = z;
                    }
                    c935410aLA.LJIIIIZZ = z2;
                }
                C935290aKy.LIZ(livePerformancePowerHelper.LIZIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.pe.bat13.LivePerformancePowerHelper", "endRecordPowerInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        LivePerformancePowerHelper.LIZLLL = false;
    }

    private boolean check() {
        HandlerThread handlerThread;
        boolean z;
        HandlerThread handlerThread2;
        if (this.performanceSetting == null) {
            this.performanceSetting = LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING();
        }
        C935360aL5 c935360aL5 = this.performanceSetting;
        if (c935360aL5 != null && c935360aL5.LIZ) {
            if (this.mWorkHandler == null || this.mMainHandler == null || (handlerThread2 = this.mWorkThread) == null || !ThreadMethodProxy.isAlive(handlerThread2)) {
                init();
            }
            if (this.mPerformanceMonitor == null && TTLiveSDKContext.getHostService() != null) {
                this.mPerformanceMonitor = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LIZJ();
            }
            if (this.mPlayerStallMonitor == null) {
                this.mPlayerStallMonitor = new LivePlayerStallMonitor(this.mLivePlayerStallManager);
            }
            if (this.enableInstantCpuRate == null) {
                this.enableInstantCpuRate = new SSettingKey<Boolean>() { // from class: X.0Omi
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue();
            }
            if (this.perfJatoManager == null) {
                this.perfJatoManager = (IPowerPerfManager) ServiceManager.getService(IPowerPerfManager.class);
            }
            initGpuMonitor();
            C639660OwD.LIZ.LIZ();
            if (!LiveSystemVolumeManager.LJI) {
                try {
                    AudioManager audioManager = (AudioManager) LiveSystemVolumeManager.LIZJ.getValue();
                    if (audioManager != null) {
                        int iIntValue = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3)).intValue();
                        LiveSystemVolumeManager.LJ = iIntValue;
                        LiveSystemVolumeManager.LJFF = iIntValue;
                    }
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context(), (C437630Gz8) LiveSystemVolumeManager.LIZ.getValue(), (IntentFilter) LiveSystemVolumeManager.LIZIZ.getValue());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.pe.liv161", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    LiveSystemVolumeManager.LJI = true;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.pe.liv161", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            if (this.mHostPerformanceHelper == null && TTLiveSDKContext.getHostService() != null && LiveFlavorUtils.isDouyin) {
                IHostPerformanceHelper iHostPerformanceHelperLJII = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJII();
                this.mHostPerformanceHelper = iHostPerformanceHelperLJII;
                this.mPerformanceStrategyManager.setHostPerformanceHelper(iHostPerformanceHelperLJII);
            }
            C935770aLk value = C914950ZoA.LIZ.getValue();
            if (value != null && value.LIZ > 0) {
                C935310aL0.LIZ().getClass();
                if (!C935320aL1.LIZIZ().a) {
                    C935310aL0.LIZ().getClass();
                    C935310aL0.LIZJ = value;
                    long j = value.LIZIZ;
                    if (j == 0) {
                        j = 300;
                    }
                    C935320aL1 c935320aL1LIZIZ = C935320aL1.LIZIZ();
                    c935320aL1LIZIZ.getClass();
                    ServiceManager.registerService(IDiagnoseDataManager.class, c935320aL1LIZIZ);
                    c935320aL1LIZIZ.a = true;
                    c935320aL1LIZIZ.c = j * 1000;
                    DiagnoseEngine diagnoseEngineLIZLLL = DiagnoseEngine.LIZLLL();
                    C935770aLk c935770aLk = C935310aL0.LIZJ;
                    diagnoseEngineLIZLLL.LJI = c935770aLk;
                    C935790aLm c935790aLm = c935770aLk.LJIIJJI;
                    if (c935790aLm != null && c935790aLm.LIZ) {
                        ((ConcurrentHashMap) DiagnoseEngine.LIZLLL().LJ).put(0, new InterfaceC935840aLr() { // from class: X.0aLg
                            @Override // X.InterfaceC935840aLr
                            public final DiagnoseResult LIZ(DiagnoseEngine diagnoseEngine, DiagnoseResult diagnoseResult) throws JSONException, NumberFormatException {
                                C935770aLk c935770aLk2;
                                C935790aLm c935790aLm2;
                                double d;
                                int i;
                                boolean z2;
                                try {
                                    if (C935320aL1.LIZIZ().a && (c935770aLk2 = diagnoseEngine.LJI) != null && (c935790aLm2 = c935770aLk2.LJIIJJI) != null && c935790aLm2.LIZ) {
                                        StringBuilder sb = new StringBuilder();
                                        StringBuilder sb2 = new StringBuilder();
                                        if (!diagnoseEngine.LIZ.isEmpty()) {
                                            int size = diagnoseEngine.LIZ.size();
                                            i = 0;
                                            double d2 = 0.0d;
                                            for (int i2 = 0; i2 < size; i2++) {
                                                JSONObject jSONObject = diagnoseEngine.LIZ.get(i2);
                                                new HashMap();
                                                if (jSONObject.get("diagnoseDataBasicPerformance") instanceof Map) {
                                                    Map map = (Map) jSONObject.get("diagnoseDataBasicPerformance");
                                                    if (TextUtils.equals(ProfileManager.VERSION, (String) map.get("has_stall"))) {
                                                        i++;
                                                    }
                                                    String str = (String) map.get("stall_ui_rate");
                                                    if (!TextUtils.isEmpty(str)) {
                                                        double d3 = Double.parseDouble(str);
                                                        if (d3 < 0.0d || d3 > 1.0d) {
                                                            d3 = 0.0d;
                                                        }
                                                        d2 += d3;
                                                        if (d3 >= c935770aLk2.LJIIJJI.LIZJ) {
                                                            sb2.append(str);
                                                            sb2.append("#");
                                                        }
                                                    }
                                                    String str2 = (String) map.get("fps");
                                                    if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) >= c935770aLk2.LJIIJJI.LIZLLL) {
                                                        sb.append(str2);
                                                        sb.append("#");
                                                    }
                                                }
                                            }
                                            double d4 = size;
                                            d = 0.0d / d4;
                                            double d5 = d2 / d4;
                                            C935790aLm c935790aLm3 = c935770aLk2.LJIIJJI;
                                            if (i >= c935790aLm3.LJ && d5 >= c935790aLm3.LIZJ) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                        } else {
                                            d = 0.0d;
                                            i = 0;
                                            z2 = false;
                                        }
                                        diagnoseResult.monitorInfo.put("cp_ui_has_stall_count", i);
                                        diagnoseResult.monitorInfo.put("cp_ui_stall_count_avg", d);
                                        if (z2) {
                                            JSONArray jSONArrayOptJSONArray = diagnoseResult.monitorInfo.optJSONArray("diagnose_type");
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put("diagnose_type", "UI卡顿");
                                            jSONObject2.put("diagnose_level", "P2");
                                            jSONArrayOptJSONArray.put(jSONObject2);
                                            JSONObject jSONObjectOptJSONObject = diagnoseResult.monitorInfo.optJSONObject("assistant_performance_info");
                                            if (jSONObjectOptJSONObject == null) {
                                                jSONObjectOptJSONObject = new JSONObject();
                                            }
                                            jSONObjectOptJSONObject.put("fps_over_list", sb.toString());
                                            jSONObjectOptJSONObject.put("ui_stall_rate_over_list", sb2.toString());
                                            diagnoseResult.monitorInfo.put("assistant_performance_info", jSONObjectOptJSONObject);
                                            return diagnoseResult;
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.uis2", "dia", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("DiagnoseIDiagnoseProcessor", e);
                                }
                                return diagnoseResult;
                            }
                        });
                        z = true;
                    } else {
                        z = false;
                    }
                    C935780aLl c935780aLl = C935310aL0.LIZJ.LJIIL;
                    if (c935780aLl != null && c935780aLl.LIZ) {
                        ((ConcurrentHashMap) DiagnoseEngine.LIZLLL().LJ).put(1, new InterfaceC935840aLr() { // from class: X.0aLf
                            /* JADX WARN: Removed duplicated region for block: B:71:0x0197 A[Catch: Exception -> 0x02be, TryCatch #0 {Exception -> 0x02be, blocks: (B:3:0x0006, B:5:0x0010, B:7:0x0016, B:9:0x001a, B:11:0x001e, B:14:0x0043, B:17:0x0052, B:19:0x005a, B:21:0x0064, B:23:0x006a, B:25:0x007b, B:26:0x0089, B:28:0x009a, B:29:0x00a8, B:30:0x00ab, B:32:0x00b3, B:33:0x00c3, B:40:0x00d9, B:101:0x0265, B:103:0x028d, B:104:0x0292, B:41:0x00f7, B:44:0x0104, B:46:0x010c, B:48:0x0116, B:50:0x011c, B:52:0x012a, B:53:0x0130, B:55:0x0138, B:57:0x0140, B:58:0x0142, B:60:0x0149, B:63:0x015b, B:65:0x0163, B:67:0x0173, B:69:0x018d, B:72:0x019b, B:74:0x01a4, B:75:0x01b2, B:79:0x01c9, B:81:0x01d2, B:82:0x01e0, B:86:0x01f7, B:88:0x0201, B:85:0x01f3, B:78:0x01c5, B:71:0x0197, B:89:0x020d, B:90:0x0211, B:92:0x0219, B:97:0x0234, B:99:0x023c), top: B:109:0x0006 }] */
                            @Override // X.InterfaceC935840aLr
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.android.livesdk.diagnose.DiagnoseResult LIZ(com.bytedance.android.livesdk.diagnose.DiagnoseEngine r34, com.bytedance.android.livesdk.diagnose.DiagnoseResult r35) throws org.json.JSONException, java.lang.NumberFormatException {
                                /*
                                    Method dump skipped, instructions count: 720
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C935720aLf.LIZ(com.bytedance.android.livesdk.diagnose.DiagnoseEngine, com.bytedance.android.livesdk.diagnose.DiagnoseResult):com.bytedance.android.livesdk.diagnose.DiagnoseResult");
                            }
                        });
                        z = true;
                    }
                    C935800aLn c935800aLn = C935310aL0.LIZJ.LJIILIIL;
                    if (c935800aLn != null && c935800aLn.LIZ) {
                        ((ConcurrentHashMap) DiagnoseEngine.LIZLLL().LJ).put(2, new InterfaceC935840aLr() { // from class: X.0aLi
                            @Override // X.InterfaceC935840aLr
                            public final DiagnoseResult LIZ(DiagnoseEngine diagnoseEngine, DiagnoseResult diagnoseResult) throws JSONException {
                                C935770aLk c935770aLk2;
                                C935800aLn c935800aLn2;
                                double d;
                                try {
                                    if (C935320aL1.LIZIZ().a && (c935770aLk2 = diagnoseEngine.LJI) != null && (c935800aLn2 = c935770aLk2.LJIILIIL) != null && c935800aLn2.LIZ) {
                                        if (C935320aL1.LIZIZ().b) {
                                            d = c935770aLk2.LJIILIIL.LIZJ;
                                        } else {
                                            d = c935770aLk2.LJIILIIL.LIZLLL;
                                        }
                                        if (!diagnoseEngine.LIZ.isEmpty()) {
                                            boolean z2 = false;
                                            for (int i = 0; i < diagnoseEngine.LIZ.size(); i++) {
                                                JSONObject jSONObject = diagnoseEngine.LIZ.get(i);
                                                if (jSONObject.opt("diagnoseDataBasicPerformance") instanceof Map) {
                                                    String str = (String) ((Map) jSONObject.opt("diagnoseDataBasicPerformance")).get("thermal");
                                                    if (!TextUtils.isEmpty(str) && new JSONObject(str).optDouble("value") > d) {
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                            if (z2) {
                                                JSONArray jSONArrayOptJSONArray = diagnoseResult.monitorInfo.optJSONArray("diagnose_type");
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("diagnose_type", "发热");
                                                jSONObject2.put("diagnose_level", "P2");
                                                jSONArrayOptJSONArray.put(jSONObject2);
                                                return diagnoseResult;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.hot32", "dia", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("DiagnoseIDiagnoseProcessor", e);
                                }
                                return diagnoseResult;
                            }
                        });
                    } else if (z) {
                    }
                    long j2 = C935310aL0.LIZJ.LIZJ;
                    if (j2 == 0) {
                        j2 = 60;
                    }
                    C935310aL0.LIZ = false;
                    C935310aL0.LIZIZ = Observable.interval(j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS184S0000000_22(12), new AConsumerS182S0000000_19(36));
                }
            }
            if (this.shouldReadConfig && this.configObservable == null) {
                this.configObservable = Observable.create(new ObservableOnSubscribe<LivePerformanceStrategyConfig>() { // from class: X.0aL7
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<LivePerformanceStrategyConfig> observableEmitter) {
                        observableEmitter.onNext(StrategyConvertHelper.getObjectStrategyValue("live_performance_config", new LivePerformanceStrategyConfig(), true, true));
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.computation()).subscribe(new AConsumerS109S0100000_22(this, 112));
            }
            if (this.mWorkHandler != null && this.mMainHandler != null && (handlerThread = this.mWorkThread) != null && ThreadMethodProxy.isAlive(handlerThread) && this.mPerformanceMonitor != null) {
                return true;
            }
        }
        return false;
    }

    public static String convertRoomType(LiveMode liveMode) {
        return C1161904Zq.LIZ(liveMode);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onAudioStall(Long l) {
        this.mLivePlayerStallManager.onAudioStall(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onVideoRenderStall(Long l) {
        this.mLivePlayerStallManager.onVideoRenderStall(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsLive(boolean z) {
        this.mPerformanceCacheData.LJ = z;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsMultiProcess(int i) {
        this.mPerformanceCacheData.LIZIZ = i;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsRestartBroadcast(boolean z) {
        this.mPerformanceCacheData.LIZJ = z;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startOpenLiveMonitor(String str) {
        this.mOpenLiveManager.LIZ("create_live", str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startPushStreamMonitor(String str) {
        this.mOpenLiveManager.LIZ("push_stream_success", str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMkStallMonitor(long j) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.start(j);
    }

    public static String convertRoomType(int i) {
        if (i == 15) {
            return "vs_first_show";
        }
        if (i == 14) {
            return "vs_live";
        }
        if (i == 16) {
            return "vs_episode";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void addNetworkObserver(InterfaceC935240aKt interfaceC935240aKt) {
        if (this.mNetworkManager != null && C935200aKp.LIZ.getValue().LIZ() && interfaceC935240aKt != null) {
            C935230aKs c935230aKs = this.mNetworkManager;
            c935230aKs.getClass();
            c935230aKs.LIZJ.add(interfaceC935240aKt);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onMultiModuleStop(String str) {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            c790740UtJ.LIZIZ.remove(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onTTNetDetectResult(String str) {
        if (this.mNetworkManager != null && C935200aKp.LIZ.getValue().LIZ()) {
            this.mNetworkManager.getClass();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void releaseFpsMonitor(String str) {
        if (check() && str != null && !str.isEmpty()) {
            this.mPerformanceMonitor.removeFpsTracer(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void removeNetworkObserver(InterfaceC935240aKt interfaceC935240aKt) {
        if (this.mNetworkManager != null && C935200aKp.LIZ.getValue().LIZ() && interfaceC935240aKt != null) {
            C935230aKs c935230aKs = this.mNetworkManager;
            c935230aKs.getClass();
            c935230aKs.LIZJ.remove(interfaceC935240aKt);
        }
    }

    public void runOnUIThread(Runnable runnable) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
        } else {
            this.mMainHandler.post(runnable);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsAnchor(boolean z) {
        this.mPerformanceCacheData.LIZ(z);
        if (C935320aL1.LIZIZ().a) {
            C935320aL1.LIZIZ().b = z;
        }
        WidgetPerfManager.getInstance().setIsAnchor(z);
        this.mLivePerformancePowerHelper.LIZ = z;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setStreamType(C17NH c17nh) {
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        LiveMode liveMode = (LiveMode) ModelUtilsKt.LIZ(LiveMode.class, c17nh);
        c934960aKR.getClass();
        c934960aKR.LJFF = C1161904Zq.LIZ(liveMode);
    }

    private void getBusinessInfo(JSONObject jSONObject) throws JSONException {
        try {
            RevPkState revPkStateLJII = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJII();
            if (revPkStateLJII == RevPkState.PK || revPkStateLJII == RevPkState.PENAL || revPkStateLJII == RevPkState.FINISHED) {
                jSONObject.put("isPK", true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv124", "gbusi", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("Diagnose", e);
        }
    }

    private void initAnchorManager(boolean z) {
        if (AnchorPerformanceConfig.open() && this.mPerformanceCacheData.LIZ && this.mLiveMkStallManagerForAnchor == null && ServiceManager.getService(IRoomModuleService.class) != null) {
            ALogger.i("LiveAnchorStallManager", "New LiveAnchorStallManager");
            this.mLiveMkStallManagerForAnchor = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newAnchorMkStallManager(this, new LivePlayerStallManager(), z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void forceStopLoadStallMonitor(long j) {
        C935100aKf c935100aKf = this.mLoadStallManager;
        c935100aKf.getClass();
        if (C935170aKm.LIZ.getValue().longValue() > 0 && c935100aKf.LIZJ && j == c935100aKf.LJ.LJII) {
            c935100aKf.LIZIZ.stopMonitorFps("load_stall", c935100aKf.LJFF);
            c935100aKf.LIZIZ.releaseFpsMonitor("load_stall");
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onEffectiveConnectionTypeChanged(int i) {
        int i2;
        if (this.mNetworkManager != null) {
            C935200aKp c935200aKp = C935200aKp.LIZ;
            if (c935200aKp.getValue().LIZ()) {
                C935230aKs c935230aKs = this.mNetworkManager;
                c935230aKs.getClass();
                if (i < 0) {
                    i2 = -1;
                } else if (i <= 3) {
                    i2 = 1;
                } else if (i <= 5) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
                int i3 = c935230aKs.LJFF;
                if (i2 != i3) {
                    c935230aKs.LJFF = i2;
                    if (c935200aKp.getValue().LIZLLL() == 2) {
                        c935230aKs.LIZIZ(i3, c935230aKs.LJFF);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onStreamNetStall(Long l) {
        this.mLivePlayerStallManager.onStreamNetStall(l);
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            long jLongValue = l.longValue();
            C935260aKv.LJIIL += jLongValue;
            C935260aKv.LJIIIZ++;
            C935260aKv.LJIIJJI = jLongValue;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setStreamType(int i) {
        String str;
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        c934960aKR.getClass();
        if (i == 15) {
            str = "vs_first_show";
        } else if (i == 14) {
            str = "vs_live";
        } else if (i == 16) {
            str = "vs_episode";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        c934960aKR.LJFF = str;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startLoadStallMonitor(long j) {
        C935100aKf c935100aKf = this.mLoadStallManager;
        c935100aKf.getClass();
        if (C935170aKm.LIZ.getValue().longValue() > 0 && !c935100aKf.LIZJ) {
            c935100aKf.LIZJ = true;
            c935100aKf.LJ.LJIIJJI.getAndIncrement();
            c935100aKf.LJ.LJII = j;
            c935100aKf.LIZLLL = System.currentTimeMillis();
            c935100aKf.LIZIZ.startMonitorFps("load_stall");
            c935100aKf.LIZ.start();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMonitorFps(String str) {
        if (check() && str != null && !str.isEmpty()) {
            this.mPerformanceMonitor.startFpsTracer(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startTimerMonitor(int i) {
        if (!check()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimerMonitor tag");
        sb.append(i);
        ALogger.d("LivePerformanceManager", StringBuilderCache.release(sb));
        this.mTimerCollectionTag = i;
        if (this.isTimerMonitoring) {
            return;
        }
        this.isTimerMonitoring = true;
        IHostPerformanceMonitor iHostPerformanceMonitor = this.mPerformanceMonitor;
        if (iHostPerformanceMonitor != null) {
            iHostPerformanceMonitor.init();
        }
        startGpuMonitor();
        QmiHandler.removeCallbacks2(this.mWorkHandler, this.timerMonitorRunnable);
        this.mWorkHandler.post(this.timerMonitorRunnable);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopTimerMonitor(int i) {
        if (check() && this.isTimerMonitoring && i == this.mTimerCollectionTag) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopTimerMonitor tag");
            sb.append(i);
            ALogger.d("LivePerformanceManager", StringBuilderCache.release(sb));
            this.isTimerMonitoring = false;
            lambda$startGpuMonitor$3();
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.timerMonitorRunnable);
        }
    }

    public long getDuration(int i) {
        String anchorId;
        long j;
        long j2;
        if (this.performanceSetting == null) {
            this.performanceSetting = LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING();
        }
        if (this.hotRoomSetting == null) {
            this.hotRoomSetting = LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING();
        }
        boolean z = true;
        if (i != 1) {
            j = 8000;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return 0L;
                    }
                    C935360aL5 c935360aL5 = this.performanceSetting;
                    if (c935360aL5 != null) {
                        boolean z2 = this.mPerformanceCacheData.LIZ;
                        j = PageSessionHandleDelay.DEFAULT;
                        if (z2) {
                            long j3 = c935360aL5.LJII;
                            if (j3 > 0) {
                                return j3;
                            }
                        } else {
                            long j4 = c935360aL5.LJ;
                            if (j4 > 0) {
                                return j4;
                            }
                        }
                    }
                } else {
                    C935360aL5 c935360aL52 = this.performanceSetting;
                    if (c935360aL52 != null) {
                        j = c935360aL52.LIZLLL;
                        if (j < 0) {
                            return 1000L;
                        }
                    } else {
                        return 1000L;
                    }
                }
            } else {
                C935360aL5 c935360aL53 = this.performanceSetting;
                if (c935360aL53 != null) {
                    if (this.mPerformanceCacheData.LIZ) {
                        long j5 = c935360aL53.LJI;
                        if (j5 >= 0) {
                            return j5;
                        }
                    } else {
                        long j6 = c935360aL53.LIZJ;
                        if (j6 >= 0) {
                            return j6;
                        }
                    }
                }
            }
        } else {
            Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            if (currentRoom != null) {
                anchorId = currentRoom.getAnchorId();
            } else {
                anchorId = null;
            }
            C935940aM1 c935940aM1 = this.hotRoomSetting;
            boolean z3 = c935940aM1.LIZ;
            List<String> list = c935940aM1.LIZJ;
            if (!z3 || list == null || (!list.contains("all") && (anchorId == null || !list.contains(anchorId)))) {
                z = false;
            }
            j = 15000;
            if (this.mPerformanceCacheData.LIZ) {
                C935360aL5 c935360aL54 = this.performanceSetting;
                if (c935360aL54 != null) {
                    long j7 = c935360aL54.LJFF;
                    if (j7 > 0) {
                        return j7;
                    }
                }
            } else {
                if (z) {
                    long j8 = this.hotRoomSetting.LIZIZ;
                    if (j8 > 0) {
                        j2 = j8;
                    } else {
                        j2 = 15000;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set duration from hotRoomSetting value: ");
                    sb.append(j2);
                    ALogger.i("LivePerformanceManager", StringBuilderCache.release(sb));
                    return j2;
                }
                C935360aL5 c935360aL55 = this.performanceSetting;
                if (c935360aL55 != null) {
                    long j9 = c935360aL55.LIZIZ;
                    if (j9 > 0) {
                        return j9;
                    }
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void monitorPerformance(String str) {
        if (check() && !this.isPerformanceMonitoring && !this.isFPSMonitoring && checkMinInterval()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorPerformance scene");
            sb.append(str);
            ALogger.d("LivePerformanceManager", StringBuilderCache.release(sb));
            this.isResident = "resident".equals(str);
            this.isPerformanceMonitoring = true;
            this.mPerformanceCacheData.LJIIJJI.getAndIncrement();
            this.mPerformanceCacheData.LJI = str;
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.mBasePerformanceRunnable);
            this.mWorkHandler.postDelayed(this.mBasePerformanceRunnable, getDuration(3));
            if (this.mPerformanceStrategyManager != null) {
                C199997136y.LJ("live");
            }
            monitorFps();
            if (!this.isResident && this.isTimerMonitoring) {
                QmiHandler.removeCallbacks2(this.mWorkHandler, this.timerMonitorRunnable);
                this.mWorkHandler.postDelayed(this.timerMonitorRunnable, getDuration(1));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("monitor canceled, scene = ");
        sb2.append(str);
        sb2.append(" ,isPerformanceMonitoring = ");
        sb2.append(this.isPerformanceMonitoring);
        sb2.append(", isFPSMonitoring = ");
        sb2.append(this.isFPSMonitoring);
        ALogger.i("LivePerformanceManager", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0171  */
    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEnterRoom(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.LivePerformanceManager.onEnterRoom(android.os.Bundle):void");
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onModuleStop(String moduleName) {
        ILiveLogFilter filter;
        C935670aLa c935670aLa = this.performanceResourceConfig;
        if (c935670aLa != null && c935670aLa.LIZ && !TextUtils.isEmpty(moduleName)) {
            C788250UpI c788250UpILIZIZ = this.mModulesManager.LIZIZ(moduleName);
            if (c788250UpILIZIZ == null) {
                return;
            }
            Map<String, String> map = c788250UpILIZIZ.LIZIZ;
            if (map == null) {
                map = new HashMap<>();
            }
            if (TextUtils.equals(moduleName, "live_enter_room") && (filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class)) != null && filter.getMap() != null && !filter.getMap().isEmpty() && filter.getMap().containsKey("action_type")) {
                map.put("action_type", String.valueOf(filter.getMap().get("action_type")));
            }
            if (!map.containsKey("cpu_rate_for_module_available") || !TextUtils.equals(map.get("cpu_rate_for_module_available"), "true")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastCpuCaptureTime <= this.performanceResourceConfig.LIZIZ && !this.isCpuCapturing) {
                    map.put("cpu_time_app_on_module_stop", String.valueOf(this.mLastAppCpuTime));
                    map.put("cpu_time_sys_on_module_stop", String.valueOf(this.mLastSysCpuTime));
                } else {
                    this.mModuleStopSet.add(moduleName);
                    map.put("cpu_time_app_on_module_stop", GeckoXAdapter.INVALID_BUCKET_ID);
                    map.put("cpu_time_sys_on_module_stop", GeckoXAdapter.INVALID_BUCKET_ID);
                    if (!this.isCpuCapturing) {
                        this.mLastCpuCaptureTime = jCurrentTimeMillis;
                        QmiHandler.removeCallbacks2(this.mWorkHandler, this.mCpuPerfRunnable);
                        this.mWorkHandler.post(this.mCpuPerfRunnable);
                    }
                }
            }
            c788250UpILIZIZ.LIZIZ = map;
        }
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(moduleName)) {
            if (!c790740UtJ.LIZJ) {
                c790740UtJ.LIZ.remove(moduleName);
            } else {
                c790740UtJ.LIZ(moduleName);
            }
        }
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (Intrinsics.areEqual(moduleName, "live_enter_room")) {
            C935710aLe.LIZ &= ~AtlasCoreScene.ENTER_ROOM.getBit();
            C935280aKx c935280aKx = C935280aKx.LIZ;
            C935280aKx.LIZLLL(AtlasLiveScene.WATCH);
        }
        if (moduleName == "live_enter_room") {
            int i = RenderFrameOptManager.LIZ;
            RenderFrameOptScene scene = RenderFrameOptScene.ENTER_ROOM;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (RenderFrameOptManager.LIZ().LIZIZ) {
                int i2 = (~scene.getBit()) & RenderFrameOptManager.LIZLLL;
                RenderFrameOptManager.LIZLLL = i2;
                if (i2 == 0) {
                    WidgetFrameworkOptHelper.LJII(RenderFrameOptManager.LIZ().LJ);
                }
            }
        }
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void release(int i) {
        if (i != this.mTimerCollectionTag) {
            return;
        }
        ALogger.d("LivePerformanceManager", "release tag" + i);
        C935220aKr c935220aKr = C639660OwD.LIZ;
        synchronized (c935220aKr) {
            if (c935220aKr.LIZJ) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context(), c935220aKr.LIZ);
                    c935220aKr.LIZJ = false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv247", "unregrec4", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (LiveSystemVolumeManager.LJI) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context(), (C437630Gz8) LiveSystemVolumeManager.LIZ.getValue());
                LiveSystemVolumeManager.LJI = false;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.pe.liv161", "end", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.timerMonitorRunnable);
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.mBasePerformanceRunnable);
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.mCpuPerfRunnable);
        }
        Handler handler2 = this.mMainHandler;
        if (handler2 != null) {
            QmiHandler.removeCallbacks2(handler2, this.fpsRunnable);
            if (this.mPerformanceMonitor != null && this.isFPSMonitoring) {
                this.mPerformanceMonitor.stopFpsTracer(this.fpsMonitorCallback);
            }
        }
        lambda$startGpuMonitor$3();
        this.isTimerMonitoring = false;
        this.isPerformanceMonitoring = false;
        this.isFPSMonitoring = false;
        this.isCpuCapturing = false;
        C935310aL0.LIZ().getClass();
        if (C935320aL1.LIZIZ().a) {
            C935310aL0.LIZ().getClass();
            C935310aL0.LIZIZ();
        }
        this.mPerformanceStrategyManager.release();
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLeaveRoom();
        }
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        try {
            HandlerThread handlerThread = this.mWorkThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.mWorkThread = null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.pe.liv124", "rel", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HandlerThread", e2.getMessage());
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            contextLJI.unregisterComponentCallbacks(this.lowMemObserver);
        }
        if (AnchorPerformanceConfig.open()) {
            this.mLiveMkStallManagerForAnchor = null;
        }
        if (C935510aLK.LIZ.getValue().booleanValue()) {
            C282260Av7.d.clear();
        }
        C18CV.LIZIZ.stop();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onCommerceLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyCommerceLoaded(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onContinueShowStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyContinueShowStart(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onDirectShowStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyDirectShowStart(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onFastGiftLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyFastGiftLoaded(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onFirstFrameReady(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyFirstFrameReady(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onGiftLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyGiftLoaded(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP0WidgetLoaded(long j, String str) {
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP0WidgetLoaded(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onPartShowStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyPartShowStart(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onRoomFragmentCreated(long j, String str) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.notifyRoomFragmentCreated(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMkStallMonitorForAnchor(long j, boolean z) {
        initAnchorManager(z);
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.start(j);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onInitRoomStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyInitRoomStart(j, str);
        } else {
            this.mLiveMkStallManager.notifyInitRoomStart(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onMultiModuleStart(String str, JSONArray jSONArray) {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C1GVX.LJII(c790740UtJ.LIZIZ, str, jSONArray);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onOtherWidgetLoadStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyOtherWidgetLoadStart(j, str);
        }
        this.mLiveMkStallManager.notifyOtherWidgetLoadStart(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP1WidgetLoadStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP1WidgetLoadStart(j, str);
        } else {
            this.mLiveMkStallManager.notifyP1WidgetLoadStart(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP1WidgetLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP1WidgetLoaded(j, str);
        } else {
            this.mLiveMkStallManager.notifyP1WidgetLoaded(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP2WidgetLoadStart(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP2WidgetLoadStart(j, str);
        } else {
            this.mLiveMkStallManager.notifyP2WidgetLoadStart(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP2WidgetLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP2WidgetLoaded(j, str);
        } else {
            this.mLiveMkStallManager.notifyP2WidgetLoaded(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onWidgetLoaded(long j, String str) {
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyWidgetLoaded(j, str);
        } else {
            this.mLiveMkStallManager.notifyWidgetLoaded(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void sendLog(long j, String str) {
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.sendLogIfCollected(j, str);
            ALogger.i("LiveAnchorStallManager", "Send Log");
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMonitorFps(String str, Window window) {
        IHostPerformanceMonitor iHostPerformanceMonitor;
        if (check() && str != null && !str.isEmpty() && (iHostPerformanceMonitor = this.mPerformanceMonitor) != null) {
            iHostPerformanceMonitor.startFpsTracer(str, window);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopMonitorFps(String str, InterfaceC935650aLY interfaceC935650aLY) {
        if (check() && str != null && !str.isEmpty()) {
            C935480aLH c935480aLH = new C935480aLH(interfaceC935650aLY);
            this.mPerformanceMonitor.stopFpsTracer(str, c935480aLH, c935480aLH);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onMultiModuleStart(String str, JSONObject jSONObject) {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C1GVX.LJII(c790740UtJ.LIZIZ, str, jSONObject);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP0WidgetLoadStart(long j, String str) {
        if (C935270aKw.LIZ.getValue().booleanValue()) {
            C935260aKv.LIZJ = String.valueOf(j);
        }
        if (!checkValid()) {
            return;
        }
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.notifyP0WidgetLoadStart(j, str);
        } else {
            this.mLiveMkStallManager.notifyP0WidgetLoadStart(j, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onMultiModuleStart(String str, String str2) throws JSONException {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C1GVX.LJIIIIZZ(c790740UtJ.LIZIZ, str, str2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onModuleStart(String moduleName, Map<String, String> map) {
        C935670aLa c935670aLa = this.performanceResourceConfig;
        if (c935670aLa != null && c935670aLa.LIZ) {
            if (map == null) {
                map = new HashMap<>();
            } else if (!(map instanceof HashMap)) {
                map = new HashMap(map);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.mLastCpuCaptureTime <= this.performanceResourceConfig.LIZIZ && !this.isCpuCapturing) {
                map.put("cpu_time_app_on_module_start", String.valueOf(this.mLastAppCpuTime));
                map.put("cpu_time_sys_on_module_start", String.valueOf(this.mLastSysCpuTime));
            } else {
                this.mModuleStartSet.add(moduleName);
                map.put("cpu_time_app_on_module_start", GeckoXAdapter.INVALID_BUCKET_ID);
                map.put("cpu_time_sys_on_module_start", GeckoXAdapter.INVALID_BUCKET_ID);
                if (!this.isCpuCapturing) {
                    this.mLastCpuCaptureTime = jCurrentTimeMillis;
                    QmiHandler.removeCallbacks2(this.mWorkHandler, this.mCpuPerfRunnable);
                    this.mWorkHandler.post(this.mCpuPerfRunnable);
                }
            }
        }
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(moduleName)) {
            c790740UtJ.LIZ.put(moduleName, new C788250UpI(moduleName, map));
        }
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (Intrinsics.areEqual(moduleName, "live_enter_room")) {
            C935710aLe.LIZ |= AtlasCoreScene.ENTER_ROOM.getBit();
            C935280aKx c935280aKx = C935280aKx.LIZ;
            C935280aKx.LIZLLL(AtlasLiveScene.ENTER);
        }
        if (moduleName == "live_enter_room") {
            int i = RenderFrameOptManager.LIZ;
            RenderFrameOptManager.LIZIZ(RenderFrameOptScene.ENTER_ROOM);
        }
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onMultiModuleStart(String str, int i) throws JSONException {
        C790740UtJ c790740UtJ = this.mModulesManager;
        c790740UtJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C1GVX.LJFF(c790740UtJ.LIZIZ, str, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0AtZ] */
    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void reportMemoryWhenEnterLivePage(androidx.fragment.app.Fragment r8, final boolean r9) {
        /*
            r7 = this;
            android.os.Handler r4 = r7.mWorkHandler
            if (r4 != 0) goto L5
            return
        L5:
            X.0aL5 r0 = com.bytedance.android.livesdk.config.LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING()
            boolean r0 = r0.LJIIJJI
            if (r0 != 0) goto Le
            return
        Le:
            java.lang.ref.WeakReference<android.app.Activity> r0 = X.C281280AtX.LIZ
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto L20
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r1 != r0) goto L20
        L1f:
            return
        L20:
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            if (r1 == 0) goto L1f
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L1f
            boolean r0 = r1.isDestroyed()
            if (r0 != 0) goto L1f
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            X.C281280AtX.LIZ = r0
            X.0AtZ r0 = X.C281280AtX.LIZIZ
            if (r0 != 0) goto L4d
            X.0AtZ r0 = new X.0AtZ
            r0.<init>()
            X.C281280AtX.LIZIZ = r0
            android.app.Application r1 = r1.getApplication()
            X.0AtZ r0 = X.C281280AtX.LIZIZ
            r1.registerActivityLifecycleCallbacks(r0)
        L4d:
            android.os.Bundle r1 = r8.getArguments()
            if (r1 == 0) goto Lab
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 == 0) goto Lab
            java.lang.String r6 = "enter_from_merge"
            java.lang.String r5 = "enter_method"
            if (r9 == 0) goto L8c
            java.lang.String r0 = "extra"
            android.os.Bundle r1 = r1.getBundle(r0)
            if (r1 == 0) goto Lab
            java.lang.String r0 = "source_params"
            android.os.Bundle r0 = r1.getBundle(r0)
            if (r0 == 0) goto Lab
            java.lang.String r1 = r0.getString(r6)
            java.lang.String r0 = r0.getString(r5)
            android.util.Pair r1 = android.util.Pair.create(r1, r0)
        L79:
            if (r1 == 0) goto Lab
            java.lang.Object r0 = r1.first
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.second
            java.lang.String r3 = (java.lang.String) r3
        L83:
            X.0AtY r1 = new X.0AtY
            r1.<init>()
            r4.post(r1)
            return
        L8c:
            android.os.Bundle r2 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r1)
            if (r2 == 0) goto Lab
            java.lang.String r0 = "enter_from_ad_type"
            java.lang.String r1 = r2.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto La2
            java.lang.String r1 = r2.getString(r6)
        La2:
            java.lang.String r0 = r2.getString(r5)
            android.util.Pair r1 = android.util.Pair.create(r1, r0)
            goto L79
        Lab:
            r0 = r3
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.LivePerformanceManager.reportMemoryWhenEnterLivePage(androidx.fragment.app.Fragment, boolean):void");
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setPushStreamInfo(double d, double d2, double d3) {
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        c934960aKR.LJJJIL = d3;
        c934960aKR.LJJJJ = d2;
        c934960aKR.LJJJJLL = d;
        this.mPerformanceStrategyManager.onPushStreamInfoReady(c934960aKR);
        this.mPerformanceCacheData.LJZ = this.mPerformanceStrategyManager.getCurrentPerformanceLevel();
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updatePushStreamInfo(d, d2, d3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[PHI: r1
      0x0043: PHI (r1v29 java.lang.Integer) = (r1v3 java.lang.Integer), (r1v7 java.lang.Integer) binds: [B:11:0x0032, B:65:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRTTOrThroughputEstimatesComputed(int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.LivePerformanceManager.onRTTOrThroughputEstimatesComputed(int, int, int):void");
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopMkStallMonitorAnchor(long j, String str, String str2, String str3) {
        if (checkAnchorValid()) {
            this.mLiveMkStallManagerForAnchor.stop(j, str, str2, false, str3, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stop LiveAnchorStallManager from ");
            sb.append(str3);
            ALogger.i("LiveAnchorStallManager", StringBuilderCache.release(sb));
            if (str3 == "destroy") {
                this.mLiveMkStallManagerForAnchor = null;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onPacketLossComputed(int i, double d, double d2, double d3, double d4) {
        if (this.mNetworkManager != null && C935200aKp.LIZ.getValue().LIZ()) {
            this.mNetworkManager.getClass();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setEffectInfo(double d, double d2, double d3, double d4, String effectParams) {
        C934960aKR c934960aKR = this.mPerformanceCacheData;
        c934960aKR.getClass();
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        c934960aKR.LJLLJ = d;
        c934960aKR.LJLLL = d2;
        c934960aKR.LJLLLL = d3;
        c934960aKR.LJLLLLLL = d4;
        c934960aKR.LJLZ = effectParams;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopMkStallMonitor(long j, String str, String str2, boolean z, Function0<Unit> function0) {
        if (!checkValid()) {
            return;
        }
        this.mLiveMkStallManager.stop(j, str, str2, z, "", function0);
    }
}
