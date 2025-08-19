package com.ss.android.ugc.aweme.app;

import X.ActivityC714350RtO;
import X.C1277140jEL;
import X.C1277150jEM;
import X.C20786416Fn;
import X.C454070HkY;
import X.InterfaceC1277130jEK;
import X.InterfaceC1277160jEN;
import Y.ACallableS414S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.commercialize.utils.RocketActivityProxy;
import com.ss.android.ugc.aweme.commercialize.utils.RocketActivityProxy$onActivityStart$1;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.LowDeviceBootOptMainActivityConfigV1;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ActivityMonitor {
    public static int LIZ;
    public static InterfaceC1277160jEN LIZIZ;
    public static InterfaceC1277130jEK LIZJ;

    public static InterfaceC1277130jEK LIZ() {
        if (LIZJ == null) {
            synchronized (ActivityMonitor.class) {
                LIZJ = C1277140jEL.LIZ;
            }
        }
        return LIZJ;
    }

    public static InterfaceC1277160jEN LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ActivityMonitor.class) {
                LIZIZ = HomepageComplexServiceImpl.LIZ().LJIIJJI();
            }
        }
        return LIZIZ;
    }

    public static class LifecycleCallback implements LifecycleAutoRegisterCallback {
        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ boolean isEnable() {
            return LifecycleAutoRegisterCallback.CC.$default$isEnable(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterForeground(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity != null) {
                ForegroundActivityMonitor.LIZJ(activity);
            }
            RocketActivityProxy.LIZ(activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity.getClass().getSimpleName().equals("AnchorV3Activity") && activity.getIntent().getBooleanExtra("is_huawei_foldable", false)) {
                return;
            }
            ForegroundActivityMonitor.LIZJ(activity);
            ForegroundActivityMonitor.LIZ.addFirst(new WeakReference<>(activity));
            if (((activity instanceof MainActivity) || TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity")) && ActivityMonitor.LIZIZ() != null) {
                ActivityMonitor.LIZIZ().onMainActivityResumed();
            }
            RocketActivityProxy.LIZIZ(activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) throws JSONException {
            RocketActivityProxy.LIZJ(activity);
            if (C454070HkY.LIZ().isSswoAct(activity)) {
                return;
            }
            int i = ActivityMonitor.LIZ - 1;
            ActivityMonitor.LIZ = i;
            if (i == 0) {
                if (ActivityMonitor.LIZIZ() != null) {
                    ActivityMonitor.LIZIZ().onAppEnterBackGround();
                }
                if (ActivityMonitor.LIZ() != null) {
                    ActivityMonitor.LIZ().getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventName", "appDidEnterBackground");
                    C20786416Fn.LJIIIIZZ(jSONObject, null);
                }
                if (C1277150jEM.LIZIZ() && C1277150jEM.LIZIZ()) {
                    try {
                        C1277150jEM.LIZ().observePhotoAlbum(false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.deb22", "stoscr5obs1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) throws JSONException {
            RocketActivityProxy rocketActivityProxy = RocketActivityProxy.LIZ;
            RocketActivityProxy$onActivityStart$1 rocketActivityProxy$onActivityStart$1 = new RocketActivityProxy$onActivityStart$1(ActivityC714350RtO.a);
            rocketActivityProxy.getClass();
            RocketActivityProxy.LIZLLL(activity, rocketActivityProxy$onActivityStart$1);
            if (C454070HkY.LIZ().isSswoAct(activity)) {
                return;
            }
            int i = ActivityMonitor.LIZ + 1;
            ActivityMonitor.LIZ = i;
            if (i == 1) {
                if (ActivityMonitor.LIZIZ() != null) {
                    ActivityMonitor.LIZIZ().onAppEnterForeground();
                }
                if (ActivityMonitor.LIZ() != null) {
                    ActivityMonitor.LIZ().getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                        if (!TeenQualityServiceProxy.INSTANCE.LIZIZ() && !LowDeviceBootOptMainActivityConfigV1.LIZ(2)) {
                            C1277140jEL.LIZ(activity);
                        } else {
                            Task.callInBackground(new ACallableS414S0100000_27(activity, 31));
                        }
                        if (C1277140jEL.LIZIZ) {
                            C1277140jEL.LIZIZ = false;
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("eventName", "appDidBecomeActive");
                            C20786416Fn.LJIIIIZZ(jSONObject, null);
                        }
                    }
                }
                if (C1277150jEM.LIZIZ() && C1277150jEM.LIZIZ()) {
                    C1277150jEM.LIZ().observePhotoAlbum(true);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            TeaAgent.onActivityCreate(activity);
        }
    }

    public ActivityMonitor(Application application) {
        application.registerActivityLifecycleCallbacks(new LifecycleCallback());
    }
}
