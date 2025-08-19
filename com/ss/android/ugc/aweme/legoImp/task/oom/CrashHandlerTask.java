package com.ss.android.ugc.aweme.legoImp.task.oom;

import X.C693402gT;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.oom.CrashWriter;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CrashHandlerTask implements LegoTask {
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableJavaOOMAppLog");
        sb.append(C693402gT.LIZ());
        Log.e("sweep", StringBuilderCache.release(sb));
        ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.02ii
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType type, String msg, Thread thread) throws Throwable {
                String name;
                Intrinsics.checkNotNullParameter(type, "type");
                if (C693402gT.LIZ()) {
                    Throwable th = null;
                    if (msg != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(msg, "java.lang.OutOfMemoryError", false, 2, null) || StringsKt__StringsKt.contains((CharSequence) msg, (CharSequence) "Caused by: java.lang.OutOfMemoryError", true)) {
                            Lazy lazy = CrashWriter.LIZ;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            File fileLIZ = CrashWriter.LIZ();
                            if (fileLIZ.exists()) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(jCurrentTimeMillis);
                                sb2.append('_');
                                if (thread == null || (name = thread.getName()) == null) {
                                    name = "_main";
                                }
                                sb2.append(name);
                                sb2.append("_crash");
                                String string = sb2.toString();
                                JSONObject jSONObject = new JSONObject();
                                AppContextManager appContextManager = AppContextManager.INSTANCE;
                                jSONObject.put("update_version_code", appContextManager.getUpdateVersionCode());
                                jSONObject.put("version_code", appContextManager.getVersionCode());
                                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionName());
                                jSONObject.put("crash_msg", msg);
                                jSONObject.put("crash_timestamp", jCurrentTimeMillis);
                                jSONObject.put("launch_timestamp", C997103oM.LIZ.LJIIIIZZ);
                                jSONObject.put("build_timestamp", String.valueOf(((Number) CrashWriter.LIZ.getValue()).longValue()));
                                try {
                                    FileWriter fileWriter = new FileWriter(new File(fileLIZ, string));
                                    try {
                                        fileWriter.write(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        CloseableKt.closeFinally(fileWriter, null);
                                    } catch (Throwable th2) {
                                        try {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.oo.cra4", "wrjaoomcra", "java/lang/Throwable", ProfileManager.VERSION);
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                th = th2;
                                                CloseableKt.closeFinally(fileWriter, th);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.oo.cra4", "wrjaoomcra", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (C693402gT.LIZ()) {
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
        }
    }
}
