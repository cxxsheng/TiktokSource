package com.ss.android.ugc.aweme.fixsys;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.java.ReflectionUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public final class AnrDispatchBoost {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static final class DelegateInternalHandler extends TransmitHandler {
        public final Handler r;
        public Method s;

        /* renamed from: t, reason: collision with root package name */
        public Object f10210t;
        public Method u;
        public Field v;
        public Field w;
        public Class<?> x;

        public final void LJII() {
            try {
                if (this.f10210t == null) {
                    Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]);
                    declaredMethod.setAccessible(true);
                    this.f10210t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr", "inacmanifnec", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        public final void LJI(Object obj) {
            if (this.x == null) {
                Class<?> cls = obj.getClass();
                this.x = cls;
                LJIIIIZZ(cls.getSuperclass());
            }
            if (this.f10210t != null && this.v != null) {
                LJIIIZ(obj);
            }
        }

        public String codeToString(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(i);
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                Handler handler = this.r;
                if (handler != null) {
                    handler.handleMessage(message);
                } else {
                    super.handleMessage(message);
                }
            } finally {
                StackCarrier.restore();
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public DelegateInternalHandler(Handler handler) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
            if (handler != null) {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = handler.getLooper();
            } else {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            this.r = handler;
            if (handler != null) {
                try {
                    Field declaredField = Handler.class.getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler.Callback callback = (Handler.Callback) declaredField.get(handler);
                    if (callback != null) {
                        declaredField.set(this, callback);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr", "secal1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }

        public final void LJIIIIZZ(Class<?> cls) {
            Method declaredMethod;
            if (this.u == null) {
                LJII();
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager");
                    Class<?> cls2 = Integer.TYPE;
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("finishReceiver", IBinder.class, cls2, String.class, Bundle.class, Boolean.TYPE, cls2);
                    declaredMethod.setAccessible(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr", "gfin1rec4met", "java/lang/Throwable", ProfileManager.VERSION);
                    declaredMethod = null;
                }
                this.u = declaredMethod;
                if (cls != null) {
                    try {
                        Field declaredField = cls.getDeclaredField("mToken");
                        this.v = declaredField;
                        if (declaredField != null) {
                            declaredField.setAccessible(true);
                        }
                        Field declaredField2 = cls.getDeclaredField("mFlags");
                        this.w = declaredField2;
                        if (declaredField2 != null) {
                            declaredField2.setAccessible(true);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fix.anr", "infin1rec4metifnec", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }

        public final void LJIIIZ(Object obj) {
            int iIntValue;
            try {
                Field field = this.v;
                if (field == null) {
                    return;
                }
                IBinder iBinder = (IBinder) field.get(obj);
                Field field2 = this.w;
                if (field2 != null) {
                    iIntValue = ((Integer) field2.get(obj)).intValue();
                } else {
                    iIntValue = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.u, this.f10210t, new Object[]{iBinder, 0, null, null, Boolean.FALSE, Integer.valueOf(iIntValue)});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr", "inv1fin1rec4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j) {
            String simpleName;
            int i;
            Object obj;
            Object obj2 = message.obj;
            if (obj2 != null) {
                simpleName = obj2.getClass().getSimpleName();
                if (AnrDispatchBoost.LIZIZ) {
                    codeToString(0);
                }
            } else {
                simpleName = "";
            }
            if (!"CreateServiceData".equals(simpleName) && !"BindServiceData".equals(simpleName) && !"ServiceArgsData".equals(simpleName)) {
                if ("ReceiverData".equals(simpleName) && (obj = message.obj) != null) {
                    try {
                        LJIIIIZZ(obj.getClass().getSuperclass());
                        if (message.obj != null && this.f10210t != null && this.v != null) {
                            LJIIIZ(obj);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr", "rembro1bom", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } else {
                int i2 = message.what;
                try {
                    if (this.s == null) {
                        LJII();
                        Object obj3 = this.f10210t;
                        if (obj3 != null) {
                            Class<?> cls = obj3.getClass();
                            Class<?> cls2 = Integer.TYPE;
                            Method declaredMethod = cls.getDeclaredMethod("serviceDoneExecuting", IBinder.class, cls2, cls2, cls2);
                            declaredMethod.setAccessible(true);
                            this.s = declaredMethod;
                        }
                    }
                    if (this.s != null) {
                        Object obj4 = message.obj;
                        if (i2 != 116) {
                            Field declaredField = obj4.getClass().getDeclaredField("token");
                            declaredField.setAccessible(true);
                            obj4 = declaredField.get(obj4);
                        }
                        Method method = this.s;
                        Object obj5 = this.f10210t;
                        Object[] objArr = new Object[4];
                        objArr[0] = obj4;
                        int i3 = message.what;
                        if (i3 != 115) {
                            if (i3 != 116) {
                                i = 0;
                            } else {
                                i = 2;
                            }
                        } else {
                            i = 1;
                        }
                        objArr[1] = Integer.valueOf(i);
                        objArr[2] = 0;
                        objArr[3] = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj5, objArr);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fix.anr", "remserbom", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            try {
                Runnable callback = message.getCallback();
                if (callback != null) {
                    String name = callback.getClass().getName();
                    if (name.contains("ReceiverDispatcher$Args")) {
                        if (name.contains("Lambda")) {
                            Field[] declaredFields = callback.getClass().getDeclaredFields();
                            if (declaredFields.length == 1) {
                                Field field = declaredFields[0];
                                try {
                                    field.setAccessible(true);
                                    Object obj6 = field.get(callback);
                                    if (obj6 != null) {
                                        LJI(obj6);
                                    }
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.fix.anr", "peerec1cal1", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        } else {
                            LJI(callback);
                        }
                    }
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.fix.anr", "peerec1cal1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Handler handler = this.r;
            if (handler != null) {
                return handler.sendMessageAtTime(message, j);
            }
            return super.sendMessageAtTime(message, j);
        }
    }

    public static void LIZ(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 27 && Build.MODEL.toUpperCase(Locale.ROOT).contains("OPPO R")) {
            String[] strArr = {"DEBUG_MESSAGES", "DEBUG_PROVIDER", "DEBUG_ORDER", "localLOGV"};
            int i = 0;
            do {
                String str = strArr[i];
                if (obj != null) {
                    try {
                        Field declaredField = obj.getClass().getDeclaredField(str);
                        if (declaredField != null) {
                            declaredField.setAccessible(true);
                            declaredField.set(obj, Boolean.FALSE);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fix.anr2", "seacthfie", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i++;
            } while (i < 4);
        }
    }

    public static void LIZLLL(Context context) {
        if (LIZ) {
            return;
        }
        LIZ = true;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mH");
            declaredField.setAccessible(true);
            ReflectionUtils.removeFinal(declaredField);
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sCurrentActivityThread");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(null);
            LIZ(obj);
            if (obj != null) {
                Handler handler = (Handler) declaredField.get(obj);
                DelegateInternalHandler delegateInternalHandler = new DelegateInternalHandler(handler);
                QmiHandler.setName2(delegateInternalHandler, "AnrDispatchBoost_hookActivityThreadHandler2Delegate_delegateInternalHandler");
                DelegateInternalHandler delegateInternalHandler2 = delegateInternalHandler;
                ReflectionUtils.changeField2Target(obj, declaredField, handler, delegateInternalHandler2);
                LIZJ(context, obj, delegateInternalHandler2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr2", "hoacthhan6del2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, Object obj, Object obj2) {
        if (obj == null) {
            return;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            if (declaredField == null) {
                return;
            }
            declaredField.setAccessible(true);
            Object obj3 = declaredField.get(obj);
            if (obj3 instanceof ArrayMap) {
                for (Object obj4 : ((ArrayMap) obj3).values()) {
                    if (obj4 instanceof ArrayMap) {
                        for (Object obj5 : ((ArrayMap) obj4).values()) {
                            try {
                                Field declaredField2 = obj5.getClass().getDeclaredField("mActivityThread");
                                if (declaredField2 != null) {
                                    declaredField2.setAccessible(true);
                                    declaredField2.set(obj5, obj2);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr2", "repdis12han4int1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fix.anr2", "repdis12han", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(Context context, Object obj, Object obj2) {
        try {
            Method declaredMethod = obj.getClass().getDeclaredMethod("peekPackageInfo", String.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[]{context.getPackageName(), Boolean.TRUE});
            LIZIZ("mReceivers", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, obj2);
            LIZIZ("mServices", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.anr2", "reploa2apkhan", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
