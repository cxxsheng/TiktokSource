package com.ttnet.org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.compat.ApiHelperForO;
import com.ttnet.org.chromium.build.BuildConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class BundleUtils {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Boolean sIsBundle;
    public static SplitCompatClassLoader sSplitCompatClassLoaderInstance;
    public static ArrayList<String> sSplitsToRestore;
    public static final Object sSplitLock = new Object();
    public static final RenamedSimpleArrayMap<String, ClassLoader> sCachedClassLoaders = new RenamedSimpleArrayMap<>();
    public static final Map<String, ClassLoader> sInflationClassLoaders = Collections.synchronizedMap(new RenamedArrayMap());

    public static Context createIsolatedSplitContext(Context context, String str) {
        return context;
    }

    public static String getNativeLibraryPath(String str, String str2) {
        return "";
    }

    public static Object getSplitContextLock() {
        return sSplitLock;
    }

    public static boolean isolatedSplitsEnabled() {
        return BuildConfig.ISOLATED_SPLITS_ENABLED;
    }

    public static boolean isBundleForNative() {
        return isBundle();
    }

    public static class SplitCompatClassLoader extends ClassLoader {
        public SplitCompatClassLoader() {
            super(ContextUtils.getApplicationContext().getClassLoader());
        }

        private void restoreSplitsClassLoaders() {
            Iterator<String> it = BundleUtils.sSplitsToRestore.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!BundleUtils.sInflationClassLoaders.containsKey(next)) {
                    BundleUtils.registerSplitClassLoaderForInflation(next);
                }
            }
            BundleUtils.sSplitsToRestore = null;
        }

        private Class<?> checkSplitsClassLoaders(String str) {
            Iterator<ClassLoader> it = BundleUtils.sInflationClassLoaders.values().iterator();
            while (it.hasNext()) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(it.next(), str);
                } catch (ClassNotFoundException unused) {
                }
            }
            return null;
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String str) throws ClassNotFoundException {
            Class<?> clsCheckSplitsClassLoaders = checkSplitsClassLoaders(str);
            if (clsCheckSplitsClassLoaders != null) {
                return clsCheckSplitsClassLoaders;
            }
            if (BundleUtils.sSplitsToRestore != null && !str.startsWith("android.")) {
                restoreSplitsClassLoaders();
                Class<?> clsCheckSplitsClassLoaders2 = checkSplitsClassLoaders(str);
                if (clsCheckSplitsClassLoaders2 != null) {
                    return clsCheckSplitsClassLoaders2;
                }
            }
            throw new ClassNotFoundException(str);
        }
    }

    public static ClassLoader getSplitCompatClassLoader() {
        if (sSplitCompatClassLoaderInstance == null) {
            sSplitCompatClassLoaderInstance = new SplitCompatClassLoader();
        }
        return sSplitCompatClassLoaderInstance;
    }

    public static boolean isBundle() {
        if (!BuildConfig.BUNDLES_SUPPORTED) {
            return false;
        }
        return sIsBundle.booleanValue();
    }

    public static String getNativeLibraryPath(String str) {
        return getNativeLibraryPath(str, "");
    }

    public static void setIsBundle(boolean z) {
        sIsBundle = Boolean.valueOf(z);
    }

    public static void restoreLoadedSplits(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        sSplitsToRestore = bundle.getStringArrayList("split_compat_loaded_splits");
    }

    public static boolean isApplicationContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Application) {
                return true;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return false;
    }

    public static ClassLoader registerSplitClassLoaderForInflation(String str) {
        Map<String, ClassLoader> map = sInflationClassLoaders;
        ClassLoader classLoader = map.get(str);
        if (classLoader == null) {
            Context applicationContext = ContextUtils.getApplicationContext();
            createIsolatedSplitContext(applicationContext, str);
            ClassLoader classLoader2 = applicationContext.getClassLoader();
            map.put(str, classLoader2);
            return classLoader2;
        }
        return classLoader;
    }

    public static void saveLoadedSplits(Bundle bundle) {
        bundle.putStringArrayList("split_compat_loaded_splits", new ArrayList<>(sInflationClassLoaders.keySet()));
    }

    public static boolean canLoadClass(ClassLoader classLoader, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, classLoader);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Context createContextForInflation(Context context, String str) {
        if (!isIsolatedSplitInstalled(context, str)) {
            return context;
        }
        final ClassLoader classLoaderRegisterSplitClassLoaderForInflation = registerSplitClassLoaderForInflation(str);
        return new ContextWrapper(context) { // from class: com.ttnet.org.chromium.base.BundleUtils.1
            @Override // android.content.ContextWrapper, android.content.Context
            public ClassLoader getClassLoader() {
                return classLoaderRegisterSplitClassLoaderForInflation;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public Object getSystemService(String str2) {
                Object systemService = super.getSystemService(str2);
                if ("layout_inflater".equals(str2)) {
                    return ((LayoutInflater) systemService).cloneInContext(this);
                }
                return systemService;
            }
        };
    }

    public static boolean isIsolatedSplitInstalled(Context context, String str) {
        String[] splitNames;
        if (Build.VERSION.SDK_INT < 26 || (splitNames = ApiHelperForO.getSplitNames(context.getApplicationInfo())) == null || !Arrays.asList(splitNames).contains(str)) {
            return false;
        }
        return true;
    }

    public static void checkContextClassLoader(Context context, Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ClassLoader classLoader = activity.getClass().getClassLoader();
        if (classLoader != context.getClassLoader()) {
            Log.w("BundleUtils", "Mismatched ClassLoaders between Activity and context (fixing): %s", activity.getClass());
            replaceClassLoader(context, classLoader);
        }
    }

    public static Object newInstance(Context context, String str) {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext != null && canLoadClass(applicationContext.getClassLoader(), str)) {
            context = applicationContext;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), str).newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static void replaceClassLoader(Context context, ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        try {
            Field declaredField = context.getClass().getDeclaredField("mClassLoader");
            declaredField.setAccessible(true);
            declaredField.set(context, classLoader);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Error setting ClassLoader.", e);
        }
    }

    public static String getSplitApkLibraryPath(String str, String str2) {
        ApplicationInfo applicationInfo;
        String[] splitNames;
        int iBinarySearch;
        if (Build.VERSION.SDK_INT < 26 || (splitNames = ApiHelperForO.getSplitNames((applicationInfo = ContextUtils.getApplicationContext().getApplicationInfo()))) == null || (iBinarySearch = Arrays.binarySearch(splitNames, str2)) < 0) {
            return null;
        }
        try {
            String str3 = (String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(applicationInfo.splitSourceDirs[iBinarySearch]);
            sb.append("!/lib/");
            sb.append(str3);
            sb.append("/");
            sb.append(System.mapLibraryName(str));
            return StringBuilderCache.release(sb);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
