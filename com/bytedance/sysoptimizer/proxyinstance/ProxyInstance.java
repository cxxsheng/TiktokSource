package com.bytedance.sysoptimizer.proxyinstance;

import O.O;
import X.C1278600jGh;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.FindCatchBlockOpt;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes21.dex */
public class ProxyInstance {
    public static volatile ICallback sCallback;

    public interface ICallback {
        int d(String str, String str2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th);
    }

    public static native void nAdd(String str, String str2, Class cls, Class cls2);

    public static native void nRemoveFinal(Method method);

    public static native void nSetSynchronized(Method method);

    public static synchronized ICallback getCallback() {
        ICallback iCallback;
        iCallback = sCallback;
        if (iCallback == null) {
            iCallback = new ICallback() { // from class: com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.1
                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public int d(String str, String str2) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public int e(String str, String str2) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public int e(String str, String str2, Throwable th) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(Log.getStackTraceString(th));
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }
            };
            updateCallback(iCallback);
        }
        return iCallback;
    }

    public static void logStackTrace() {
        getCallback().e("ProxyInstance", "logStackTrace", new Throwable());
    }

    public static boolean isEnable() {
        ICallback callback = getCallback();
        int i = Build.VERSION.SDK_INT;
        if (i >= 27 && i <= 34) {
            if (!Process.is64Bit()) {
                callback.e("ProxyInstance", "NOT SUPPORT 32Bit");
                return false;
            }
            for (String str : Build.SUPPORTED_ABIS) {
                if (!TextUtils.isEmpty(str) && str.startsWith("x86")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ONLY SUPPORT arm64-v8a.But current are ");
                    sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Build.SUPPORTED_ABIS));
                    callback.e("ProxyInstance", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NOT SUPPORT API LEVEL ");
        sb2.append(i);
        callback.e("ProxyInstance", StringBuilderCache.release(sb2));
        return false;
    }

    public static synchronized void updateCallback(ICallback iCallback) {
        sCallback = iCallback;
    }

    public static void updateAccessFlag(Class cls) {
        try {
            Field field = DoubleReflectUtils.getField(Class.class, "objectSizeAllocFastPath");
            field.setAccessible(true);
            field.set(cls, 2147483632);
            Field field2 = DoubleReflectUtils.getField(Class.class, "accessFlags");
            field2.setAccessible(true);
            int iIntValue = ((Integer) field2.get(cls)).intValue();
            if ((iIntValue & Integer.MIN_VALUE) != 0) {
                getCallback().e("ProxyInstance", "isFinalizable Class 1 " + cls);
            }
            field2.set(cls, Integer.valueOf((iIntValue | Integer.MIN_VALUE | 1) & (-17)));
            for (Method method : cls.getDeclaredMethods()) {
                method.setAccessible(true);
                getCallback().d("ProxyInstance", "add() called method = [" + method + "]");
                if (Modifier.isFinal(method.getModifiers())) {
                    method.setAccessible(true);
                    getCallback().d("ProxyInstance", "add() called RemoveFinal method = [" + method + "]");
                    nRemoveFinal(method);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.pro43.ProxyInstance", "updateAccessFlag", "java/lang/Throwable", ProfileManager.VERSION);
            getCallback().e("ProxyInstance", "updateAccessFlag() called", th);
        }
    }

    public static void add(String str, String str2) {
        add(str, true, ProxyInstance.class.getClassLoader(), str2, true, ProxyInstance.class.getClassLoader());
    }

    public static void add(Class cls, Class cls2) {
        getCallback().d("ProxyInstance", "add() called with: originClass = [" + cls + "], proxyClass = [" + cls2 + "]");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(cls2.getName(), true, cls2.getClassLoader());
            String classSignature = FindCatchBlockOpt.Util.getClassSignature(cls);
            String strReplace = cls2.getName().replace('.', '/');
            getCallback().d("ProxyInstance", "add() called with: originClass = [" + classSignature + "], proxyClass = [" + strReplace + "]");
            nAdd(classSignature, strReplace, cls, cls2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.pro43.ProxyInstance", "a", "java/lang/Throwable", ProfileManager.VERSION);
            getCallback().e("ProxyInstance", "add() called", th);
        }
    }

    public static void add(String str, boolean z, ClassLoader classLoader, String str2, boolean z2, ClassLoader classLoader2) {
        if (!isEnable()) {
            return;
        }
        try {
            getCallback().d("ProxyInstance", O.C("add() called with: originClass = [", str, "], proxyClass = [", str2, "]"));
            if (SysOptimizer.loadOptimizerLibrary(null)) {
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                ShadowHook.init(c1278600jGh.LIZ());
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, z, classLoader);
                updateAccessFlag(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                add(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2, z2, classLoader2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.pro43.ProxyInstance", "a", "java/lang/Throwable", ProfileManager.VERSION);
            getCallback().e("ProxyInstance", "add() called", th);
        }
    }
}
