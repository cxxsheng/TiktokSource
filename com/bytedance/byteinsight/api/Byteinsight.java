package com.bytedance.byteinsight.api;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.byteinsight.api.Byteinsight;
import com.bytedance.byteinsight.lynx.ByteInsightLynxManager;
import com.bytedance.byteinsight.lynx.CdpInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class Byteinsight {
    public static final Byteinsight INSTANCE = new Byteinsight();
    public static Class<Object> byteinsightClass;
    public static CdpApi cdpApi;
    public static boolean isInit;
    public static Object recorder;

    public final CdpApi getCdpApi() {
        return cdpApi;
    }

    public final boolean getByteinsightSwitch() throws NoSuchMethodException, SecurityException {
        try {
            if (!isInit) {
                return false;
            }
            Class<Object> cls = byteinsightClass;
            if (cls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("byteinsightClass");
            }
            Method method = cls.getMethod("getByteinsightSwitch", new Class[0]);
            Object obj = recorder;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recorder");
            }
            return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]), Boolean.TRUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.byteinsight.api.Byteinsight", "getByteinsightSwitch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final String getCaseId() throws NoSuchMethodException, SecurityException {
        try {
            if (!isInit) {
                return "";
            }
            Class<Object> cls = byteinsightClass;
            if (cls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("byteinsightClass");
            }
            Method method = cls.getMethod("getCaseId", new Class[0]);
            Object obj = recorder;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recorder");
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.byteinsight.api.Byteinsight", "getCaseId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void setCdpApi(CdpApi cdpApi2) {
        cdpApi = cdpApi2;
    }

    /* renamed from: com.bytedance.byteinsight.api.Byteinsight$init$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ String $app;
        public final /* synthetic */ Application $application;
        public final /* synthetic */ String $deviceId;
        public final /* synthetic */ boolean $enable;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(final Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "activity.window");
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: com.bytedance.byteinsight.api.Byteinsight$init$1$onActivityResumed$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                    Byteinsight byteinsight = Byteinsight.INSTANCE;
                    Byteinsight.AnonymousClass1 anonymousClass1 = this.this$0;
                    byteinsight.realInit(anonymousClass1.$app, anonymousClass1.$deviceId, anonymousClass1.$application, activity, anonymousClass1.$enable);
                    Byteinsight.AnonymousClass1 anonymousClass12 = this.this$0;
                    anonymousClass12.$application.unregisterActivityLifecycleCallbacks(anonymousClass12);
                }
            }, 1000L);
        }

        public AnonymousClass1(String str, String str2, Application application, boolean z) {
            this.$app = str;
            this.$deviceId = str2;
            this.$application = application;
            this.$enable = z;
        }
    }

    public final void switchEnable(boolean z) throws NoSuchMethodException, SecurityException {
        try {
            if (!isInit) {
                return;
            }
            Class<Object> cls = byteinsightClass;
            if (cls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("byteinsightClass");
            }
            Method method = cls.getMethod("switchEnable", Boolean.TYPE);
            Object obj = recorder;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recorder");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.byteinsight.api.Byteinsight", "switchEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void init(String app2, String deviceId, Application application, boolean z) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerActivityLifecycleCallbacks(new AnonymousClass1(app2, deviceId, application, z));
    }

    public final void realInit(String str, String str2, Application application, Activity activity, boolean z) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<Object> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.byteinsight.ByteinsightBaseInit");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                byteinsightClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                isInit = true;
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "byteinsightClass.getConstructor().newInstance()");
                recorder = objNewInstance;
                Class<Object> cls = byteinsightClass;
                if (cls == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("byteinsightClass");
                }
                Method method = cls.getMethod("init", String.class, String.class, Application.class, Activity.class, Boolean.TYPE);
                Object obj = recorder;
                if (obj == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recorder");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, str2, application, activity, Boolean.valueOf(z)});
                final CdpApi cdpApi2 = cdpApi;
                if (cdpApi2 != null) {
                    ByteInsightLynxManager.INSTANCE.setCdpInterface(new CdpInterface() { // from class: com.bytedance.byteinsight.api.Byteinsight$realInit$1$1
                        public Object invokeCDPFromSDK(Object obj2, Continuation<? super String> continuation) {
                            return cdpApi2.invokeCDPFromSDK(obj2, continuation);
                        }
                    });
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.byteinsight.api.Byteinsight", "realInit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
