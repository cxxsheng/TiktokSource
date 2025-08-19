package com.bytedance.pangle;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Enumeration;
import java.util.List;

/* loaded from: classes3.dex */
public class NativePluginClassLoader extends PluginClassLoader {
    public static final Method findClassMethod = MethodUtils.getAccessibleMethod(ClassLoader.class, "findClass", String.class);
    public static final Method findLoadedClassMethod = MethodUtils.getAccessibleMethod(ClassLoader.class, "findLoadedClass", String.class);
    public static final Method findResListMethod = MethodUtils.getAccessibleMethod(BaseDexClassLoader.class, "findResources", String.class);
    public static final Method findResMethod = MethodUtils.getAccessibleMethod(BaseDexClassLoader.class, "findResource", String.class);
    public final ClassLoader hostClassLoader;
    public final PathClassLoader mInnerClassLoader;

    @Override // com.bytedance.pangle.PluginClassLoader
    public ClassLoader getInnerClassLoader() {
        return this.mInnerClassLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        PathClassLoader pathClassLoader = this.mInnerClassLoader;
        if (pathClassLoader == null) {
            return super.findLibrary(str);
        }
        return pathClassLoader.findLibrary(str);
    }

    private Class<?> findLoadedClassByInner(String str) {
        try {
            return (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(findLoadedClassMethod, this.mInnerClassLoader, new Object[]{str});
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public URL findResource(String str) {
        try {
            PathClassLoader pathClassLoader = this.mInnerClassLoader;
            if (pathClassLoader == null) {
                return super.findResource(str);
            }
            return (URL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(findResMethod, pathClassLoader, new Object[]{str});
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Enumeration<URL> findResources(String str) {
        try {
            PathClassLoader pathClassLoader = this.mInnerClassLoader;
            if (pathClassLoader == null) {
                return super.findResources(str);
            }
            return (Enumeration) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(findResListMethod, pathClassLoader, new Object[]{str});
        } catch (Throwable unused) {
            return null;
        }
    }

    private Class<?> findClassByInner(String str) throws ClassNotFoundException {
        try {
            return (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(findClassMethod, this.mInnerClassLoader, new Object[]{str});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.NativePluginClassLoader", "findClassByInner", "java/lang/Throwable", ProfileManager.VERSION);
            throw new ClassNotFoundException("Class Not In FindClass By Inner", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.ClassLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Class<?> loadClass(java.lang.String r10, boolean r11) throws java.lang.ClassNotFoundException {
        /*
            r9 = this;
            java.util.HashSet<java.lang.String> r0 = r9.allPluginClasses
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/ClassNotFoundException"
            java.lang.String r6 = "locla"
            java.lang.String r5 = "c.b.pan24.NativePluginClassLoader"
            r4 = 0
            if (r0 == 0) goto L3f
            boolean r0 = r0.contains(r10)
            if (r0 != 0) goto L3f
            r0 = r4
        L14:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "loadClass from :\n"
            r3.<init>(r1)
            if (r4 != 0) goto L55
            java.util.List<java.lang.ClassLoader> r1 = r9.otherPluginClassLoader
            if (r1 == 0) goto L55
            java.util.Iterator r2 = r1.iterator()
        L25:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L55
            java.lang.Object r1 = r2.next()
            java.lang.ClassLoader r1 = (java.lang.ClassLoader) r1
            java.lang.Class r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r1, r10)     // Catch: java.lang.ClassNotFoundException -> L36
            goto L25
        L36:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r7, r8)
            java.lang.ClassNotFoundException r0 = r9.handleException(r3, r0, r1)
            goto L25
        L3f:
            java.lang.Class r1 = r9.findLoadedClassByInner(r10)     // Catch: java.lang.ClassNotFoundException -> L4a
            if (r1 != 0) goto L52
            java.lang.Class r1 = r9.findClassByInner(r10)     // Catch: java.lang.ClassNotFoundException -> L4e
            goto L52
        L4a:
            r0 = move-exception
            r1 = r4
            r4 = r0
            goto L4f
        L4e:
            r4 = move-exception
        L4f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r5, r6, r7, r8)
        L52:
            r0 = r4
            r4 = r1
            goto L14
        L55:
            if (r4 != 0) goto L66
            java.lang.ClassLoader r1 = r9.hostClassLoader     // Catch: java.lang.ClassNotFoundException -> L5e
            java.lang.Class r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r1, r10)     // Catch: java.lang.ClassNotFoundException -> L5e
            goto L66
        L5e:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r7, r8)
            java.lang.ClassNotFoundException r0 = r9.handleException(r3, r0, r1)
        L66:
            if (r4 != 0) goto L7b
            if (r0 != 0) goto L7a
            java.lang.ClassNotFoundException r0 = new java.lang.ClassNotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r1 = " class not found in PluginClassLoader"
            java.lang.String r1 = O.O.C(r10, r1)
            r0.<init>(r1)
        L7a:
            throw r0
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.NativePluginClassLoader.loadClass(java.lang.String, boolean):java.lang.Class");
    }

    private ClassNotFoundException handleException(StringBuilder sb, ClassNotFoundException classNotFoundException, ClassNotFoundException classNotFoundException2) {
        if (classNotFoundException == null) {
            return classNotFoundException2;
        }
        classNotFoundException.addSuppressed(classNotFoundException2);
        return classNotFoundException;
    }

    public NativePluginClassLoader(String str, String str2, String str3, List<ClassLoader> list) throws IllegalAccessException, IllegalArgumentException {
        super("", null, "", list);
        this.hostClassLoader = NativePluginClassLoader.class.getClassLoader();
        try {
            File file = new File(str);
            if (file.exists()) {
                file.setReadOnly();
            }
            File file2 = new File(str2);
            if (file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                for (File file3 : fileArrListFiles) {
                    file3.setReadOnly();
                }
            } else {
                file2.setReadOnly();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.NativePluginClassLoader", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        PathClassLoader pathClassLoaderA = f.a("NativePluginClassLoader", str, str2, str3, BaseDexClassLoader.getSystemClassLoader().getParent());
        this.mInnerClassLoader = pathClassLoaderA;
        try {
            Field field = FieldUtils.getField(ClassLoader.class, "parent");
            if (field != null) {
                field.set(pathClassLoaderA, this);
            }
        } catch (Exception unused) {
        }
    }
}
