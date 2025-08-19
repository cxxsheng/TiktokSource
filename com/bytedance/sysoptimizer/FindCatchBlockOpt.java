package com.bytedance.sysoptimizer;

import X.C698802hL;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes21.dex */
public class FindCatchBlockOpt {
    public static volatile ICallback sCallback;
    public static volatile boolean sInit;

    public interface ICallback {
        int d(String str, String str2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th);
    }

    public static native int nStart(boolean z, boolean z2, CatchException[] catchExceptionArr, String str);

    public static native void reservedForJniOffset();

    public static class Tester {
        public static long sMethodB4Called;

        public static Object getO() {
            return null;
        }

        public static void methodB3() {
        }

        public Tester() {
        }

        public static ConnectivityManager.NetworkCallback methodB1() {
            return new ConnectivityManager.NetworkCallback();
        }

        static {
            FindCatchBlockOpt.getCallback().e("Tester", " <clinit> called.");
        }

        public static void methodB4() {
            sMethodB4Called++;
            Object o = getO();
            if (o == null) {
                o.hashCode();
            }
        }

        public static void methodB5() {
            Object o = getO();
            if (o == null) {
                throw new UninitializedPropertyAccessException("lateinit property description has not been initialized");
            }
            o.hashCode();
        }

        public static class UninitializedPropertyAccessException extends RuntimeException {
            public UninitializedPropertyAccessException(String str) {
                super(str);
            }
        }

        public Tester(long j) {
        }

        public Tester(int i) {
        }

        public static ConnectivityManager methodB0(Context context) {
            return (ConnectivityManager) context.getSystemService("connectivity");
        }

        public static void methodA(Context context) {
            methodB5();
            methodB4();
            methodB2(methodB0(context), methodB1());
            methodB3();
        }

        public static void methodC0(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        }

        public static void methodB2(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
            int i = 0;
            do {
                methodC0(connectivityManager, networkCallback);
                i++;
            } while (i < 100);
        }

