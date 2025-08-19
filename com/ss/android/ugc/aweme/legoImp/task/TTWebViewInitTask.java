package com.ss.android.ugc.aweme.legoImp.task;

import X.C1281250jKy;
import X.C21699719pQ;
import X.C21704019q7;
import X.C21705319qK;
import X.C21708919qu;
import X.C385001Uv;
import X.C459400Ht9;
import X.C464000I1j;
import X.C709802j7;
import X.C997103oM;
import X.RunnableC638230Otu;
import Y.AConsumerS114S0100000_27;
import Y.AObjectS120S0000000_27;
import Y.AObjectS318S0100000_27;
import Y.ARunnableS363S0100000_27;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.TTWebDataCenter;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.experiment.BrowserAsyncInitExp;
import com.ss.android.ugc.aweme.experiment.WebViewLoadSoAB;
import com.ss.android.ugc.aweme.experiment.WebViewProcessOptShuntExp;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager;
import com.ss.android.ugc.aweme.ttwebview.TTWebViewTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TTWebViewInitTask {
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);
    public static volatile TTWebViewInitTask LJI;
    public final RunnableC638230Otu LIZ = new RunnableC638230Otu();
    public final RunnableC638230Otu LIZIZ = new RunnableC638230Otu();
    public final RunnableC638230Otu LIZJ = new RunnableC638230Otu();
    public boolean LIZLLL = false;
    public Application LJ;

    public class PreInitTask implements LegoTask {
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

        public PreInitTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            TTWebViewInitTask.LJFF.set(true);
            if (TTWebViewInitTask.this.LIZJ.LIZ()) {
                TTWebViewInitTask tTWebViewInitTask = TTWebViewInitTask.this;
                tTWebViewInitTask.getClass();
                if (!C464000I1j.LIZIZ()) {
                    ThreadPoolHelper.getSerialExecutor().execute(new ARunnableS363S0100000_27(tTWebViewInitTask, 55));
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class TTWebViewLegoTask implements LegoTask {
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
            return WorkType.BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            throw null;
        }
    }

    public final void LIZ() {
        if (this.LIZJ.LIZ() && LJFF.get() && !C464000I1j.LIZIZ()) {
            ThreadPoolHelper.getSerialExecutor().execute(new ARunnableS363S0100000_27(this, 55));
        }
        if (this.LIZLLL || TTWebSdk.isActiveDownload() || TTWebSdk.allowDownloadOnTheStage()) {
            AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 10));
        }
    }

    public final void LIZLLL() {
        if (this.LIZ.LIZ()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS363S0100000_27(this, 66));
        }
        if (this.LIZIZ.LIZ()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS363S0100000_27(this, 64));
        }
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [X.19q5] */
    public final void LIZIZ(Context context) {
        int i;
        Observable<Boolean> appEnterBackgroundOb;
        C21704019q7.LIZLLL("TTWebView init start");
        if (TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "_local_test_ttwebview_test_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Interface] setDebug :");
            sb.append(true);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            C21699719pQ.LIZ = true;
        }
        C997103oM.LIZ.LIZLLL("method_init_ttwebview", false);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new PreInitTask());
        taskTransaction.commit();
        TTWebSdk.setHostAbi(String.valueOf(C459400Ht9.LJ()));
        TTWebSdk.enableLoadSoAfterSdkInit(true);
        TTWebSdk.enableFetchLynxSettings(true);
        TTWebSdk.setMiniAppLastLaunchTime(MiniAppLaunchSpUtil.getLastLaunchTime(context));
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i2 <= 34) {
            int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "ttwebview_class_load_opt_ab", "com/ss/android/ugc/aweme/experiment/TTWebViewClassLoadOptAB", "default");
            if ((iLIZJ & 1) > 0) {
                i = 1;
            } else {
                i = 0;
            }
            if ((iLIZJ & 2) > 0) {
                i |= 2;
            }
        } else {
            i = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[interface] setClassOptSwitch optSwitch:");
        sb2.append(i);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
        TTWebContext.LJJJJ = i;
        try {
            if (((Number) TTWebViewSettingsConfig.LIZJ.getValue()).intValue() == 0) {
                TTWebSdk.setSettingsRequestActive(false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ttw10", "in", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ?? r9 = new C21705319qK() { // from class: X.19q5
            @Override // X.C21705319qK
            public final void LIZ() {
            }

            @Override // X.C21705319qK
            public final void LIZLLL() {
            }

            @Override // X.C21705319qK
            public final void LJ() {
            }

            @Override // X.C21705319qK
            public final void LIZIZ() {
                try {
                    HashMap map = new HashMap();
                    map.putAll(TTWebDataCenter.LIZ());
                    Npth.addTags(map);
                    C21702919pw.LIZ();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.TTWebViewInitTask$2", "ofin2", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.C21705319qK
            public final void LIZJ() {
                TTWebSdk.SafeBrowsingStyle safeBrowsingStyle;
                if (TiktokSkinHelper.isNightMode()) {
                    safeBrowsingStyle = TTWebSdk.SafeBrowsingStyle.SAFE_BROWSING_DOUYIN_DARK;
                } else {
                    safeBrowsingStyle = TTWebSdk.SafeBrowsingStyle.SAFE_BROWSING_DOUYIN_LIGHT;
                }
                TTWebSdk.setSccSafeBrowsingStyle(safeBrowsingStyle, false);
                TTWebSdk.enableFeature("scc_safebrowsing_enable", true);
                C1220930hlg.LJI = true;
            }
        };
        if (C709802j7.LIZIZ() && !((Boolean) WebViewLoadSoAB.LIZ.getValue()).booleanValue()) {
            TTWebSdk.disableHookDirectly();
        }
        AtomicInteger atomicInteger = BrowserAsyncInitManager.LIZ;
        Lazy lazy = BrowserAsyncInitExp.LIZ;
        if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
            BrowserAsyncInitManager.LIZ.compareAndSet(0, 1);
        }
        if ((((Number) lazy.getValue()).intValue() & 2) == 2) {
            BrowserAsyncInitManager.LIZJ = true;
        }
        BrowserAsyncInitManager.LIZLLL = new AObjectS120S0000000_27(8);
        new TTWebViewTask(context, r9).run();
        if (C709802j7.LIZIZ() && Build.VERSION.SDK_INT >= 24) {
            if (C997103oM.LIZ.LJJIFFI - Process.getStartUptimeMillis() >= 1500) {
                int i3 = Dex2oatUtils.LIZ;
                if (!Dex2oatUtils.LJII(this.LJ)) {
                    Lazy lazy2 = WebViewProcessOptShuntExp.LIZ;
                    if (C709802j7.LIZIZ()) {
                        Keva.getRepo("web_view_process_shunt").storeString("vid", (String) WebViewProcessOptShuntExp.LIZ.getValue());
                    }
                    if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("tt_web_view_process_opt", "com/ss/android/ugc/aweme/experiment/WebViewProcessOpt", "default", false)) {
                        TTWebSdk.setRenderProcessStatus(false);
                    }
                }
            }
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ttwebview_init_time", jUptimeMillis2 - jUptimeMillis);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ttw10", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorCommonLog("service_monitor", "ttwebview_init_time", jSONObject);
        C997103oM.LIZ.LJI("method_init_ttwebview", false);
        TTWebSdk.setDownloadHandler(new C21708919qu(this));
        TTWebSdk.setAppHandler(new C1281250jKy(this));
        if ((((AppBackgroundSwitchAB.LIZIZ() / 100) / 10) & 2) == 2) {
            appEnterBackgroundOb = AppBackgroundSwitchAB.LIZ();
        } else {
            appEnterBackgroundOb = AppMonitor.INSTANCE.getAppEnterBackgroundOb();
        }
        appEnterBackgroundOb.subscribe(new AConsumerS114S0100000_27(this, 58));
    }

    public final boolean LIZJ(String str, String str2) {
        File file = new File(str2);
        final ConditionVariable conditionVariable = new ConditionVariable();
        final boolean[] zArr = {false};
        DownloadTask downloadTaskWith = BaseDownloader.with(this.LJ);
        downloadTaskWith.url(str);
        downloadTaskWith.name(file.getName());
        downloadTaskWith.savePath(file.getParent());
        downloadTaskWith.monitorScene("ttwebview_resource_1");
        downloadTaskWith.force(false);
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1FlP
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                super.onCanceled(downloadInfo);
                conditionVariable.open();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                zArr[0] = true;
                conditionVariable.open();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                TTWebSdk.onDownloadProgress(downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
                super.onProgress(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                TTWebSdk.onDownloadProgress(downloadInfo.getTotalBytes(), downloadInfo.getTotalBytes());
                zArr[0] = true;
                conditionVariable.open();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                conditionVariable.open();
            }
        });
        downloadTaskWith.download();
        conditionVariable.block(120000L);
        return zArr[0];
    }
}
