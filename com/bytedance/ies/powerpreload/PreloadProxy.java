package com.bytedance.ies.powerpreload;

import X.C1882130yy8;
import X.C1882240yyJ;
import X.C1882310yyQ;
import X.InterfaceC1882230yyI;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import com.bytedance.ies.powerpreload.task.Task;
import com.bytedance.ies.powerpreload.task.TaskManager;
import com.bytedance.ies.powerpreload.task.TaskTraceMetric;
import com.bytedance.ies.powerpreload.trigger.Trigger;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class PreloadProxy {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(98));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 79));

    public PreloadProxy(PreloadInitConfig preloadInitConfig) {
        C1882130yy8.LIZ = preloadInitConfig;
        ((Trigger) Trigger.LIZIZ.getValue()).LIZ.LIZ = this;
        preloadInitConfig.LIZ.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0yyN
            public final /* synthetic */ Application.ActivityLifecycleCallbacks a;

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
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, new InvocationHandler() { // from class: X.0yyS
                    @Override // java.lang.reflect.InvocationHandler
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
                        return Unit.INSTANCE;
                    }
                });
                if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                    this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Set<C1882150yyA> set;
                C1882250yyK c1882250yyK = (C1882250yyK) this.b.LIZIZ.getValue();
                c1882250yyK.getClass();
                Intent intent = activity.getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent, "owner.intent");
                LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
                String stringExtra = intent.getStringExtra("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                if (stringExtra != null) {
                    TaskManager taskManager = c1882250yyK.LIZ;
                    String name = activity.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "owner::class.java.name");
                    C1882240yyJ c1882240yyJLIZJ = taskManager.LIZJ(name);
                    if (c1882240yyJLIZJ != null && c1882240yyJLIZJ.LIZIZ && (set = c1882250yyK.LIZ.LIZIZ().get(c1882240yyJLIZJ)) != null) {
                        for (C1882150yyA c1882150yyA : set) {
                            Task<?> task = c1882150yyA.LIZ;
                            if (task != null && c1882150yyA.LIZIZ(null, stringExtra)) {
                                task.onDetach();
                            }
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                final C1882250yyK c1882250yyK = (C1882250yyK) this.b.LIZIZ.getValue();
                TaskManager taskManager = c1882250yyK.LIZ;
                String name = activity.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "owner::class.java.name");
                C1882240yyJ c1882240yyJLIZJ = taskManager.LIZJ(name);
                if (c1882240yyJLIZJ != null) {
                    if (c1882240yyJLIZJ.LIZ && (activity instanceof FragmentActivity)) {
                        ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0yyL
                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                                Bundle arguments;
                                Set<C1882150yyA> set;
                                TaskManager taskManager2 = c1882250yyK.LIZ;
                                String name2 = fragment.getClass().getName();
                                Intrinsics.checkExpressionValueIsNotNull(name2, "stubOwner::class.java.name");
                                C1882240yyJ c1882240yyJLIZLLL = taskManager2.LIZLLL(name2);
                                if (c1882240yyJLIZLLL != null && c1882240yyJLIZLLL.LIZIZ && (arguments = fragment.getArguments()) != null) {
                                    LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
                                    String string = arguments.getString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                                    if (string != null && (set = c1882250yyK.LIZ.LIZIZ().get(c1882240yyJLIZLLL)) != null) {
                                        for (C1882150yyA c1882150yyA : set) {
                                            Task<?> task = c1882150yyA.LIZ;
                                            if (task != null && c1882150yyA.LIZIZ(null, string)) {
                                                task.onDetach();
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle2) {
                                Bundle arguments;
                                TaskManager taskManager2 = c1882250yyK.LIZ;
                                String name2 = fragment.getClass().getName();
                                Intrinsics.checkExpressionValueIsNotNull(name2, "stubOwner::class.java.name");
                                C1882240yyJ c1882240yyJLIZLLL = taskManager2.LIZLLL(name2);
                                if (c1882240yyJLIZLLL != null && c1882240yyJLIZLLL.LIZ && (arguments = fragment.getArguments()) != null) {
                                    LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
                                    String string = arguments.getString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                                    if (string != null) {
                                        c1882240yyJLIZLLL.LIZIZ = true;
                                        Set<C1882150yyA> set = c1882250yyK.LIZ.LIZIZ().get(c1882240yyJLIZLLL);
                                        if (set != null) {
                                            for (C1882150yyA c1882150yyA : set) {
                                                Task<?> task = c1882150yyA.LIZ;
                                                if (task != null && c1882150yyA.LIZIZ(null, string)) {
                                                    FragmentActivity activity2 = fragment.getActivity();
                                                    C969170bDc c969170bDc = task.a;
                                                    KProperty[] kPropertyArr = Task.f;
                                                    c969170bDc.getClass();
                                                    c969170bDc.LIZ = new WeakReference<>(activity2);
                                                    C969170bDc c969170bDc2 = task.b;
                                                    c969170bDc2.getClass();
                                                    c969170bDc2.LIZ = new WeakReference<>(fragment);
                                                    task.LIZ(bundle2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }, false);
                    }
                    Intent intent = activity.getIntent();
                    Intrinsics.checkExpressionValueIsNotNull(intent, "owner.intent");
                    LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
                    String stringExtra = intent.getStringExtra("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                    if (stringExtra != null && !c1882240yyJLIZJ.LIZ) {
                        c1882240yyJLIZJ.LIZIZ = true;
                        Set<C1882150yyA> set = c1882250yyK.LIZ.LIZIZ().get(c1882240yyJLIZJ);
                        if (set != null) {
                            for (C1882150yyA c1882150yyA : set) {
                                Task<?> task = c1882150yyA.LIZ;
                                if (task != null && c1882150yyA.LIZIZ(null, stringExtra)) {
                                    C969170bDc c969170bDc = task.a;
                                    KProperty[] kPropertyArr = Task.f;
                                    c969170bDc.getClass();
                                    c969170bDc.LIZ = new WeakReference<>(activity);
                                    task.LIZ(bundle);
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    public static void LIZ(PreloadProxy preloadProxy, C1882240yyJ c1882240yyJ, Bundle bundle) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList;
        String string;
        preloadProxy.getClass();
        boolean z = true;
        if (c1882240yyJ.LJI != null) {
            c1882240yyJ.LIZ = true;
        }
        if (c1882240yyJ.LJFF == null) {
            z = false;
        }
        if (bundle != null && z) {
            LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
            String string2 = bundle.getString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
            if (string2 == null) {
                string2 = UUID.randomUUID().toString();
                bundle.putString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY", string2);
                Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID().toStri…YCLE_KEY, this)\n        }");
            }
            LruCache<String, TaskTraceMetric> lruCache2 = C1882310yyQ.LIZ;
            if (lruCache2.get(string2) == null) {
                lruCache2.put(string2, new TaskTraceMetric());
            }
        }
        List<String> list = c1882240yyJ.LIZLLL;
        if (list.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it.next());
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "preload.newInstance()");
                    arrayList.add(objNewInstance);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.powerpreload.preload.IPreload>");
                }
            }
        }
        c1882240yyJ.LIZJ = arrayList;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC1882230yyI interfaceC1882230yyI = (InterfaceC1882230yyI) it2.next();
                if (interfaceC1882230yyI.enable(bundle)) {
                    PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
                    if (preloadInitConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                    }
                    Task<InterfaceC1882230yyI> taskLIZ = preloadInitConfig.LIZJ.LIZ(interfaceC1882230yyI, c1882240yyJ, bundle);
                    TaskManager taskManager = (TaskManager) preloadProxy.LIZ.getValue();
                    if (taskLIZ == null) {
                        Intrinsics.throwNpe();
                    }
                    if (bundle != null) {
                        LruCache<String, TaskTraceMetric> lruCache3 = C1882310yyQ.LIZ;
                        string = bundle.getString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
                    } else {
                        string = null;
                    }
                    taskManager.LIZ(c1882240yyJ, interfaceC1882230yyI, taskLIZ, string);
                }
            }
        }
    }
}
