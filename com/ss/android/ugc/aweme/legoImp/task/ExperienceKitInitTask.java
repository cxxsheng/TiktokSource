package com.ss.android.ugc.aweme.legoImp.task;

import X.C20161113nq;
import X.C20162613o5;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomRequest;
import android.ss.com.vboost.CustomScene;
import android.ss.com.vboost.ISchedulerInitialConfigProvider;
import android.ss.com.vboost.VboostListener;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.experiment.EnableVboostConfigLazyExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ExperienceKitInitTask implements LegoTask {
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        CrashlyticsWrapper.log("ExperienceKitInitTask");
        NetworkDancer.LIZIZ();
        try {
            boolean booleanValue = SettingsManager.getInstance().getBooleanValue("enable_vboost_settings", false);
            CrashlyticsWrapper.log(4, "vboost", "enable:" + booleanValue);
            if (booleanValue) {
                ISchedulerInitialConfigProvider iSchedulerInitialConfigProvider = new ISchedulerInitialConfigProvider() { // from class: X.13o4
                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final VboostListener.VboostApplogListener getApplogListener() {
                        return C20162613o5.LIZ;
                    }

                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final Boolean getSwitch() {
                        return Boolean.TRUE;
                    }

                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final VboostListener.SystemListener getSystemListener() {
                        return C20161113nq.LIZ;
                    }

                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final Context getContext() {
                        Application application = ApplicationHolder.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                        return application;
                    }

                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final Integer getLogLevel() {
                        return Integer.valueOf(SettingsManager.getInstance().getIntValue("vboost_log_level_settings", 6));
                    }

                    @Override // android.ss.com.vboost.ISchedulerInitialConfigProvider
                    public final HashSet<Integer> getAllowedScenes() {
                        HashSet<Integer> hashSet = new HashSet<>();
                        int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("allowed_vboost_scene", int[].class, null);
                        if (iArr != null) {
                            for (int i : iArr) {
                                hashSet.add(Integer.valueOf(i));
                            }
                        }
                        hashSet.add(Integer.valueOf(CustomScene.DY_15S_CAPTURE_START.getId()));
                        hashSet.add(Integer.valueOf(CustomScene.DY_TAB_LIVING_LOAD.getId()));
                        hashSet.add(Integer.valueOf(CustomScene.DY_LIVING_SCROLL.getId()));
                        hashSet.add(Integer.valueOf(CustomScene.DY_LIVING_ENTER_GIFT_PANEL.getId()));
                        hashSet.add(Integer.valueOf(CustomScene.DY_LIVING_ENTER_GOODS_LIST.getId()));
                        return hashSet;
                    }
                };
                if (((Boolean) EnableVboostConfigLazyExperiment.LIZ.getValue()).booleanValue()) {
                    CapabilityScheduler.setInitialConfigProvider(iSchedulerInitialConfigProvider);
                } else {
                    CapabilityScheduler.setLogLevel(iSchedulerInitialConfigProvider.getLogLevel().intValue());
                    CapabilityScheduler.registerApplogListener(C20162613o5.LIZ);
                    CapabilityScheduler.registerApplication(iSchedulerInitialConfigProvider.getContext());
                    CapabilityScheduler.setAllowedScenes(iSchedulerInitialConfigProvider.getAllowedScenes());
                    CapabilityScheduler.registerSystemListener(C20161113nq.LIZ);
                    CrashlyticsWrapper.log(4, "vboost", "registerApplication.");
                }
                IExternalService.Companion.getOrDefault().publishService().setKitManageRegister(true);
                if (((Number) ABConfig.LJIILL.getValue()).intValue() != 0) {
                    CustomRequest customRequest = new CustomRequest();
                    Bundle bundle = new Bundle();
                    customRequest.bundle = bundle;
                    bundle.putString("reportEnabled", ProfileManager.VERSION);
                    customRequest.type = CapabilityType.NETWORK_ENHANCE.getIndex();
                    CapabilityScheduler.requestCustomBoost(customRequest);
                    return;
                }
                return;
            }
            CapabilityScheduler.setLogLevel(SettingsManager.getInstance().getIntValue("vboost_log_level_settings", 6));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.exp19", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "vboost", "registerApplication exception.");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            EnsureManager.ensureNotReachHere(th);
            CapabilityScheduler.switchVboost(false);
            IExternalService.Companion.getOrDefault().publishService().setKitManageRegister(false);
        }
    }
}
