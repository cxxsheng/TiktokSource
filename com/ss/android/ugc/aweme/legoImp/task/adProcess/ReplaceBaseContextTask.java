package com.ss.android.ugc.aweme.legoImp.task.adProcess;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.sqlite.SQLiteDatabase;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lancet.ipc.FileDirLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class ReplaceBaseContextTask implements LegoTask {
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
        return LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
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
        Application application = ApplicationHolder.getApplication();
        String curProcessName = ToolUtils.getCurProcessName(application);
        if (!StringUtils.isEmpty(curProcessName)) {
            Intrinsics.checkNotNull(curProcessName);
            if (StringsKt__StringsJVMKt.endsWith$default(curProcessName, ":ad", false, 2, null)) {
                try {
                    Reflect reflectOn = Reflect.on(application);
                    Intrinsics.checkNotNullExpressionValue(reflectOn, "on(...)");
                    final Context baseContext = application.getBaseContext();
                    reflectOn.set("mBase", new ContextWrapper(baseContext) { // from class: X.0WIz
                        @Override // android.content.ContextWrapper, android.content.Context
                        public final File getCacheDir() {
                            String absolutePath;
                            if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
                                File cacheDir = super.getCacheDir();
                                FileDirLancet.cacheDir = cacheDir;
                                return cacheDir;
                            }
                            if (FileDirLancet.cacheDir != null && IPCOpt.optDir()) {
                                if (IPCOpt.needCheck()) {
                                    File cacheDir2 = super.getCacheDir();
                                    if (cacheDir2 != null) {
                                        absolutePath = cacheDir2.getAbsolutePath();
                                    } else {
                                        absolutePath = null;
                                    }
                                    IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.cacheDir.getAbsolutePath());
                                }
                                return FileDirLancet.cacheDir;
                            }
                            File cacheDir3 = super.getCacheDir();
                            FileDirLancet.cacheDir = cacheDir3;
                            return cacheDir3;
                        }

                        @Override // android.content.ContextWrapper, android.content.Context
                        public final File getDir(String str, int i) {
                            Logger.debug();
                            String curProcessName2 = ToolUtils.getCurProcessName(this);
                            if (!StringUtils.isEmpty(curProcessName2) && !StringUtils.isEmpty(str) && curProcessName2.endsWith(":ad")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ad_");
                                sb.append(str);
                                str = StringBuilderCache.release(sb);
                                Logger.debug();
                            }
                            return super.getDir(str, i);
                        }

                        @Override // android.content.ContextWrapper, android.content.Context
                        public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
                            Logger.debug();
                            String curProcessName2 = ToolUtils.getCurProcessName(this);
                            if (!StringUtils.isEmpty(curProcessName2) && !StringUtils.isEmpty(str) && curProcessName2.endsWith(":ad")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ad_");
                                sb.append(str);
                                str = StringBuilderCache.release(sb);
                                Logger.debug();
                            }
                            return super.openOrCreateDatabase(str, i, cursorFactory);
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.adp12.rep77", "repbascon5foapp2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                }
            }
        }
    }
}
