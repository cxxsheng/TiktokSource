package com.bytedance.android.livesdk.performance.degrade;

import O.O;
import X.AnonymousClass1373;
import X.C0ZZH;
import X.C1155604Xf;
import X.C1408280mdr;
import X.C1891780zDh;
import X.C18CF;
import X.C18CM;
import X.C18CQ;
import X.C18CU;
import X.C21202317rO;
import X.C2359291HGy;
import X.C2370471Hk2;
import X.C2377971Hw8;
import X.C2377991HwA;
import X.C2378001HwB;
import X.C2378011HwC;
import X.C2378021HwD;
import X.C2378081HwJ;
import X.C275410Ak4;
import X.C286780B5t;
import X.C442650HHg;
import X.C635440OpP;
import X.C637000Orv;
import X.C908230ZdK;
import X.C918080ZtD;
import X.C934960aKR;
import X.C935510aLK;
import Y.AActionS421S0200000_47;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.log.ALoggerConfigHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_APM_MONITOR_V2;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.LiveDegradeThresholdSetting;
import com.bytedance.android.livesdk.performance.LivePerformancePythiaConfig;
import com.bytedance.android.livesdk.performance.aapleasure.AAPleasureRegister;
import com.bytedance.android.livesdk.performance.config.LivePerformanceStrategyConfig;
import com.bytedance.android.livesdk.performance.degrade.LivePerformanceStrategyManager;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.android.livesdkapi.service.IPerfBalanceService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.unitm.api.IThermalStatusManager;
import com.bytedance.unitm.core.UniteThermal;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes49.dex */
public class LivePerformanceStrategyManager implements IPerformanceStrategyManager {
    public static String degradeReason = "NONE";
    public static String enhanceReason = "NONE";
    public static boolean hasStallIssue = false;
    public static int hasStallIssueCount = 0;
    public static long mDegradeDuration = -1;
    public static long mEnhanceDuration = -1;
    public int currentPerformanceLevel;
    public boolean enableMonitorMerge;
    public boolean hasReportMonitorMerge;
    public boolean hasTriggerDegradeEleven;
    public boolean hasTriggerDegradeOne;
    public boolean hasTriggerDegradeTwo;
    public C2377971Hw8 mAnchorDegradeStrategy;
    public LivePerformancePythiaConfig mLivePerformancePythiaConfig;
    public LivePerformanceStrategyConfig mLivePerformanceStrategyConfig;
    public C2377991HwA mPerformanceDegradeFour;
    public C2377991HwA mPerformanceDegradeOne;
    public C2377991HwA mPerformanceDegradeThree;
    public C2377991HwA mPerformanceDegradeTwo;
    public C2377991HwA mPerformanceEnhanceSeven;
    public C2377991HwA mPerformanceEnhanceSix;
    public C2378011HwC mPowerDegradeEleven;
    public C2378011HwC mPowerDegradeTwelve;
    public C2378011HwC mPowerEnhanceSixteen;
    public LiveDegradeThresholdSetting setting;
    public boolean hasTriggerOrigin = true;
    public Map<String, String> monitorInfoAction = new HashMap();
    public Map<String, String> monitorInfoNotify = new HashMap();
    public Map<String, String> basePerformanceInfo = new HashMap();
    public long mRecoverStartTime = -1;
    public long mLowBatteryStartTime = -1;
    public long mDegradeStartTime = -1;
    public long mEnhanceStartTime = -1;
    public volatile boolean hasInitConfig = false;
    public boolean lev11Res = false;
    public boolean lev4Res = false;
    public boolean lev3Res = false;
    public boolean lev2Res = false;
    public boolean lev1Res = false;
    public boolean lev6Res = false;
    public boolean isAnchor = false;
    public long mLastPushStreamUpdateTime = -1;
    public boolean hasJudgeOnce = false;
    public Disposable localTestDisposable = null;
    public IHostPerformanceHelper mHostPerformanceHelper = null;
    public Map<Integer, BasePerformanceStrategyTask> mPerforamnceStrategyTaskMap = new ConcurrentHashMap();
    public AAPleasureManager pleasureManager = null;
    public final IPerformanceStrategyMonitor performanceMonitor = new IPerformanceStrategyMonitor() { // from class: X.1Hw9
        @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor
        public final void updatePerformanceExecuteMonitor(Map<String, String> map, int i) {
            boolean z;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            LivePerformanceStrategyManager livePerformanceStrategyManager = this.LIZ;
            if (livePerformanceStrategyManager.enableMonitorMerge) {
                livePerformanceStrategyManager.mergedMonitorInfo(livePerformanceStrategyManager.monitorInfoAction, map, i, z, false);
                return;
            }
            HashMap map2 = new HashMap();
            this.LIZ.buildCommonMonitorInfo(map2, i, "action");
            if (map != null) {
                map2.putAll(map);
            }
            if (!z) {
                map2.put("degrade_reason", LivePerformanceStrategyManager.degradeReason);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", map2, new Object[0]);
        }

        @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor
        public final void updatePerformanceNotifyMonitor(Map<String, String> map, int i) {
            boolean z;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            LivePerformanceStrategyManager livePerformanceStrategyManager = this.LIZ;
            if (livePerformanceStrategyManager.enableMonitorMerge) {
                livePerformanceStrategyManager.mergedMonitorInfo(livePerformanceStrategyManager.monitorInfoNotify, map, i, z, true);
                return;
            }
            HashMap map2 = new HashMap();
            this.LIZ.buildCommonMonitorInfo(map2, i, "notify");
            if (map != null) {
                map2.putAll(map);
            }
            if (!z) {
                map2.put("degrade_reason", LivePerformanceStrategyManager.degradeReason);
            } else {
                map2.put("degrade_duration", String.valueOf(LivePerformanceStrategyManager.mDegradeDuration));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", map2, new Object[0]);
        }
    };
    public boolean hasTryPythia = false;
    public boolean enablePythia = false;
    public int mPythiaTempLevel = 0;
    public int mPythiaTempLevelBefore = 0;
    public long mPythiaCurrentRecoverTime = -1;
    public long mPythiaCurrentDegradeTime = -1;
    public boolean hasPythiaTriggerDegrade = false;
    public boolean hasPythiaTriggerRecover = false;

    private boolean enableLocalTest() {
        return false;
    }

    private boolean enableLocalTestPerformance() {
        return false;
    }

    public void onEnterPlay() {
        hasStallIssueCount = 0;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public int getCurrentPerformanceLevel() {
        return this.currentPerformanceLevel;
    }

    public AAPleasureManager getPleasureManager() {
        return this.pleasureManager;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public boolean enableRevOpt() {
        return LiveDegradeConfigHelper.LIZ().LJIILJJIL;
    }

    public void unregisterAll() {
        this.mPerforamnceStrategyTaskMap.clear();
    }

    private boolean checkBalanceSwitchV2() {
        return C1408280mdr.LIZ.getValue().booleanValue();
    }

    private boolean enable() {
        if (this.mLivePerformanceStrategyConfig.getEnable() && !hasStallIssue) {
            return true;
        }
        return false;
    }

    public boolean hasTriggerPerformanceDegrade() {
        int i = this.currentPerformanceLevel;
        if (i >= 1 && i <= 5) {
            return true;
        }
        return false;
    }

    public boolean hasTriggerPerformanceEnhance() {
        int i = this.currentPerformanceLevel;
        if (i >= 6 && i <= 10) {
            return true;
        }
        return false;
    }

    public boolean hasTriggerPowerDegrade() {
        int i = this.currentPerformanceLevel;
        if (i >= 11 && i <= 15) {
            return true;
        }
        return false;
    }

    public boolean hasTriggerPowerEnhance() {
        int i = this.currentPerformanceLevel;
        if (i >= 16 && i <= 20) {
            return true;
        }
        return false;
    }

    private boolean checkPythiaSettings() {
        if (!this.hasTryPythia) {
            LivePerformancePythiaConfig value = new SSettingKey<LivePerformancePythiaConfig>() { // from class: X.1HwE
                {
                    new LivePerformancePythiaConfig();
                    new LivePerformancePythiaConfig();
                }
            }.getValue();
            this.mLivePerformancePythiaConfig = value;
            this.enablePythia = value.mEnable;
            this.hasTryPythia = true;
        }
        return this.enablePythia;
    }

    private boolean judgeRecover() {
        if (this.mRecoverStartTime > 0 && System.currentTimeMillis() - this.mRecoverStartTime >= recoverDuration()) {
            return true;
        }
        return false;
    }

    private void resetPerformanceStrategy() {
        this.mPerformanceDegradeFour.LIZJ();
        this.mPerformanceDegradeThree.LIZJ();
        this.mPerformanceDegradeTwo.LIZJ();
        this.mPerformanceDegradeOne.LIZJ();
        this.mPerformanceEnhanceSix.LIZJ();
    }

    private void unregisterLocalTestBr() {
        if (enableLocalTest()) {
            Disposable disposable = this.localTestDisposable;
            if (disposable != null) {
                ALogger.d("IPerformanceStrategyManager", "移除本地性能测试广播");
                disposable.dispose();
            }
            this.localTestDisposable = null;
        }
    }

    public void init() {
        ServiceManager.registerService(IPerformanceStrategyManager.class, this);
        registerLocalTestBr();
        AAPleasureManager aAPleasureManager = new AAPleasureManager();
        this.pleasureManager = aAPleasureManager;
        ServiceManager.registerService(IPerfBalanceService.class, aAPleasureManager);
        TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
        TopSpeedModeManager.LJIIIZ.LIZIZ();
    }

    public boolean judgeLowBattery() {
        if (this.mLowBatteryStartTime > 0 && System.currentTimeMillis() - this.mLowBatteryStartTime >= 15000) {
            return true;
        }
        return false;
    }

    private boolean checkBalanceSwitch() {
        if (C935510aLK.LIZ.getValue().booleanValue()) {
            if (!this.isAnchor || C286780B5t.LIZ.getValue().LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void getCommonSettings() {
        this.enableMonitorMerge = new SSettingKey<Boolean>() { // from class: X.0OqZ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
        this.basePerformanceInfo.put("device_score", String.valueOf(DeviceScoreHelper.getScore(this.isAnchor)));
        this.basePerformanceInfo.put("device_level", String.valueOf(DeviceScoreHelper.getAudienceDeviceLevel()));
    }

    private long recoverDuration() {
        LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting;
        long j;
        if (!this.isAnchor) {
            LivePerformanceStrategyConfig livePerformanceStrategyConfig = this.mLivePerformanceStrategyConfig;
            if (livePerformanceStrategyConfig != null) {
                j = livePerformanceStrategyConfig.mRecoverDuration;
            } else {
                return 60000L;
            }
        } else {
            LiveDegradeThresholdSetting liveDegradeThresholdSetting = this.setting;
            if (liveDegradeThresholdSetting != null && (anchorDegradeSetting = liveDegradeThresholdSetting.anchorDegradeSetting) != null) {
                j = anchorDegradeSetting.anchorRecoverDuration;
            } else {
                return 60000L;
            }
        }
        if (j <= 0) {
            return 60000L;
        }
        return j;
    }

    private void registerLocalTestBr() {
        Context contextLIZ;
        if (enableLocalTest() && (contextLIZ = C1891780zDh.LIZ()) != null && this.localTestDisposable == null) {
            ALogger.d("IPerformanceStrategyManager", "注册本地性能测试广播");
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0H1r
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

                public final void LIZ(Intent intent) {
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
                    if (intent.hasExtra("level")) {
                        int intExtra = intent.getIntExtra("level", 0);
                        if (intExtra > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("强制触发降级 Level：");
                            sb.append(intExtra);
                            ALogger.e("IPerformanceStrategyManager", StringBuilderCache.release(sb));
                            this.LIZ.triggerDegrade(intExtra);
                            return;
                        }
                        ALogger.e("IPerformanceStrategyManager", "强制触发还原");
                        this.LIZ.triggerOrigin();
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(contextLIZ, broadcastReceiver, new IntentFilter("android.intent.action.LIVE_EXP_DEGRADE_TEST"));
            this.localTestDisposable = Disposables.LIZ(new AActionS421S0200000_47(contextLIZ, broadcastReceiver, 0));
        }
    }

    private void reset() {
        this.hasTriggerOrigin = true;
        this.hasTriggerDegradeOne = false;
        this.hasTriggerDegradeTwo = false;
        this.hasTriggerDegradeEleven = false;
        this.currentPerformanceLevel = 0;
        C2377971Hw8 c2377971Hw8 = this.mAnchorDegradeStrategy;
        if (c2377971Hw8 != null) {
            c2377971Hw8.LIZ = 0;
            c2377971Hw8.LIZIZ = -1L;
            c2377971Hw8.LIZJ = 0;
            c2377971Hw8.LIZLLL = -1L;
            c2377971Hw8.LJ = -1.0d;
        }
        C2377991HwA c2377991HwA = this.mPerformanceDegradeOne;
        if (c2377991HwA != null) {
            c2377991HwA.LIZJ();
        }
        C2377991HwA c2377991HwA2 = this.mPerformanceDegradeTwo;
        if (c2377991HwA2 != null) {
            c2377991HwA2.LIZJ();
        }
    }

    public void onEnterRoom() {
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            AAPleasureManager aAPleasureManager = this.pleasureManager;
            if (!aAPleasureManager.i) {
                aAPleasureManager.b.getClass();
                aAPleasureManager.i = true;
            }
            aAPleasureManager.j = true;
            C637000Orv.LIZ = System.currentTimeMillis();
            if (C635440OpP.LIZ.getValue().booleanValue()) {
                AAPleasureRegister.LIZJ();
            }
        }
    }

    public LivePerformanceStrategyManager() {
        init();
    }

    private void checkDegrade() {
        int i = this.mPythiaTempLevel;
        if (i != this.mPythiaTempLevelBefore) {
            this.mPythiaTempLevelBefore = i;
            if (i != 0) {
                this.mPythiaCurrentDegradeTime = System.currentTimeMillis();
                this.mPythiaCurrentRecoverTime = 0L;
                return;
            } else {
                this.mPythiaCurrentDegradeTime = 0L;
                this.mPythiaCurrentRecoverTime = System.currentTimeMillis();
                return;
            }
        }
        if (i != 0) {
            if (this.mPythiaCurrentDegradeTime <= 0 || System.currentTimeMillis() - this.mPythiaCurrentDegradeTime < this.mLivePerformancePythiaConfig.mJudgeDuration || this.hasPythiaTriggerDegrade) {
                return;
            }
            triggerDegrade(this.mPythiaTempLevel);
            this.hasPythiaTriggerDegrade = true;
            this.hasPythiaTriggerRecover = false;
            this.mPythiaCurrentRecoverTime = 0L;
            return;
        }
        if (this.mPythiaCurrentDegradeTime <= 0 || System.currentTimeMillis() - this.mPythiaCurrentRecoverTime < this.mLivePerformancePythiaConfig.mRecoverDuration || this.hasPythiaTriggerRecover) {
            return;
        }
        triggerOrigin();
        this.hasPythiaTriggerDegrade = false;
        this.hasPythiaTriggerRecover = true;
        this.mPythiaCurrentDegradeTime = 0L;
    }

    private void triggerMonitor() {
        if (!this.hasReportMonitorMerge) {
            Map<String, String> map = this.monitorInfoNotify;
            if (map != null && map.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoNotify, new Object[0]);
                this.monitorInfoNotify = new HashMap();
            }
            Map<String, String> map2 = this.monitorInfoAction;
            if (map2 != null && map2.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoAction, new Object[0]);
                this.monitorInfoAction = new HashMap();
            }
            this.hasReportMonitorMerge = true;
        }
    }

    public void onLeaveRoom() {
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            this.pleasureManager.j = false;
            C637000Orv.LIZ = 0L;
            C2378081HwJ.LIZIZ = null;
            if (C635440OpP.LIZ.getValue().booleanValue()) {
                AAPleasureRegister.LIZ.clear();
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                iInteractService.resetMultiLinkPerfAbilityManager();
            }
        }
        if (checkPythiaSettings()) {
            ALogger.i("IPerformanceStrategyManager", "onLeaveRoom");
            this.mPythiaTempLevel = 0;
            this.mPythiaTempLevelBefore = 0;
            this.mPythiaCurrentRecoverTime = -1L;
            this.mPythiaCurrentDegradeTime = -1L;
            this.hasPythiaTriggerDegrade = false;
            this.hasPythiaTriggerRecover = false;
        }
    }

    public void release() {
        if (!this.hasReportMonitorMerge) {
            Map<String, String> map = this.monitorInfoNotify;
            if (map != null && map.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoNotify, new Object[0]);
            }
            Map<String, String> map2 = this.monitorInfoAction;
            if (map2 != null && map2.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoAction, new Object[0]);
            }
        }
        this.monitorInfoNotify = new HashMap();
        this.monitorInfoAction = new HashMap();
        this.basePerformanceInfo = new HashMap();
        this.hasReportMonitorMerge = true;
        mDegradeDuration = -1L;
        reset();
        unregisterAll();
        this.hasInitConfig = false;
        this.hasJudgeOnce = false;
        this.mHostPerformanceHelper = null;
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            AAPleasureManager aAPleasureManager = this.pleasureManager;
            aAPleasureManager.getClass();
            AnonymousClass1373.LIZLLL(aAPleasureManager);
        }
    }

    public void triggerOrigin() {
        ALogger.d("IPerformanceStrategyManager", "恢复常态功能");
        reset();
        this.hasJudgeOnce = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mDegradeStartTime;
        if (jCurrentTimeMillis > j && j > 0) {
            mDegradeDuration = (jCurrentTimeMillis - j) / 1000;
            this.mDegradeStartTime = -1L;
        }
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLiveDegrade(0);
        }
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            this.pleasureManager.LJI(0);
        }
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            try {
                if (C2370471Hk2.LIZ) {
                    C2370471Hk2.LIZ = false;
                    if (C2370471Hk2.LIZLLL.booleanValue()) {
                        C2370471Hk2.LIZJ.setDisableVoiceBalanceOpt(false);
                    }
                    if (C2370471Hk2.LJ && C2370471Hk2.LJII) {
                        ALoggerConfigHelper.LIZ = false;
                    }
                    if (C2370471Hk2.LJFF && C2370471Hk2.LJII) {
                        int i = C1155604Xf.LIZ;
                    }
                    if (C2370471Hk2.LJI && C2370471Hk2.LJII) {
                        C918080ZtD.LIZ = false;
                    }
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.per67", "triori", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
        }
        if (!this.hasReportMonitorMerge) {
            Map<String, String> map = this.monitorInfoNotify;
            if (map != null && map.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoNotify, new Object[0]);
                this.monitorInfoNotify = new HashMap();
            }
            Map<String, String> map2 = this.monitorInfoAction;
            if (map2 != null && map2.size() > 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_strategy_monitor", this.monitorInfoAction, new Object[0]);
                this.monitorInfoAction = new HashMap();
            }
            this.hasReportMonitorMerge = true;
        }
        for (Integer num : this.mPerforamnceStrategyTaskMap.keySet()) {
            try {
                BasePerformanceStrategyTask basePerformanceStrategyTask = this.mPerforamnceStrategyTaskMap.get(num);
                if (basePerformanceStrategyTask != null) {
                    basePerformanceStrategyTask.onTriggerOrigin(this.basePerformanceInfo, this.performanceMonitor);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.pe.deg.liv21", "triori", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("IPerformanceStrategyManager", "恢复功能时发生异常：type = " + num + "; message = " + e2.getMessage());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public boolean canLoad(int i) {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public boolean canShowAnimation(int i) {
        return true;
    }

    public void setHostPerformanceHelper(IHostPerformanceHelper iHostPerformanceHelper) {
        this.mHostPerformanceHelper = iHostPerformanceHelper;
    }

    public void setLivePerformanceStrategyConfig(LivePerformanceStrategyConfig livePerformanceStrategyConfig) {
        this.mLivePerformanceStrategyConfig = livePerformanceStrategyConfig;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public void unregisterPerformanceStrategyTask(int i) {
        this.mPerforamnceStrategyTaskMap.remove(Integer.valueOf(i));
    }

    public boolean checkAnchorEnable(C934960aKR c934960aKR) {
        if (this.setting == null) {
            this.setting = C21202317rO.LIZ.getValue();
        }
        if (c934960aKR.LIZ && this.setting.enableAnchor && !hasStallIssue) {
            return true;
        }
        return false;
    }

    private void judgeEnhanceStrategy(boolean z) {
        int i;
        if (z) {
            i = 6;
        } else {
            i = 0;
        }
        if (i == this.currentPerformanceLevel) {
            this.mRecoverStartTime = -1L;
            return;
        }
        if (i != 0) {
            this.mRecoverStartTime = -1L;
            triggerEnhance(i);
            resetPerformanceStrategy();
        } else {
            if (this.mRecoverStartTime < 0) {
                this.mRecoverStartTime = System.currentTimeMillis();
            }
            if (!judgeRecover()) {
                return;
            }
            triggerOrigin();
        }
    }

    private void judgeAnchorDegrade(boolean z) {
        if (z) {
            int i = this.mAnchorDegradeStrategy.LIZ;
            this.currentPerformanceLevel = i;
            if (i != 1) {
                if (i == 2 && !this.hasTriggerDegradeTwo) {
                    triggerDegrade(2);
                    this.hasTriggerDegradeTwo = true;
                    this.hasTriggerDegradeOne = false;
                }
            } else if (!this.hasTriggerDegradeOne) {
                triggerDegrade(1);
                this.hasTriggerDegradeTwo = false;
                this.hasTriggerDegradeOne = true;
            }
            this.mRecoverStartTime = -1L;
            this.hasTriggerOrigin = false;
            return;
        }
        if (this.hasTriggerOrigin) {
            return;
        }
        if (this.mRecoverStartTime < 0) {
            this.mRecoverStartTime = System.currentTimeMillis();
        } else {
            if (System.currentTimeMillis() - this.mRecoverStartTime <= recoverDuration() || this.hasTriggerOrigin) {
                return;
            }
            triggerOrigin();
            this.hasTriggerOrigin = true;
        }
    }

    private void judgeLowPowerStrategy(boolean z) {
        if (z) {
            if (this.hasTriggerDegradeEleven) {
                this.mRecoverStartTime = -1L;
                return;
            }
            if (this.mLowBatteryStartTime < 0) {
                this.mLowBatteryStartTime = System.currentTimeMillis();
            }
            if (!judgeLowBattery()) {
                return;
            }
            degradeReason = "low_battery";
            triggerDegrade(11);
            this.hasTriggerDegradeEleven = true;
            this.mRecoverStartTime = -1L;
            return;
        }
        this.mLowBatteryStartTime = -1L;
        if (this.mRecoverStartTime < 0) {
            this.mRecoverStartTime = System.currentTimeMillis();
        }
        if (this.hasTriggerOrigin || !judgeRecover()) {
            return;
        }
        triggerOrigin();
    }

    private void triggerEnhance(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("触发性能增强：level = ");
        sb.append(i);
        ALogger.d("IPerformanceStrategyManager", StringBuilderCache.release(sb));
        this.hasTriggerOrigin = false;
        this.hasJudgeOnce = true;
        this.currentPerformanceLevel = i;
        if (this.mEnhanceStartTime < 0) {
            this.mEnhanceStartTime = System.currentTimeMillis();
            mEnhanceDuration = -1L;
        }
        triggerMonitor();
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            this.pleasureManager.LJI(i);
        }
    }

    public void onPushStreamInfoReady(C934960aKR c934960aKR) {
        if (c934960aKR != null) {
            try {
                if (checkAnchorEnable(c934960aKR) && !checkPythiaSettings()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.mLastPushStreamUpdateTime < 5000) {
                        return;
                    }
                    this.mLastPushStreamUpdateTime = jCurrentTimeMillis;
                    if (!this.hasInitConfig) {
                        boolean z = c934960aKR.LIZ;
                        this.isAnchor = z;
                        initConfig(z);
                    }
                    double d = c934960aKR.LJJJIL;
                    this.basePerformanceInfo.put("preview_fps", String.valueOf(d));
                    C2377971Hw8 c2377971Hw8 = this.mAnchorDegradeStrategy;
                    if (c2377971Hw8 != null) {
                        judgeAnchorDegrade(c2377971Hw8.LIZ(d));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.deg.liv21", "opusstr1irea2", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("IPerformanceStrategyManager", O.C("判断主播侧是否需要降级时发生异常，message = ", e.getMessage()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private void initConfig(boolean z) {
        LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting;
        if (!z) {
            LivePerformanceStrategyConfig livePerformanceStrategyConfig = this.mLivePerformanceStrategyConfig;
            if (livePerformanceStrategyConfig != null) {
                boolean z2 = livePerformanceStrategyConfig.mLintEnable;
                for (C2378001HwB c2378001HwB : livePerformanceStrategyConfig.mPerformanceDegradeList) {
                    int i = c2378001HwB.LIZJ;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    this.mPerformanceDegradeFour = new C2377991HwA(4, c2378001HwB, z2, true);
                                }
                            } else {
                                this.mPerformanceDegradeThree = new C2377991HwA(3, c2378001HwB, z2, true);
                            }
                        } else {
                            this.mPerformanceDegradeTwo = new C2377991HwA(2, c2378001HwB, z2, true);
                        }
                    } else {
                        this.mPerformanceDegradeOne = new C2377991HwA(1, c2378001HwB, z2, true);
                    }
                }
                for (C2378001HwB c2378001HwB2 : this.mLivePerformanceStrategyConfig.mPerformanceEnhanceList) {
                    int i2 = c2378001HwB2.LIZJ;
                    if (i2 != 6) {
                        if (i2 == 7) {
                            this.mPerformanceEnhanceSeven = new C2377991HwA(7, c2378001HwB2, z2, false);
                        }
                    } else {
                        this.mPerformanceEnhanceSix = new C2377991HwA(6, c2378001HwB2, z2, false);
                    }
                }
                for (C2378021HwD c2378021HwD : this.mLivePerformanceStrategyConfig.mPowerDegradeList) {
                    int i3 = c2378021HwD.LIZIZ;
                    if (i3 != 11) {
                        if (i3 == 12) {
                            this.mPowerDegradeTwelve = new C2378011HwC(c2378021HwD, z2, true);
                        }
                    } else {
                        this.mPowerDegradeEleven = new C2378011HwC(c2378021HwD, z2, true);
                    }
                }
                for (C2378021HwD c2378021HwD2 : this.mLivePerformanceStrategyConfig.mPowerEnhanceList) {
                    if (c2378021HwD2.LIZIZ == 16) {
                        this.mPowerEnhanceSixteen = new C2378011HwC(c2378021HwD2, z2, false);
                    }
                }
            }
            getCommonSettings();
            this.hasInitConfig = true;
            return;
        }
        this.setting = C21202317rO.LIZ.getValue();
        if (this.mAnchorDegradeStrategy == null && !LIVE_ANCHOR_APM_MONITOR_V2.INSTANCE.getValue().booleanValue()) {
            this.mAnchorDegradeStrategy = new C2377971Hw8(this.setting.anchorDegradeSetting);
            getCommonSettings();
            C2377971Hw8 c2377971Hw8 = this.mAnchorDegradeStrategy;
            if (c2377971Hw8 != null && (anchorDegradeSetting = c2377971Hw8.LJII) != null) {
                this.basePerformanceInfo.put("anchor_temperature_last_duration", String.valueOf(anchorDegradeSetting.temperatureDuration));
            }
        }
        this.hasInitConfig = true;
    }

    public void triggerDegrade(int i) {
        ALogger.d("IPerformanceStrategyManager", "触发性能降级：level = " + i);
        this.hasTriggerOrigin = false;
        this.hasJudgeOnce = true;
        this.currentPerformanceLevel = i;
        if (this.mDegradeStartTime < 0) {
            this.mDegradeStartTime = System.currentTimeMillis();
            mDegradeDuration = -1L;
        }
        IHostPerformanceHelper iHostPerformanceHelper = this.mHostPerformanceHelper;
        if (iHostPerformanceHelper != null && LiveFlavorUtils.isDouyin) {
            iHostPerformanceHelper.onLiveDegrade(this.currentPerformanceLevel);
        }
        if (this.pleasureManager != null && checkBalanceSwitch()) {
            this.pleasureManager.LJI(i);
        } else if (LiveFlavorUtils.isDouyinOrHuoshan && !C2370471Hk2.LIZ) {
            if (C2370471Hk2.LIZIZ == 0) {
                C2370471Hk2.LIZIZ = new SSettingKey<Integer>() { // from class: X.04U9
                }.getValue().intValue();
            }
            int i2 = C2370471Hk2.LIZIZ;
            if (i2 > 0 && i2 <= 2000) {
                boolean z = C18CQ.LIZ;
                C275410Ak4.LIZ(i2);
            }
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
            C18CU.LIZ(C18CF.LIZLLL, null);
            if (C2370471Hk2.LIZJ == null) {
                C2370471Hk2.LIZJ = C0ZZH.LIZ.getValue();
            }
            if (C2370471Hk2.LIZLLL == null) {
                C2370471Hk2.LIZLLL = C908230ZdK.LIZ.getValue();
            }
            if (C2370471Hk2.LIZLLL.booleanValue()) {
                C2370471Hk2.LIZJ.setDisableVoiceBalanceOpt(true);
            }
            if (C2370471Hk2.LJ) {
                ALoggerConfigHelper.LIZ = true;
            }
            if (C2370471Hk2.LJFF) {
                int i3 = C1155604Xf.LIZ;
            }
            if (C2370471Hk2.LJI) {
                C918080ZtD.LIZ = true;
            }
            C2370471Hk2.LIZ = true;
        }
        triggerMonitor();
        for (Integer num : this.mPerforamnceStrategyTaskMap.keySet()) {
            try {
                BasePerformanceStrategyTask basePerformanceStrategyTask = this.mPerforamnceStrategyTaskMap.get(num);
                if (basePerformanceStrategyTask != null) {
                    if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                        switch (i) {
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                                break;
                            default:
                                continue;
                        }
                    }
                    basePerformanceStrategyTask.onTriggerDegrade(i, this.basePerformanceInfo, this.performanceMonitor);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.deg.liv21", "trideg", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("IPerformanceStrategyManager", "触发降级时发生异常：type = " + num + "; message = " + e.getMessage());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void onPerformanceDataReady(C934960aKR c934960aKR) {
        boolean z;
        int currentThermalStatus;
        boolean z2;
        if (c934960aKR != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("判断是否需要降级时发生异常，message = ");
                sb.append(e.getMessage());
                ALogger.e("IPerformanceStrategyManager", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
            if (this.mLivePerformanceStrategyConfig != null && !checkPythiaSettings()) {
                if (!this.hasInitConfig) {
                    boolean z3 = c934960aKR.LIZ;
                    this.isAnchor = z3;
                    initConfig(z3);
                }
                if (this.hasInitConfig && !enable()) {
                    return;
                }
                if (this.pleasureManager != null && checkBalanceSwitch()) {
                    this.pleasureManager.LJFF(c934960aKR);
                }
                if (enableLocalTest()) {
                    return;
                }
                if (enableLocalTestPerformance()) {
                    int i = LiveDegradeConfigHelper.LIZ().LJI;
                    if (i == 0) {
                        triggerOrigin();
                        return;
                    } else {
                        if (i > 0) {
                            triggerDegrade(i);
                            return;
                        }
                        return;
                    }
                }
                if (!this.isAnchor) {
                    int i2 = c934960aKR.LJJJLIIL;
                    int i3 = c934960aKR.LJJLI;
                    if (i3 != 2 && i3 != 4 && i3 != 5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.basePerformanceInfo.put("battery_level", String.valueOf(i2));
                    this.basePerformanceInfo.put("battery_charge", String.valueOf(z));
                    IThermalStatusManager thermalStatusManager = UniteThermal.getInstance(C442650HHg.LIZ()).getThermalStatusManager();
                    if (thermalStatusManager != null) {
                        currentThermalStatus = thermalStatusManager.getCurrentThermalStatus();
                    } else {
                        currentThermalStatus = -1;
                    }
                    double d = c934960aKR.LJJLL;
                    this.basePerformanceInfo.put("ui_stall_rate", String.valueOf(d));
                    if (d > 1.0d) {
                        int i4 = hasStallIssueCount + 1;
                        hasStallIssueCount = i4;
                        if (i4 > 2) {
                            hasStallIssue = true;
                            triggerOrigin();
                            return;
                        }
                    }
                    float f = c934960aKR.LJJLIIJ;
                    float f2 = c934960aKR.LJJJ;
                    this.basePerformanceInfo.put("fps", String.valueOf(f));
                    this.basePerformanceInfo.put("temperature", String.valueOf(f2));
                    if (hasTriggerPowerDegrade()) {
                        boolean zLIZ = this.mPowerDegradeEleven.LIZ(i2, z);
                        this.lev11Res = zLIZ;
                        judgeLowPowerStrategy(zLIZ);
                        return;
                    }
                    if (hasTriggerPerformanceDegrade()) {
                        try {
                            this.lev4Res = this.mPerformanceDegradeFour.LIZIZ(currentThermalStatus, f2, d);
                            this.lev3Res = this.mPerformanceDegradeThree.LIZIZ(currentThermalStatus, f2, d);
                            this.lev2Res = this.mPerformanceDegradeTwo.LIZIZ(currentThermalStatus, f2, d);
                            this.lev1Res = this.mPerformanceDegradeOne.LIZIZ(currentThermalStatus, f2, d);
                        } catch (NullPointerException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/NullPointerException", ProfileManager.VERSION);
                        }
                        judgeDegradeStrategy(this.lev4Res, this.lev3Res, this.lev2Res, this.lev1Res);
                        return;
                    }
                    if (checkBalanceSwitchV2() && hasTriggerPerformanceEnhance()) {
                        try {
                            this.lev6Res = this.mPerformanceEnhanceSix.LIZIZ(currentThermalStatus, f2, d);
                        } catch (NullPointerException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/NullPointerException", ProfileManager.VERSION);
                        }
                        judgeEnhanceStrategy(this.lev6Res);
                        return;
                    }
                    boolean zLIZ2 = this.mPowerDegradeEleven.LIZ(i2, z);
                    this.lev11Res = zLIZ2;
                    if (zLIZ2) {
                        judgeLowPowerStrategy(true);
                        return;
                    }
                    try {
                        this.lev4Res = this.mPerformanceDegradeFour.LIZIZ(currentThermalStatus, f2, d);
                        this.lev3Res = this.mPerformanceDegradeThree.LIZIZ(currentThermalStatus, f2, d);
                        this.lev2Res = this.mPerformanceDegradeTwo.LIZIZ(currentThermalStatus, f2, d);
                        this.lev1Res = this.mPerformanceDegradeOne.LIZIZ(currentThermalStatus, f2, d);
                    } catch (NullPointerException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/NullPointerException", ProfileManager.VERSION);
                    }
                    boolean z4 = this.lev4Res;
                    if (!z4 && !this.lev3Res && !this.lev1Res && !this.lev2Res) {
                        try {
                            if (checkBalanceSwitchV2() && this.mPerformanceEnhanceSix.LIZIZ(currentThermalStatus, f2, d)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.lev6Res = z2;
                        } catch (NullPointerException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/NullPointerException", ProfileManager.VERSION);
                        }
                        boolean z5 = this.lev6Res;
                        if (z5) {
                            judgeEnhanceStrategy(z5);
                        }
                        if (this.hasTriggerOrigin) {
                            return;
                        }
                        triggerOrigin();
                        return;
                    }
                    judgeDegradeStrategy(z4, this.lev3Res, this.lev2Res, this.lev1Res);
                    return;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pe.deg.liv21", "operdrea2", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("判断是否需要降级时发生异常，message = ");
                    sb2.append(e.getMessage());
                    ALogger.e("IPerformanceStrategyManager", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
                double d2 = c934960aKR.LJJLL;
                this.basePerformanceInfo.put("ui_stall_rate", String.valueOf(d2));
                if (d2 > 1.0d) {
                    int i5 = hasStallIssueCount + 1;
                    hasStallIssueCount = i5;
                    if (i5 > 2) {
                        hasStallIssue = true;
                        triggerOrigin();
                        return;
                    }
                }
                float f3 = c934960aKR.LJLILLLLZI;
                float f4 = c934960aKR.LJJJ;
                this.basePerformanceInfo.put("ui_stall_rate_serious", String.valueOf(f3));
                this.basePerformanceInfo.put("temperature", String.valueOf(f4));
                C2377971Hw8 c2377971Hw8 = this.mAnchorDegradeStrategy;
                if (c2377971Hw8 != null) {
                    judgeAnchorDegrade(c2377971Hw8.LIZIZ(f3, f4));
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager
    public void registerPerformanceStrategyTask(int i, BasePerformanceStrategyTask basePerformanceStrategyTask) {
        this.mPerforamnceStrategyTaskMap.put(Integer.valueOf(i), basePerformanceStrategyTask);
    }

    public void onPythiaDataReady(float f, float f2) {
        LivePerformancePythiaConfig livePerformancePythiaConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current score = ");
        sb.append(f);
        sb.append(" ; stable score = ");
        sb.append(f2);
        sb.append("");
        ALogger.i("IPerformanceStrategyManager", StringBuilderCache.release(sb));
        if (checkPythiaSettings() && (livePerformancePythiaConfig = this.mLivePerformancePythiaConfig) != null && livePerformancePythiaConfig.mEnable) {
            if (f <= livePerformancePythiaConfig.mScoreLevelFour) {
                this.mPythiaTempLevel = 4;
            } else if (f <= livePerformancePythiaConfig.mScoreLevelThree) {
                this.mPythiaTempLevel = 3;
            } else if (f <= livePerformancePythiaConfig.mScoreLevelTwo) {
                this.mPythiaTempLevel = 2;
            } else if (f <= livePerformancePythiaConfig.mScoreLevelOne) {
                this.mPythiaTempLevel = 1;
            } else {
                this.mPythiaTempLevel = 0;
            }
            getCommonSettings();
            checkDegrade();
        }
    }

    public void buildCommonMonitorInfo(Map<String, String> map, int i, String str) {
        if (map != null) {
            String str2 = "recover";
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    str2 = "degrade";
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 16:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                case 19:
                case 20:
                    str2 = "enhance";
                    break;
            }
            map.put("performance_level", String.valueOf(i));
            map.put("performance_action", str);
            map.put("performance_scene", str2);
        }
    }

    private void judgeDegradeStrategy(boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
        if (z) {
            i = 4;
        } else if (z2) {
            i = 3;
        } else if (z3) {
            i = 2;
        } else if (z4) {
            i = 1;
        } else {
            i = 0;
        }
        if (i == this.currentPerformanceLevel) {
            this.mRecoverStartTime = -1L;
            return;
        }
        if (i != 0) {
            this.mRecoverStartTime = -1L;
            triggerDegrade(i);
            resetPerformanceStrategy();
        } else {
            if (this.mRecoverStartTime < 0) {
                this.mRecoverStartTime = System.currentTimeMillis();
            }
            if (!judgeRecover()) {
                return;
            }
            triggerOrigin();
        }
    }

    public void mergedMonitorInfo(Map<String, String> map, Map<String, String> map2, int i, boolean z, boolean z2) {
        String str;
        if (z2) {
            str = "notify";
        } else {
            str = "action";
        }
        try {
            if (map.size() == 0) {
                buildCommonMonitorInfo(map, i, str);
                if (map2 != null) {
                    map.putAll(map2);
                }
            } else if (map2 != null && map2.size() > 0) {
                if (map2.containsKey(Scene.SCENE_SERVICE) && !TextUtils.isEmpty(map2.get(Scene.SCENE_SERVICE))) {
                    String str2 = map2.get(Scene.SCENE_SERVICE);
                    if (!TextUtils.isEmpty(map.get(Scene.SCENE_SERVICE))) {
                        String str3 = map.get(Scene.SCENE_SERVICE);
                        new StringBuilder();
                        map.put(Scene.SCENE_SERVICE, O.C(str3, "&", str2));
                    }
                    map2.remove(Scene.SCENE_SERVICE);
                }
                map.putAll(map2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.deg.liv21", "mer1moi", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("IPerformanceStrategyManager", e.getMessage());
        }
        if (!z) {
            map.put("degrade_reason", degradeReason);
        } else if (z2) {
            map.put("degrade_duration", String.valueOf(mDegradeDuration));
        }
        this.hasReportMonitorMerge = false;
    }
}
