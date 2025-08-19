package com.bytedance.lightleakcananry.leakcanary.internal;

import X.C1263630isY;
import X.C1263730isi;
import X.C1263770ism;
import X.C1263810isq;
import X.C1263830iss;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class InternalAppWatcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(211));
    public static Application LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final C1263630isY LIZLLL;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0isc] */
    static {
        ?? r2 = new Object() { // from class: X.0isc
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InternalAppWatcher_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = new C1263630isY(r2, AFLambdaS325S0000000_27.get$arr$(212));
    }

    public static void LIZ(Application application) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) == ThreadMethodProxy.currentThread()) {
            if (LIZIZ != null) {
                return;
            }
            LIZIZ = application;
            AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(210);
            C1263810isq c1263810isq = C1263770ism.LJFF;
            C1263630isY c1263630isY = LIZLLL;
            c1263810isq.getClass();
            C1263770ism c1263770ism = new C1263770ism(c1263630isY, aFLambdaS325S0000000_27);
            C1263770ism.LJ = c1263770ism;
            c1263770ism.LIZ = true;
            application.registerActivityLifecycleCallbacks(c1263770ism.LIZIZ);
            final ArrayList arrayList = new ArrayList();
            arrayList.add(new C1263730isi(c1263630isY, aFLambdaS325S0000000_27));
            if (arrayList.size() != 0) {
                C1263830iss.LIZ = true;
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0isk
                    public final /* synthetic */ Application.ActivityLifecycleCallbacks a;

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        this.a.onActivityDestroyed(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        this.a.onActivityPaused(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        this.a.onActivityResumed(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        this.a.onActivitySaveInstanceState(activity, bundle);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        this.a.onActivityStarted(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        this.a.onActivityStopped(activity);
                    }

                    {
                        Lazy lazy = InternalAppWatcher.LIZ;
                        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1263800isp.a);
                        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                            this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        if (!C1263830iss.LIZ) {
                            return;
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(activity);
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Should be called from the main thread, not ");
        sb.append(ThreadMethodProxy.currentThread());
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }
}
