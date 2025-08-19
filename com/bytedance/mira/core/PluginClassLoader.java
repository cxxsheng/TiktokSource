package com.bytedance.mira.core;

import O.O;
import X.C02TI;
import X.C459250Hsu;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.exception.PluginClassNotFoundException;
import com.bytedance.mira.log.MiraLogger;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public class PluginClassLoader extends BaseDexClassLoader {
    public ClassLoader getInnerClassloader() {
        return this;
    }

    public String findLibraryFromCurrent(String str) {
        return super.findLibrary(str);
    }

    public Class<?> findClassFromCurrent(String str) {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass == null) {
            return findClass(str);
        }
        return clsFindLoadedClass;
    }

    @Override // java.lang.ClassLoader
    public URL getResource(String str) {
        ClassLoader classLoader;
        URL resource = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            resource = findResource(str);
        } catch (Exception unused) {
        }
        if (resource == null && (classLoader = Mira.class.getClassLoader()) != null) {
            try {
                resource = classLoader.getResource(str);
            } catch (Exception unused2) {
            }
        }
        if (resource != null) {
            return resource;
        }
        return super.getResource(str);
    }

    @Override // java.lang.ClassLoader
    public Enumeration<URL> getResources(String str) throws IOException {
        ClassLoader classLoader;
        Enumeration<URL> resources = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            resources = findResources(str);
        } catch (Exception unused) {
        }
        if (resources == null && (classLoader = Mira.class.getClassLoader()) != null) {
            try {
                resources = classLoader.getResources(str);
            } catch (Exception unused2) {
            }
        }
        if (resources != null) {
            return resources;
        }
        return super.getResources(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        String strFindLibraryFromCurrent = findLibraryFromCurrent(str);
        ?? r1 = StringBuilderCache.get();
        r1.append("PluginClassLoader findLibraryFromCurrent, name=");
        r1.append(str);
        r1.append(", libraryName=");
        r1.append(strFindLibraryFromCurrent);
        MiraLogger.LIZJ("mira/so", StringBuilderCache.release(r1));
        if (TextUtils.isEmpty(strFindLibraryFromCurrent)) {
            try {
                C459250Hsu.LIZ().getClass();
                ClassLoader classLoader = Mira.class.getClassLoader();
                if (classLoader != null) {
                    try {
                        if (classLoader instanceof PluginClassLoader) {
                            String str2 = (String) C02TI.LIZLLL(classLoader, "findLibraryFromCurrent", str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PluginClassLoader loader.findLibrary, name=");
                            sb.append(str);
                            sb.append(", classLoader=");
                            sb.append(classLoader);
                            MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb));
                            r1 = str2;
                        } else {
                            String str3 = (String) C02TI.LIZLLL(classLoader, "findLibrary", str);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PluginClassLoader loader.findLibrary, name=");
                            sb2.append(str);
                            sb2.append(", classLoader=");
                            sb2.append(classLoader);
                            MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb2));
                            r1 = str3;
                        }
                    } catch (Exception unused) {
                    }
                    strFindLibraryFromCurrent = r1;
                }
            } catch (Exception unused2) {
            }
        }
        if (TextUtils.isEmpty(strFindLibraryFromCurrent)) {
            try {
                ClassLoader classLoader2 = Mira.class.getClassLoader();
                String str4 = (String) C02TI.LIZLLL(classLoader2, "findLibrary", str);
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PluginClassLoader laster.findLibrary, name=");
                    sb3.append(str);
                    sb3.append(", classLoader=");
                    sb3.append(classLoader2);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb3));
                } catch (Exception unused3) {
                }
                return str4;
            } catch (Exception unused4) {
            }
        }
        return strFindLibraryFromCurrent;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        ClassLoader classLoader;
        Class<?> clsLoadClass = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            e = null;
            clsLoadClass = findClassFromCurrent(str);
        } catch (ClassNotFoundException e) {
            e = e;
        }
        if (clsLoadClass == null && (classLoader = Mira.class.getClassLoader()) != null) {
            try {
                clsLoadClass = classLoader.loadClass(str);
            } catch (ClassNotFoundException e2) {
                e = e2;
            }
        }
        if (clsLoadClass == null && e != null) {
            new StringBuilder();
            throw new PluginClassNotFoundException(O.C(str, " not found in PluginClassLoader"), e);
        }
        return clsLoadClass;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PluginClassLoader(String str, String str2, String str3, ClassLoader classLoader) {
        File file;
        if (str2 == null) {
            file = null;
        } else {
            file = new File(str2);
        }
        super(str, file, str3, classLoader);
    }
}
