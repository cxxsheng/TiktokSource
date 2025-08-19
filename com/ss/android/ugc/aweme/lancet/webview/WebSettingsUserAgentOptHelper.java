package com.ss.android.ugc.aweme.lancet.webview;

import android.app.Application;
import android.content.Context;
import android.webkit.WebSettings;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WebSettingsUserAgentOptHelper {
    public static final WebSettingsUserAgentOptHelper INSTANCE;
    public static final AtomicBoolean fetchDefaultUserAgentDirect;
    public static final Lazy repo$delegate;
    public static String sDefaultUserAgent;

    @JvmStatic
    public static final boolean fetchDefaultUserAgentDirect() {
        return fetchDefaultUserAgentDirect.get();
    }

    public final Keva getRepo() {
        return (Keva) repo$delegate.getValue();
    }

    private final void registerUserAgentUpdater() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.lancet.webview.WebSettingsUserAgentOptHelper.registerUserAgentUpdater.1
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
            public WorkType type() {
                return WorkType.APP_BACKGROUND;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public void run(Context context) {
                WebSettingsUserAgentOptHelper webSettingsUserAgentOptHelper = WebSettingsUserAgentOptHelper.INSTANCE;
                if (webSettingsUserAgentOptHelper.shouldUpdate("default_ua_last_update")) {
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    String defaultUserAgent = WebSettingsUserAgentOptHelper.getDefaultUserAgent(application, true);
                    if (defaultUserAgent != null && defaultUserAgent.length() != 0) {
                        Intrinsics.checkNotNull(defaultUserAgent);
                        webSettingsUserAgentOptHelper.updateDefaultUserAgent(defaultUserAgent);
                    }
                }
            }
        });
        transaction.commit();
    }

    static {
        WebSettingsUserAgentOptHelper webSettingsUserAgentOptHelper = new WebSettingsUserAgentOptHelper();
        INSTANCE = webSettingsUserAgentOptHelper;
        repo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(971));
        fetchDefaultUserAgentDirect = new AtomicBoolean(false);
        webSettingsUserAgentOptHelper.registerUserAgentUpdater();
    }

    private final void setFetchDefaultUserAgentDirect(boolean z) {
        fetchDefaultUserAgentDirect.set(z);
    }

    public final void updateDefaultUserAgent(final String str) {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.lancet.webview.WebSettingsUserAgentOptHelper.updateDefaultUserAgent.1
            @Override // java.util.concurrent.Callable
            public final Keva call() {
                Keva repo = WebSettingsUserAgentOptHelper.INSTANCE.getRepo();
                if (repo != null) {
                    repo.storeString("default_ua", str);
                    repo.storeLong("default_ua_last_update", System.currentTimeMillis());
                    return repo;
                }
                return null;
            }
        });
    }

    public final boolean shouldUpdate(String str) {
        Keva repo = getRepo();
        if (repo != null) {
            return WebUserAgentUpdateThreshold.shouldUpdate(repo.getLong(str, 0L));
        }
        return false;
    }

    @JvmStatic
    public static final String getDefaultUserAgent(Context context, boolean z) {
        Object objCreateFailure;
        String string;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Intrinsics.checkNotNullParameter(context, "context");
        WebSettingsUserAgentOptHelper webSettingsUserAgentOptHelper = INSTANCE;
        webSettingsUserAgentOptHelper.setFetchDefaultUserAgentDirect(z);
        Object obj = "";
        if (z) {
            try {
                objCreateFailure = WebSettings.getDefaultUserAgent(context);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.we.web25", "gdefusag", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
        if (StringUtilsKt.isNonNullOrEmpty(sDefaultUserAgent)) {
            String str = sDefaultUserAgent;
            Intrinsics.checkNotNull(str);
            return str;
        }
        Keva repo = webSettingsUserAgentOptHelper.getRepo();
        Object obj2 = null;
        if (repo != null) {
            string = repo.getString("default_ua", null);
        } else {
            string = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(string)) {
            sDefaultUserAgent = string;
            Intrinsics.checkNotNull(string);
            return string;
        }
        boolean z2 = true;
        webSettingsUserAgentOptHelper.setFetchDefaultUserAgentDirect(true);
        if (TTWebSdk.isWebSdkInit()) {
            try {
                objCreateFailure2 = TTWebSdk.getDefaultUserAgentWithoutLoadWebView();
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.we.web25", "gdefusag", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            String str2 = (String) objCreateFailure2;
            if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                sDefaultUserAgent = str2;
                WebSettingsUserAgentOptHelper webSettingsUserAgentOptHelper2 = INSTANCE;
                Intrinsics.checkNotNull(str2);
                webSettingsUserAgentOptHelper2.updateDefaultUserAgent(str2);
            }
        }
        String str3 = sDefaultUserAgent;
        if (str3 != null && str3.length() != 0) {
            z2 = false;
        }
        if (z2) {
            try {
                objCreateFailure3 = WebSettings.getDefaultUserAgent(context);
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.la.we.web25", "gdefusag", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                obj2 = objCreateFailure3;
            }
            String str4 = (String) obj2;
            if (StringUtilsKt.isNonNullOrEmpty(str4)) {
                sDefaultUserAgent = str4;
                WebSettingsUserAgentOptHelper webSettingsUserAgentOptHelper3 = INSTANCE;
                Intrinsics.checkNotNull(str4);
                webSettingsUserAgentOptHelper3.updateDefaultUserAgent(str4);
            }
        }
        INSTANCE.setFetchDefaultUserAgentDirect(false);
        if (StringUtilsKt.isNonNullOrEmpty(sDefaultUserAgent)) {
            String str5 = sDefaultUserAgent;
            Intrinsics.checkNotNull(str5);
            return str5;
        }
        String property = System.getProperty("http.agent");
        if (property == null) {
            return "";
        }
        return property;
    }
}
