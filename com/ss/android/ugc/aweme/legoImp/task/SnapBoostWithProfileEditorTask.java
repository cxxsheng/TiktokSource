package com.ss.android.ugc.aweme.legoImp.task;

import X.C0I2J;
import X.C0I2K;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ProfileEditor;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider;
import com.ss.android.ugc.aweme.experiment.CameraRecordSnapBoostExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SnapBoostWithProfileEditorTask implements LegoTask {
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
        return WorkType.APP_BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (ABManager.getInstance().getIntValue(true, "snap_shoot_main", 31744, 0) >= 1) {
                SnapBoost.init(context, true);
                if (ABManager.getInstance().getIntValue(true, "snap_shoot_main", 31744, 0) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ServiceManager.get();
                    Set setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider = MonsterSingleTon.com_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider(false);
                    Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider, "getServices(...)");
                    Iterator it = setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider.iterator();
                    while (it.hasNext()) {
                        String strLIZ = ((ISnapBoostClassesProvider) it.next()).LIZ();
                        if (strLIZ != null) {
                            SnapBoost.findClassList(strLIZ).processWildcardIfNeeded();
                        }
                    }
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                SnapBoost.ProfileEditorBuilder profileEditorBuilderCreateEditorBuidler = SnapBoost.createEditorBuidler();
                profileEditorBuilderCreateEditorBuidler.name("search");
                profileEditorBuilderCreateEditorBuidler.version(ProfileManager.VERSION);
                ProfileEditor profileEditorBuild = profileEditorBuilderCreateEditorBuidler.build();
                ServiceManager.get();
                Set setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider2 = MonsterSingleTon.com_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider(false);
                Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider2, "getServices(...)");
                Iterator it2 = setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider2.iterator();
                while (it2.hasNext()) {
                    String strLIZ2 = ((ISnapBoostClassesProvider) it2.next()).LIZ();
                    if (strLIZ2 != null) {
                        profileEditorBuild.addClassList(SnapBoost.findClassList(strLIZ2));
                    }
                }
                int iCommit = profileEditorBuild.commit();
                if (((Boolean) EnableSnapBoostProfileRetry.LIZ.getValue()).booleanValue() && (iCommit == ProfileEditor.RESULT_FAILED_UNSUPPORTED || iCommit == ProfileEditor.RESULT_FAILED_CREATE_LIST || iCommit == ProfileEditor.RESULT_FAILED_CREATE_PROFILE || iCommit == ProfileEditor.RESULT_FAILED_MERGE_CUR || iCommit == ProfileEditor.RESULT_COMPILED_NOIMAGE || iCommit == ProfileEditor.RESULT_FAILED_COMPILED)) {
                    C0I2J.LIZIZ();
                }
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                ALog.i("SnapBoost", "SnapBoostTask_optSearch profile took " + jUptimeMillis2 + "ms, ret=" + iCommit);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("commit_took", jUptimeMillis2);
                eventMapBuilderNewBuilder.appendParam("commit_result", iCommit);
                C0I2K.LIZ(eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("operation_type", "profile");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_performance_profile_editor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legoImp.task.SnapBoostWithProfileEditorTask", "com.ss.android.ugc.aweme.legoImp.task.SnapBoostWithProfileEditorTask", "run", "(Landroid/content/Context;)V", "0");
                if (((Boolean) CameraRecordSnapBoostExperiment.LIZ.getValue()).booleanValue()) {
                    IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(468));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sna5", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
