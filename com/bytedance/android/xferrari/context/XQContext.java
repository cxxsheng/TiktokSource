package com.bytedance.android.xferrari.context;

import X.InterfaceC1813140xAr;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQContext {
    public static final XQContext INSTANCE = new XQContext();
    public static final Lazy mainHandler$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS307S0000000_11.get$arr$(18));

    public final Context getContext() {
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        if (iXQAppInfoApiLJ != null) {
            return iXQAppInfoApiLJ.LIZIZ();
        }
        return null;
    }

    public final Handler getMainHandler() {
        return (Handler) mainHandler$delegate.getValue();
    }

    public final InterfaceC1813140xAr getMainProxy() {
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        if (iXQAppInfoApiLJ != null) {
            return iXQAppInfoApiLJ.LIZ();
        }
        return null;
    }

    public final boolean isInit() {
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        if (iXQAppInfoApiLJ != null && iXQAppInfoApiLJ.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    public final Context getContextSecurity() {
        Context contextLIZIZ;
        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
        if (iXQAppInfoApiLJ == null || (contextLIZIZ = iXQAppInfoApiLJ.LIZIZ()) == null) {
            return getApplicationReflect();
        }
        return contextLIZIZ;
    }

    public final boolean isMainThread() {
        return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    private final Context getApplicationReflect() {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, new Object[]{null});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.app.Application");
            return (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xf.con5.xqc", "gapp2ref1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new Application();
        }
    }
}
