package com.ss.android.ugc.aweme.legoImp.task;

import X.C2372421HnB;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.boost.GCTypeBoost;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GcTypeBoostAb;
import com.ss.android.ugc.aweme.experiment.GcTypeBoostOpenAb;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes49.dex */
public class GCOptTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    public static void LIZ(Keva keva) {
        keva.storeInt("gc_wait_for_complete", ABManager.getInstance().getIntValue(true, "gc_wait_for_complete", 31744, -1));
        keva.storeInt("access_flag_opt_2", ABManager.getInstance().getIntValue(true, "access_flag_opt_2", 31744, -1));
        keva.storeInt("mtk_dispatcher_opt", ABManager.getInstance().getIntValue(true, "mtk_dispatcher_opt", 31744, -1));
        keva.storeInt("oppo_string_opt", ABManager.getInstance().getIntValue(true, "oppo_string_opt", 31744, -1));
        keva.storeInt("power_mode_boost", ABManager.getInstance().getIntValue(true, "power_mode_boost", 31744, -1));
        Lazy lazy = GcTypeBoostOpenAb.LIZ;
        keva.storeInt("key_gc_type_boost_open_ab", ABManager.getInstance().getIntValue(true, "gc_type_boost_open_ab", 31744, 0));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws NoSuchMethodException, SecurityException {
        boolean z;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("gc_wait_for_complete", -1);
        if (i > -1) {
            JatoXL.boostWaitForGC(i);
        }
        if (Keva.getRepo("ab_repo_cold_boot").getInt("mtk_dispatcher_opt", -1) > -1) {
            JatoXL.mtkDispatcherOpt();
        }
        if ((((Number) GcTypeBoostOpenAb.LIZ.getValue()).intValue() & 1) == 1) {
            List<C2372421HnB> list = (List) GcTypeBoostAb.LIZIZ.getValue();
            if (!list.isEmpty()) {
                int i2 = 0;
                for (C2372421HnB c2372421HnB : list) {
                    GCTypeBoost.StrategyBuilder strategyBuilder = new GCTypeBoost.StrategyBuilder();
                    strategyBuilder.whenGc(c2372421HnB.LJIIIZ(), c2372421HnB.LJIIIIZZ());
                    strategyBuilder.allocMemory(c2372421HnB.LIZ(), c2372421HnB.LIZIZ());
                    strategyBuilder.freeMemory(c2372421HnB.LJI(), c2372421HnB.LJII());
                    strategyBuilder.useMemory(c2372421HnB.LJJI(), c2372421HnB.LJJIFFI());
                    strategyBuilder.totalMemory(c2372421HnB.LJIL(), c2372421HnB.LJJ());
                    strategyBuilder.processCpuRate(c2372421HnB.LJIILIIL(), c2372421HnB.LJIILJJIL());
                    strategyBuilder.lastGCCpuRate(c2372421HnB.LJIIJ(), c2372421HnB.LJIIJJI());
                    strategyBuilder.timeInterval(c2372421HnB.LJIJI(), c2372421HnB.LJIJJ());
                    strategyBuilder.timeCost(c2372421HnB.LJIIZILJ(), c2372421HnB.LJIJ());
                    strategyBuilder.count(c2372421HnB.LIZJ(), c2372421HnB.LIZLLL());
                    if (c2372421HnB.LJIJJLI() != -1) {
                        if (c2372421HnB.LJIJJLI() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        strategyBuilder.totalMemoryOver(z);
                    }
                    if (c2372421HnB.LJFF()) {
                        strategyBuilder.forceOnce();
                    }
                    if (c2372421HnB.LJ()) {
                        strategyBuilder.forceAll();
                    }
                    if (c2372421HnB.LJIIL()) {
                        strategyBuilder.targetPriority(c2372421HnB.LJIILL());
                    } else {
                        strategyBuilder.targetGC(c2372421HnB.LJIILL(), c2372421HnB.LJIILLIIL());
                    }
                    if (strategyBuilder.build() >= 0) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    GCTypeBoost.boost();
                }
            }
        }
        if (Keva.getRepo("ab_repo_cold_boot").getInt("oppo_string_opt", -1) > -1) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.pm.OplusArtClient");
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("isStringGcEnabled", Context.class);
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setStringGcEnabled", Context.class, Boolean.TYPE);
                declaredMethod3.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{context, Boolean.TRUE});
                ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{context})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gc.OplusGCReflection", "manageStringGc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Application application = ApplicationHolder.getApplication();
        if (application != null && Keva.getRepo("ab_repo_cold_boot").getInt("power_mode_boost", -1) > -1) {
            JatoXL.enablePowerModeBoost(application);
        }
    }
}
