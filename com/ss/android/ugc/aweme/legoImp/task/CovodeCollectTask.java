package com.ss.android.ugc.aweme.legoImp.task;

import X.InterfaceC1016870cSY;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.covode.number.Covode;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.CovodeCollectTask;
import com.ss.android.ugc.aweme.settings.CovodeEnableSettings;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CovodeCollectTask implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(735));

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

    public final Keva LIZ() {
        return (Keva) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!((Boolean) CovodeEnableSettings.LIZJ.getValue()).booleanValue()) {
            return;
        }
        Covode.reportCollections(new InterfaceC1016870cSY() { // from class: X.0cSa
            @Override // X.InterfaceC1016870cSY
            public final void LIZ(File file) {
                final CovodeCollectTask covodeCollectTask = this.LIZ;
                long j = covodeCollectTask.LIZ().getLong("covode_upload_version_code", 0L);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                long updateVersionCode = appContextManager.getUpdateVersionCode();
                if (j == updateVersionCode) {
                    if (System.currentTimeMillis() - covodeCollectTask.LIZ().getLong("covode_upload_time", 0L) < covodeCollectTask.LIZ().getInt("upload_interval_day", 0) * 86400000) {
                        return;
                    }
                } else {
                    covodeCollectTask.LIZ().storeLong("covode_upload_version_code", updateVersionCode);
                    covodeCollectTask.LIZ().storeInt("upload_interval_day", 0);
                    covodeCollectTask.LIZ().storeLong("covode_upload_time", 0L);
                }
                String gitSHA = appContextManager.getGitSHA();
                if (Intrinsics.areEqual("", gitSHA)) {
                    try {
                        String strSubstring = appContextManager.getReleaseBuild().substring(0, 7);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        gitSHA = strSubstring;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cov15", "uprecfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                String absolutePath = file.getAbsolutePath();
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                ApmAgent.uploadMappingFile(absolutePath, String.valueOf(appContextManager2.getAppId()), String.valueOf(appContextManager2.getUpdateVersionCode()), appContextManager2.getChannel(), gitSHA, new IFileUploadCallback() { // from class: X.0cSb
                    @Override // com.bytedance.services.apm.api.IFileUploadCallback
                    public final void onSuccess() {
                        covodeCollectTask.LIZ().storeLong("covode_upload_time", System.currentTimeMillis());
                        int i = covodeCollectTask.LIZ().getInt("upload_interval_day", 0);
                        int i2 = 1;
                        if (i != 0 && (i2 = i << 1) > 8) {
                            i2 = 8;
                        }
                        covodeCollectTask.LIZ().storeInt("upload_interval_day", i2);
                    }

                    @Override // com.bytedance.services.apm.api.IFileUploadCallback
                    public final void onFail(String str) {
                        EnsureManager.ensureNotReachHere(str);
                    }
                });
            }
        });
    }
}