        public static void start(final Context context, final boolean z, final int i) {
            if (!FindCatchBlockOpt.isEnable()) {
                return;
            }
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.FindCatchBlockOpt.Tester.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z2;
                    SystemClock.sleep(i);
                    int i2 = 0;
                    do {
                        try {
                            Tester.methodA(context);
                        } finally {
                            if (z2) {
                            }
                            i2++;
                        }
                        i2++;
                    } while (i2 < 100);
                }
            }));
        }
    }

    public static final class ForReadInstrumentation {
        static {
            FindCatchBlockOpt.getCallback().e("FindCatchBlockOpt", "called ForReadInstrumentation <clinit>");
        }

        public static void A() {
            FindCatchBlockOpt.getCallback().e("FindCatchBlockOpt", "called ForReadInstrumentation A");
        }

        public static void gc() {
            FindCatchBlockOpt.getCallback().e("FindCatchBlockOpt", "called ForReadInstrumentation gc");
            Runtime.getRuntime().gc();
            Runtime.getRuntime().runFinalization();
        }
    }

    public static ICallback getCallback() {
        ICallback iCallback;
        synchronized (FindCatchBlockOpt.class) {
            iCallback = sCallback;
            if (iCallback == null) {
                iCallback = new ICallback() { // from class: com.bytedance.sysoptimizer.FindCatchBlockOpt.1
                    @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
                    public int d(String str, String str2) {
                        PrintStream printStream = System.out;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(", ");
                        sb.append(str2);
                        printStream.println(StringBuilderCache.release(sb));
                        return 0;
                    }

                    @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
                    public int e(String str, String str2) {
                        PrintStream printStream = System.err;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(", ");
                        sb.append(str2);
                        printStream.println(StringBuilderCache.release(sb));
                        return 0;
                    }

                    @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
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
        }
        return iCallback;
    }

    /* loaded from: classes19.dex */
    public static class CatchException {
        public String declaringClass;
        public String detailMessage;
        public CatchStackTrace[] stackTrace;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CatchException{declaringClass='");
            sb.append(this.declaringClass);
            sb.append('\'');
            sb.append(", detailMessage='");
            sb.append(this.detailMessage);
            sb.append('\'');
            sb.append(", stackTrace=");
            sb.append(Arrays.toString(this.stackTrace));
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    /* loaded from: classes19.dex */
    public static class CatchStackTrace {
        public String declaringClass;
        public boolean isStatic;
        public String methodName;
        public String methodSig;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CatchStackTrace{declaringClass='");
            sb.append(this.declaringClass);
            sb.append('\'');
            sb.append(", methodName='");
            sb.append(this.methodName);
            sb.append('\'');
            sb.append(", methodSig='");
            sb.append(this.methodSig);
            sb.append('\'');
            sb.append(", isStatic=");
            sb.append(this.isStatic);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static boolean isEnable() {
        ICallback callback = getCallback();
        int i = Build.VERSION.SDK_INT;
        if (i >= 27 && i <= 34) {
            if (!Process.is64Bit()) {
                callback.e("FindCatchBlockOpt", "NOT SUPPORT 32Bit");
                return false;
            }
            for (String str : Build.SUPPORTED_ABIS) {
                if (!TextUtils.isEmpty(str) && str.startsWith("x86")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ONLY SUPPORT arm64-v8a.But current are ");
                    sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Build.SUPPORTED_ABIS));
                    callback.e("FindCatchBlockOpt", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NOT SUPPORT API LEVEL ");
        sb2.append(i);
        callback.e("FindCatchBlockOpt", StringBuilderCache.release(sb2));
        return false;
    }

    public static void updateCallback(ICallback iCallback) {
        synchronized (FindCatchBlockOpt.class) {
            sCallback = iCallback;
        }
    }

    public static void replaceClassName(CatchException[] catchExceptionArr) {
        for (CatchException catchException : catchExceptionArr) {
            catchException.declaringClass = catchException.declaringClass.replace('.', '/');
            for (CatchStackTrace catchStackTrace : catchException.stackTrace) {
                catchStackTrace.declaringClass = catchStackTrace.declaringClass.replace('.', '/');
            }
            getCallback().e("FindCatchBlockOpt", catchException.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class Util {
        public static String getClassSignature(Class<?> cls) {
            StringBuilder sb = new StringBuilder();
            while (cls.isArray()) {
                sb.append('[');
                cls = cls.getComponentType();
            }
            if (cls.isPrimitive()) {
                if (cls == Integer.TYPE) {
                    sb.append('I');
                } else if (cls == Byte.TYPE) {
                    sb.append('B');
                } else if (cls == Long.TYPE) {
                    sb.append('J');
                } else if (cls == Float.TYPE) {
                    sb.append('F');
                } else if (cls == Double.TYPE) {
                    sb.append('D');
                } else if (cls == Short.TYPE) {
                    sb.append('S');
                } else if (cls == Character.TYPE) {
                    sb.append('C');
                } else if (cls == Boolean.TYPE) {
                    sb.append('Z');
                } else if (cls == Void.TYPE) {
                    sb.append('V');
                } else {
                    throw new InternalError();
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('L');
                sb2.append(cls.getName().replace('.', '/'));
                sb2.append(';');
                sb.append(StringBuilderCache.release(sb2));
            }
            return sb.toString();
        }

        public static void printMethods(String str, Object obj) {
            try {
                printMethods(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, FindCatchBlockOpt.class.getClassLoader()), obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.FindCatchBlockOpt$Util", "printMethods", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public static String getMethodSignature(Class<?>[] clsArr, Class<?> cls) {
            StringBuilder sb = new StringBuilder("(");
            for (Class<?> cls2 : clsArr) {
                sb.append(getClassSignature(cls2));
            }
            sb.append(')');
            sb.append(getClassSignature(cls));
            return sb.toString();
        }

        public static List<String> getMethodSig(String str, String str2) {
            ArrayList arrayList = new ArrayList();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, FindCatchBlockOpt.class.getClassLoader());
                for (Constructor<?> constructor : clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructors()) {
                    String methodSignature = getMethodSignature(constructor.getParameterTypes(), Void.TYPE);
                    if (constructor.getName().equals(str2)) {
                        arrayList.add(methodSignature);
                    }
                }
                for (Method method : clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods()) {
                    String methodSignature2 = getMethodSignature(method.getParameterTypes(), method.getReturnType());
                    if (method.getName().equals(str2)) {
                        arrayList.add(methodSignature2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.FindCatchBlockOpt$Util", "getMethodSig", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return arrayList;
        }

        public static void printMethods(Class cls, Object obj) {
            try {
                for (int i = 0; i < cls.getDeclaredConstructors().length; i++) {
                }
                for (int i2 = 0; i2 < cls.getDeclaredMethods().length; i2++) {
                }
                for (int i3 = 0; i3 < cls.getMethods().length; i3++) {
                }
                for (Field field : cls.getDeclaredFields()) {
                    DoubleReflectUtils.readField(field, "offset");
                    if (obj != null) {
                        DoubleReflectUtils.readField(obj, field.getName());
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.FindCatchBlockOpt$Util", "printMethods", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static int start(Context context, boolean z, boolean z2, boolean z3, CatchException[] catchExceptionArr, ICallback iCallback, String str) {
        if (!isEnable()) {
            return -1;
        }
        if (sInit) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Already sInit.");
            sb.append(Log.getStackTraceString(new Throwable()));
            iCallback.e("FindCatchBlockOpt", StringBuilderCache.release(sb));
            return 1;
        }
        if (!SysOptimizer.loadOptimizerLibrary(context) || sInit) {
            return -1;
        }
        if (z2) {
            C698802hL.LIZ();
        }
        reservedForJniOffset();
        replaceClassName(catchExceptionArr);
        updateCallback(iCallback);
        int iNStart = nStart(z, z3, catchExceptionArr, str);
        sInit = true;
        return iNStart;
    }
}
