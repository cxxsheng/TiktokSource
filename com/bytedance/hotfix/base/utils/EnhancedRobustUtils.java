package com.bytedance.hotfix.base.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class EnhancedRobustUtils {
    public static boolean isThrowable = true;
    public static ClassLoader mClassLoader;

    public static void setFieldValue(String str, Object obj, char c, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setChar(obj, c);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return;
            }
            throw new RuntimeException("setFieldValue char error " + str + "   target   " + obj + "  value  " + c);
        }
    }

    public static void setFieldValue(String str, Object obj, double d, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setDouble(obj, d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFieldValue double error ");
            sb.append(str);
            sb.append("   target   ");
            sb.append(obj);
            sb.append("  value  ");
            sb.append(d);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static void setFieldValue(String str, Object obj, long j, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setLong(obj, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFieldValue long error ");
            sb.append(str);
            sb.append("   target   ");
            sb.append(obj);
            sb.append("  value  ");
            sb.append(j);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static void setFieldValue(String str, Object obj, Object obj2, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).set(obj, obj2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return;
            }
            throw new RuntimeException("setFieldValue Object error " + str + "   target   " + obj + "  value  " + obj2);
        }
    }

    public static void setStaticFieldValue(String str, Class cls, double d) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).setDouble(null, d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStaticFieldValue Object error ");
            sb.append(str);
            sb.append("   Class   ");
            sb.append(cls);
            sb.append("  value  ");
            sb.append(d);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static void setClassLoader(ClassLoader classLoader) {
        mClassLoader = classLoader;
    }

    public static Field getReflectStaticField(String str, Class cls) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "getReflectStaticField", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new NoSuchFieldException("Field " + str + " not found in " + cls);
        }
    }

    public static Object getStaticFieldValue(String str, Class cls) {
        try {
            return getReflectStaticField(str, cls).get(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "getStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("getStaticFieldValue  error " + str + "   clazz   " + cls);
        }
    }

    public static Object getFieldValue(String str, Object obj, Class cls) {
        try {
            return getReflectField(str, obj, cls).get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "gfieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("getFieldValue  error " + str + "   instance   " + obj);
        }
    }

    public static Field getReflectField(String str, Object obj, Class cls) throws NoSuchFieldException, SecurityException {
        if (cls == null) {
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("Field " + str + " declaring class is null ");
        }
        if (!cls.isInterface()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "getReflectField", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
            }
        }
        return cls.getDeclaredField(str);
    }

    public static Object invokeReflectConstruct(String str, Object[] objArr, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            ClassLoader classLoader = mClassLoader;
            if (classLoader != null) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str);
            } else {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            }
            Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "invokeReflectConstruct", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("invokeReflectConstruct error " + str + "   parameter   " + objArr);
        }
    }

    public static void setStaticFieldValue(String str, Class cls, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).set(null, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setStaticFieldValue Object error " + str + "   Class   " + cls + "  value  " + obj);
            }
        }
    }

    public static void setStaticFieldValue(String str, Class cls, boolean z) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).setBoolean(null, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setStaticFieldValue boolean error " + str + "   Class   " + cls + "  value  " + z);
            }
        }
    }

    public static void setStaticFieldValue(String str, Class cls, float f) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).setFloat(null, f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setStaticFieldValue float error " + str + "   Class   " + cls + "  value  " + f);
            }
        }
    }

    public static void setStaticFieldValue(String str, Class cls, int i) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).setInt(null, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setStaticFieldValue int error " + str + "   Class   " + cls + "  value  " + i);
            }
        }
    }

    public static void setStaticFieldValue(String str, Class cls, long j) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectStaticField(str, cls).setLong(null, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "setStaticFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setStaticFieldValue long error ");
                sb.append(str);
                sb.append("   Class   ");
                sb.append(cls);
                sb.append("  value  ");
                sb.append(j);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
    }

    public static Object invokeReflectStaticMethod(String str, Class cls, Object[] objArr, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "invokeReflectStaticMethod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("invokeReflectStaticMethod error " + str + "   class   " + cls + "  args  " + clsArr);
        }
    }

    public static void setFieldValue(String str, Object obj, byte b, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setByte(obj, b);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setFieldValue byte error " + str + "   target   " + obj + "  value  " + ((int) b));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[Catch: Exception -> 0x0054, TryCatch #1 {Exception -> 0x0054, blocks: (B:12:0x001d, B:14:0x0027, B:16:0x002d, B:18:0x0033, B:20:0x0037, B:22:0x003d, B:24:0x0043, B:26:0x0049, B:27:0x004d), top: B:40:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method getDeclaredMethod(java.lang.Object r7, java.lang.String r8, java.lang.Class[] r9, java.lang.Class r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "getDeclaredMethod"
            java.lang.String r2 = "c.b.hot3.ba.ut.EnhancedRobustUtils"
            if (r10 == 0) goto L1a
            boolean r0 = r10.isInterface()
            if (r0 == 0) goto L1a
            java.lang.reflect.Method r0 = r10.getDeclaredMethod(r8, r9)     // Catch: java.lang.Exception -> L15
            return r0
        L15:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            goto L58
        L1a:
            r6 = 1
            if (r10 == 0) goto L37
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> L54
            boolean r0 = r10.isAssignableFrom(r0)     // Catch: java.lang.Exception -> L54
            if (r0 == 0) goto L37
            java.lang.reflect.Method r1 = r10.getDeclaredMethod(r8, r9)     // Catch: java.lang.Exception -> L54
            if (r1 == 0) goto L37
            boolean r0 = r1.isAccessible()     // Catch: java.lang.Exception -> L54
            if (r0 != 0) goto L36
            r1.setAccessible(r6)     // Catch: java.lang.Exception -> L54
        L36:
            return r1
        L37:
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> L54
        L3b:
            if (r0 == 0) goto L58
            java.lang.reflect.Method r1 = r0.getDeclaredMethod(r8, r9)     // Catch: java.lang.Exception -> L54
            if (r1 == 0) goto L4d
            boolean r0 = r1.isAccessible()     // Catch: java.lang.Exception -> L54
            if (r0 != 0) goto L53
            r1.setAccessible(r6)     // Catch: java.lang.Exception -> L54
            goto L52
        L4d:
            java.lang.Class r0 = r0.getSuperclass()     // Catch: java.lang.Exception -> L54
            goto L3b
        L52:
            return r1
        L53:
            return r1
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L58:
            boolean r0 = com.bytedance.hotfix.base.utils.EnhancedRobustUtils.isThrowable
            if (r0 != 0) goto L5e
            r0 = 0
            return r0
        L5e:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getDeclaredMethod error "
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r0 = "   parameterTypes   "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " targetObject "
            r1.append(r0)
            java.lang.String r0 = r7.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hotfix.base.utils.EnhancedRobustUtils.getDeclaredMethod(java.lang.Object, java.lang.String, java.lang.Class[], java.lang.Class):java.lang.reflect.Method");
    }

    public static void setFieldValue(String str, Object obj, short s, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setShort(obj, s);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setFieldValue short error " + str + "   target   " + obj + "  value  " + ((int) s));
            }
        }
    }

    public static void setFieldValue(String str, Object obj, int i, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setInt(obj, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setFieldValue int error " + str + "   target   " + obj + "  value  " + i);
            }
        }
    }

    public static void setFieldValue(String str, Object obj, float f, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setFloat(obj, f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setFieldValue float error " + str + "   target   " + obj + "  value  " + f);
            }
        }
    }

    public static void setFieldValue(String str, Object obj, boolean z, Class cls) throws IllegalAccessException, IllegalArgumentException {
        try {
            getReflectField(str, obj, cls).setBoolean(obj, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "sefieva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (isThrowable) {
                throw new RuntimeException("setFieldValue boolean error " + str + "   target   " + obj + "  value  " + z);
            }
        }
    }

    public static Object invokeReflectMethod(String str, Object obj, Object[] objArr, Class[] clsArr, Class cls) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDeclaredMethod(obj, str, clsArr, cls), obj, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ba.ut.EnhancedRobustUtils", "invokeReflectMethod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (!isThrowable) {
                return null;
            }
            throw new RuntimeException("invokeReflectMethod error " + str + "   parameter   " + objArr + " targetObject " + obj.toString() + "  args  " + clsArr);
        }
    }
}
