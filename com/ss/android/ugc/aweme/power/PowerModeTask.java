package com.ss.android.ugc.aweme.power;

import X.AbstractC20036713Le;
import X.C0X55;
import X.C0X56;
import X.C11DE;
import X.C1238730iEO;
import X.C1281950jM6;
import X.C1282260jMb;
import X.C1282370jMm;
import X.C1288260jWH;
import X.C1290030jZ8;
import X.C13I9;
import X.C13LU;
import X.C13LX;
import X.C13LY;
import X.C13M0;
import X.C1757560vjD;
import X.C1757570vjE;
import X.C189400hN;
import X.C20014513Cq;
import X.C20036813Lf;
import X.C20037613Ln;
import X.C20038013Lr;
import X.C20038213Lt;
import X.C20064613Vx;
import X.C20091713ce;
import X.C20151413mH;
import X.C20152613mT;
import X.C20152713mU;
import X.C20152813mV;
import X.C20153113mY;
import X.C20153213mZ;
import X.C20153413mb;
import X.C20153713me;
import X.C20154013mh;
import X.C20154113mi;
import X.C20155313mu;
import X.C20159613nb;
import X.C20161313ns;
import X.C359801Ld;
import X.C5737025k;
import X.HandlerC1282360jMl;
import X.HandlerC1757280vil;
import X.HandlerC20037713Lo;
import X.HandlerC20153013mX;
import X.HandlerC20153313ma;
import X.InterfaceC1268560j0V;
import Y.AConsumerS127S0100000_40;
import Y.AObjectS131S0000000_40;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS163S0000000_40;
import Y.ARunnableS376S0100000_40;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.Janna;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.experiment.PowerModeTaskOpt;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.power.ab.BlockReliefAiAB;
import com.ss.android.ugc.aweme.power.ab.BlockReliefShakeAB;
import com.ss.android.ugc.aweme.power.applog.CpuFactorLogger;
import com.ss.android.ugc.aweme.power.cpu.CpuAbnormalManager;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.power.frame.DynamicFrameRate;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode.OemPowerSaveTrigger;
import com.ss.android.ugc.aweme.power.sleep.SleepMode;
import com.ss.android.ugc.aweme.power.sleep.SleepMode.SleepModeAppLog;
import com.ss.android.ugc.aweme.power.thermal.ThermalMitigation;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* loaded from: classes36.dex */
public final class PowerModeTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    /* JADX WARN: Type inference failed for: r3v70, types: [X.13mW] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws NumberFormatException {
        IPowerThermalTransmitter powerThermalTransmitter;
        if (a.compareAndSet(false, true) && context != null) {
            C20038213Lt c20038213LtLIZ = C20038213Lt.LIZ();
            if (!c20038213LtLIZ.LIZ) {
                c20038213LtLIZ.LIZ = true;
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("power_handler");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "PowerManager_init_mHandler");
                c20038213LtLIZ.LIZIZ = transmitHandler;
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "PowerManager_init_mMainHandler");
                c20038213LtLIZ.LIZJ = transmitHandler2;
                if (C20153713me.LIZLLL == -1) {
                    C20153713me.LIZLLL = ABManager.getInstance().getIntValue(true, "watson_high_freq_opt", 31744, 1);
                }
                C1281950jM6.LJIILJJIL(C20153713me.LIZLLL);
                if (C20153713me.LJI == -1) {
                    C20153713me.LJI = ABManager.getInstance().getIntValue(true, "watson_debug_ab", 31744, 0);
                }
                if (C20153713me.LJI == 1) {
                    DebugLog.LIZIZ = true;
                    final Janna janna = C1290030jZ8.LIZ;
                    janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                    janna.LIZJ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set debug:");
                    sb.append(true);
                    C1282260jMb.LIZ("", StringBuilderCache.release(sb));
                    if (janna.LIZJ) {
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("com.ss.android.ugc.aweme.janna");
                        Context context2 = janna.LIZLLL;
                        if (context2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, new BroadcastReceiver() { // from class: X.13mF
                                public AsyncContext _async_context;

                                @Override // android.content.BroadcastReceiver
                                public final void onReceive(Context context3, Intent intent) {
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
                                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                        PlayerJatoHelper.onReceiverReceive();
                                    }
                                    String stringExtra = intent.getStringExtra("debug");
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("on receive debug, info:");
                                    sb2.append(stringExtra);
                                    C1282260jMb.LIZ("", StringBuilderCache.release(sb2));
                                    C20164113oK c20164113oK = janna.LIZIZ;
                                    if (c20164113oK != null) {
                                        AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
                                        if (abstractC20163113oA == null) {
                                            C1282260jMb.LIZ("PlatformAdapter", "debug, processer null");
                                        } else {
                                            abstractC20163113oA.LJIIIZ(stringExtra);
                                        }
                                    }
                                }
                            }, intentFilter);
                        }
                    }
                }
                if (C189400hN.LIZ != 0) {
                    PopViewManager.LJIIJ(C11DE.LIZ);
                    Keva keva = C0X56.b;
                    C0X55.LIZ();
                }
                PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
                if (!powerFeedManagerLIZJ.a) {
                    powerFeedManagerLIZJ.a = true;
                    powerFeedManagerLIZJ.d = C20155313mu.LIZIZ() != 0 || ABConfig.LIZJ();
                    powerFeedManagerLIZJ.c = C13LX.LIZ().booleanValue() || C20155313mu.LIZIZ() != 0;
                    powerFeedManagerLIZJ.b = C20155313mu.LIZIZ() != 0 || ABConfig.LIZJ();
                    powerFeedManagerLIZJ.e = !((ArrayList) powerFeedManagerLIZJ.p).isEmpty();
                    if (powerFeedManagerLIZJ.c) {
                        C20038213Lt.LIZ().LIZJ(new ARunnableS376S0100000_40(powerFeedManagerLIZJ, 19));
                    }
                    if (powerFeedManagerLIZJ.d) {
                        C20091713ce.LJIJI.LIZJ.LIZIZ(powerFeedManagerLIZJ);
                    }
                    if (powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.c || powerFeedManagerLIZJ.e) {
                        C20038213Lt.LIZ().LIZIZ(0L, new ARunnableS376S0100000_40(powerFeedManagerLIZJ, 20));
                    }
                    ((ArrayList) C1288260jWH.LIZIZ).add(powerFeedManagerLIZJ);
                }
                ThermalMitigation.LIZIZ().LIZJ(pthreadHandlerThreadV2.getLooper());
                final PowerSavingMode powerSavingModeLIZ = PowerSavingMode.LIZ();
                Looper looper = pthreadHandlerThreadV2.getLooper();
                powerSavingModeLIZ.getClass();
                if (!PowerSavingMode.LJIILLIIL) {
                    PowerSavingMode.LJIILLIIL = true;
                    TransmitHandler transmitHandler3 = new TransmitHandler(looper) { // from class: X.13Lo
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message message) {
                            boolean z;
                            C20037313Lk c20037313LkLIZ;
                            C0X67 c0x67;
                            int i = message.what;
                            if (i != 1) {
                                if (i == 2) {
                                    powerSavingModeLIZ.LIZIZ();
                                    return;
                                }
                                return;
                            }
                            PowerSavingMode powerSavingMode = powerSavingModeLIZ;
                            powerSavingMode.getClass();
                            if (C20037313Lk.LIZ().LJ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z && !C20152713mU.LJI().f4113m.contains("background") && !C20152713mU.LJI().n) {
                                C20037313Lk c20037313LkLIZ2 = C20037313Lk.LIZ();
                                c20037313LkLIZ2.getClass();
                                try {
                                    IntentFilter intentFilter2 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                                    intentFilter2.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                                    C0X67 c0x672 = new C0X67(c20037313LkLIZ2);
                                    c20037313LkLIZ2.LJ = c0x672;
                                    Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c20037313LkLIZ2.LJFF, c0x672, intentFilter2);
                                    if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                                        c20037313LkLIZ2.LIZIZ(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pow.pow4.bat7", "regbat2rec4", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            } else if (C20037313Lk.LIZ().LJ != null && ((C20152713mU.LJI().f4113m.contains("background") || C20152713mU.LJI().n) && (c0x67 = (c20037313LkLIZ = C20037313Lk.LIZ()).LJ) != null)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c20037313LkLIZ.LJFF, c0x67);
                                c20037313LkLIZ.LJ = null;
                            }
                            powerSavingMode.LIZIZ();
                        }
                    };
                    QmiHandler.setName2(transmitHandler3, "PowerSavingMode_init_mHandler");
                    powerSavingModeLIZ.LJ = (HandlerC20037713Lo) transmitHandler3;
                    ((ArrayList) powerSavingModeLIZ.LJII).add(new AbstractC20036713Le() { // from class: X.13Ld
                        @Override // X.AbstractC20036713Le
                        public final String LIZIZ() {
                            return "alwaysOn";
                        }

                        @Override // X.AbstractC20036713Le
                        public final int LIZ() {
                            int i = powerSavingModeLIZ.LIZIZ;
                            if (i == 0) {
                                return 0;
                            }
                            return i;
                        }
                    });
                    ((ArrayList) powerSavingModeLIZ.LJII).add(powerSavingModeLIZ.new OemPowerSaveTrigger());
                    ((ArrayList) powerSavingModeLIZ.LJII).add(new C20036813Lf(powerSavingModeLIZ));
                    ((ArrayList) powerSavingModeLIZ.LJII).add(new AbstractC20036713Le() { // from class: X.13Lc
                        @Override // X.AbstractC20036713Le
                        public final String LIZIZ() {
                            return "battery";
                        }

                        @Override // X.AbstractC20036713Le
                        public final int LIZ() {
                            int iLIZIZ;
                            int iLIZ;
                            if (!C20037313Lk.LIZ().LIZJ) {
                                int i = C20037313Lk.LIZ().LIZ;
                                if (C13LX.LJI == null) {
                                    C13LX.LJI = (C2076807y7) ABManager.getInstance().getValueSafely(true, "power_save_mode_trigger_config", 31744, C2076807y7.class, InterfaceC2076907y8.LIZ);
                                }
                                C2076807y7 c2076807y7 = C13LX.LJI;
                                if (c2076807y7 != null) {
                                    iLIZIZ = c2076807y7.LIZIZ();
                                } else {
                                    iLIZIZ = 20;
                                }
                                if (i < iLIZIZ) {
                                    return 2;
                                }
                                if (C13LX.LJI == null) {
                                    C13LX.LJI = (C2076807y7) ABManager.getInstance().getValueSafely(true, "power_save_mode_trigger_config", 31744, C2076807y7.class, InterfaceC2076907y8.LIZ);
                                }
                                C2076807y7 c2076807y72 = C13LX.LJI;
                                if (c2076807y72 != null) {
                                    iLIZ = c2076807y72.LIZ();
                                } else {
                                    iLIZ = 30;
                                }
                                if (i < iLIZ) {
                                    return 1;
                                }
                                return 0;
                            }
                            return 0;
                        }
                    });
                    powerSavingModeLIZ.LJIIIIZZ = new C20037613Ln(powerSavingModeLIZ);
                    powerSavingModeLIZ.LIZLLL();
                    PowerSavingMode.LJIIZILJ = true;
                }
                if (CpuAbnormalManager.LJI == null) {
                    synchronized (CpuAbnormalManager.class) {
                        if (CpuAbnormalManager.LJI == null) {
                            CpuAbnormalManager.LJI = new CpuAbnormalManager();
                        }
                    }
                }
                C13LU c13luLIZ = C13LU.LIZ();
                Looper looper2 = pthreadHandlerThreadV2.getLooper();
                if (!c13luLIZ.LIZIZ) {
                    new CpuFactorLogger();
                    c13luLIZ.LIZ = new C20038013Lr(looper2);
                    new C20064613Vx(looper2);
                    C1282370jMm c1282370jMmLIZ = C1282370jMm.LIZ();
                    if (c1282370jMmLIZ.LIZ > 0 && !c1282370jMmLIZ.LIZLLL) {
                        c1282370jMmLIZ.LIZLLL = true;
                        HandlerC1282360jMl handlerC1282360jMl = new HandlerC1282360jMl(c1282370jMmLIZ, looper2);
                        QmiHandler.setName2(handlerC1282360jMl, "PowerALog_init_handler");
                        c1282370jMmLIZ.LIZJ = handlerC1282360jMl;
                        C20152713mU.LJI().LJIIIIZZ(c1282370jMmLIZ.LIZJ);
                        c1282370jMmLIZ.LJFF = C20151413mH.LIZIZ(c1282370jMmLIZ.LIZIZ);
                        if (!c1282370jMmLIZ.LJ) {
                            c1282370jMmLIZ.LJ = true;
                            c1282370jMmLIZ.LIZJ.sendEmptyMessage(2);
                        }
                        c1282370jMmLIZ.LIZJ.sendEmptyMessageDelayed(1, 30000L);
                    }
                    if (C5737025k.LIZ == null) {
                        C5737025k.LIZIZ();
                    }
                    Long l = C5737025k.LJI;
                    if (l != null) {
                        C20038213Lt.LIZ().LIZIZ(l.longValue() * 1000, new ARunnableS376S0100000_40(looper2, 15));
                    } else {
                        C20153113mY.LIZ().LIZIZ(looper2);
                    }
                    c13luLIZ.LIZIZ = true;
                }
                final C20152713mU c20152713mULJI = C20152713mU.LJI();
                final Looper looper3 = pthreadHandlerThreadV2.getLooper();
                if (!c20152713mULJI.a) {
                    TransmitHandler transmitHandler4 = new TransmitHandler(looper3) { // from class: X.13ma
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                int i = message.what;
                                if (i != 1) {
                                    if (i == 2) {
                                        c20152713mULJI.LJIILIIL();
                                        C20152713mU c20152713mU = c20152713mULJI;
                                        c20152713mU.LIZIZ(c20152713mU.d, c20152713mU.h);
                                    }
                                } else if (c20152713mULJI.LJIILIIL()) {
                                    C20152713mU c20152713mU2 = c20152713mULJI;
                                    c20152713mU2.LIZIZ(c20152713mU2.d, c20152713mU2.h);
                                }
                            } finally {
                                StackCarrier.restore();
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler4, "SceneGenerator_init_mHandler");
                    c20152713mULJI.p = (HandlerC20153313ma) transmitHandler4;
                    try {
                        C359801Ld c359801Ld = (C359801Ld) ABManager.getInstance().getValueSafely(true, "power_scene_setting", 31744, C359801Ld.class, null);
                        if (c359801Ld != null && c359801Ld.LIZ() != null) {
                            for (String str : c359801Ld.LIZ()) {
                                C20153213mZ c20153213mZLIZJ = C20153213mZ.LIZJ(str);
                                if (c20153213mZLIZJ != null) {
                                    String str2 = c20153213mZLIZJ.LJFF;
                                    if (str2 != null) {
                                        if (!str2.equals("live_full")) {
                                            ((ArrayList) c20152713mULJI.j).add(c20153213mZLIZJ);
                                        }
                                    } else {
                                        ((ArrayList) c20152713mULJI.i).add(c20153213mZLIZJ);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.sce8", "inclo2scecon", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((ArrayList) c20152713mULJI.l).add(new C20153213mZ("background", null, null, null, null, "background"));
                    ((ArrayList) c20152713mULJI.l).add(new C20153213mZ("live_full", null, null, null, null, "live_full"));
                    ((ArrayList) c20152713mULJI.l).add(new C20153213mZ("live_play", null, null, null, null, "live_play"));
                    ((ArrayList) c20152713mULJI.l).add(new C20153213mZ("xrtc_full", null, null, null, null, "xrtc_full"));
                    ((ArrayList) c20152713mULJI.l).add(new C20153213mZ("xrtc_window", null, null, null, null, "xrtc_window"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("page_profile", "com.ss.android.ugc.aweme.main.MainActivity", null, "page_profile", null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("page_side_bar", "com.ss.android.ugc.aweme.main.MainActivity", null, "page_side_bar", null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("video_cloud_game", "com.bytedance.gamecp.cloudgame_impl.activity.CloudGameActivity", null, null, "video_cloud_game"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("official_cloud_game", "com.bytedance.gamecp.cloudgame_impl.activity.CloudGameActivity", null, null, "official_cloud_game"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_hot", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_hot", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_hot", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_hot_container", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_square", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_square", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_follow", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_follow", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_familiar", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_familiar", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_notification", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_notification", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_profile", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_profile", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_mall", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_mall", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_groupon", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_groupon", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_nearby", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_nearby", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_vs_center", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_vs_center", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_movie", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_movie", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_game", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_game", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_campaign", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_campaign", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_web", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_web", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_hot", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_hot", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_tablive", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_tablive", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_shopping_lite", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_shopping_lite", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_hangout", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_hangout", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_pad_cinema", "com.ss.android.ugc.aweme.main.MainActivity", "homepage_pad_cinema", null, null));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("splash_ad", "com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("live_play", "com.ss.android.ugc.aweme.live.LivePlayActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("live_play_v2", "com.ss.android.ugc.aweme.live.LivePlayActivityV2"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_publish", "com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("detail_page", "com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("detail_page", "com.ss.android.ugc.aweme.detail.ui.DetailActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("page_profile", "com.ss.android.ugc.aweme.profile.ui.UserProfileActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("homepage_notification", "com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity"));
                    ((ArrayList) c20152713mULJI.k).add(new C20153213mZ("search_page", "com.ss.android.ugc.aweme.search.activity.SearchResultActivity"));
                    c20152713mULJI.b = new C20159613nb(c20152713mULJI);
                    C20159613nb c20159613nb = c20152713mULJI.b;
                    c20159613nb.getClass();
                    C20038213Lt.LIZ().LIZJ(new ARunnableS376S0100000_40(c20159613nb, 22));
                    ((ArrayList) C1288260jWH.LIZ).add(c20152713mULJI);
                    ((ArrayList) C1288260jWH.LIZIZ).add(c20152713mULJI);
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40(c20152713mULJI, 69));
                    c20152713mULJI.a = true;
                    if (appMonitor.isAppBackground()) {
                        c20152713mULJI.f4113m.add("background");
                    }
                    C20159613nb c20159613nb2 = c20152713mULJI.b;
                    c20159613nb2.getClass();
                    String strLIZ = C20159613nb.LIZ(null, null);
                    if (strLIZ == null || strLIZ.isEmpty()) {
                        strLIZ = "homepage_hot";
                    }
                    c20159613nb2.LIZLLL.LJIILJJIL("com.ss.android.ugc.aweme.main.MainActivity", strLIZ);
                    c20152713mULJI.LJIIL(0L);
                }
                DynamicFrameRate.LIZ().LIZIZ(pthreadHandlerThreadV2.getLooper());
                if (C20153713me.LIZ == -1) {
                    C20153713me.LIZ = ABManager.getInstance().getIntValue(true, "power_current_index_opt", 31744, 1);
                }
                C20161313ns.LIZ = C20153713me.LIZ == 1;
                ArrayList<Runnable> arrayList = Cbof.LIZ;
                Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(49), "TASK_POWER_MONITOR_REGISTER"));
                if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS131S0000000_40(1))).booleanValue()) {
                    c20038213LtLIZ.LIZIZ(0L, new ARunnableS376S0100000_40(c20038213LtLIZ, 21));
                }
                final SleepMode sleepModeLJFF = SleepMode.LJFF();
                final Looper looper4 = pthreadHandlerThreadV2.getLooper();
                if (!sleepModeLJFF.j) {
                    sleepModeLJFF.j = true;
                    if (C20153413mb.LIZ() == 0) {
                        ALog.i("POWER_SleepMode", "sleep mode not enable");
                    } else {
                        if (C20153413mb.LIZIZ == null) {
                            try {
                                C20153413mb.LIZIZ = new SimpleDateFormat("HH:mm:ss").parse(ABManager.getInstance().getStringValue(true, "sleep_mode_start_time", 31744, ""));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pow.ab.sle", "gslemod1stti", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.w("POWER_SleepMode", "getSleepModeStartTime exception:" + e2.getMessage());
                            }
                        }
                        sleepModeLJFF.b = C20153413mb.LIZIZ;
                        if (C20153413mb.LIZJ == null) {
                            try {
                                C20153413mb.LIZJ = new SimpleDateFormat("HH:mm:ss").parse(ABManager.getInstance().getStringValue(true, "sleep_mode_end_time", 31744, ""));
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pow.ab.sle", "gslemod1endti", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.w("POWER_SleepMode", "getSleepModeEndTime exception:" + e3.getMessage());
                            }
                        }
                        Date date = C20153413mb.LIZJ;
                        sleepModeLJFF.c = date;
                        sleepModeLJFF.LJ(sleepModeLJFF.b, date);
                        if (sleepModeLJFF.d != -1 && sleepModeLJFF.e != -1) {
                            if (C20153413mb.LJ == null) {
                                C20153413mb.LJ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "sleep_mode_limit_cnt", 31744, 0));
                            }
                            int iIntValue = C20153413mb.LJ.intValue();
                            sleepModeLJFF.f = iIntValue;
                            if (iIntValue > 0) {
                                Keva repo = Keva.getRepo("sleep_mode");
                                if (repo != null) {
                                    sleepModeLJFF.p = repo.getInt("action_count", 0);
                                    sleepModeLJFF.q = repo.getLong("action_time", 0L);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("read history cnt:");
                                    sb2.append(sleepModeLJFF.p);
                                    sb2.append(",time:");
                                    sb2.append(sleepModeLJFF.q);
                                    ALog.i("POWER_SleepMode", StringBuilderCache.release(sb2));
                                }
                                sleepModeLJFF.LJIIJ();
                                if (C20153413mb.LIZLLL == null) {
                                    C20153413mb.LIZLLL = Integer.valueOf(ABManager.getInstance().getIntValue(true, "sleep_mode_triiger_duration", 31744, -1));
                                }
                                int iIntValue2 = C20153413mb.LIZLLL.intValue();
                                sleepModeLJFF.g = iIntValue2;
                                if (iIntValue2 <= 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("sleep mode trigger no action duration invalid:");
                                    sb3.append(sleepModeLJFF.g);
                                    ALog.i("POWER_SleepMode", StringBuilderCache.release(sb3));
                                } else {
                                    if (C20153413mb.LJI == null) {
                                        C20153413mb.LJI = Integer.valueOf(ABManager.getInstance().getIntValue(true, "sleep_mode_screen_off_trigger_duration", 31744, -1));
                                    }
                                    sleepModeLJFF.i = C20153413mb.LJI.intValue();
                                    if (C20153413mb.LJFF == null) {
                                        C20153413mb.LJFF = Float.valueOf(ABManager.getInstance().getFloatValue(true, "sleep_mode_screen_brightness_scale", 31744, 0.0f));
                                    }
                                    sleepModeLJFF.h = C20153413mb.LJFF.floatValue();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("sleep mode init config, startTime:");
                                    sb4.append(sleepModeLJFF.d);
                                    sb4.append(", endTime:");
                                    sb4.append(sleepModeLJFF.e);
                                    sb4.append(", triggerDuration:");
                                    sb4.append(sleepModeLJFF.g);
                                    sb4.append(", limitCnt:");
                                    sb4.append(sleepModeLJFF.f);
                                    sb4.append(", screenScale:");
                                    sb4.append(sleepModeLJFF.h);
                                    sb4.append(", screenOffTriggerDuration:");
                                    sb4.append(sleepModeLJFF.i);
                                    ALog.i("POWER_SleepMode", StringBuilderCache.release(sb4));
                                    TransmitHandler transmitHandler5 = new TransmitHandler(looper4) { // from class: X.13mX
                                        @Override // android.os.Handler
                                        public final void handleMessage(Message message) {
                                            try {
                                                StackCarrier.replay(message);
                                                LJI(message);
                                            } finally {
                                                StackCarrier.restore();
                                            }
                                        }

                                        public final void LJI(Message message) {
                                            boolean zLJIIIIZZ;
                                            C20152813mV c20152813mV;
                                            int i = message.what;
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        if (i != 4) {
                                                            if (i == 5) {
                                                                SleepMode sleepMode = sleepModeLJFF;
                                                                if (sleepMode.v && sleepMode.w) {
                                                                    sleepMode.n.LIZ(5);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        C20152813mV c20152813mV2 = sleepModeLJFF.o;
                                                        if (c20152813mV2 == null) {
                                                            return;
                                                        }
                                                        c20152813mV2.LIZ();
                                                        return;
                                                    }
                                                    SleepMode sleepMode2 = sleepModeLJFF;
                                                    if (sleepMode2.r) {
                                                        zLJIIIIZZ = sleepMode2.LJIIIZ();
                                                    } else {
                                                        zLJIIIIZZ = sleepMode2.LJIIIIZZ();
                                                    }
                                                    if (zLJIIIIZZ || (c20152813mV = sleepModeLJFF.o) == null) {
                                                        return;
                                                    }
                                                    c20152813mV.getClass();
                                                    ALog.d("POWER_SleepMode", "envChanged");
                                                    if (!c20152813mV.LIZ) {
                                                        return;
                                                    }
                                                    if (c20152813mV.LJFF) {
                                                        SleepMode sleepMode3 = c20152813mV.LJII;
                                                        if (sleepMode3.p < sleepMode3.f) {
                                                            c20152813mV.LJFF = false;
                                                            c20152813mV.LIZIZ();
                                                            c20152813mV.LIZJ(System.currentTimeMillis());
                                                        }
                                                    }
                                                    c20152813mV.LIZ();
                                                    return;
                                                }
                                                sleepModeLJFF.LJIIIZ();
                                                return;
                                            }
                                            sleepModeLJFF.LJIIIIZZ();
                                        }
                                    };
                                    QmiHandler.setName2(transmitHandler5, "SleepMode_init_mHandler");
                                    sleepModeLJFF.k = (HandlerC20153013mX) transmitHandler5;
                                    sleepModeLJFF.f11777m = new C20014513Cq();
                                    sleepModeLJFF.n = sleepModeLJFF.new SleepModeAppLog();
                                    sleepModeLJFF.o = new C20152813mV(sleepModeLJFF);
                                    if (sleepModeLJFF.l == null) {
                                        IntentFilter intentFilter2 = new IntentFilter();
                                        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
                                        intentFilter2.addAction("android.intent.action.SCREEN_ON");
                                        intentFilter2.addAction("android.intent.action.USER_PRESENT");
                                        intentFilter2.addAction("android.intent.action.TIME_SET");
                                        intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                                        intentFilter2.addAction("android.intent.action.DATE_CHANGED");
                                        if (C20153413mb.LIZ() == 2) {
                                            intentFilter2.addAction("com.ss.android.ugc.aweme.action.sleep");
                                        }
                                        sleepModeLJFF.l = new BroadcastReceiver() { // from class: X.13mW
                                            public AsyncContext _async_context;

                                            @Override // android.content.BroadcastReceiver
                                            public final void onReceive(Context context3, Intent intent) {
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
                                                SleepMode sleepMode = sleepModeLJFF;
                                                String action = intent.getAction();
                                                sleepMode.getClass();
                                                if (action != null) {
                                                    if ("android.intent.action.SCREEN_OFF".equals(action)) {
                                                        ALog.d("POWER_SleepMode", "receiver:screen off");
                                                        sleepMode.v = false;
                                                        sleepMode.x = System.currentTimeMillis();
                                                        if (sleepMode.o.LIZLLL == -1) {
                                                            sleepMode.n.LIZ(4);
                                                            return;
                                                        } else {
                                                            sleepMode.n.LIZ(2);
                                                            return;
                                                        }
                                                    }
                                                    if ("android.intent.action.SCREEN_ON".equals(action)) {
                                                        sleepMode.v = true;
                                                        sleepMode.y = System.currentTimeMillis();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("receiver:screen on, set screen on time:");
                                                        sb5.append(sleepMode.y);
                                                        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb5));
                                                        if (sleepMode.o.LIZLLL > 0) {
                                                            sleepMode.n.LIZ(3);
                                                        }
                                                        sleepMode.LJIIJJI();
                                                        return;
                                                    }
                                                    if ("android.intent.action.USER_PRESENT".equals(action)) {
                                                        ALog.d("POWER_SleepMode", "receiver:screen unlock");
                                                        return;
                                                    }
                                                    if (!"android.intent.action.TIME_SET".equals(action) && !"android.intent.action.TIMEZONE_CHANGED".equals(action)) {
                                                        if ("android.intent.action.DATE_CHANGED".equals(action)) {
                                                            ALog.d("POWER_SleepMode", "receiver:date change");
                                                            sleepMode.LJ(sleepMode.b, sleepMode.c);
                                                            sleepMode.LJIIJ();
                                                            sleepMode.LJIIJJI();
                                                            return;
                                                        }
                                                        if (!"com.ss.android.ugc.aweme.action.sleep".equals(action)) {
                                                            return;
                                                        }
                                                        ALog.d("POWER_SleepMode", "receiver:test");
                                                        sleepMode.LJIIJJI();
                                                        if (!sleepMode.A) {
                                                            sleepMode.f11777m.LIZIZ(0.6f, C20152713mU.LJI().LIZLLL());
                                                            sleepMode.f11777m.LIZJ(C20152713mU.LJI().LIZLLL(), false);
                                                            sleepMode.A = true;
                                                            return;
                                                        } else {
                                                            sleepMode.f11777m.LIZIZ(-1.0f, C20152713mU.LJI().LIZLLL());
                                                            sleepMode.f11777m.LIZJ(C20152713mU.LJI().LIZLLL(), true);
                                                            sleepMode.A = false;
                                                            return;
                                                        }
                                                    }
                                                    ALog.d("POWER_SleepMode", "receiver:time change");
                                                    sleepMode.LJ(sleepMode.b, sleepMode.c);
                                                    sleepMode.LJIIJ();
                                                    sleepMode.LJIIJJI();
                                                }
                                            }
                                        };
                                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        if (applicationContext != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, sleepModeLJFF.l, intentFilter2, null, sleepModeLJFF.k);
                                            ALog.d("POWER_SleepMode", "register receiver");
                                        }
                                    }
                                    AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40(sleepModeLJFF, 70));
                                    sleepModeLJFF.LJIIIIZZ();
                                }
                            }
                        } else {
                            ALog.i("POWER_SleepMode", "sleep mode time invalid");
                        }
                    }
                }
                final C13M0 c13m0LIZ = C13M0.LIZ();
                if (!c13m0LIZ.LIZ) {
                    c13m0LIZ.LIZ = true;
                    Lazy lazy = BlockReliefShakeAB.LIZIZ;
                    c13m0LIZ.LIZIZ = !((C20154113mi) lazy.getValue()).LIZIZ();
                    Lazy lazy2 = BlockReliefAiAB.LIZIZ;
                    boolean z = !((C20154013mh) lazy2.getValue()).LIZ();
                    c13m0LIZ.LJ = z;
                    if (!c13m0LIZ.LIZIZ || !z) {
                        c13m0LIZ.LIZJ = ((C20154113mi) lazy.getValue()).LIZ();
                        c13m0LIZ.LIZLLL = ((C20154013mh) lazy2.getValue()).LIZIZ();
                        c13m0LIZ.LJFF = ((C20154113mi) lazy.getValue()).LIZ();
                        c13m0LIZ.LJI = ((C20154013mh) lazy2.getValue()).LIZIZ();
                        BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.13Lz
                            @Override // X.InterfaceC1268560j0V
                            public final void LJJIL(C1263970it6 c1263970it6) {
                                C13M0 c13m0 = c13m0LIZ;
                                c13m0.getClass();
                                if (c1263970it6.LIZ != 2) {
                                    if (!c13m0.LIZIZ && c1263970it6.LJI >= c13m0.LIZJ) {
                                        DegradeManager.LIZLLL().LIZIZ(0, 6, true);
                                        LegoExecutor.INSTANCE.getUIResource().postDelayed(new ARunnableS163S0000000_40(12), c13m0.LIZLLL);
                                    }
                                    if (!c13m0.LJ && c1263970it6.LJI >= c13m0.LJFF) {
                                        DegradeManager.LIZLLL().LIZ(5, 6, 2, true);
                                        LegoExecutor.INSTANCE.getUIResource().postDelayed(new Runnable() { // from class: X.0vjF
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                DegradeManager.LIZLLL().LIZ(5, 6, 0, false);
                                            }
                                        }, c13m0.LJI);
                                    }
                                }
                            }
                        });
                    }
                }
                if (C13LX.LJIILIIL == -2) {
                    C13LX.LJIILIIL = ABManager.getInstance().getIntValue(true, "player_low_power_thermal_switch", 31744, 0);
                }
                if (C13LX.LJIILIIL == 1 && (powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter()) != null) {
                    powerThermalTransmitter.LJI();
                }
                final C1757560vjD c1757560vjDLIZ = C1757560vjD.LIZ();
                final Looper looper5 = pthreadHandlerThreadV2.getLooper();
                if (!c1757560vjDLIZ.LIZLLL) {
                    c1757560vjDLIZ.LIZLLL = true;
                    TransmitHandler transmitHandler6 = new TransmitHandler(looper5) { // from class: X.0vil
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message message) {
                            if (message.what == 1) {
                                C1757560vjD c1757560vjD = c1757560vjDLIZ;
                                int i = c1757560vjD.LIZIZ;
                                c1757560vjD.LIZIZ = i ^ i;
                                if (i > 0) {
                                    synchronized (c1757560vjD.LIZ) {
                                        Iterator it = ((ArrayList) c1757560vjDLIZ.LIZ).iterator();
                                        while (it.hasNext()) {
                                            C1757570vjE c1757570vjE = (C1757570vjE) it.next();
                                            if (c1757570vjE != null && (c1757570vjE.LJ & i) > 0) {
                                                c1757570vjE.LIZIZ();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler6, "DegradeCondition_init_mHandler");
                    c1757560vjDLIZ.LIZJ = (HandlerC1757280vil) transmitHandler6;
                }
                C13I9 c13i9LIZIZ = C13I9.LIZIZ();
                pthreadHandlerThreadV2.getLooper();
                c13i9LIZIZ.LIZ();
                C20152613mT c20152613mTLIZ = C20152613mT.LIZ();
                pthreadHandlerThreadV2.getLooper();
                c20152613mTLIZ.getClass();
                if (!C20152613mT.LIZLLL) {
                    C20152613mT.LIZLLL = true;
                    if (c20152613mTLIZ.LIZ) {
                        if (c20152613mTLIZ.LIZIZ == null) {
                            if (C13LX.LJFF == null && C13LY.LJ()) {
                                C13LY.LIZIZ();
                                C13LX.LJFF = C13LY.LIZIZ.get("oem_power_save_degrade_config");
                            }
                            c20152613mTLIZ.LIZIZ = new C1757570vjE(8, C13LX.LJFF);
                        }
                        C1757570vjE c1757570vjE = c20152613mTLIZ.LIZIZ;
                        if (c1757570vjE.LIZJ != null) {
                            c1757570vjE.LIZ(true);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (((Boolean) PowerModeTaskOpt.LIZ.getValue()).booleanValue()) {
                t2 = WorkType.BOOT_FINISH;
            } else {
                t2 = WorkType.BACKGROUND;
            }
            callResult.value = t2;
        }
        return (WorkType) callScope.getCallResult().value;
    }
}
