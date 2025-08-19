package com.bytedance.minigame.stark.container.utils;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class InjectionUtils {
    public static String TAG = "InjectionUtils";

    public static Object getDexElements(Object obj) {
        return ReflectionUtils.getField(obj, obj.getClass(), "dexElements");
    }

    public static Object getPathList(Object obj) {
        return ReflectionUtils.getField(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader"), "pathList");
    }

    public static ClassLoader createPathClassLoader(String str) throws IllegalAccessException, IllegalArgumentException {
        try {
            PathClassLoader pathClassLoader = new PathClassLoader("", str, null);
            Object obj = getField(BaseDexClassLoader.class, "pathList").get(pathClassLoader);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getAccessibleMethod(obj.getClass(), "addDexPath", String.class, File.class), obj, new Object[]{str, null});
            return pathClassLoader;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "cpatclaloa1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.sta.con.ut.inj", "cpatclaloa1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static void printDexFiles(ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            for (Object obj2 : (Object[]) declaredField2.get(obj)) {
                Field declaredField3 = obj2.getClass().getDeclaredField("dexFile");
                declaredField3.setAccessible(true);
                DexFile dexFile = (DexFile) declaredField3.get(obj2);
                if (dexFile != null) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DexFile: ");
                    sb.append(dexFile.getName());
                    BdpLogger.d(str, StringBuilderCache.release(sb));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "pri3dexfil3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.d(TAG, "printDexFiles  error");
        }
    }

    public static Field getField(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                    return declaredField;
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static class ReflectionUtils {
        public static Object getField(Object obj, Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        }

        public static void setField(Object obj, Class<?> cls, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        }
    }

    public static Method getAccessibleMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isPublic(cls.getModifiers())) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod;
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "gacc4met", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static boolean resumeInjection(Context context, String str, String[] strArr) {
        try {
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) InjectionUtils.class.getClassLoader();
            if (baseDexClassLoader == null) {
                return false;
            }
            BdpLogger.d(TAG, "resumeInjection");
            Object pathList = getPathList(baseDexClassLoader);
            resumeDexInject(context, baseDexClassLoader, pathList, str);
            resumeSoInject(context, baseDexClassLoader, pathList, strArr);
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("After resume injection: ");
            sb.append(baseDexClassLoader);
            BdpLogger.e(str2, StringBuilderCache.release(sb));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "res3inj1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean startInjection(Context context, String str, String[] strArr) {
        try {
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) InjectionUtils.class.getClassLoader();
            if (baseDexClassLoader == null) {
                return false;
            }
            BdpLogger.i(TAG, "startInjection");
            Object pathList = getPathList(baseDexClassLoader);
            startDexInject(context, baseDexClassLoader, pathList, str);
            startSoInject(context, baseDexClassLoader, pathList, strArr);
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("After injection: ");
            sb.append(baseDexClassLoader);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
            printDexFiles(baseDexClassLoader);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.inj", "stinj1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void resumeDexInject(Context context, BaseDexClassLoader baseDexClassLoader, Object obj, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (context != null && baseDexClassLoader != null && obj != null && !str.isEmpty()) {
            DexClassLoader dexClassLoader = new DexClassLoader(str, context.getCodeCacheDir().getPath(), str, baseDexClassLoader);
            Object[] objArr = (Object[]) getDexElements(obj);
            Object[] objArr2 = (Object[]) getDexElements(getPathList(dexClassLoader));
            int length = objArr.length;
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                int i2 = 0;
                while (true) {
                    if (i2 < objArr2.length) {
                        if (!objArr2[i2].toString().equals(objArr[i].toString())) {
                            i2++;
                        }
                    } else {
                        arrayList.add(objArr[i]);
                        break;
                    }
                }
            }
            ReflectionUtils.setField(obj, obj.getClass(), "dexElements", arrayList.toArray(objArr2));
        }
    }

    public static void startDexInject(Context context, BaseDexClassLoader baseDexClassLoader, Object obj, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object objCreatePathClassLoader;
        if (context != null && baseDexClassLoader != null && obj != null && !str.isEmpty()) {
            int i = Build.VERSION.SDK_INT;
            String path = context.getCodeCacheDir().getPath();
            new File(str).setReadOnly();
            if (i < 31) {
                BdpLogger.i(TAG, "creating classloader using the old method");
                objCreatePathClassLoader = new DexClassLoader(str, path, str, baseDexClassLoader);
            } else {
                BdpLogger.i(TAG, "creating classloader using the new method");
                objCreatePathClassLoader = createPathClassLoader(str);
            }
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create classloader -->");
            sb.append(objCreatePathClassLoader);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
            Object[] objArr = (Object[]) getDexElements(obj);
            Object[] objArr2 = (Object[]) getDexElements(getPathList(objCreatePathClassLoader));
            ArrayList arrayList = new ArrayList(objArr.length + objArr2.length);
            for (Object obj2 : objArr) {
                arrayList.add(obj2);
            }
            for (int i2 = 0; i2 < objArr2.length; i2++) {
                int i3 = 0;
                while (true) {
                    if (i3 < objArr.length) {
                        if (!objArr2[i2].toString().equals(objArr[i3].toString())) {
                            i3++;
                        }
                    } else {
                        arrayList.add(objArr2[i2]);
                        break;
                    }
                }
            }
            ReflectionUtils.setField(obj, obj.getClass(), "dexElements", arrayList.toArray(objArr));
        }
    }

    public static void startSoInject(Context context, BaseDexClassLoader baseDexClassLoader, Object obj, String[] strArr) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field declaredField = obj.getClass().getDeclaredField("nativeLibraryDirectories");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        if (list.size() >= strArr.length) {
            for (int i = 0; i < strArr.length; i++) {
                if (((File) list.get(i)).getPath().equals(strArr[i])) {
                }
            }
            return;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new File(str));
        }
        list.addAll(0, arrayList);
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (Build.VERSION.SDK_INT < 26) {
                Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$Element").getDeclaredConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                declaredConstructor.setAccessible(true);
                objArr[i2] = declaredConstructor.newInstance(arrayList.get(i2), Boolean.TRUE, null, null);
            } else {
                Constructor declaredConstructor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$NativeLibraryElement").getDeclaredConstructor(File.class);
                declaredConstructor2.setAccessible(true);
                objArr[i2] = declaredConstructor2.newInstance(arrayList.get(i2));
            }
        }
        Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryPathElements");
        declaredField2.setAccessible(true);
        Object[] objArr2 = (Object[]) declaredField2.get(obj);
        ArrayList arrayList2 = new ArrayList(objArr2.length + size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(objArr[i3]);
        }
        for (Object obj2 : objArr2) {
            arrayList2.add(obj2);
        }
        declaredField2.set(obj, arrayList2.toArray(objArr2));
    }

    public static void resumeSoInject(Context context, BaseDexClassLoader baseDexClassLoader, Object obj, String[] strArr) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field declaredField = obj.getClass().getDeclaredField("nativeLibraryDirectories");
        declaredField.setAccessible(true);
        ListIterator listIterator = ((List) declaredField.get(obj)).listIterator();
        while (true) {
            int i = 0;
            if (!listIterator.hasNext()) {
                break;
            }
            String path = ((File) listIterator.next()).getPath();
            while (true) {
                if (i >= strArr.length) {
                    break;
                }
                if (path.equals(strArr[i])) {
                    listIterator.remove();
                    break;
                }
                i++;
            }
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new File(str));
        }
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (Build.VERSION.SDK_INT < 26) {
                Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$Element").getDeclaredConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                declaredConstructor.setAccessible(true);
                objArr[i2] = declaredConstructor.newInstance(arrayList.get(i2), Boolean.TRUE, null, null);
            } else {
                Constructor declaredConstructor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$NativeLibraryElement").getDeclaredConstructor(File.class);
                declaredConstructor2.setAccessible(true);
                objArr[i2] = declaredConstructor2.newInstance(arrayList.get(i2));
            }
        }
        Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryPathElements");
        declaredField2.setAccessible(true);
        Object[] objArr2 = (Object[]) declaredField2.get(obj);
        ArrayList arrayList2 = new ArrayList(objArr2.length);
        for (int i3 = 0; i3 < objArr2.length; i3++) {
            for (int i4 = 0; i4 < size; i4++) {
                objArr[i4].toString().equals(objArr2[i3].toString());
            }
            arrayList2.add(objArr2[i3]);
        }
        declaredField2.set(obj, arrayList2.toArray(objArr2));
    }
}
