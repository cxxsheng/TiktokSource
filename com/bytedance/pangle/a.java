package com.bytedance.pangle;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public final class a {
    public static void a(Object obj, String str) {
        if (str != null) {
            try {
                for (String str2 : str.split(File.pathSeparator)) {
                    new File(str2).setReadOnly();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.errReport("Zeus/load_pangle", "ClassLoaderFactory createPluginClassLoader#addDexPath fail >>>".concat(String.valueOf(str)), th);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(BaseDexClassLoader.class, "addDexPath", String.class), obj, new Object[]{str});
        ZeusLogger.i("Zeus/load_pangle", "ClassLoaderFactory createPluginClassLoader#addDexPath success >>>".concat(String.valueOf(str)));
    }

    public static PluginClassLoader a(Plugin plugin, String str, String str2, String str3) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException, NegativeArraySizeException {
        if (!GlobalParam.getInstance().enableClassLoaderOpt()) {
            String str4 = "";
            if (com.bytedance.pangle.util.i.k()) {
                PluginClassLoader pluginClassLoader = new PluginClassLoader("", new File(str2), str3, null);
                a(pluginClassLoader, str);
                return pluginClassLoader;
            }
            if (com.bytedance.pangle.util.i.b()) {
                String strA = com.bytedance.pangle.e.g.a(plugin.mPkgName, plugin.getVersion());
                String[] strArrSplit = strA.split(Constants.COLON_SEPARATOR);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = !com.bytedance.pangle.e.b.a(str2, strArrSplit);
                ZeusLogger.d("Zeus/load_pangle", "useDirect:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " " + z);
                if (!z) {
                    str4 = strA;
                }
                PluginClassLoader pluginClassLoader2 = new PluginClassLoader(str4, new File(str2), str3, null);
                if (!z) {
                    return pluginClassLoader2;
                }
                PluginClassLoader pluginClassLoader3 = plugin.mClassLoader;
                String str5 = plugin.mPkgName;
                int version = plugin.getVersion();
                Object obj = FieldUtils.getField(pluginClassLoader3.getClass(), "pathList").get(pluginClassLoader3);
                Object[] objArrA = com.bytedance.pangle.dex.a.a(str5, version);
                Field field = FieldUtils.getField(obj.getClass(), "dexElements");
                Object[] objArr = (Object[]) field.get(obj);
                Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), objArr.length + objArrA.length);
                System.arraycopy(objArr, 0, objNewInstance, 0, objArr.length);
                System.arraycopy(objArrA, 0, objNewInstance, objArr.length, objArrA.length);
                field.set(obj, objNewInstance);
                return pluginClassLoader2;
            }
            return new PluginClassLoader(str, new File(str2), str3, null);
        }
        return new NativePluginClassLoader(str, str2, str3, null);
    }
}
