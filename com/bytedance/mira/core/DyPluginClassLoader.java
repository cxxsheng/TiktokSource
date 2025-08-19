package com.bytedance.mira.core;

import O.O;
import X.C457700HqP;
import X.C458010Hqu;
import X.C458760Hs7;
import android.text.TextUtils;
import com.bytedance.mira.Mira;
import com.bytedance.mira.exception.PluginClassNotFoundException;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class DyPluginClassLoader extends PluginClassLoader {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[SYNTHETIC] */
    @Override // com.bytedance.mira.core.PluginClassLoader, dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String findLibrary(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r6 = super.findLibrary(r8)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto Lb
            return r6
        Lb:
            X.0Hqu r0 = X.C458010Hqu.LIZIZ()
            java.util.List r0 = r0.LJI()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        L19:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r5.next()
            com.bytedance.mira.plugin.Plugin r0 = (com.bytedance.mira.plugin.Plugin) r0
            java.util.Map<java.lang.String, com.bytedance.mira.core.PluginClassLoader> r1 = com.bytedance.mira.plugin.PluginLoader.sCachedPluginClassLoader
            java.lang.String r0 = r0.a
            java.lang.Object r4 = r1.get(r0)
            if (r4 == 0) goto L19
            java.lang.String r2 = "findLibraryFromCurrent"
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L5c
            r0 = 0
            r1[r0] = r8     // Catch: java.lang.Exception -> L5c
            java.lang.Object r3 = X.C02TI.LIZLLL(r4, r2, r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L5c
            java.lang.String r2 = "mira/so"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L5b
            java.lang.String r0 = "PluginClassLoader laster.findLibrary, name="
            r1.append(r0)     // Catch: java.lang.Exception -> L5b
            r1.append(r8)     // Catch: java.lang.Exception -> L5b
            java.lang.String r0 = ", classLoader="
            r1.append(r0)     // Catch: java.lang.Exception -> L5b
            r1.append(r4)     // Catch: java.lang.Exception -> L5b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L5b
            com.bytedance.mira.log.MiraLogger.LIZJ(r2, r0)     // Catch: java.lang.Exception -> L5b
            goto L5d
        L5b:
            r6 = r3
        L5c:
            r3 = r6
        L5d:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L64
            return r3
        L64:
            r6 = r3
            goto L19
        L66:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.core.DyPluginClassLoader.findLibrary(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.mira.core.PluginClassLoader, java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        ClassLoader classLoader;
        Class<?> clsFindClassFromCurrent = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            e = null;
            clsFindClassFromCurrent = findClassFromCurrent(str);
        } catch (ClassNotFoundException e) {
            e = e;
        }
        if (clsFindClassFromCurrent == null && (classLoader = Mira.class.getClassLoader()) != null) {
            try {
                clsFindClassFromCurrent = classLoader.loadClass(str);
            } catch (ClassNotFoundException e2) {
                e = e2;
            }
        }
        if (clsFindClassFromCurrent == null) {
            Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
            while (it.hasNext()) {
                PluginClassLoader pluginClassLoader = (PluginClassLoader) ((Map.Entry) it.next()).getValue();
                if (pluginClassLoader != this) {
                    try {
                        clsFindClassFromCurrent = pluginClassLoader.findClassFromCurrent(str);
                    } catch (Throwable th) {
                        e = th;
                    }
                    if (clsFindClassFromCurrent != null) {
                        break;
                    }
                }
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
                    PluginClassLoader pluginClassLoader2 = PluginLoader.sCachedPluginClassLoader.get(plugin.a);
                    if (pluginClassLoader2 != null) {
                        try {
                            clsFindClassFromCurrent = pluginClassLoader2.findClassFromCurrent(str);
                        } catch (Throwable th2) {
                            e = th2;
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
        if (clsFindClassFromCurrent == null && e != null) {
            new StringBuilder();
            throw new PluginClassNotFoundException(O.C(str, " not found in PluginClassLoader"), e);
        }
        return clsFindClassFromCurrent;
    }

    public DyPluginClassLoader(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
    }
}
