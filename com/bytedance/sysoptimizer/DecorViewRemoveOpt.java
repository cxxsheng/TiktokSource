package com.bytedance.sysoptimizer;

import X.C0XNL;
import X.C698802hL;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.DecorViewRemoveOpt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.io.PrintStream;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class DecorViewRemoveOpt {
    public static Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
    public static boolean sInit;
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(8);
    public static volatile ICallback sCallback = null;
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public interface ICallback {
        int d(String str, String str2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th);
    }

    public static /* synthetic */ Map LIZ(HashMap map, CrashType crashType) {
        lambda$onCrash$1(map, crashType);
        return map;
    }

    public static /* synthetic */ Map lambda$onCrash$1(HashMap map, CrashType crashType) {
        return map;
    }

    public static synchronized ICallback getCallback() {
        ICallback iCallback;
        iCallback = sCallback;
        if (iCallback == null) {
            iCallback = new ICallback() { // from class: com.bytedance.sysoptimizer.DecorViewRemoveOpt.1
                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public int d(String str, String str2) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public int e(String str, String str2) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public int e(String str, String str2, Throwable th) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(th);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }
            };
            updateCallback(iCallback);
        }
        return iCallback;
    }

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            while (true) {
                RemoveInfo removeInfoPollLast = infos.pollLast();
                if (removeInfoPollLast != null) {
                    sb.append(removeInfoPollLast);
                    sb.append("\n\n");
                }
            }
        }
        return sb.toString();
    }

    public static void initRegisterCrashCallback() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jG9
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    DecorViewRemoveOpt.onCrash(str);
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("DecorViewRemoveOpt", ProfileManager.VERSION);
            Npth.addTags(map);
            getCallback().e("DecorViewRemoveOpt", "initRegisterCrashCallback");
        }
    }

    public static class RemoveInfo {
        public final String desc;
        public final long time = System.currentTimeMillis();
        public final int tid = Process.myTid();
        public final String threadName = ThreadMethodProxy.currentThread().getName();
        public final Throwable stack = new Throwable();

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time: ");
            sb.append(format(this.time));
            sb.append(", tid: ");
            sb.append(this.tid);
            sb.append(", thread: ");
            sb.append(this.threadName);
            sb.append("\ndesc: ");
            sb.append(this.desc);
            sb.append("\nstack: ");
            sb.append(Log.getStackTraceString(this.stack));
            return StringBuilderCache.release(sb);
        }

        public static String format(long j) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j));
        }

        public RemoveInfo(String str) {
            this.desc = str;
        }
    }

    public static void hookWindowSession() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            ICallback callback = getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hookWindowSession() called windowManagerGlobalClass = ");
            sb.append(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            callback.d("DecorViewRemoveOpt", StringBuilderCache.release(sb));
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            ICallback callback2 = getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hookWindowSession() called sInstance = ");
            sb2.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            callback2.d("DecorViewRemoveOpt", StringBuilderCache.release(sb2));
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return;
            }
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sWindowSession");
            ICallback callback3 = getCallback();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("hookWindowSession() called sWindowSessionField = ");
            sb3.append(declaredField);
            callback3.d("DecorViewRemoveOpt", StringBuilderCache.release(sb3));
            declaredField.setAccessible(true);
            Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getWindowSession", new Class[0]);
            declaredMethod2.setAccessible(true);
            final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
            ICallback callback4 = getCallback();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("hookWindowSession() called originWS = ");
            sb4.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
            callback4.d("DecorViewRemoveOpt", StringBuilderCache.release(sb4));
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.IWindowSession");
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new InvocationHandler() { // from class: com.bytedance.sysoptimizer.DecorViewRemoveOpt.3
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    DecorViewRemoveOpt.addToDisplayInvoke(method, objArr);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, objArr);
                }
            });
            declaredField.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            ICallback callback5 = getCallback();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("hookWindowSession() called proxyInstance = ");
            sb5.append(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            callback5.d("DecorViewRemoveOpt", StringBuilderCache.release(sb5));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.dec1", "howises", "java/lang/Throwable", ProfileManager.VERSION);
            getCallback().e("DecorViewRemoveOpt", "hookWindowSession", th);
        }
    }

    public static void setListenerForContentView(ViewGroup viewGroup) {
        if (viewGroup instanceof FrameLayout) {
            childFrameLayout(viewGroup);
        }
    }

    public static void setListenerForDecorView(ViewGroup viewGroup) {
        if (viewGroup instanceof FrameLayout) {
            childFrameLayout(viewGroup);
        }
    }

    public static synchronized void updateCallback(ICallback iCallback) {
        sCallback = iCallback;
    }

    public static void childLinearLayout(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof FrameLayout) {
                childFrameLayout((ViewGroup) childAt);
            }
        }
    }

    public static void setListenerForL2Child(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof LinearLayout) {
                childLinearLayout((ViewGroup) childAt);
            }
        }
    }

    public static void traceInfo(RemoveInfo removeInfo) {
        ArrayDeque<RemoveInfo> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 8) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(removeInfo);
        }
    }

    public static void childFrameLayout(ViewGroup viewGroup) {
        ICallback callback = getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("childFrameLayout() called with: vg = [");
        sb.append(viewGroup);
        sb.append("]");
        callback.d("DecorViewRemoveOpt", StringBuilderCache.release(sb));
        viewGroup.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sysoptimizer.DecorViewRemoveOpt.4
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parent=");
                sb2.append(view);
                sb2.append(", child=");
                sb2.append(view2);
                RemoveInfo removeInfo = new RemoveInfo(StringBuilderCache.release(sb2));
                ICallback callback2 = DecorViewRemoveOpt.getCallback();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onChildViewRemoved() called with: parent = [");
                sb3.append(view);
                sb3.append("], child = [");
                sb3.append(view2);
                sb3.append("]");
                callback2.d("DecorViewRemoveOpt", StringBuilderCache.release(sb3));
                DecorViewRemoveOpt.traceInfo(removeInfo);
            }
        });
    }

    public static void onCrash(String str) {
        ICallback callback = getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCrash() called with: stack = [");
        sb.append(str);
        sb.append("]");
        callback.d("DecorViewRemoveOpt", StringBuilderCache.release(sb));
        if (str != null && str.contains("Attempt to invoke virtual method 'int android.view.View.getVisibility()' on a null object reference")) {
            final HashMap map = new HashMap();
            String info = getInfo();
            ICallback callback2 = getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCrash info = ");
            sb2.append(info);
            callback2.e("DecorViewRemoveOpt", StringBuilderCache.release(sb2));
            map.put("DecorViewRemoveOpt", info);
            AttachUserData attachUserData = new AttachUserData() { // from class: X.0jG8
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType) {
                    HashMap map2 = map;
                    DecorViewRemoveOpt.LIZ(map2, crashType);
                    return map2;
                }
            };
            Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
            Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
        }
    }

    public static void testDecorViewRemoveNPE(ViewGroup viewGroup) {
        ICallback callback = getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("testDecorViewRemoveNPE() called decorView id = ");
        sb.append(viewGroup.getId());
        sb.append(", ");
        sb.append(viewGroup);
        callback.d("DecorViewRemoveOpt", StringBuilderCache.release(sb));
        ViewParent parent = viewGroup.getParent();
        if (parent != null) {
            ICallback callback2 = getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("testDecorViewRemoveNPE() called parent ");
            sb2.append(parent);
            callback2.d("DecorViewRemoveOpt", StringBuilderCache.release(sb2));
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext()) { // from class: com.bytedance.sysoptimizer.DecorViewRemoveOpt.5
            public boolean com_bytedance_sysoptimizer_DecorViewRemoveOpt$5__onTouchEvent$___twin___(MotionEvent motionEvent) {
                return super.onTouchEvent(motionEvent);
            }

            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                return com_bytedance_sysoptimizer_DecorViewRemoveOpt$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
            }

            public static boolean com_bytedance_sysoptimizer_DecorViewRemoveOpt$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AnonymousClass5 anonymousClass5, MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(anonymousClass5.com_bytedance_sysoptimizer_DecorViewRemoveOpt$5__onTouchEvent$___twin___(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, anonymousClass5);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sys2.DecorViewRemoveOpt$5", "com_bytedance_sysoptimizer_DecorViewRemoveOpt$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                ICallback callback3 = DecorViewRemoveOpt.getCallback();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onLayout() called FrameLayout ");
                sb3.append(this);
                callback3.d("DecorViewRemoveOpt", StringBuilderCache.release(sb3));
                View view = this;
                while (true) {
                    ICallback callback4 = DecorViewRemoveOpt.getCallback();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onLayout() called p ");
                    sb4.append(view);
                    callback4.d("DecorViewRemoveOpt", StringBuilderCache.release(sb4));
                    Object parent2 = view.getParent();
                    if (!(parent2 instanceof View)) {
                        break;
                    } else {
                        view = (View) parent2;
                    }
                }
                ViewParent parent3 = getParent();
                if (parent3 instanceof ViewGroup) {
                    ICallback callback5 = DecorViewRemoveOpt.getCallback();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onLayout() called viewParent ");
                    sb5.append(parent3);
                    sb5.append(" remove ");
                    sb5.append(this);
                    callback5.d("DecorViewRemoveOpt", StringBuilderCache.release(sb5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent3, this);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(frameLayout, 0);
    }

    public static void addToDisplayInvoke(Method method, Object[] objArr) {
        Field declaredField;
        Object obj;
        try {
            getCallback().d("DecorViewRemoveOpt", "invoke() called with: method = [" + method + "], args = [" + Arrays.toString(objArr) + "]");
            String name = method.getName();
            if ((!name.equals("addToDisplayAsUser") && !name.equals("addToDisplay")) || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl$W");
            if (!clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.isInstance(obj2) || (declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mViewAncestor")) == null) {
                return;
            }
            declaredField.setAccessible(true);
            Object obj3 = declaredField.get(obj2);
            if (!(obj3 instanceof WeakReference) || (obj = ((WeakReference) obj3).get()) == null) {
                return;
            }
            getCallback().d("DecorViewRemoveOpt", "invoke() called with: method = [" + method + "], viewRootImpl = [" + obj + "]");
            Method declaredMethod = obj.getClass().getDeclaredMethod("getView", new Class[0]);
            if (declaredMethod == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0]);
            getCallback().d("DecorViewRemoveOpt", "invoke() called with: method = [" + method + "], decorView = [" + objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke + "]");
            if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            setListenerForDecorView(viewGroup);
            setListenerForContentView((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.dec1", "atdis1inv1", "java/lang/Throwable", ProfileManager.VERSION);
            getCallback().e("DecorViewRemoveOpt", "invoke", th);
        }
    }

    public static void start(Application application, boolean z, boolean z2, ICallback iCallback) {
        if (sInit) {
            return;
        }
        sInit = true;
        if (z2) {
            C698802hL.LIZ();
        }
        hookWindowSession();
        updateCallback(iCallback);
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sysoptimizer.DecorViewRemoveOpt.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        });
        initRegisterCrashCallback();
    }
}
