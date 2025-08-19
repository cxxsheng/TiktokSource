package com.bytedance.mira.hook.delegate;

import X.C02TI;
import X.C457700HqP;
import X.C458010Hqu;
import X.C458760Hs7;
import X.InterfaceC457710HqQ;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.ss.android.ugc.aweme.lancet.MiraClassLoaderLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class MiraClassLoader extends ClassLoader implements InterfaceC457710HqQ {
    public static ClassLoader sHostClassLoader;
    public Method findClassMethod;
    public Method findLoadedClassMethod;
    public Method findResourceMethod;
    public Method findResourcesMethod;
    public ClassLoader pathClassLoader;

    @Override // java.lang.ClassLoader
    public Class findClass(String str) {
        return com_bytedance_mira_hook_delegate_MiraClassLoader_com_ss_android_ugc_aweme_lancet_MiraClassLoaderLancet_findClass(this, str);
    }

    @Override // X.InterfaceC457710HqQ
    public void onHookInstall() {
    }

    public static ClassLoader getHostClassLoader() {
        return sHostClassLoader;
    }

    public static MiraClassLoader installHook() {
        try {
            ClassLoader classLoader = Mira.LIZ.getClassLoader();
            sHostClassLoader = classLoader;
            ClassLoader parent = classLoader.getParent();
            if (!(parent instanceof MiraClassLoader)) {
                MiraClassLoader miraClassLoader = new MiraClassLoader(parent, classLoader);
                Field declaredField = ClassLoader.class.getDeclaredField("parent");
                declaredField.setAccessible(true);
                declaredField.set(classLoader, miraClassLoader);
                MiraLogger.LJ("mira/init", "MiraClassLoader.hook");
                return miraClassLoader;
            }
            return null;
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraClassLoader hook failed.", e);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public URL findResource(String str) {
        URL url = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.pathClassLoader == null) {
            this.pathClassLoader = Mira.LIZ.getClassLoader();
        }
        Method method = this.findResourceMethod;
        if (method != null) {
            try {
                url = (URL) method.invoke(this.pathClassLoader, str);
            } catch (Throwable unused) {
            }
        }
        if (url == null && this.findResourceMethod != null) {
            Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
            while (it.hasNext()) {
                try {
                    url = (URL) this.findResourceMethod.invoke(((Map.Entry) it.next()).getValue(), str);
                } catch (Throwable unused2) {
                }
                if (url != null) {
                    break;
                }
            }
        }
        if (url != null) {
            return url;
        }
        return super.findResource(str);
    }

    @Override // java.lang.ClassLoader
    public Enumeration<URL> findResources(String str) {
        Enumeration<URL> enumeration = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.pathClassLoader == null) {
            this.pathClassLoader = Mira.LIZ.getClassLoader();
        }
        Method method = this.findResourcesMethod;
        if (method != null) {
            try {
                enumeration = (Enumeration) method.invoke(this.pathClassLoader, str);
            } catch (Throwable unused) {
            }
        }
        if (enumeration == null && this.findResourcesMethod != null) {
            Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
            while (it.hasNext()) {
                try {
                    enumeration = (Enumeration) this.findResourcesMethod.invoke(((Map.Entry) it.next()).getValue(), str);
                } catch (Throwable unused2) {
                }
                if (enumeration != null) {
                    break;
                }
            }
        }
        if (enumeration != null) {
            return enumeration;
        }
        return super.findResources(str);
    }

    public Class<?> com_bytedance_mira_hook_delegate_MiraClassLoader__findClass$___twin___(String str) throws ClassNotFoundException {
        Method method;
        Class<?> clsFindClassFromCurrent = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.pathClassLoader == null) {
            this.pathClassLoader = Mira.LIZ.getClassLoader();
        }
        Method method2 = this.findLoadedClassMethod;
        if (method2 != null) {
            try {
                th = null;
                clsFindClassFromCurrent = (Class) method2.invoke(this.pathClassLoader, str);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            th = null;
        }
        if (clsFindClassFromCurrent == null && (method = this.findClassMethod) != null) {
            try {
                clsFindClassFromCurrent = (Class) method.invoke(this.pathClassLoader, str);
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (clsFindClassFromCurrent == null) {
            Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
            while (it.hasNext()) {
                try {
                    clsFindClassFromCurrent = ((PluginClassLoader) ((Map.Entry) it.next()).getValue()).findClassFromCurrent(str);
                } catch (Throwable th3) {
                    th = th3;
                }
                if (clsFindClassFromCurrent != null) {
                    break;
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
                    PluginClassLoader pluginClassLoader = PluginLoader.sCachedPluginClassLoader.get(plugin.a);
                    if (pluginClassLoader != null) {
                        try {
                            clsFindClassFromCurrent = pluginClassLoader.findClassFromCurrent(str);
                        } catch (Throwable th4) {
                            th = th4;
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
        if (clsFindClassFromCurrent == null && th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" not found in MiraClassloader");
            throw new ClassNotFoundException(StringBuilderCache.release(sb), th);
        }
        return clsFindClassFromCurrent;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) {
        return super.loadClass(str, z);
    }

    public static Class com_bytedance_mira_hook_delegate_MiraClassLoader_com_ss_android_ugc_aweme_lancet_MiraClassLoaderLancet_findClass(MiraClassLoader miraClassLoader, String str) throws ClassNotFoundException {
        Class<?> clsCom_bytedance_mira_hook_delegate_MiraClassLoader__findClass$___twin___ = miraClassLoader.com_bytedance_mira_hook_delegate_MiraClassLoader__findClass$___twin___(str);
        if (MiraClassLoaderLancet.sDexImageManager == null) {
            MiraClassLoaderLancet.ensureDexImageManager();
        } else if (str != null) {
            MiraClassLoaderLancet.sDexImageManager.record(str);
            return clsCom_bytedance_mira_hook_delegate_MiraClassLoader__findClass$___twin___;
        }
        return clsCom_bytedance_mira_hook_delegate_MiraClassLoader__findClass$___twin___;
    }

    public MiraClassLoader(ClassLoader classLoader, ClassLoader classLoader2) {
        super(classLoader);
        this.findClassMethod = C02TI.LIZ(ClassLoader.class, "findClass", String.class);
        this.findLoadedClassMethod = C02TI.LIZ(ClassLoader.class, "findLoadedClass", String.class);
        this.findResourcesMethod = C02TI.LIZ(ClassLoader.class, "findResources", String.class);
        this.findResourceMethod = C02TI.LIZ(ClassLoader.class, "findResource", String.class);
        this.pathClassLoader = classLoader2;
    }
}
