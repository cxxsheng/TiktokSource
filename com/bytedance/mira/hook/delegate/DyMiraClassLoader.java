package com.bytedance.mira.hook.delegate;

import X.C02TI;
import X.C02TL;
import X.InterfaceC457710HqQ;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.helper.ClassLoaderHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.PluginLoader;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class DyMiraClassLoader extends PathClassLoader implements InterfaceC457710HqQ {
    public static final DyMiraClassLoader sInstance = new DyMiraClassLoader(Mira.class.getClassLoader());
    public Method findResourceMethod;
    public Method findResourcesMethod;
    public ClassLoader pathClassLoader;

    @Override // X.InterfaceC457710HqQ
    public void onHookInstall() {
    }

    public static synchronized ClassLoader getHostClassLoader() {
        return sInstance;
    }

    private void setPathClassLoader(ClassLoader classLoader) {
        this.pathClassLoader = classLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) {
        return ClassLoaderHelper.findClass(str);
    }

    public DyMiraClassLoader(ClassLoader classLoader) {
        super("", "", classLoader);
        this.findResourcesMethod = C02TI.LIZ(ClassLoader.class, "findResources", String.class);
        this.findResourceMethod = C02TI.LIZ(ClassLoader.class, "findResource", String.class);
        this.pathClassLoader = classLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        String strFindLibrary = super.findLibrary(str);
        if (!TextUtils.isEmpty(strFindLibrary)) {
            return strFindLibrary;
        }
        Iterator it = new ConcurrentHashMap(PluginLoader.sCachedPluginClassLoader).entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            try {
                String str2 = (String) C02TI.LIZLLL(value, "findLibraryFromCurrent", str);
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DyMiraClassLoader laster.findLibrary, name=");
                    sb.append(str);
                    sb.append(", classLoader=");
                    sb.append(value);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb));
                } catch (Exception unused) {
                }
                strFindLibrary = str2;
            } catch (Exception unused2) {
            }
            if (!TextUtils.isEmpty(strFindLibrary)) {
                break;
            }
        }
        return strFindLibrary;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public URL findResource(String str) {
        URL url = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.pathClassLoader == null) {
            this.pathClassLoader = Mira.LIZ.getClass().getClassLoader();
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

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Enumeration<URL> findResources(String str) {
        Enumeration<URL> enumeration = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.pathClassLoader == null) {
            this.pathClassLoader = Mira.LIZ.getClass().getClassLoader();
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

    public static synchronized boolean installHook(Application application) {
        try {
            Context baseContext = application.getBaseContext();
            if (baseContext == null) {
                MiraLogger.LIZIZ("mira/init", "DyMiraClassLoader mBase is null", null);
                return false;
            }
            Object objLIZIZ = C02TL.LIZIZ(baseContext, "mPackageInfo");
            if (objLIZIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DyMiraClassLoader cl=");
                sb.append(baseContext.getClass());
                MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb), null);
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DyMiraClassLoader patch: mBase cl=");
            sb2.append(baseContext.getClass());
            sb2.append("; mPackageInfo cl=");
            sb2.append(objLIZIZ.getClass());
            MiraLogger.LIZ("mira/init", StringBuilderCache.release(sb2));
            ClassLoader classLoader = (ClassLoader) C02TL.LIZIZ(objLIZIZ, "mClassLoader");
            if (classLoader == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DyMiraClassLoader cl=");
                sb3.append(baseContext.getClass());
                sb3.append("; mpi cl=");
                sb3.append(objLIZIZ.getClass());
                MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb3), null);
                return false;
            }
            if (classLoader instanceof DyMiraClassLoader) {
                return true;
            }
            DyMiraClassLoader dyMiraClassLoader = sInstance;
            if (dyMiraClassLoader.getParent() != classLoader) {
                dyMiraClassLoader.setPathClassLoader(classLoader);
                try {
                    Field fieldLIZ = C02TL.LIZ(ClassLoader.class, "parent");
                    if (fieldLIZ != null) {
                        fieldLIZ.set(dyMiraClassLoader, classLoader);
                    }
                } catch (Exception e) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ReflectUtils classloader=");
                    sb4.append(dyMiraClassLoader);
                    sb4.append(",updateClassLoaderParent fail!!!");
                    MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb4), e);
                }
                MiraLogger.LIZ("mira/init", "DyMiraClassLoader patch: update instance parent classloader~");
            }
            DyMiraClassLoader dyMiraClassLoader2 = sInstance;
            C02TL.LJ(objLIZIZ, "mClassLoader", dyMiraClassLoader2);
            ThreadMethodProxy.currentThread().setContextClassLoader(dyMiraClassLoader2);
            MiraLogger.LIZ("mira/init", "DyMiraClassLoader patch: patch mClassLoader ok");
            return true;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) {
        return super.loadClass(str, z);
    }
}
