package com.bytedance.pangle;

import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f {
    public static PathClassLoader a(String str, String str2, String str3, String str4, ClassLoader classLoader) throws IllegalAccessException, IllegalArgumentException {
        boolean z;
        if (com.bytedance.pangle.util.i.c()) {
            try {
                PathClassLoader pathClassLoader = new PathClassLoader("", str4, classLoader);
                Object obj = FieldUtils.getField(BaseDexClassLoader.class, "pathList").get(pathClassLoader);
                FieldUtils.getField(obj.getClass(), "dexElements").set(obj, (Object[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(obj.getClass(), "makeDexElements", ArrayList.class, File.class, ArrayList.class), obj, new Object[]{new ArrayList(), new File(str3), new ArrayList()}));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" buildInnerClassLoader isAndroidLM, create PathClassLoader by makeDexElements success~");
                ZeusLogger.i("Zeus/load_pangle", StringBuilderCache.release(sb));
                return pathClassLoader;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.f", "a", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" buildInnerClassLoader isAndroidLM, create PathClassLoader by makeDexElements fail! >>> ");
                sb2.append(Log.getStackTraceString(e));
                ZeusLogger.i("Zeus/load_pangle", StringBuilderCache.release(sb2));
                return new PathClassLoader(str2, str4, classLoader);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 25) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !com.bytedance.pangle.util.i.k()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" buildInnerClassLoader isNotAndroidN, create PathClassLoader by new success~");
            ZeusLogger.i("Zeus/load_pangle", StringBuilderCache.release(sb3));
            return new PathClassLoader(str2, str4, null);
        }
        try {
            PathClassLoader pathClassLoader2 = new PathClassLoader("", str4, null);
            Object obj2 = FieldUtils.getField(BaseDexClassLoader.class, "pathList").get(pathClassLoader2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(obj2.getClass(), "addDexPath", String.class, File.class), obj2, new Object[]{str2, new File(str3)});
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(" buildInnerClassLoader isAndroidN or isAndroidS, create PathClassLoader by addDexPath success~");
            ZeusLogger.i("Zeus/load_pangle", StringBuilderCache.release(sb4));
            return pathClassLoader2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pan24.f", "a", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(" buildInnerClassLoader isAndroidN or isAndroidS, create PathClassLoader by addDexPath fail! >>> ");
            sb5.append(Log.getStackTraceString(e2));
            ZeusLogger.i("Zeus/load_pangle", StringBuilderCache.release(sb5));
            return new PathClassLoader(str2, str4, null);
        }
    }
}
