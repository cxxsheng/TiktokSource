package com.ss.android.ugc.aweme.utils;

import X.C337701Cq;
import X.C622202Ob;
import X.InterfaceC1255590ifa;
import X.InterfaceC1255610ifc;
import X.InterfaceC1255650ifg;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.utils.PreventServerSideCrashes;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public final class PreventServerSideCrashes {
    public static Activity LIZ;
    public static boolean LIZIZ;
    public static InterfaceC1255610ifc LIZJ;
    public static final CopyOnWriteArrayList<InterfaceC1255650ifg> LIZLLL = new CopyOnWriteArrayList<>();

    public static class CrashCatchLifecycleCallback implements LifecycleAutoRegisterCallback {
        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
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

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public boolean isEnable() {
            if (!ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                return false;
            }
            boolean z = C337701Cq.LIZ;
            if (C337701Cq.LIZ && Build.VERSION.SDK_INT > 28) {
                return false;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            PreventServerSideCrashes.LIZ = null;
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            PreventServerSideCrashes.LIZ = null;
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            PreventServerSideCrashes.LIZ = activity;
            if (activity != null && !TextUtils.isEmpty("mStartedActivity")) {
                for (Class<?> superclass = activity.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                    Field fieldLIZ = C622202Ob.LIZ(superclass, "mStartedActivity");
                    if (fieldLIZ != null) {
                        try {
                            fieldLIZ.setAccessible(true);
                            fieldLIZ.set(activity, Boolean.TRUE);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.pre10", "sesta7ac", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            PreventServerSideCrashes.LIZ = activity;
            PreventServerSideCrashes.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ife] */
    public static void LIZIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        if (C337701Cq.LIZ) {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            } else {
                C622202Ob.LIZIZ();
            }
        } else {
            C622202Ob.LIZIZ();
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
        }
        InterfaceC1255610ifc interfaceC1255610ifc = LIZJ;
        if (interfaceC1255610ifc != 0) {
            interfaceC1255610ifc.LIZ(new InterfaceC1255590ifa() { // from class: X.0ife
                public static C1255620ifd LIZIZ(Object obj) {
                    C1255620ifd c1255620ifd = new C1255620ifd();
                    c1255620ifd.LIZ = true;
                    c1255620ifd.LIZIZ = obj;
                    return c1255620ifd;
                }

                @Override // X.InterfaceC1255590ifa
                public final C1255620ifd LIZ(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (method.getName().contains("reportSizeConfigurations") && Build.VERSION.SDK_INT >= 24) {
                        try {
                            return LIZIZ(method.invoke(obj, objArr));
                        } catch (InvocationTargetException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.PreventServerSideCrashes$2", "onInterceptInvoke", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            if (e.getTargetException() instanceof IllegalArgumentException) {
                                return LIZIZ(null);
                            }
                        }
                    }
                    if (method.getName().contains("isTopOfTask") && Build.VERSION.SDK_INT >= 24) {
                        try {
                            return LIZIZ(method.invoke(obj, objArr));
                        } catch (InvocationTargetException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.PreventServerSideCrashes$2", "onInterceptInvoke", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            if (e2.getTargetException() instanceof IllegalArgumentException) {
                                return LIZIZ(Boolean.FALSE);
                            }
                        }
                    }
                    if (method.getName().contains("willActivityBeVisible")) {
                        try {
                            PreventServerSideCrashes.LIZ.isImmersive();
                        } catch (IllegalArgumentException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.PreventServerSideCrashes$2", "onInterceptInvoke", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            Activity activity = PreventServerSideCrashes.LIZ;
                            if (activity != null) {
                                activity.finish();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.PreventServerSideCrashes$2", "onInterceptInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    try {
                        return LIZIZ(method.invoke(obj, objArr));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.PreventServerSideCrashes$2", "onInterceptInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                        Iterator<InterfaceC1255650ifg> it = PreventServerSideCrashes.LIZLLL.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZ()) {
                                return LIZIZ(null);
                            }
                        }
                        throw PreventServerSideCrashes.LIZ(th2);
                    }
                }
            });
            return;
        }
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        C622202Ob.LIZIZ();
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            return;
        }
        try {
            if (i >= 26) {
                declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            } else {
                declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            final Object obj2 = declaredField2.get(obj);
            if (obj2 == null || (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager")) == null) {
                return;
            }
            declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName}, new InvocationHandler() { // from class: X.0iff
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj3, Method method, Object[] objArr) throws Throwable {
                    if (method.getName().contains("reportSizeConfigurations") && Build.VERSION.SDK_INT >= 24) {
                        try {
                            return method.invoke(obj2, objArr);
                        } catch (InvocationTargetException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.PreventServerSideCrashes$1", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            if (e.getTargetException() instanceof IllegalArgumentException) {
                                return null;
                            }
                        }
                    }
                    if (method.getName().contains("isTopOfTask") && Build.VERSION.SDK_INT >= 24) {
                        try {
                            return method.invoke(obj2, objArr);
                        } catch (InvocationTargetException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.PreventServerSideCrashes$1", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            if (e2.getTargetException() instanceof IllegalArgumentException) {
                                return Boolean.FALSE;
                            }
                        }
                    }
                    if (method.getName().contains("willActivityBeVisible")) {
                        try {
                            PreventServerSideCrashes.LIZ.isImmersive();
                        } catch (IllegalArgumentException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.PreventServerSideCrashes$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            Activity activity = PreventServerSideCrashes.LIZ;
                            if (activity != null) {
                                activity.finish();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.PreventServerSideCrashes$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    try {
                        return method.invoke(obj2, objArr);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.PreventServerSideCrashes$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Iterator<InterfaceC1255650ifg> it = PreventServerSideCrashes.LIZLLL.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZ()) {
                                return null;
                            }
                        }
                        throw PreventServerSideCrashes.LIZ(th2);
                    }
                }
            }));
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.pre10", "hoamsori", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.pre10", "hoamsori", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (NoSuchFieldException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.pre10", "hoamsori", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    public static Throwable LIZ(Throwable th) {
        RuntimeException runtimeException;
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (th instanceof InvocationTargetException) {
                InvocationTargetException invocationTargetException = (InvocationTargetException) th;
                if (invocationTargetException.getTargetException() != null) {
                    th = invocationTargetException.getTargetException();
                    stackTrace = th.getStackTrace();
                } else {
                    runtimeException = new RuntimeException();
                    th = runtimeException;
                }
            } else if (th instanceof UndeclaredThrowableException) {
                UndeclaredThrowableException undeclaredThrowableException = (UndeclaredThrowableException) th;
                if (undeclaredThrowableException.getUndeclaredThrowable() != null) {
                    th = undeclaredThrowableException.getUndeclaredThrowable();
                    stackTrace = th.getStackTrace();
                } else {
                    runtimeException = new RuntimeException();
                    th = runtimeException;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null) {
                    String className = stackTraceElement.getClassName();
                    if (TextUtils.isEmpty(className) || (!className.contains("com.ss.android.ugc.aweme.utils.PreventServerSideCrashes") && !className.equals(Proxy.class.getName()) && !className.equals(Method.class.getName()))) {
                        arrayList.add(stackTraceElement);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return th;
            }
            int size = arrayList.size();
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
            for (int i = 0; i < size; i++) {
                stackTraceElementArr[i] = (StackTraceElement) arrayList.get(i);
            }
            th.setStackTrace(stackTraceElementArr);
            return th;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.pre10", "gsafthr3", "java/lang/Throwable", ProfileManager.VERSION);
            return th;
        }
    }
}
