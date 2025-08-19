package com.bytedance.android.ug.expore.widget.tool;

import X.C1117810f5M;
import X.C1117860f5R;
import X.C1117880f5T;
import X.C1117890f5U;
import X.C209300ka;
import X.C237700pA;
import X.C446260HVd;
import X.C464670I3y;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import bytekn.foundation.logger.Log;
import com.bytedance.android.ug.expore.widget.CameraAppWidgetProvider;
import com.bytedance.android.ug.expore.widget.experiment.CJCcmWidgetExperiment;
import com.bytedance.android.ug.expore.widget.experiment.HotspotWidgetExperiment;
import com.bytedance.android.ug.expore.widget.experiment.InitWidgetTaskDynamicExp;
import com.bytedance.android.ug.expore.widget.experiment.WidgetEnableSettingConfig;
import com.bytedance.android.ug.legacy.api.experiment.UgAwemeWidgetExp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InitWidgetTask implements LegoTask {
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
    public final ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [T, kotlin.Unit] */
    public final void LIZ() {
        CrashlyticsWrapper.log("InitWidgetTask", "initWidget()");
        if (ABManager.getInstance().getIntValue(true, "camera_app_widget_style", 31744, 0) == 0) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            PackageManager packageManager = appContextManager.getApplicationContext().getPackageManager();
            if (packageManager != null) {
                packageManager.setComponentEnabledSetting(new ComponentName(appContextManager.getApplicationContext(), (Class<?>) CameraAppWidgetProvider.class), 2, 1);
            }
            CrashlyticsWrapper.log("CameraAppWidgetExperiment is close");
        } else {
            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
            PackageManager packageManager2 = appContextManager2.getApplicationContext().getPackageManager();
            if (packageManager2 != null) {
                packageManager2.setComponentEnabledSetting(new ComponentName(appContextManager2.getApplicationContext(), (Class<?>) CameraAppWidgetProvider.class), 1, 1);
            }
            CrashlyticsWrapper.log("CameraAppWidgetExperiment is open");
        }
        if (((Boolean) HotspotWidgetExperiment.LIZIZ.getValue()).booleanValue()) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey = AppWidgetKey.HOTSOPT_SEARCH_WIDGET;
            installStatusUtilLIZIZ.getClass();
            InstallStatusUtil.LIZ(appWidgetKey, true);
        } else {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = AppWidgetKey.HOTSOPT_SEARCH_WIDGET;
            installStatusUtilLIZIZ2.getClass();
            InstallStatusUtil.LIZ(appWidgetKey2, false);
        }
        if (((Boolean) CJCcmWidgetExperiment.LIZIZ.getValue()).booleanValue()) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey3 = AppWidgetKey.DESKTOP_ICON_CCM;
            installStatusUtilLIZIZ3.getClass();
            InstallStatusUtil.LIZ(appWidgetKey3, true);
        } else {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ4 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey4 = AppWidgetKey.DESKTOP_ICON_CCM;
            installStatusUtilLIZIZ4.getClass();
            InstallStatusUtil.LIZ(appWidgetKey4, false);
        }
        if (((Boolean) UgAwemeWidgetExp.LIZ.getValue()).booleanValue()) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ5 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey5 = AppWidgetKey.UG_AWEME_WIDGET_22;
            installStatusUtilLIZIZ5.getClass();
            InstallStatusUtil.LIZ(appWidgetKey5, true);
            InstallStatusUtil installStatusUtilLIZIZ6 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey6 = AppWidgetKey.UG_AWEME_WIDGET_24;
            installStatusUtilLIZIZ6.getClass();
            InstallStatusUtil.LIZ(appWidgetKey6, true);
        } else {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ7 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey7 = AppWidgetKey.UG_AWEME_WIDGET_22;
            installStatusUtilLIZIZ7.getClass();
            InstallStatusUtil.LIZ(appWidgetKey7, false);
            InstallStatusUtil installStatusUtilLIZIZ8 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey8 = AppWidgetKey.UG_AWEME_WIDGET_24;
            installStatusUtilLIZIZ8.getClass();
            InstallStatusUtil.LIZ(appWidgetKey8, false);
        }
        for (Map.Entry<String, List<String>> entry : ((C1117880f5T) WidgetEnableSettingConfig.LIZIZ.getValue()).LIZIZ().entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(key);
            if (appWidgetKeyLIZIZ != null) {
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (!value.contains(RomStatusUtil.LIZ()) && !value.contains("all")) {
                    AppWidgetUtils.LIZIZ().getClass();
                    InstallStatusUtil.LIZ(appWidgetKeyLIZIZ, false);
                } else {
                    AppWidgetUtils.LIZIZ().getClass();
                    InstallStatusUtil.LIZ(appWidgetKeyLIZIZ, true);
                }
            }
        }
        for (Map.Entry<String, List<String>> entry2 : ((C1117880f5T) WidgetEnableSettingConfig.LIZIZ.getValue()).LIZ().entrySet()) {
            String key2 = entry2.getKey();
            List<String> value2 = entry2.getValue();
            AppWidgetKey appWidgetKeyLIZIZ2 = C1117860f5R.LIZIZ(key2);
            if (appWidgetKeyLIZIZ2 != null) {
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (value2.contains(RomStatusUtil.LIZ()) || value2.contains("all")) {
                    AppWidgetUtils.LIZIZ().getClass();
                    InstallStatusUtil.LIZ(appWidgetKeyLIZIZ2, false);
                }
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Log.INSTANCE.d("InitWidgetTask", "default");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            if (!C237700pA.LIZ) {
                LIZ();
            } else {
                Lego.INSTANCE.commit(new LegoTask() { // from class: com.bytedance.android.ug.expore.widget.tool.InitWidgetTask.run.1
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
                    public final /* synthetic */ int targetProcess() {
                        return LegoComponent.CC.$default$targetProcess(this);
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
                    public final void run(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        try {
                            InitWidgetTask.this.LIZ();
                            C1117810f5M c1117810f5M = C1117810f5M.a;
                            CrashlyticsWrapper.log("AppStateChangeListener", "preloadHttpCommonParams()");
                            WidgetProcessUtil.INSTANCE.getClass();
                            WidgetProcessUtil.LJ();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.too1.InitWidgetTask$run$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(e.getMessage());
                        }
                    }
                });
            }
            if (!((Boolean) InitWidgetTaskDynamicExp.LIZ.getValue()).booleanValue()) {
                C1117810f5M.a.LIZIZ();
                boolean zLJII = C446260HVd.LIZJ().LJII();
                ALog.i("InitWidgetTask", "processIsStartByPreLaunch: " + zLJII);
                if (zLJII && C209300ka.LIZ) {
                    if (context != null) {
                        C1117890f5U.LIZ(context);
                    } else {
                        return;
                    }
                } else if (context == null) {
                    return;
                }
                C464670I3y.LIZ(context);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.too1.ini21", "ru", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
    }
}
