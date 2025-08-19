package com.ss.android.ugc.aweme.legoImp.task;

import X.C02A0;
import X.C14TM;
import X.C19912412op;
import X.C1GA5;
import X.C2368321HgZ;
import X.C2368631Hh4;
import X.C2370091HjQ;
import X.C2370101HjR;
import X.C5852029v;
import X.InterfaceC19912612or;
import X.InterfaceC2368441Hgl;
import X.InterfaceC2368601Hh1;
import X.InterfaceC2370121HjT;
import Y.ACallableS438S0100000_52;
import android.content.Context;
import bolts.Task;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.FpsControlByConcentrationExp;
import com.ss.android.ugc.aweme.experiment.FpsControlByPowerModeExp;
import com.ss.android.ugc.aweme.experiment.FpsControlMainSwitch;
import com.ss.android.ugc.aweme.experiment.LottieInfoReportSwitch;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class InitLottieOptTask implements LegoTask {
    public static final C2368321HgZ a = C2368321HgZ.LIZ;
    public static final C1GA5 b = new InterfaceC2368601Hh1() { // from class: X.1GA5
        @Override // X.InterfaceC2368601Hh1
        public void onEvent(Exception exc, String str) {
            if (exc != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Lottie error: ");
                sb.append(str);
                Ensure.ensureNotReachHere(exc, StringBuilderCache.release(sb));
            }
        }
    };
    public static final C19912412op c = new InterfaceC19912612or() { // from class: X.12op
        @Override // X.InterfaceC19912612or
        public final void LIZ(final C2368291HgW idCard) {
            boolean z;
            Intrinsics.checkNotNullParameter(idCard, "idCard");
            if (LottieInfoReportSwitch.LIZ() > 0.0d && (LottieInfoReportSwitch.LIZ() >= 1.0d || Math.random() < LottieInfoReportSwitch.LIZ())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (LottieInfoReportSwitch.LIZ) {
                    Task.call(new ACallableS438S0100000_52(idCard, 3), MobClickHelper.getExecutorService());
                } else {
                    ThreadUtils.LIZJ(30000L, new Runnable() { // from class: X.12oo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Task.call(new ACallableS438S0100000_52(idCard, 3), MobClickHelper.getExecutorService());
                        }
                    });
                }
            }
        }
    };
    public static final C2368631Hh4 d = new C14TM() { // from class: X.1Hh4
        @Override // X.C14TM
        public final void i(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            ALogService.LIZLLL(tag, str);
        }
    };
    public static final C02A0 e = new InterfaceC2368441Hgl() { // from class: X.02A0
        @Override // X.InterfaceC2368441Hgl
        public final HashSet<String> LIZ() {
            C02A1 c02a1LIZ = C393301Ya.LIZ();
            if (c02a1LIZ != null) {
                return c02a1LIZ.LIZIZ();
            }
            return null;
        }

        @Override // X.InterfaceC2368441Hgl
        public final HashSet<String> LIZIZ() {
            C02A1 c02a1LIZ = C393301Ya.LIZ();
            if (c02a1LIZ != null) {
                return c02a1LIZ.LIZJ();
            }
            return null;
        }

        @Override // X.InterfaceC2368441Hgl
        public final HashSet<String> LIZJ() {
            C02A1 c02a1LIZ = C393301Ya.LIZ();
            if (c02a1LIZ != null) {
                return c02a1LIZ.LIZ();
            }
            return null;
        }
    };
    public static final C5852029v f = new InterfaceC2370121HjT() { // from class: X.029v
        @Override // X.InterfaceC2370121HjT
        public final void LIZ() {
            boolean z = C2370111HjS.LIZ;
            boolean zBooleanValue = ((Boolean) FpsControlMainSwitch.LIZ.getValue()).booleanValue();
            C2370111HjS.LIZ = zBooleanValue;
            if (!zBooleanValue) {
                return;
            }
            C2370111HjS.LIZIZ = false;
            if (((Boolean) FpsControlByPowerModeExp.LIZ.getValue()).booleanValue()) {
                PowerSavingMode.LIZ().getClass();
                C01C5.LIZ(PowerSavingMode.LJIILJJIL);
                PowerSavingMode.LJ(new C0UGK() { // from class: X.029w
                    @Override // X.C0UGK
                    public final void LIZ(int i) {
                        C01C5.LIZ(i);
                    }
                });
            }
            if (((Boolean) FpsControlByConcentrationExp.LIZ.getValue()).booleanValue()) {
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_concentration_score_service");
                if (service != null) {
                    service.LIZIZ(new InterfaceC19956812vz() { // from class: X.01C6
                        @Override // X.InterfaceC19956812vz
                        public final void LJIIZILJ(SmartOutputData smartOutputData) {
                            String label;
                            Map<String, Object> map;
                            Object obj;
                            Integer num = null;
                            if (smartOutputData != null) {
                                label = smartOutputData.getLabel();
                                map = smartOutputData.LIZLLL;
                            } else {
                                label = null;
                                map = null;
                            }
                            if (!Intrinsics.areEqual(C01C5.LIZIZ, label)) {
                                C01C5.LIZIZ = label;
                                if (map != null) {
                                    obj = map.get(Scene.SCENE_SERVICE);
                                } else {
                                    obj = null;
                                }
                                if (obj instanceof Integer) {
                                    num = (Integer) obj;
                                }
                                C01C8.LIZ(C01C2.LIZ, label, num);
                                C01C8.LIZ(C336001Bz.LIZ, label, num);
                                C01C8.LIZ(C01C1.LIZ, label, num);
                                boolean z2 = C2370111HjS.LIZ;
                            }
                        }
                    });
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register concentration observer, service: ");
                sb.append(service);
                StringBuilderCache.release(sb);
            }
        }
    };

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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C2370091HjQ.LIZ = a;
        C2370091HjQ.LIZJ.set(true);
        if (C2370091HjQ.LIZIZ) {
            synchronized (C2370091HjQ.class) {
                if (C2370091HjQ.LIZ() != null) {
                    C2370091HjQ.LIZ().LIZ();
                    C2370091HjQ.LIZ = null;
                } else {
                    C2370091HjQ.LIZIZ = true;
                }
            }
            C2370091HjQ.LIZIZ = false;
        }
        C2370101HjR.LIZ = f;
        C2370101HjR.LIZJ.set(true);
        if (C2370101HjR.LIZIZ) {
            if (C2370101HjR.LIZ() != null) {
                InterfaceC2370121HjT interfaceC2370121HjTLIZ = C2370101HjR.LIZ();
                if (interfaceC2370121HjTLIZ != null) {
                    interfaceC2370121HjTLIZ.LIZ();
                }
                C2370101HjR.LIZ = null;
            } else {
                C2370101HjR.LIZIZ = true;
            }
            C2370101HjR.LIZIZ = false;
        }
    }
}
