package com.bytedance.common.profilesdk;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes3.dex */
public class AppContext {
    public static Context sAppContext;
    public static WeakReference<List<String>> sDexClassNames;
    public static String sInstructionSet;
    public static String sPackageDexPath;
    public static String sPackageName;

    public static Context getApplicationContext() {
        return getContext().getApplicationContext();
    }

    public static File getCacheDir() {
        return getContext().getCodeCacheDir();
    }

    public static Context getContext() {
        Context context = sAppContext;
        if (context != null) {
            return context;
        }
        throw new RuntimeException("Please make sure Deximage.init(...) first");
    }

    public static File getExternalCachecDir() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(getContext());
    }

    public static String getPackageDexPath() {
        if (sPackageDexPath == null) {
            sPackageDexPath = getContext().getPackageCodePath();
        }
        return sPackageDexPath;
    }

    public static String getPackageName() {
        if (sPackageName == null) {
            sPackageName = getContext().getPackageName();
        }
        return sPackageName;
    }

    public static File getProfilesDir() {
        File file = new File(getCacheDir(), "app_profiles");
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public static List<String> getDexClassNames() {
        WeakReference<List<String>> weakReference = sDexClassNames;
        if (weakReference == null) {
            List<String> listDumpClassesFromDexFile = DexImageLoader.dumpClassesFromDexFile(getPackageDexPath(), false);
            sDexClassNames = new WeakReference<>(listDumpClassesFromDexFile);
            return listDumpClassesFromDexFile;
        }
        List<String> list = weakReference.get();
        if (list != null) {
            return list;
        }
        List<String> listDumpClassesFromDexFile2 = DexImageLoader.dumpClassesFromDexFile(getPackageDexPath(), false);
        sDexClassNames = new WeakReference<>(listDumpClassesFromDexFile2);
        return listDumpClassesFromDexFile2;
    }

    public static String getInstructionSet() throws NoSuchMethodException, SecurityException {
        if (sInstructionSet == null) {
            try {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]);
                declaredMethod.setAccessible(true);
                sInstructionSet = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.AppContext", "getInstructionSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return sInstructionSet;
    }

    public static String getPackageImagePath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new File(getPackageDexPath()).getParentFile().getAbsolutePath());
        sb.append("/oat/");
        sb.append(getInstructionSet());
        sb.append("/base.art");
        return StringBuilderCache.release(sb);
    }

    public static String getPackageOdexPath() {
        getContext().getPackageCodePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new File(getPackageDexPath()).getParentFile().getAbsolutePath());
        sb.append("/oat/");
        sb.append(getInstructionSet());
        sb.append("/base.odex");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (sAppContext == null) {
            if (context instanceof Application) {
                sAppContext = context;
            } else if (context.getApplicationContext() != null) {
                sAppContext = context.getApplicationContext();
            } else {
                Logger.w("Context.getApplicationContext() return null, cache Context");
                sAppContext = context;
            }
        }
    }
}
