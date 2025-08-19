package leakcanary.internal;

import X.C1269080j1L;
import X.C1269120j1P;
import X.C1269140j1R;
import X.C1269160j1T;
import X.C1269170j1U;
import X.C1269180j1V;
import X.C1269220j1Z;
import X.C439240H4d;
import X.InterfaceC1269250j1c;
import X.InterfaceC1269410j1s;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import leakcanary.internal.InternalAppWatcher;

/* loaded from: classes21.dex */
public final class InternalAppWatcher {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Function1<Application, Unit> LIZIZ;
    public static final Lazy LIZJ;
    public static Application LIZLLL;
    public static final C1269170j1U LJ;
    public static final TransmitHandler LJFF;
    public static final C1269220j1Z LJI;
    public static final InternalAppWatcher LJII;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0j1U] */
    static {
        Object obj;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InternalAppWatcher.class), "isDebuggableBuild", "isDebuggableBuild()Z");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJII = new InternalAppWatcher();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1445));
        LJ = new InterfaceC1269250j1c() { // from class: X.0j1U
            @Override // X.InterfaceC1269250j1c
            public final long uptimeMillis() {
                return SystemClock.uptimeMillis();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InternalAppWatcher_<clinit>_mainHandler");
        LJFF = transmitHandler;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("leakcanary.internal.InternalLeakCanary");
            Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "Class.forName(\"leakcanar…rnal.InternalLeakCanary\")");
            obj = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("INSTANCE").get(null);
        } catch (Throwable unused) {
            obj = C1269160j1T.a;
        }
        if (obj != null) {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1);
            LIZIZ = (Function1) obj;
            LJI = new C1269220j1Z(LJ, AFLambdaS325S0000000_27.get$arr$(1446));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type (android.app.Application) -> kotlin.Unit");
    }

    public static void LIZ(Application application) {
        C1269180j1V.LIZ = new C439240H4d();
        InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
        if (interfaceC1269410j1s != null) {
            interfaceC1269410j1s.d("Installing AppWatcher");
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) == ThreadMethodProxy.currentThread()) {
            if (LIZLLL != null) {
                return;
            }
            LIZLLL = application;
            AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(1444);
            C1269220j1Z c1269220j1Z = LJI;
            application.registerActivityLifecycleCallbacks(new C1269080j1L(c1269220j1Z, aFLambdaS325S0000000_27).LIZ);
            final ArrayList arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 26) {
                arrayList.add(new C1269120j1P(c1269220j1Z, aFLambdaS325S0000000_27));
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.fragment.app.Fragment");
                arrayList.add(new C1269140j1R(c1269220j1Z, aFLambdaS325S0000000_27));
            } catch (ClassNotFoundException unused) {
            }
            if (arrayList.size() != 0) {
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0j1I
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
                        KProperty[] kPropertyArr = InternalAppWatcher.LIZ;
                        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1269060j1J.a);
                        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                            this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(activity);
                        }
                    }
                });
            }
            LIZIZ.invoke(application);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Should be called from the main thread, not ");
        sb.append(ThreadMethodProxy.currentThread());
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }
}
