package com.ss.android.ugc.aweme.legoImp.task;

import X.C1259390ili;
import X.C445530HSi;
import X.C466210I9w;
import Y.ACallableS101S0200000_1;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.ILauncherService;
import com.ss.android.ugc.aweme.launcher.LauncherServiceImpl;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class RheaTraceUploadTask implements LegoTask {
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
    public final void run(Context context) {
        ILauncherService iLauncherServiceLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!StringsKt__StringsJVMKt.equals("ATrace", C1259390ili.LIZ, true) && !StringsKt__StringsJVMKt.equals("MTrace", C1259390ili.LIZ, true)) {
                return;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILauncherService.class, false);
            if (serviceFromMap != null) {
                iLauncherServiceLIZJ = (ILauncherService) serviceFromMap;
            } else {
                iLauncherServiceLIZJ = LauncherServiceImpl.LIZJ();
            }
            iLauncherServiceLIZJ.LIZIZ();
            if (Intrinsics.areEqual("disabled", "MTrace")) {
                File fileLIZ = LIZ(context, "MTrace");
                if (fileLIZ.exists() && NetworkUtils.isWifi(context) && ApmAgent.getServiceSwitch("upload_rhea_fake_trace_file")) {
                    Task.callInBackground(new ACallableS101S0200000_1(this, fileLIZ, 3));
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual("disabled", "ATrace")) {
                File fileLIZ2 = LIZ(context, "ATrace");
                if (fileLIZ2.exists() && NetworkUtils.isWifi(context) && ApmAgent.getServiceSwitch("upload_rhea_atrace_file")) {
                    Task.callInBackground(new ACallableS101S0200000_1(this, fileLIZ2, 4));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.rhe2", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static File LIZ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append("/rhea");
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(str, "ATrace")) {
            return new File(strRelease, "rhea_startup.trace");
        }
        return new File(strRelease, "rhea_startup.fake");
    }

    public static void LIZJ(final File file, String str) {
        C445530HSi c445530HSi = new C445530HSi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getUpdateVersionCode());
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C466210I9w.LIZJ());
        sb2.append("");
        String strRelease2 = StringBuilderCache.release(sb2);
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath());
        JSONObject jSONObject = new JSONObject();
        Map<String, String> queryParamsMap = ApmContext.getQueryParamsMap();
        Intrinsics.checkNotNullExpressionValue(queryParamsMap, "getQueryParamsMap(...)");
        for (Map.Entry<String, String> entry : queryParamsMap.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        c445530HSi.uploadFiles(strRelease2, "66812471934", strRelease, listListOf, "rhea_trace_upload", jSONObject, new IFileUploadCallback() { // from class: X.0I2V
            @Override // com.bytedance.services.apm.api.IFileUploadCallback
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.bytedance.services.apm.api.IFileUploadCallback
            public final void onSuccess() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        });
    }
}
