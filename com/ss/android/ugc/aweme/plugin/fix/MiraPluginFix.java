package com.ss.android.ugc.aweme.plugin.fix;

import X.C2319651FkG;
import X.C457700HqP;
import X.C458010Hqu;
import X.C458760Hs7;
import X.C459230Hss;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.helper.ClassLoaderHelper;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.ss.android.ugc.aweme.experiment.PluginClassLoaderLookupOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class MiraPluginFix {
    public static Class<?> forName(String str) {
        if (C459230Hss.LIZ() && ((Boolean) PluginClassLoaderLookupOptAB.LIZ.getValue()).booleanValue()) {
            return ClassLoaderHelper.findClass(str);
        }
        return findClass(str);
    }

    public static Class<?> loadClass(String str) {
        if (C459230Hss.LIZ() && ((Boolean) PluginClassLoaderLookupOptAB.LIZ.getValue()).booleanValue()) {
            return ClassLoaderHelper.findClass(str);
        }
        return findClass(str);
    }

    public static Class<?> findClass(String str) throws ClassNotFoundException {
        Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
        Class<?> clsFindClassFromCurrent = null;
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
                if (needLoadPlugin(plugin, str)) {
                    if (PluginLoader.sCachedPluginClassLoader.get(plugin.a) == null && C2319651FkG.LIZLLL(plugin.a)) {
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

    public static boolean needLoadPlugin(Plugin plugin, String str) {
        if (plugin == null || str.endsWith(".SpiPluginBinder") || str.endsWith(".abmock.ConfigPluginImpl")) {
            return false;
        }
        return C458760Hs7.LIZIZ(plugin, str);
    }
}
