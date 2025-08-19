package com.bytedance.android.ug;

import X.C154B;
import X.InterfaceC2360801HMt;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes48.dex */
public class UGActivityLifecycle implements LifecycleAutoRegisterCallback {
    public final ArrayList<Application.ActivityLifecycleCallbacks> mActivityLifecycleCallbacks = new ArrayList<>();
    public volatile boolean mIsInit = false;

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public void onAppEnterBackGround(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public void onAppEnterForeground(Activity activity) {
    }

    private Object[] collectActivityLifecycleCallbacks() {
        Object[] array;
        synchronized (this.mActivityLifecycleCallbacks) {
            if (this.mActivityLifecycleCallbacks.size() > 0) {
                array = this.mActivityLifecycleCallbacks.toArray();
            } else {
                array = null;
            }
        }
        return array;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        Object objCreateFailure;
        new Object() { // from class: X.1HMu
        }.getClass();
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ug_activity_lifecycle_switch", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.UGActivityLifecycleSwitch", "isop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            ALog.i("UGActivityLifecycle", "isEnable, UGActivityLifecycleSwitch is not open");
            return false;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        boolean zIsMainProcess = ToolUtils.isMainProcess(applicationContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable, isMainProcess: ");
        sb.append(zIsMainProcess);
        sb.append(", processName: ");
        sb.append(ToolUtils.getCurProcessName(applicationContext));
        ALog.i("UGActivityLifecycle", StringBuilderCache.release(sb));
        return zIsMainProcess;
    }

    public void addCallback(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacks.add(activityLifecycleCallbacks);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(final Activity activity) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMp
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityDestroyed(activity);
            }
        }, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(final Activity activity) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMr
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityPaused(activity);
            }
        }, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMs
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityResumed(activity);
            }
        }, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMq
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityStarted(activity);
            }
        }, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(final Activity activity) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMo
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityStopped(activity);
            }
        }, activity);
    }

    public void removeCallback(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacks.remove(activityLifecycleCallbacks);
        }
    }

    private void ensureInit(Activity activity) {
        if (this.mIsInit) {
            return;
        }
        if (activity == null) {
            ALog.e("UGActivityLifecycle", "init failed, activity is null");
            return;
        }
        this.mIsInit = true;
        ALog.i("UGActivityLifecycle", "init");
        final Application application = activity.getApplication();
        LifecycleManager.getInstance().LJIIIIZZ(new C154B(application) { // from class: X.154T
            public final Application LIZ;

            @Override // X.C154B
            public final Application getApplication() {
                return this.LIZ;
            }

            @Override // X.C154B
            public final void LIZ(AnonymousClass1548 anonymousClass1548) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerCallbacks, callback: ");
                sb.append(AnonymousClass1548.class.getName());
                ALog.i("UGActivityLifecycle", StringBuilderCache.release(sb));
                this.LIZIZ.addCallback(anonymousClass1548);
            }

            {
                this.LIZ = application;
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, final Bundle bundle) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMm
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
            }
        }, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        notifyLifecycleStateChanged(new InterfaceC2360801HMt() { // from class: X.1HMn
            @Override // X.InterfaceC2360801HMt
            public final void LIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
            }
        }, activity);
    }

    private void notifyLifecycleStateChanged(InterfaceC2360801HMt interfaceC2360801HMt, Activity activity) {
        ensureInit(activity);
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                interfaceC2360801HMt.LIZ((Application.ActivityLifecycleCallbacks) obj);
            }
        }
    }
}
