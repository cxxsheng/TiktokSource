package com.bytedance.android.monitorV2.webview.ttweb;

import X.C624402Ox;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TTUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TTUtils$ttWebSdkClazz$2) new Function0<Class<?>>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$ttWebSdkClazz$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$ttWebSdkClazz$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TTUtils$ttWebViewExtensionClazz$2) new Function0<Class<?>>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$ttWebViewExtensionClazz$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.extension.TTWebViewExtension");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$ttWebViewExtensionClazz$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((TTUtils$isTTWebViewMethod$2) new Function0<Method>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$isTTWebViewMethod$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() {
            Method declaredMethod = null;
            try {
                Class cls = (Class) TTUtils.LIZ.getValue();
                if (cls != null) {
                    declaredMethod = cls.getDeclaredMethod("isTTWebView", WebView.class);
                    return declaredMethod;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$isTTWebViewMethod$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return declaredMethod;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((TTUtils$isHookSuccessMethod$2) new Function0<Method>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$isHookSuccessMethod$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() {
            try {
                return C624402Ox.LIZ((Class) TTUtils.LIZ.getValue(), "isWebViewSupportInterceptor", new Class[]{WebView.class});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$isHookSuccessMethod$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((TTUtils$ttWebViewExtensionConstructor$2) new Function0<Constructor<? extends Object>>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$ttWebViewExtensionConstructor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Constructor<? extends Object> invoke() {
            Constructor<? extends Object> constructor = null;
            try {
                Class cls = (Class) TTUtils.LIZIZ.getValue();
                if (cls != null) {
                    constructor = cls.getConstructor(WebView.class);
                    return constructor;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$ttWebViewExtensionConstructor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return constructor;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((TTUtils$getPerformanceMetricsMethod$2) new Function0<Method>() { // from class: com.bytedance.android.monitorV2.webview.ttweb.TTUtils$getPerformanceMetricsMethod$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() {
            Method declaredMethod = null;
            try {
                Class cls = (Class) TTUtils.LIZIZ.getValue();
                if (cls != null) {
                    declaredMethod = cls.getDeclaredMethod("getPerformanceMetrics", String.class);
                    return declaredMethod;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.TTUtils$getPerformanceMetricsMethod$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return declaredMethod;
        }
    });

    /* loaded from: classes41.dex */
    public enum MetricsArgs {
        Metrics("{\"loading\":{}}"),
        Errors("{\"webview_error\":{}}");

        public final String args;

        public final String getArgs() {
            return this.args;
        }

        MetricsArgs(String str) {
            this.args = str;
        }
    }

    public static boolean LIZ(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        boolean zBooleanValue = false;
        try {
            Method method = (Method) LIZLLL.getValue();
            if (method != null) {
                method.setAccessible(true);
                Object objInvoke = method.invoke(null, webView);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
                return zBooleanValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.ttu2", "gttwehosta1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
        return zBooleanValue;
    }

    public static JSONObject LIZIZ(WebView webView, MetricsArgs args) {
        Method method;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            JSONObject jSONObject = new JSONObject();
            Constructor constructor = (Constructor) LJ.getValue();
            if (constructor != null && (method = (Method) LJFF.getValue()) != null) {
                Object objInvoke = method.invoke(constructor.newInstance(webView), args.getArgs());
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
                return new JSONObject((String) objInvoke);
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.ttw7.ttu2", "gttwevmet2", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return new JSONObject();
        }
    }
}
