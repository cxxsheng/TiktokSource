package com.ss.android.ugc.aweme.lancet;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class ApmOptLancet {
    public static volatile Method initConfigMethod;
    public static volatile Object instanceConfigManager;
    public static final AtomicBoolean hasInit = new AtomicBoolean(false);
    public static volatile boolean initConfigReflect = false;

    public static class ApmInitConfig implements LegoTask {
        public final BaseLandingPageCondition condition;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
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
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public WorkType type() {
            return WorkType.BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public Condition getCondition() {
            if (LandingPageClientExperimentValue.INSTANCE.getApmOpt()) {
                return this.condition;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public int getPriority() {
            if (LandingPageClientExperimentValue.INSTANCE.getApmOpt()) {
                return this.condition.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValue.INSTANCE.getApmOpt() && (getState() & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        public ApmInitConfig() {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            LandingBaseCondition landingBaseCondition = landingPageConditions.get(1);
            Objects.requireNonNull(landingBaseCondition);
            LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(2);
            Objects.requireNonNull(landingBaseCondition2);
            LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(3);
            Objects.requireNonNull(landingBaseCondition3);
            LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(4);
            Objects.requireNonNull(landingBaseCondition4);
            LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(100);
            Objects.requireNonNull(landingBaseCondition5);
            LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(7);
            Objects.requireNonNull(landingBaseCondition6);
            LandingBaseCondition landingBaseCondition7 = landingPageConditions.get(8);
            Objects.requireNonNull(landingBaseCondition7);
            LandingBaseCondition landingBaseCondition8 = landingPageConditions.get(9);
            Objects.requireNonNull(landingBaseCondition8);
            LandingBaseCondition landingBaseCondition9 = landingPageConditions.get(10);
            Objects.requireNonNull(landingBaseCondition9);
            LandingBaseCondition landingBaseCondition10 = landingPageConditions.get(13);
            Objects.requireNonNull(landingBaseCondition10);
            LandingBaseCondition landingBaseCondition11 = landingPageConditions.get(15);
            Objects.requireNonNull(landingBaseCondition11);
            this.condition = new BaseLandingPageCondition(landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4, landingBaseCondition5, landingBaseCondition6, landingBaseCondition7, landingBaseCondition8, landingBaseCondition9, landingBaseCondition10, landingBaseCondition11);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public void run(Context context) {
            if (ApmOptLancet.initConfigMethod != null && ApmOptLancet.instanceConfigManager != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(ApmOptLancet.initConfigMethod, ApmOptLancet.instanceConfigManager, new Object[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.apm5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public void initConfig() {
        if (LandingPageClientExperimentValue.INSTANCE.getApmOpt()) {
            if (!initConfigReflect) {
                synchronized (ApmOptLancet.class) {
                    if (!initConfigReflect) {
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm6.hub.config.internal.ConfigManager");
                            initConfigMethod = ReflectHelper.method(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "initConfig");
                            instanceConfigManager = ReflectHelper.methodInvoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", null, new Object[0]);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.apm7", "incon", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        initConfigReflect = true;
                    }
                }
            }
            if (hasInit.compareAndSet(false, true)) {
                if (initConfigMethod != null && instanceConfigManager != null) {
                    ApmInitConfig apmInitConfig = new ApmInitConfig();
                    if (apmInitConfig.getScheduleType() == ScheduleType.IMMEDIATELY) {
                        Origin.callVoid();
                        return;
                    } else {
                        Lego.INSTANCE.commit(apmInitConfig);
                        return;
                    }
                }
                Origin.callVoid();
                return;
            }
            Origin.callVoid();
            return;
        }
        Origin.callVoid();
    }
}
