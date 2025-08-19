package com.ss.android.ugc.aweme.power.monitor;

import X.C1282400jMp;
import X.C20157413nF;
import X.C20157713nI;
import X.C20157913nK;
import X.C20158513nQ;
import X.C20158613nR;
import X.C20159113nW;
import X.InterfaceC1280200jJH;
import X.InterfaceC20158313nO;
import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PowerMonitorTask implements LegoTask {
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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (context == null) {
            return;
        }
        Lazy lazy = ABConfig.LIZ;
        if (((C20158513nQ) lazy.getValue()).LIZIZ) {
            C20158513nQ config = (C20158513nQ) lazy.getValue();
            Intrinsics.checkNotNullParameter(config, "config");
            if (!C20159113nW.LIZ) {
                C1282400jMp.LIZ = config.LJI;
                C20159113nW.LIZIZ = AppContextManager.INSTANCE.getApplicationContext();
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("power_monitor");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                Looper looper = pthreadHandlerThreadV2.getLooper();
                if (config.LIZLLL) {
                    Intrinsics.checkNotNull(looper);
                    Context context2 = C20159113nW.LIZIZ;
                    Intrinsics.checkNotNull(context2);
                    C20159113nW.LIZJ = new C20157413nF(looper, config, context2);
                }
                if (config.LJI) {
                    if (Utils.isMainProcess(C20159113nW.LIZIZ, config.LIZJ)) {
                        final Context context3 = C20159113nW.LIZIZ;
                        Intrinsics.checkNotNull(context3);
                        InterfaceC20158313nO interfaceC20158313nO = new InterfaceC20158313nO(context3) { // from class: X.13nP
                            public final Context LIZ;
                            public long LIZIZ;

                            {
                                Intrinsics.checkNotNullParameter(context3, "context");
                                this.LIZ = context3;
                            }

                            @Override // X.InterfaceC20158313nO
                            public final void LIZIZ(C20156813n9 info) throws Settings.SettingNotFoundException {
                                int i;
                                float f;
                                C20159313nY c20159313nYLIZIZ;
                                Intrinsics.checkNotNullParameter(info, "info");
                                if (info.LIZ.equals("background")) {
                                    return;
                                }
                                Map<String, Object> map = info.LJIILIIL;
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = -1;
                                try {
                                    Context context4 = this.LIZ;
                                    Intrinsics.checkNotNull(context4);
                                    i = Settings.System.getInt(context4.getContentResolver(), "screen_brightness");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.mon.pow7", "gbri", "java/lang/Exception", ProfileManager.VERSION);
                                    i = -1;
                                }
                                map.put("brightness", Integer.valueOf(i));
                                Map<String, Object> map2 = info.LJIILIIL;
                                Context context5 = this.LIZ;
                                Intrinsics.checkNotNull(context5);
                                Object systemService = context5.getSystemService("audio");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                                try {
                                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume((AudioManager) systemService, 3);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pow.mon.pow7", "gvo", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                map2.put("volume", Integer.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume));
                                if (ABConfig.LIZ()) {
                                    Object systemService2 = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
                                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    ((ActivityManager) systemService2).getMemoryInfo(memoryInfo);
                                    this.LIZIZ = memoryInfo.availMem;
                                    info.LJIILIIL.put("app_used_memory", Float.valueOf(memoryInfo.totalMem - r0));
                                    info.LJIILIIL.put("available_memory", Float.valueOf(this.LIZIZ));
                                    Map<String, Object> map3 = info.LJIILIIL;
                                    float f2 = C1289590jYQ.LJIJJLI;
                                    long j = C1289590jYQ.LJIL;
                                    C1289590jYQ.LJIJJLI = -1.0f;
                                    C1289590jYQ.LJIJJ = "none";
                                    C1289590jYQ.LJIL = 0L;
                                    if (System.currentTimeMillis() - j > 60000) {
                                        f2 = -1.0f;
                                    }
                                    map3.put("drop_x_count", Float.valueOf(f2));
                                    AtomicBoolean atomicBoolean = C20158213nN.LIZ;
                                    if (atomicBoolean.get()) {
                                        Map<String, Object> map4 = info.LJIILIIL;
                                        if (atomicBoolean.get() && (c20159313nYLIZIZ = C20161613nv.LIZ().LIZIZ()) != null) {
                                            f = (float) c20159313nYLIZIZ.LIZIZ;
                                        } else {
                                            f = 0.0f;
                                        }
                                        map4.put("cpu_load", Float.valueOf(f));
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("collect extra info:");
                                sb.append(info.LJIILIIL);
                                C1282400jMp.LIZ(StringBuilderCache.release(sb));
                            }
                        };
                        C20157413nF c20157413nF = C20159113nW.LIZJ;
                        if (c20157413nF != null) {
                            Intrinsics.checkNotNull(interfaceC20158313nO);
                            c20157413nF.LIZJ(interfaceC20158313nO);
                        }
                        C20159113nW.LIZLLL = new C20157713nI(config);
                    } else {
                        C20159113nW.LIZLLL = new C20157913nK(config);
                    }
                    C20157413nF c20157413nF2 = C20159113nW.LIZJ;
                    if (c20157413nF2 != null) {
                        C20157913nK c20157913nK = C20159113nW.LIZLLL;
                        Intrinsics.checkNotNull(c20157913nK);
                        c20157413nF2.LIZJ(c20157913nK);
                    }
                    C20157413nF c20157413nF3 = C20159113nW.LIZJ;
                    if (c20157413nF3 != null) {
                        C20157913nK c20157913nK2 = C20159113nW.LIZLLL;
                        Intrinsics.checkNotNull(c20157913nK2);
                        c20157413nF3.LIZLLL(c20157913nK2);
                    }
                }
                if (config.LJII || config.LJIIIIZZ || config.LJIIIZ) {
                    C20158613nR c20158613nR = new C20158613nR(config, C20159113nW.LIZJ);
                    C20159113nW.LJ = c20158613nR;
                    C20157413nF c20157413nF4 = C20159113nW.LIZJ;
                    if (c20157413nF4 != null) {
                        Intrinsics.checkNotNull(c20158613nR);
                        c20157413nF4.LIZJ(c20158613nR);
                    }
                    C20157413nF c20157413nF5 = C20159113nW.LIZJ;
                    if (c20157413nF5 != null) {
                        C20158613nR c20158613nR2 = C20159113nW.LJ;
                        Intrinsics.checkNotNull(c20158613nR2);
                        c20157413nF5.LIZLLL(c20158613nR2);
                    }
                }
                C20159113nW.LIZ = true;
                Iterator it = ((ArrayList) C20159113nW.LJFF).iterator();
                while (it.hasNext()) {
                    InterfaceC20158313nO interfaceC20158313nO2 = (InterfaceC20158313nO) it.next();
                    C20157413nF c20157413nF6 = C20159113nW.LIZJ;
                    if (c20157413nF6 != null) {
                        c20157413nF6.LIZJ(interfaceC20158313nO2);
                    }
                }
                Iterator it2 = ((ArrayList) C20159113nW.LJI).iterator();
                while (it2.hasNext()) {
                    InterfaceC1280200jJH interfaceC1280200jJH = (InterfaceC1280200jJH) it2.next();
                    C20158613nR c20158613nR3 = C20159113nW.LJ;
                    if (c20158613nR3 != null) {
                        c20158613nR3.LIZLLL(interfaceC1280200jJH);
                    }
                }
                ((ArrayList) C20159113nW.LJFF).clear();
                ((ArrayList) C20159113nW.LJI).clear();
            }
        }
    }
}
