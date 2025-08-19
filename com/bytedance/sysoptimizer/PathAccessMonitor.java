package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class PathAccessMonitor {
    public static boolean sInit;

    public static void start(Context context, String str) {
        if (sInit) {
            return;
        }
        sInit = true;
        tryHookBlockGuard(context, str);
    }

    public static void tryHookBlockGuard(Context context, String str) {
        try {
            Method methodInner = DoubleReflectUtils.getMethodInner(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BlockGuard"), "setVmPolicy", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BlockGuard$VmPolicy"));
            methodInner.setAccessible(true);
            File file = new File(str);
            file.mkdirs();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPathAccess_");
            sb.append(Process.myPid());
            sb.append("_");
            sb.append(System.currentTimeMillis());
            final FileOutputStream fileOutputStream = new FileOutputStream(new File(file, StringBuilderCache.release(sb)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodInner, null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(context.getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BlockGuard$VmPolicy")}, new InvocationHandler() { // from class: com.bytedance.sysoptimizer.PathAccessMonitor.1
                public int index;

                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (method.getName().equalsIgnoreCase("onPathAccess")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("index=");
                        int i = this.index;
                        this.index = i + 1;
                        sb2.append(i);
                        sb2.append("\npath=");
                        sb2.append(objArr[0]);
                        sb2.append("\nstack=");
                        sb2.append(Log.getStackTraceString(new Throwable()));
                        sb2.append("\n");
                        byte[] bytes = StringBuilderCache.release(sb2).getBytes();
                        synchronized (fileOutputStream) {
                            fileOutputStream.write(bytes);
                            fileOutputStream.flush();
                        }
                        return null;
                    }
                    return null;
                }
            })});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.PathAccessMonitor", "tryHookBlockGuard", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
