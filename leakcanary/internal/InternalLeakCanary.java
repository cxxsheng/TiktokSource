package leakcanary.internal;

import X.C1269020j1F;
import X.C1269180j1V;
import X.C1269190j1W;
import X.C1269200j1X;
import X.C1269220j1Z;
import X.C1269310j1i;
import X.C1269340j1l;
import X.C1269460j1x;
import X.InterfaceC1269260j1d;
import X.InterfaceC1269410j1s;
import X.RunnableC1269350j1m;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import leakcanary.internal.InternalLeakCanary;

/* loaded from: classes21.dex */
public final class InternalLeakCanary implements Function1<Application, Unit>, InterfaceC1269260j1d {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final InternalLeakCanary INSTANCE;
    public static Application application;
    public static volatile boolean applicationVisible;
    public static C1269340j1l heapDumpTrigger;
    public static final Lazy leakDirectoryProvider$delegate;

    public final C1269460j1x getLeakDirectoryProvider() {
        Lazy lazy = leakDirectoryProvider$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (C1269460j1x) lazy.getValue();
    }

    public final boolean getApplicationVisible() {
        return applicationVisible;
    }

    public final C1269310j1i getNoInstallConfig() {
        return new C1269310j1i(126);
    }

    private final void disableDumpHeapInInstrumentationTests() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InternalLeakCanary_disableDumpHeapInInstrumentationTests");
        transmitHandler.post(new Runnable() { // from class: X.0j1h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.test.platform.app.InstrumentationRegistry");
                    Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "Class.forName(\"androidx.…InstrumentationRegistry\")");
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("instrumentationRef");
                    Intrinsics.checkExpressionValueIsNotNull(declaredField, "registryClass.getDeclare…eld(\"instrumentationRef\")");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(null);
                    if (obj != null) {
                        if (((AtomicReference) obj).get() != null) {
                            InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
                            if (interfaceC1269410j1s != null) {
                                interfaceC1269410j1s.d("Instrumentation test detected, setting LeakCanary.Config.dumpHeap to false");
                            }
                            C1269310j1i c1269310j1i = C1269290j1g.LIZ;
                            C1269290j1g.LIZ = C1269310j1i.LIZ(C1269290j1g.LIZ, false, 0, 126);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.util.concurrent.atomic.AtomicReference<android.app.Instrumentation>");
                } catch (Throwable unused) {
                }
            }
        });
    }

    public final Application getApplication() {
        Application application2 = application;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("application");
        }
        return application2;
    }

    public final void onDumpHeapReceived() {
        C1269340j1l c1269340j1l = heapDumpTrigger;
        if (c1269340j1l != null) {
            c1269340j1l.LJII.post(new RunnableC1269350j1m(c1269340j1l));
        }
    }

    public final /* synthetic */ <T> T noOpDelegate() {
        Intrinsics.reifiedOperationMarker(4, "T");
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Object.class.getClassLoader(), new Class[]{Object.class}, C1269020j1F.a);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t2;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InternalLeakCanary.class), "leakDirectoryProvider", "getLeakDirectoryProvider()Lleakcanary/internal/LeakDirectoryProvider;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        INSTANCE = new InternalLeakCanary();
        leakDirectoryProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1450));
    }

    @Override // X.InterfaceC1269260j1d
    public void onObjectRetained() {
        final C1269340j1l c1269340j1l = heapDumpTrigger;
        if (c1269340j1l != null) {
            if (c1269340j1l.LIZ) {
                InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
                if (interfaceC1269410j1s != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Already scheduled retained check, ignoring (");
                    sb.append("found new object retained");
                    sb.append(')');
                    interfaceC1269410j1s.d(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            c1269340j1l.LIZ = true;
            c1269340j1l.LJII.post(new Runnable() { // from class: X.0j1j
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "found new object retained";

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException, IOException {
                    c1269340j1l.LIZ = false;
                    c1269340j1l.LIZ(this.b);
                }
            });
        }
    }

    public final void setApplication(Application application2) {
        application = application2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Application application2) {
        invoke2(application2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ C1269340j1l access$getHeapDumpTrigger$p(InternalLeakCanary internalLeakCanary) {
        C1269340j1l c1269340j1l = heapDumpTrigger;
        if (c1269340j1l == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heapDumpTrigger");
        }
        return c1269340j1l;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2(Application application2) {
        application = application2;
        C1269190j1W c1269190j1W = C1269200j1X.LIZ;
        InternalAppWatcher internalAppWatcher = InternalAppWatcher.LJII;
        internalAppWatcher.getClass();
        C1269220j1Z c1269220j1Z = InternalAppWatcher.LJI;
        synchronized (c1269220j1Z) {
            c1269220j1Z.LIZ.add(this);
        }
        AndroidHeapDumper androidHeapDumper = new AndroidHeapDumper(application2, getLeakDirectoryProvider());
        AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(1447);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LeakCanary-Heap-Dump");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "InternalLeakCanary_invoke_backgroundHandler");
        internalAppWatcher.getClass();
        heapDumpTrigger = new C1269340j1l(application2, transmitHandler, c1269220j1Z, androidHeapDumper, aFLambdaS325S0000000_27);
        final AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(106);
        application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(aFLambdaS385S0000000_27) { // from class: X.0j1E
            public int a;
            public boolean b;
            public final Function1<Boolean, Unit> c;
            public final /* synthetic */ Application.ActivityLifecycleCallbacks d;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                this.d.onActivityCreated(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                this.d.onActivityDestroyed(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                this.d.onActivityPaused(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                this.d.onActivityResumed(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                this.d.onActivitySaveInstanceState(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                int i = this.a + 1;
                this.a = i;
                if (!this.b && i == 1) {
                    this.b = true;
                    this.c.invoke(Boolean.TRUE);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Application application3 = InternalLeakCanary.application;
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1269020j1F.a);
                if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                    this.d = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                    this.c = aFLambdaS385S0000000_27;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                int i = this.a;
                if (i > 0) {
                    this.a = i - 1;
                }
                if (this.b && this.a == 0 && !activity.isChangingConfigurations()) {
                    this.b = false;
                    this.c.invoke(Boolean.FALSE);
                }
            }
        });
        disableDumpHeapInInstrumentationTests();
    }

    public final void setEnabledBlocking(String str, boolean z) {
        int i;
        Application application2 = application;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("application");
        }
        ComponentName componentName = new ComponentName(application2, str);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        Application application3 = application;
        if (application3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("application");
        }
        application3.getPackageManager().setComponentEnabledSetting(componentName, i, 1);
    }
}
