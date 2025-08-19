package ms.bd.c;

import O.O;
import X.InterfaceC442260HFt;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class e {
    public static volatile int a = -1;
    public static volatile String b = "";
    public static volatile String c;
    public static HashMap<Integer, InterfaceC442260HFt> d = new HashMap<>(3);
    public static boolean e = false;
    public static HandlerThread f = new PthreadHandlerThreadV2((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "592094", new byte[]{41, 40, 82, 64, 13}));
    public static AtomicBoolean g = new AtomicBoolean(true);
    public static Handler h = null;

    public static int a(int i, InterfaceC442260HFt interfaceC442260HFt) {
        if (interfaceC442260HFt == null) {
            return -1;
        }
        d.put(Integer.valueOf(i), interfaceC442260HFt);
        return 0;
    }

    public static String a(Context context) {
        try {
            if (TextUtils.isEmpty(b)) {
                b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2bfdd0", new byte[]{16, 83, 42, 38, 126, 21, 2, 106, 24, 26, 28, 78, 52, 61, 126}));
            }
        } catch (Throwable unused) {
        }
        return b;
    }

    public static int b(Context context) {
        if (a <= 0) {
            try {
                a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionCode;
            } catch (Throwable unused) {
            }
        }
        return a;
    }

    public static String c(Context context) {
        try {
            if (TextUtils.isEmpty(b)) {
                b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            }
        } catch (Throwable unused) {
        }
        return b;
    }

    public static Application d() {
        try {
            return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "126245", new byte[]{33, 62, 65, 84, 4, 43, 54, 93, 102, 114, 48, 126, 100, 69, 31, 43, 36, 26, 115, 123, 20, 56, 87, 67, 10, 38})).getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "023e02", new byte[]{34, 37, 82, 3, 10, 43, 39, 50, 114, 37, 45, 57, 67, 16, 27, 44, 60, 29}), new Class[0]), null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String d(Context context) {
        try {
            if (c == null) {
                c = String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.get((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "609089", new byte[]{18, 2, 110, 101, 51, 11, 10, 39, 77, 82, 20, 27, 101, 106, 56, 13, 26, 53, 77})));
            }
            if (c == null) {
                c = "";
            }
        } catch (Throwable unused) {
            c = "";
        }
        return c;
    }

    public static Activity e() throws NoSuchFieldException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3c10bb", new byte[]{35, 111, 70, 86, 82, 124, 52, 12, 97, 112, 50, 47, 99, 71, 73, 124, 38, 75, 116, 121, 22, 105, 80, 65, 92, 113}));
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7e1e95", new byte[]{37, 114, 80, 3, 3, 44, 32, 101, 99, 33, 47, 113, 75, 5, 31, 22, 60, 86, 101, 52, 34}), new Class[0]), null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f94d18", new byte[]{122, 26, 68, 4, 7, 57, 108, 12, 108, 49, 100}));
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (arrayMap.size() < 1) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls = obj.getClass();
                Field declaredField2 = cls.getDeclaredField((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f6ad62", new byte[]{100, 32, 29, 0, 25, 32, 97}));
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls.getDeclaredField((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b43787", new byte[]{114, 53, 84, 74, 17, 41, 117, 12}));
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
            return null;
        } catch (Exception unused) {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "48b159", new byte[]{36, 51, 46, 66});
            return null;
        }
    }

    public static void f() {
        ThreadMethodProxy.start(new TransmitThread(new a()));
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (e.g.getAndSet(false)) {
                try {
                    ThreadMethodProxy.start(e.f);
                    TransmitHandler transmitHandler = new TransmitHandler(e.f.getLooper());
                    QmiHandler.setName2(transmitHandler, "e$a_run");
                    e.h = transmitHandler;
                } catch (Exception unused) {
                }
                try {
                    e.d().registerActivityLifecycleCallbacks(new C0489a());
                } catch (Throwable unused2) {
                }
            }
        }

        /* renamed from: ms.bd.c.e$a$a, reason: collision with other inner class name */
        public class C0489a implements Application.ActivityLifecycleCallbacks {

            /* renamed from: ms.bd.c.e$a$a$a, reason: collision with other inner class name */
            public class RunnableC0490a implements Runnable {
                public CallbackRunnable _d_p;
                public final /* synthetic */ Activity a;

                public RunnableC0490a(Activity activity) {
                    this.a = activity;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    e.a(this.a);
                    e.a(1);
                }
            }

            /* renamed from: ms.bd.c.e$a$a$b */
            public class b implements Runnable {
                public CallbackRunnable _d_p;

                /* renamed from: ms.bd.c.e$a$a$b$a, reason: collision with other inner class name */
                public class RunnableC0491a implements Runnable {
                    public CallbackRunnable _d_p;

                    public RunnableC0491a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0489a.a(C0489a.this);
                    }
                }

                public b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (C0489a.a(C0489a.this)) {
                        return;
                    }
                    e.h.postDelayed(new RunnableC0491a(), 1000L);
                }
            }

            public static /* synthetic */ boolean a(C0489a c0489a) {
                c0489a.getClass();
                return a();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                if (e.e) {
                    return;
                }
                e.e = true;
                e.h.post(new RunnableC0490a(activity));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                if (e.e) {
                    e.h.post(new b());
                }
            }

            public static boolean a() {
                try {
                    if (e.e() == null) {
                        e.a(0);
                        e.e = false;
                        return true;
                    }
                    return false;
                } catch (Throwable unused) {
                    return false;
                }
            }
        }
    }

    public static void a(int i) {
        String str;
        HashMap<Integer, InterfaceC442260HFt> map = d;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<Integer, InterfaceC442260HFt>> it = d.entrySet().iterator();
            str = "";
            int i2 = 0;
            while (it.hasNext()) {
                int scenePageName = it.next().getValue().getScenePageName();
                if (scenePageName != 0) {
                    if (i2 > 0) {
                        str = str + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bf4801", new byte[]{76}));
                    }
                    str = str + scenePageName;
                    i2++;
                }
            }
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.mobsec.matrix.a.a(16777223, i, System.currentTimeMillis(), str, null);
        }
    }

    public static void a(Activity activity) {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b54f3c", new byte[]{114, 57, 67, 0, 3, 125, 101, 90, 100, 38, 99, 121, 102, 17, 24, 125, 119, 29, 113, 47})).getDeclaredField((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b4a67f", new byte[]{126, 4, 23, 68, 13, 99, 115, 16, 34}));
            declaredField.setAccessible(true);
            String string = declaredField.get(activity).toString();
            String className = activity.getComponentName().getClassName();
            if (!className.contains(string)) {
                new StringBuilder();
                com.bytedance.mobsec.matrix.a.a(16777222, 0, 0L, O.C(className, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b5db48", new byte[]{40}), string), null);
            }
        } catch (Throwable unused) {
        }
    }
}
