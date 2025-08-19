package com.bytedance.mira.plugin.linker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class NSLinker {
    public static native boolean native_android_create_classloader_namespace(int i, int i2, Object obj, boolean z, String str);

    public static native boolean native_android_link_namespace(int i, Object obj, Object obj2, String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("nslinker");
    }

    public static int getAndroidVersion() {
        if (Build.VERSION.PREVIEW_SDK_INT > 0) {
            return Build.VERSION.SDK_INT + 1;
        }
        return Build.VERSION.SDK_INT;
    }

    public static int getTargetSdkVersion(Context context) {
        Context applicationContext;
        ApplicationInfo applicationInfo;
        if (context != null && (applicationContext = context.getApplicationContext()) != null && (applicationInfo = applicationContext.getApplicationInfo()) != null) {
            return applicationInfo.targetSdkVersion;
        }
        return 0;
    }

    public static String getLibraryPath(Object obj) throws NoSuchMethodException, SecurityException {
        try {
            Method method = BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]);
            method.setAccessible(true);
            return (String) method.invoke(obj, new Object[0]);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fail:The getLibraryPath method failed to execute, the error message is:");
            sb.append(Log.getStackTraceString(e));
            StringBuilderCache.release(sb);
            return null;
        }
    }

    public static boolean createClassLoaderNameSpace(Context context, Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int androidVersion = getAndroidVersion();
        if (androidVersion <= 25) {
            z = true;
        }
        return native_android_create_classloader_namespace(androidVersion, getTargetSdkVersion(context), obj, z, getLibraryPath(obj));
    }

    public static boolean updateClassLoaderParent(Object obj, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = ClassLoader.class.getDeclaredField("parent");
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
            return true;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fail:The updateClassLoaderParent method failed to execute, the error message is:");
            sb.append(Log.getStackTraceString(e));
            StringBuilderCache.release(sb);
            return false;
        }
    }

    public static boolean linkNameSpace(Object obj, Object obj2, List<String> list) {
        if (list != null && !list.isEmpty() && obj != null && obj2 != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(Constants.COLON_SEPARATOR);
            }
            int length = sb.length();
            sb.delete(length - 1, length);
            return native_android_link_namespace(getAndroidVersion(), obj, obj2, sb.toString());
        }
        return false;
    }
}
