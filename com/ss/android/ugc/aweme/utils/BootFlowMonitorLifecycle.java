package com.ss.android.ugc.aweme.utils;

import X.AbstractC1255970igC;
import X.C627202Pz;
import X.C997103oM;
import Y.AConsumerS185S0000000_27;
import Y.ARunnableS157S0200000_20;
import Y.ARunnableS160S0200000_27;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.appcontext.LifecycleCallbackProxy;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IBootFlowMonitorConfigService;
import com.ss.android.ugc.aweme.autoregister.runtime.AutoRegisterStatus;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class BootFlowMonitorLifecycle implements LifecycleAutoRegisterCallback {
    public int mBootSource;
    public AbstractC1255970igC mCallBack;
    public boolean mIsManualReportColdBoot;
    public final Handler mMainHandler;
    public long mOnCreateTime;
    public long mOnResumeTime;
    public static final Map<String, Object> extendMap = new ConcurrentHashMap();
    public static boolean sFirstEnter = true;
    public static boolean sBackground = false;
    public static boolean sMonitored = false;
    public static boolean sNeedReport = false;
    public static boolean sNeedUpdateBootType = false;
    public static String sCurrentActvity = "";
    public static BootFlowMonitorLifecycle sInstance = null;
    public static final Keva sBootTimeKv = Keva.getRepo("kv_boot_monitor_time");
    public String mLauncherPackageName = "";
    public int mBootType = 1;
    public String mSourceInfo = "";

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    private long getLastColdBootTime() {
        Keva keva = sBootTimeKv;
        if (keva == null) {
            return 0L;
        }
        return keva.getLong("last_cold_start_time_key", 0L);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return ToolUtils.isMainProcess(ApplicationHolder.getApplication());
    }

    public BootFlowMonitorLifecycle() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BootFlowMonitorLifecycle_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.mIsManualReportColdBoot = false;
    }

    public static void monitorLifecycle() {
        if (!sMonitored) {
            sMonitored = true;
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS185S0000000_27(7));
        }
    }

    private void resetData() {
        this.mBootType = 1;
        this.mOnCreateTime = 0L;
        this.mOnResumeTime = 0L;
        extendMap.clear();
        this.mBootSource = 0;
        this.mSourceInfo = "";
    }

    private String getLauncherPackageName() {
        ActivityInfo activityInfo;
        if (!TextUtils.isEmpty(this.mLauncherPackageName)) {
            return this.mLauncherPackageName;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveInfoResolveActivity = ApplicationHolder.getApplication().getPackageManager().resolveActivity(intent, 0);
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            this.mLauncherPackageName = activityInfo.packageName;
        }
        return this.mLauncherPackageName;
    }

    public static BootFlowMonitorLifecycle inst() {
        if (sInstance == null) {
            synchronized (BootFlowMonitorLifecycle.class) {
                if (sInstance == null) {
                    if (AutoRegisterStatus.INSTANCE.isLifecycleReady()) {
                        sInstance = (BootFlowMonitorLifecycle) LifecycleCallbackProxy.getCallBack(BootFlowMonitorLifecycle.class.getName());
                    } else {
                        sInstance = new BootFlowMonitorLifecycle();
                    }
                }
            }
        }
        return sInstance;
    }

    public AbstractC1255970igC getCallBack() {
        IBootFlowMonitorConfigService iBootFlowMonitorConfigServiceLIZ;
        if (this.mCallBack == null) {
            synchronized (this) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBootFlowMonitorConfigService.class, false);
                if (serviceFromMap != null) {
                    iBootFlowMonitorConfigServiceLIZ = (IBootFlowMonitorConfigService) serviceFromMap;
                } else {
                    iBootFlowMonitorConfigServiceLIZ = RegisterLifecycleTask.BootFlowMonitorConfigService.LIZ();
                }
                this.mCallBack = iBootFlowMonitorConfigServiceLIZ.getCallBack();
            }
        }
        return this.mCallBack;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        monitorLifecycle();
    }

    public void setIsManualReportColdBoot(boolean z) {
        this.mIsManualReportColdBoot = z;
    }

    private void addListenerAndReport(Activity activity) {
        this.mMainHandler.post(new ARunnableS160S0200000_27(this, activity, 19));
    }

    public void report(String str) {
        if (this.mIsManualReportColdBoot && this.mBootType == 1) {
            return;
        }
        reportInternal(str);
    }

    public void reportColdBootManually(String str) {
        if (this.mIsManualReportColdBoot && this.mBootType == 1) {
            reportInternal(str);
        }
    }

    public static int getBootType(boolean z) {
        if (z) {
            if (sFirstEnter) {
                return 5;
            }
            return 4;
        }
        if (sFirstEnter) {
            return 1;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addListenerAndReport$1(final Activity activity) {
        final ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0igM
            public boolean a;

            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                if (this.a) {
                    return;
                }
                this.a = true;
                if (BootFlowMonitorLifecycle.sNeedReport) {
                    if (this.d.getCallBack() != null) {
                        this.d.getCallBack().LIZJ(activity, this.d.mBootType, BootFlowMonitorLifecycle.extendMap);
                    }
                    this.d.report(activity.getClass().getSimpleName());
                    BootFlowMonitorLifecycle.sNeedReport = false;
                }
                this.d.mMainHandler.post(new ARunnableS157S0200000_20(viewTreeObserver, this, 6));
            }
        });
    }

    public static /* synthetic */ void lambda$monitorLifecycle$0(Boolean bool) {
        if (bool.booleanValue()) {
            sBackground = true;
            Keva keva = sBootTimeKv;
            keva.storeLong("last_exit_time_key", System.currentTimeMillis());
            keva.storeString("last_exit_page_key", sCurrentActvity);
        }
    }

    private int getReferrerBootSource(String str) {
        if (TextUtils.isEmpty(str)) {
            return 6;
        }
        if (str.equals(ApplicationHolder.getApplication().getPackageName())) {
            return 4;
        }
        if (str.equals(getLauncherPackageName())) {
            return 1;
        }
        return 3;
    }

    private void reportInternal(final String str) {
        final int i = this.mBootType;
        final long j = this.mOnCreateTime;
        final long j2 = this.mOnResumeTime;
        final int i2 = this.mBootSource;
        final String str2 = this.mSourceInfo;
        final HashMap map = new HashMap(extendMap);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task.callInBackground(new Callable() { // from class: X.0igN
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$reportInternal$2(i, str, map, j, j2, jCurrentTimeMillis, i2, str2);
            }
        });
        resetData();
    }

    private int getBootSource(Activity activity) {
        Object obj;
        Field fieldLIZ;
        Intent intent = activity.getIntent();
        if (intent != null) {
            if (intent.getBooleanExtra("from_notification", false)) {
                return 2;
            }
            if (!TextUtils.isEmpty(intent.getStringExtra("enter_from_widget"))) {
                this.mSourceInfo = intent.getStringExtra("enter_from_widget");
                return 5;
            }
            if (!TextUtils.isEmpty(intent.getStringExtra("enter_from_background_play"))) {
                this.mSourceInfo = intent.getStringExtra("enter_from_background_play");
                return 7;
            }
        }
        try {
            fieldLIZ = C627202Pz.LIZ(activity.getClass());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ref9", "gins1fierec21", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (fieldLIZ != null) {
            fieldLIZ.setAccessible(true);
            obj = fieldLIZ.get(activity);
        } else {
            obj = null;
        }
        this.mSourceInfo = (String) obj;
        return 6;
    }

    private void getLastExitInfo(JSONObject jSONObject) {
        try {
            for (ApplicationExitInfo applicationExitInfo : ((ActivityManager) ApplicationHolder.getApplication().getSystemService("activity")).getHistoricalProcessExitReasons(ApplicationHolder.getApplication().getPackageName(), 0, 30)) {
                if (ApplicationHolder.getApplication().getPackageName().equals(applicationExitInfo.getProcessName())) {
                    jSONObject.put("last_exit_reason", applicationExitInfo.getReason());
                    jSONObject.put("last_death_interval", C997103oM.LIZ.LJIIIIZZ - applicationExitInfo.getTimestamp());
                    jSONObject.put("last_exit_importance", applicationExitInfo.getImportance());
                    jSONObject.put("last_exit_status", applicationExitInfo.getStatus());
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.boo7", "glasexii", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (sBackground) {
            this.mOnResumeTime = System.currentTimeMillis();
            this.mBootType = 3;
            this.mBootSource = getBootSource(activity);
            sBackground = false;
            sNeedReport = true;
            sNeedUpdateBootType = true;
        }
        if (sNeedReport && (getCallBack() == null || !getCallBack().LIZ(activity))) {
            addListenerAndReport(activity);
        }
        if (sNeedUpdateBootType && getCallBack() != null) {
            getCallBack().LIZIZ(this.mBootType);
            sNeedUpdateBootType = false;
        }
        sCurrentActvity = activity.getClass().getSimpleName();
    }

    public static void attribute(String str, Object obj) {
        extendMap.put(str, obj);
    }

    public void start(Application application, AbstractC1255970igC abstractC1255970igC) {
        application.registerActivityLifecycleCallbacks(this);
        this.mCallBack = abstractC1255970igC;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        boolean z;
        if (sFirstEnter || sBackground) {
            this.mOnCreateTime = System.currentTimeMillis();
            if (bundle != null) {
                z = true;
            } else {
                z = false;
            }
            this.mBootType = getBootType(z);
            this.mBootSource = getBootSource(activity);
            sBackground = false;
            sFirstEnter = false;
            sNeedReport = true;
            sNeedUpdateBootType = true;
        }
    }

    private long getBootStartTime(int i, long j, long j2) {
        if (i != 5 && i != 1) {
            if (i != 4 && i != 2) {
                if (i == 3) {
                    return j2;
                }
                return 0L;
            }
            return j;
        }
        return C997103oM.LIZ.LJIIIIZZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lambda$reportInternal$2(int r22, java.lang.String r23, java.util.Map r24, long r25, long r27, long r29, int r31, java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle.lambda$reportInternal$2(int, java.lang.String, java.util.Map, long, long, long, int, java.lang.String):java.lang.Object");
    }
}
