package com.ss.android.ugc.aweme.legoImp.service;

import X.C1271970j60;
import X.C1272000j63;
import X.C1274630jAI;
import X.C468000IGt;
import X.C777100UTp;
import X.FileObserverC1271990j62;
import Y.ARunnableS160S0200000_27;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.FileObserver;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AOTForceEnableExperiment;
import com.ss.android.ugc.aweme.experiment.AOTLowMemoryExperiment;
import com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.AdaptiveDisableDex2oatExp;
import com.ss.android.ugc.aweme.experiment.Dex2oatLogExperiment;
import com.ss.android.ugc.aweme.experiment.WriteToDexImageExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.dex2oat.AdaptiveDowngradeService;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.AOTTriggleConditionAB;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.AdaptiveDowngradeAB;
import com.ss.android.ugc.aweme.legoImp.service.AOTOptimizeService;
import com.ss.android.ugc.aweme.legoImp.service.IPerfOptimizeDepend;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class AOTOptimizeService implements LegoTask {
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static boolean c = false;
    public FileObserverC1271990j62 a;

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
        return WorkType.BOOT_FINISH;
    }

    public static boolean LIZLLL() throws JSONException {
        boolean zBooleanValue;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext == null || Build.VERSION.SDK_INT < 24) {
            return false;
        }
        Lazy lazy = AdaptiveDowngradeService.LIZ;
        Boolean boolLIZ = ((C777100UTp) AdaptiveDowngradeAB.LIZIZ.getValue()).LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            AdaptiveDowngradeService.LIZIZ().clear();
        } else {
            long j = AdaptiveDowngradeService.LIZIZ().getLong("remaining_gap", 0L);
            String strLIZ = C468000IGt.LIZIZ(applicationContext).LIZ("release_build", "default_version");
            if (!TextUtils.equals(strLIZ, AdaptiveDowngradeService.LIZIZ().getString("last_update_version", "default_version"))) {
                if (j != 0) {
                    AdaptiveDowngradeService.LIZIZ().storeLong("remaining_gap", j - 1);
                    AdaptiveDowngradeService.LIZIZ().storeString("last_update_version", strLIZ);
                }
            }
            return false;
        }
        if (Dex2oatUtils.LIZIZ || Dex2oatUtils.LJIIIZ(applicationContext, "key_task_aot_") || Dex2oatUtils.LJIIIZ(applicationContext, "key_task_retry1_")) {
            return false;
        }
        if (((Boolean) AOTForceEnableExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (IPerfOptimizeDepend.CC.get().isTeenModeON() || IPerfOptimizeDepend.CC.get().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        return true;
    }

    public final void LIZJ(Context context) {
        c = true;
        int intValue = ABManager.getInstance().getIntValue(true, "update_aot_delay_exp", 31744, 90000);
        if (intValue != 0) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new ARunnableS160S0200000_27(this, context, 14), intValue, TimeUnit.MILLISECONDS);
        } else {
            LIZ(context);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0j62] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        if (!C1271970j60.LIZJ(context) && LIZLLL()) {
            if (((Number) AOTTriggleConditionAB.LIZ.getValue()).intValue() == 1) {
                LIZJ(context);
                return;
            }
            if (this.a == null) {
                final String strLJ = Dex2oatUtils.LJ(context);
                this.a = new FileObserver(context, strLJ) { // from class: X.0j62
                    public final Context LIZ;

                    @Override // android.os.FileObserver
                    public void onEvent(int i, String str) {
                        FileObserverC1271990j62 fileObserverC1271990j62;
                        if (i == 2) {
                            int i2 = Dex2oatUtils.LIZ;
                            if (Dex2oatUtils.LIZIZ || (fileObserverC1271990j62 = this.LIZIZ.a) == null) {
                                return;
                            }
                            fileObserverC1271990j62.stopWatching();
                            AOTOptimizeService aOTOptimizeService = this.LIZIZ;
                            aOTOptimizeService.a = null;
                            aOTOptimizeService.LIZJ(this.LIZ);
                        }
                    }

                    {
                        super(strLJ);
                        this.LIZ = context;
                    }
                };
            }
            startWatching();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r6) {
        /*
            int r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZ
            r4 = 1
            boolean r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZIZ(r4)
            if (r0 == 0) goto L74
            int r0 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZLLL
            java.lang.String r5 = ""
            r2 = 2
            if (r0 == 0) goto L49
            if (r0 != r4) goto L74
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            if (r0 == 0) goto L20
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            java.lang.String r5 = r0.LIZLLL()
        L20:
            com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZLLL = r2
        L22:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L48
            long r2 = java.lang.System.currentTimeMillis()
            int r1 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZJ(r5)
            boolean r0 = com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment.LIZIZ()
            if (r0 == 0) goto L3a
            int r1 = com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZLLL(r1, r6)
        L3a:
            com.ss.android.ugc.aweme.legoImp.dex2oat.AdaptiveDowngradeService.LIZJ(r1, r6)
            com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder.LIZ(r1)
            X.C1274630jAI.LIZ(r1, r2, r5)
            if (r1 != r4) goto L48
            LJ(r6)
        L48:
            return
        L49:
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            if (r0 == 0) goto L70
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            java.lang.String r1 = r0.LIZJ()
        L57:
            com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZLLL = r4
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L72
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            if (r0 == 0) goto L6d
            X.0j61 r0 = com.ss.android.ugc.aweme.experiment.AOTRetryExperiment.LIZ()
            java.lang.String r5 = r0.LIZLLL()
        L6d:
            com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils.LIZLLL = r2
            goto L22
        L70:
            r1 = r5
            goto L57
        L72:
            r5 = r1
            goto L22
        L74:
            r5 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.service.AOTOptimizeService.LJ(android.content.Context):void");
    }

    public static void LIZ(final Context context) {
        ActivityManager.MemoryInfo memoryInfoLIZ;
        boolean z;
        if (!b.compareAndSet(false, true)) {
            return;
        }
        try {
            if (((Boolean) WriteToDexImageExperiment.LIZIZ.getValue()).booleanValue()) {
                IPerfOptimizeDepend.CC.get().LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.se.ao", "wrdexim", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Lazy lazy = AOTLowMemoryExperiment.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            memoryInfoLIZ = AOTLowMemoryExperiment.LIZ(context);
        } else {
            memoryInfoLIZ = null;
        }
        if (((Number) lazy.getValue()).longValue() > 0 && context != null && (memoryInfoLIZ != null || (memoryInfoLIZ = AOTLowMemoryExperiment.LIZ(context)) != null)) {
            long j = memoryInfoLIZ.availMem;
            if (1 <= j && j < ((Number) lazy.getValue()).longValue()) {
                return;
            }
        }
        File file = C1272000j63.LIZ;
        int intValue = ABManager.getInstance().getIntValue(true, "aot_low_storage_downgrade_option", 31744, 0);
        C1272000j63.LIZIZ = intValue;
        if (intValue > 0) {
            long usableSpace = C1272000j63.LIZ.getUsableSpace() / Config.DEFAULT_MAX_FILE_LENGTH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storage downgrade: ");
            if (usableSpace < C1272000j63.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", usableSpace:");
            sb.append(usableSpace);
            sb.append("MB, threshold:");
            sb.append(C1272000j63.LIZIZ);
            sb.append("MB");
            StringBuilderCache.release(sb);
            if (usableSpace < C1272000j63.LIZIZ) {
                return;
            }
        }
        try {
            Dex2oatUtils.LJIIJJI(context, "key_task_aot_");
            String stringValue = ABManager.getInstance().getStringValue(true, "aot_command_ab", 31744, "");
            if (!TextUtils.isEmpty(stringValue) && !AdaptiveDisableDex2oatExp.LIZJ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(stringValue);
                sb2.append(context.getPackageName());
                String strRelease = StringBuilderCache.release(sb2);
                int iLIZJ = Dex2oatUtils.LIZJ(strRelease);
                if (AOTRetryOptimizeExperiment.LIZIZ()) {
                    iLIZJ = Dex2oatUtils.LIZLLL(iLIZJ, context);
                }
                AdaptiveDowngradeService.LIZJ(iLIZJ, context);
                Dex2oatRecorder.LIZ(iLIZJ);
                C1274630jAI.LIZ(iLIZJ, jCurrentTimeMillis, strRelease);
                if (iLIZJ == 1) {
                    if (((Number) Dex2oatLogExperiment.LIZ.getValue()).intValue() == 1) {
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0HHp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String absolutePath;
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(absolutePath);
                                    sb3.append("/dex2oat/failure_logcat.log");
                                    File file2 = new File(StringBuilderCache.release(sb3));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("logcat -b all -v threadtime -d *.:V -f ");
                                    sb4.append(file2);
                                    String strRelease2 = StringBuilderCache.release(sb4);
                                    if (file2.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    } else if (!new File(file2.getParent()).exists()) {
                                        new File(file2.getParent()).mkdirs();
                                    }
                                    Dex2oatUtils.LIZJ(strRelease2);
                                    Ensure.ensureNotReachHere(new Throwable(), "dex2oat_failure");
                                }
                            }
                        });
                    }
                    LJ(context);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
