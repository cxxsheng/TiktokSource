package com.bytedance.mira.helper;

import X.C457700HqP;
import X.C458010Hqu;
import X.C458760Hs7;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class ClassLoaderHelper {
    public static List<Plugin> sAllPlugins;
    public static boolean sEnableUseOpt;
    public static Map<String, String> sRedirectClassMaps;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Class, java.lang.Class<?>] */
    public static Class<?> classForName(String str) {
        try {
            str = Class.forName(str);
            return str;
        } catch (Throwable unused) {
            return findClass(str);
        }
    }

    public static Class<?> findClass(String str) {
        if (sEnableUseOpt) {
            return findClassWithNew(str);
        }
        return findClassWithOld(str);
    }

    public static Class<?> findClassWithNew(String str) throws ClassNotFoundException {
        Class<?> clsFindClassByPlugins;
        Map<String, String> map;
        if (str != null && !str.isEmpty()) {
            List<Plugin> list = sAllPlugins;
            ArrayList arrayList = new ArrayList();
            for (Plugin plugin : list) {
                if (C458760Hs7.LIZIZ(plugin, str)) {
                    arrayList.add(plugin);
                }
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                clsFindClassByPlugins = findClassByPlugins(arrayList, str, false, arrayList2);
                if (clsFindClassByPlugins == null) {
                    clsFindClassByPlugins = findClassByPlugins(arrayList2, str, true);
                }
                return clsFindClassByPlugins;
            }
            clsFindClassByPlugins = findClassByPlugins(list, str, false);
            if (clsFindClassByPlugins == null && ((map = sRedirectClassMaps) == null || !map.containsKey(str) || (clsFindClassByPlugins = Class.forName(map.get(str))) == null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" ##not found in Plugin##");
                throw new ClassNotFoundException(StringBuilderCache.release(sb));
            }
            return clsFindClassByPlugins;
        }
        return null;
    }

    public static Class<?> findClassWithOld(String str) throws ClassNotFoundException {
        Class<?> clsFindClassFromCurrent = null;
        if (str == null || str.isEmpty()) {
            return null;
        }
        Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
        Throwable th = null;
        while (it.hasNext()) {
            try {
                clsFindClassFromCurrent = ((PluginClassLoader) ((Map.Entry) it.next()).getValue()).findClassFromCurrent(str);
            } catch (Throwable th2) {
                th = th2;
            }
            if (clsFindClassFromCurrent != null) {
                break;
            }
        }
        if (clsFindClassFromCurrent == null) {
            Iterator it2 = ((ArrayList) C458010Hqu.LIZIZ().LJI()).iterator();
            while (it2.hasNext()) {
                Plugin plugin = (Plugin) it2.next();
                if (C458760Hs7.LIZIZ(plugin, str)) {
                    if (PluginLoader.sCachedPluginClassLoader.get(plugin.a) == null) {
                        C458010Hqu.LIZIZ().LJIIIIZZ(plugin.a);
                    }
                    PluginClassLoader pluginClassLoader = PluginLoader.sCachedPluginClassLoader.get(plugin.a);
                    if (pluginClassLoader != null) {
                        try {
                            clsFindClassFromCurrent = pluginClassLoader.findClassFromCurrent(str);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (clsFindClassFromCurrent != null) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (clsFindClassFromCurrent == null) {
            C457700HqP.LIZ();
        }
        if (clsFindClassFromCurrent != null) {
            return clsFindClassFromCurrent;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ##not found in Plugin##");
        throw new ClassNotFoundException(StringBuilderCache.release(sb), th);
    }

    public static void inject(boolean z, Map<String, String> map) {
        sEnableUseOpt = z;
        sRedirectClassMaps = map;
        sAllPlugins = C458010Hqu.LIZIZ().LJI();
    }

    public static Class<?> findClassByPlugins(List<Plugin> list, String str, boolean z) {
        return findClassByPlugins(list, str, z, null);
    }

    public static Class<?> findClassByPlugins(List<Plugin> list, String str, boolean z, List<Plugin> list2) {
        Map<String, PluginClassLoader> map = PluginLoader.sCachedPluginClassLoader;
        Class<?> clsFindClassFromCurrent = null;
        for (Plugin plugin : list) {
            String str2 = plugin.a;
            PluginClassLoader pluginClassLoader = map.get(str2);
            if (pluginClassLoader == null) {
                if (z) {
                    C458010Hqu.LIZIZ().LJIIIIZZ(str2);
                    pluginClassLoader = map.get(str2);
                } else if (list2 != null) {
                    list2.add(plugin);
                }
            }
            if (pluginClassLoader != null) {
                try {
                    clsFindClassFromCurrent = pluginClassLoader.findClassFromCurrent(str);
                } catch (Throwable unused) {
                }
                if (clsFindClassFromCurrent != null) {
                    break;
                }
            } else {
                continue;
            }
        }
        return clsFindClassFromCurrent;
    }
}
