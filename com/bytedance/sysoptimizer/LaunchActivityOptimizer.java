package com.bytedance.sysoptimizer;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.DeadSystemException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public class LaunchActivityOptimizer {
    public static boolean initialized;
    public static Activity mActivity;
    public static CopyOnWriteArrayList<ExceptionCatcher> sExceptionCatchers = new CopyOnWriteArrayList<>();

    public static class LaunchActivityLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            LaunchActivityOptimizer.mActivity = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            LaunchActivityOptimizer.mActivity = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            LaunchActivityOptimizer.mActivity = activity;
            LaunchActivityOptimizer.setStartedActivity(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            LaunchActivityOptimizer.mActivity = activity;
            LaunchActivityOptimizer.hookAMS(true);
        }
    }

    public static void unRegisterExceptionCatcher(ExceptionCatcher exceptionCatcher) {
        if (exceptionCatcher == null) {
            return;
        }
        sExceptionCatchers.remove(exceptionCatcher);
    }

    public static class DeadException implements ExceptionCatcher {
        @Override // com.bytedance.sysoptimizer.ExceptionCatcher
        public boolean registerCondition() {
            return true;
        }

        @Override // com.bytedance.sysoptimizer.ExceptionCatcher
        public boolean analysis(Throwable th) {
            if (!(th instanceof InvocationTargetException)) {
                return false;
            }
            InvocationTargetException invocationTargetException = (InvocationTargetException) th;
            if (!(invocationTargetException.getTargetException() instanceof DeadObjectException) && !(invocationTargetException.getTargetException() instanceof DeadSystemException)) {
                return false;
            }
            return true;
        }
    }

    public static void registerExceptionCatcher(ExceptionCatcher exceptionCatcher) {
        if (exceptionCatcher != null && exceptionCatcher.registerCondition() && !sExceptionCatchers.contains(exceptionCatcher)) {
            sExceptionCatchers.add(exceptionCatcher);
        }
    }

    public static void setStartedActivity(Activity activity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field declaredField = getDeclaredField(activity, "mStartedActivity");
        if (declaredField != null) {
            try {
                declaredField.setAccessible(true);
                declaredField.set(activity, Boolean.TRUE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.LaunchActivityOptimizer", "sesta7ac", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static Throwable getSafeThrowable(Throwable th) {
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
            CatcherTrace.reportThrowable(th2, "c.b.sys2.LaunchActivityOptimizer", "gsafthr3", "java/lang/Throwable", ProfileManager.VERSION);
            return th;
        }
    }

    public static void hookAMS(boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        if (initialized) {
            return;
        }
        initialized = true;
        HackHelper.init();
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
            if (obj2 == null) {
                return;
            }
            if (z) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    return;
                }
                declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName}, new InvocationHandler() { // from class: com.bytedance.sysoptimizer.LaunchActivityOptimizer.1
                    @Override // java.lang.reflect.InvocationHandler
                    public Object invoke(Object obj3, Method method, Object[] objArr) throws Throwable {
                        if (method.getName().contains("reportSizeConfigurations") && Build.VERSION.SDK_INT >= 24) {
                            try {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, objArr);
                            } catch (InvocationTargetException e) {
                                CatcherTrace.reportThrowable(e, "c.b.sys2.LaunchActivityOptimizer$1", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                                if (e.getTargetException() instanceof IllegalArgumentException) {
                                    return null;
                                }
                            }
                        }
                        if (method.getName().contains("isTopOfTask") && Build.VERSION.SDK_INT >= 24) {
                            try {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, objArr);
                            } catch (InvocationTargetException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.sys2.LaunchActivityOptimizer$1", "inv1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                                if (e2.getTargetException() instanceof IllegalArgumentException) {
                                    return Boolean.FALSE;
                                }
                            }
                        }
                        if (method.getName().contains("willActivityBeVisible")) {
                            try {
                                LaunchActivityOptimizer.mActivity.isImmersive();
                            } catch (IllegalArgumentException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.sys2.LaunchActivityOptimizer$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                Activity activity = LaunchActivityOptimizer.mActivity;
                                if (activity != null) {
                                    activity.finish();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.sys2.LaunchActivityOptimizer$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        try {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, objArr);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.sys2.LaunchActivityOptimizer$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Iterator<ExceptionCatcher> it = LaunchActivityOptimizer.sExceptionCatchers.iterator();
                            while (it.hasNext()) {
                                if (it.next().analysis(th2)) {
                                    return null;
                                }
                            }
                            throw LaunchActivityOptimizer.getSafeThrowable(th2);
                        }
                    }
                }));
                return;
            }
            declaredField2.set(obj, obj);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.LaunchActivityOptimizer", "hoams", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.LaunchActivityOptimizer", "hoams", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (NoSuchFieldException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sys2.LaunchActivityOptimizer", "hoams", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    public static Field getDeclaredField(Object obj, String str) throws SecurityException {
        if (obj != null && !TextUtils.isEmpty(str)) {
            for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                Field field = HackHelper.getField(superclass, str);
                if (field != null) {
                    return field;
                }
            }
        }
        return null;
    }
}
