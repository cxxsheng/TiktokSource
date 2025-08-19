package com.ss.android.ugc.aweme.legoImp.task;

import X.C459400Ht9;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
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

/* loaded from: classes3.dex */
public class WebViewGpuCacheCompatTask implements LegoTask {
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
        return DouyinLauncherFlavorService.LJJ().LJIJJLI();
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null) {
                    LIZ(file2);
                }
            }
        }
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete isSuccessDelete: ");
        sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        sb.append(" fileName: ");
        sb.append(file);
        TextUtils.isEmpty(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        File file;
        File file2;
        int i = Build.VERSION.SDK_INT;
        try {
            String strLIZLLL = C459400Ht9.LIZLLL();
            if (TextUtils.isEmpty(strLIZLLL)) {
                TextUtils.isEmpty("abi isEmpty");
                return;
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "abi_webview_mark", 0);
            String string = sharedPreferences.getString("last_host_abi", "");
            if (strLIZLLL.equals(string)) {
                TextUtils.isEmpty("host abi not changed, abi is ".concat(strLIZLLL));
                return;
            }
            if (TextUtils.isEmpty(string) && !strLIZLLL.contains("64")) {
                sharedPreferences.edit().putString("last_host_abi", strLIZLLL).apply();
                return;
            }
            KevaSpAopHook.getSharedPreferences(context, "WebViewChromiumPrefs", 0).edit().clear().apply();
            if (i < 24) {
                StringBuilder sb = new StringBuilder();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
                String str = File.separator;
                sb.append(str);
                sb.append("app_webview");
                sb.append(str);
                sb.append("GPUCache");
                file = new File(sb.toString());
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getDataDir());
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append("app_webview");
                sb2.append(str2);
                sb2.append("GPUCache");
                file = new File(sb2.toString());
            }
            LIZ(file);
            if (i < 24) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
                String str3 = File.separator;
                sb3.append(str3);
                sb3.append("webview_bytedance");
                sb3.append(str3);
                sb3.append("data");
                sb3.append(str3);
                sb3.append("GPUCache");
                file2 = new File(sb3.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(context.getDataDir());
                String str4 = File.separator;
                sb4.append(str4);
                sb4.append("files");
                sb4.append(str4);
                sb4.append("webview_bytedance");
                sb4.append(str4);
                sb4.append("data");
                sb4.append(str4);
                sb4.append("GPUCache");
                file2 = new File(sb4.toString());
            }
            LIZ(file2);
            sharedPreferences.edit().putString("last_host_abi", strLIZLLL).apply();
            TextUtils.isEmpty("delete gpucache success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.web22", "delgpcafowev", "java/lang/Exception", ProfileManager.VERSION);
            TextUtils.isEmpty(e.getMessage());
        }
    }
}
