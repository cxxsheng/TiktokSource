package com.bytedance.mira.plugin.trip.zootopia;

import X.C1278600jGh;
import X.C21733819uv;
import X.C21734019ux;
import X.C21735019v7;
import X.C21735119v8;
import X.InterfaceC21734419v1;
import X.InterfaceC21735419vB;
import X.InterfaceC21735519vC;
import android.app.LoadedApk;
import android.app.ResourcesManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.res.ApkAssets;
import android.content.res.AssetManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.shadowhook.ShadowHook;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class Zootopia {
    public static volatile InterfaceC21735519vC resourceCacheManager;
    public static String sFakeApkPath;
    public static volatile boolean sInit;
    public static volatile boolean sInitResult;
    public static volatile C21735119v8 sParams;
    public static volatile InterfaceC21734419v1 sReporter;
    public static volatile boolean sStartHookInit;
    public static volatile boolean sStartHookResult;

    public static void m1() {
    }

    public static void m2() {
    }

    public static native void native_disable_run_java_method(Object obj);

    public static native void native_force_final_java_field(Object obj);

    public static native void native_force_true_java_method(Object obj);

    public static native void native_init(String str, String str2, String str3, int i, long j);

    public static native void native_log(String str);

    public static native boolean native_start_hook();

    public static native boolean native_stop_hook();

    public static String getFakeApkPath() {
        return sFakeApkPath;
    }

    public static boolean startHook() {
        return startHook(false);
    }

    public static boolean disableScheduleApplicationInfoChangedUsed() {
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        try {
            native_disable_run_java_method(C21733819uv.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$ApplicationThread"), "scheduleApplicationInfoChanged", ApplicationInfo.class));
            return true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disableScheduleApplicationInfoChangedUsed err:");
            sb.append(Log.getStackTraceString(th));
            printALog(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean disableUpdateApplicationInfoUsed() {
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        try {
            native_disable_run_java_method(C21733819uv.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.LoadedApk"), "updateApplicationInfo", ApplicationInfo.class, List.class));
            return true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disableUpdateApplicationInfoUsed err:");
            sb.append(Log.getStackTraceString(th));
            printALog(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean doHookWithLock() {
        if ((sParams.LIZLLL != 0 || sParams.LIZJ == null) && !native_start_hook()) {
            report("native_start_hook err.", null);
            return false;
        }
        try {
            return loadAndInjectAndRefereshWithLock();
        } catch (Throwable th) {
            report("loadAndInjectAndRefereshWithLock err.", th);
            return false;
        }
    }

    public static boolean forceFinalLoadedApkApplicationInfo() {
        try {
            native_force_final_java_field(C21733819uv.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.LoadedApk"), "mApplicationInfo"));
            return true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceFinalLoadedApkApplicationInfo err:");
            sb.append(Log.getStackTraceString(th));
            printALog(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean forceTrueIsLoadedApkResourceDirsUpToDate() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            native_force_true_java_method(C21733819uv.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread"), "isLoadedApkResourceDirsUpToDate", LoadedApk.class, ApplicationInfo.class));
            return true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceTrueIsLoadedApkResourceDirsUpToDate err:");
            sb.append(Log.getStackTraceString(th));
            printALog(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean loadAndInjectAndRefereshWithLock() {
        String fakeApkPath;
        if (sParams != null && sParams.LIZ != null) {
            if (sParams.LIZLLL == 0) {
                if (sParams.LIZJ != null) {
                    fakeApkPath = sParams.LIZJ;
                } else {
                    fakeApkPath = getFakeApkPath();
                }
                return resourceCacheManager.LIZ(sParams.LIZ, fakeApkPath);
            }
            return resourceCacheManager.LIZ(sParams.LIZ, sParams.LIZIZ);
        }
        return false;
    }

    public static void printALog(String str) {
        native_log(str);
    }

    public static boolean init(C21735119v8 c21735119v8) {
        return init(false, c21735119v8);
    }

    public static boolean startHook(boolean z) {
        if (sInit && sInitResult) {
            if (!sStartHookInit || z) {
                synchronized (Zootopia.class) {
                    if (!sStartHookInit || z) {
                        sStartHookResult = doHookWithLock();
                        sStartHookInit = true;
                    }
                }
            }
            return sStartHookResult;
        }
        return false;
    }

    public static boolean initWithLock(C21735119v8 c21735119v8) throws IOException {
        boolean z;
        long jLastModified;
        File file;
        boolean z2;
        C21734019ux c21734019ux;
        C21735019v7 c21735019v7;
        C21735019v7 c21735019v72;
        C21735019v7 c21735019v73;
        if (c21735119v8 == null || c21735119v8.LIZ == null) {
            return false;
        }
        sParams = c21735119v8;
        sReporter = c21735119v8.LJ;
        if (sParams.LIZLLL == 0 && sParams.LIZJ == null) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC21735419vB interfaceC21735419vB = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c21735119v8.LIZ));
            sb.append(File.separator);
            sb.append("base-1.apk.fake");
            String strRelease = StringBuilderCache.release(sb);
            File file2 = new File(strRelease);
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (Exception e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Zootopia#initWithLock err, fakeApkFile=");
                    sb2.append(strRelease);
                    sb2.append(", is createNewFile failed.");
                    report(StringBuilderCache.release(sb2), e);
                    return false;
                }
            }
            file = new File(c21735119v8.LIZIZ);
            jLastModified = file.lastModified();
            file2.setLastModified(jLastModified);
            sFakeApkPath = strRelease;
        } else {
            jLastModified = -1;
            file = null;
        }
        if (sParams.LIZLLL == 0 && sParams.LIZJ != null) {
            z2 = true;
        } else {
            z2 = false;
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("zootopia");
                if (file == null) {
                    file = new File(c21735119v8.LIZIZ);
                }
                if (jLastModified <= 0) {
                    jLastModified = file.lastModified();
                }
                init(sParams.LIZIZ, null, c21735119v8.LIZJ, c21735119v8.LIZLLL, jLastModified + 1024);
            } catch (Throwable th) {
                report("Zootopia#initWithLock err, loadLibrary is err.", th);
                return false;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i <= 25) {
            c21734019ux = new C21734019ux() { // from class: X.19ut
                public static final Method LIZJ;
                public static final Class LJ;
                public static final Constructor<?> LJFF;
                public static final Method LIZIZ = C21733819uv.LIZJ(AssetManager.class, "addAssetPath", String.class);
                public static final Field LIZLLL = C21733819uv.LIZIZ(AssetManager.class, "mStringBlocks");
                public static final Method LJI = C21733819uv.LIZJ(AssetManager.class, "getStringBlockCount", new Class[0]);
                public static final Method LJII = C21733819uv.LIZJ(AssetManager.class, "getNativeStringBlock", Integer.TYPE);

                /* JADX WARN: Multi-variable type inference failed */
                static {
                    boolean z3;
                    Method methodLIZJ;
                    Constructor<?> constructorLIZ;
                    try {
                        C21733819uv.LIZJ(AssetManager.class, "makeStringBlocks", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("[Landroid.content.res.StringBlock;"));
                    } catch (Throwable unused) {
                    }
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 <= 23) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Class cls = null;
                    if (z3) {
                        methodLIZJ = C21733819uv.LIZJ(AssetManager.class, "addAssetPathNative", String.class);
                    } else if (i2 >= 24 && i2 <= 25) {
                        methodLIZJ = C21733819uv.LIZJ(AssetManager.class, "addAssetPathNative", String.class, Boolean.TYPE);
                    } else {
                        methodLIZJ = null;
                    }
                    LIZJ = methodLIZJ;
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.StringBlock");
                        cls = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                        constructorLIZ = C21733819uv.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, Long.TYPE, Boolean.TYPE);
                    } catch (Throwable unused2) {
                        constructorLIZ = cls;
                    }
                    LJ = cls;
                    LJFF = constructorLIZ;
                }

                public final boolean LIZLLL(AssetManager assetManager) {
                    Method method;
                    Class cls;
                    int length;
                    if (assetManager == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("AndroidResourcesManagerV1 >>> makeStringBlocks err, manager is null. manager=");
                        sb3.append(assetManager);
                        LIZIZ(StringBuilderCache.release(sb3), null);
                        return false;
                    }
                    Field field = LIZLLL;
                    if (field != null && (method = LJI) != null && (cls = LJ) != null && LJII != null && LJFF != null) {
                        try {
                            Object obj = field.get(assetManager);
                            if (obj != null) {
                                length = Array.getLength(obj);
                            } else {
                                length = 0;
                            }
                            int iIntValue = ((Integer) method.invoke(assetManager, new Object[0])).intValue();
                            Object objNewInstance = Array.newInstance((Class<?>) cls, iIntValue);
                            for (int i2 = 0; i2 < iIntValue; i2++) {
                                if (i2 < length) {
                                    Array.set(objNewInstance, i2, Array.get(obj, i2));
                                } else {
                                    Array.set(objNewInstance, i2, LJFF.newInstance(Long.valueOf(((Long) LJII.invoke(assetManager, Integer.valueOf(i2))).longValue()), Boolean.TRUE));
                                }
                            }
                            LIZLLL.set(assetManager, objNewInstance);
                            return true;
                        } catch (Throwable th2) {
                            LIZIZ("AndroidResourcesManagerV1 >>> makeStringBlocks err, real invoke addAssetsPath err.", th2);
                            return false;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AndroidResourcesManagerV1 >>> makeStringBlocks err, method or field is null.  sStringBlocksField=");
                    sb4.append(field);
                    sb4.append(", sGetStringBlockCountMethod=");
                    sb4.append(LJI);
                    sb4.append(", sStringBlockClazz=");
                    sb4.append(LJ);
                    sb4.append(", sGetNativeStringBlock=");
                    sb4.append(LJII);
                    sb4.append(", sStringBlockConstructor=");
                    sb4.append(LJFF);
                    LIZIZ(StringBuilderCache.release(sb4), null);
                    return false;
                }

                public final boolean LIZJ(AssetManager assetManager, String str) {
                    if (assetManager != null && str != null) {
                        Method method = LIZIZ;
                        if (method == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AndroidResourcesManagerV1 >>> addAssetPathWith err, method or field is null. sAddAssetPathMethod=");
                            sb3.append(method);
                            LIZIZ(StringBuilderCache.release(sb3), null);
                            return false;
                        }
                        try {
                            synchronized (assetManager) {
                                int iIntValue = ((Integer) method.invoke(assetManager, str)).intValue();
                                if (iIntValue > 0) {
                                    return true;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("AndroidResourcesManagerV1 >>> addAssetPathWith err, real invoke addAssetsPath err. , manager=");
                                sb4.append(assetManager);
                                sb4.append(", cookie=");
                                sb4.append(iIntValue);
                                LIZIZ(StringBuilderCache.release(sb4), null);
                                return false;
                            }
                        } catch (Throwable th2) {
                            LIZIZ("AndroidResourcesManagerV1 >>> addAssetPathWith err, real invoke addAssetsPath err.", th2);
                            return false;
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("AndroidResourcesManagerV1 >>> addAssetPathWith err, manager or path is null. manager=");
                    sb5.append(assetManager);
                    sb5.append(", path=");
                    sb5.append(str);
                    LIZIZ(StringBuilderCache.release(sb5), null);
                    return false;
                }

                @Override // X.InterfaceC21734119uy
                public final boolean LIZ(AssetManager assetManager, String str) {
                    int iIntValue;
                    if (assetManager != null && str != null) {
                        Method method = LIZJ;
                        if (method == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AndroidResourcesManagerV1 >>> addAssetPathWith err, method or field is null.  sAddAssetPathNativeMethod=");
                            sb3.append(method);
                            LIZIZ(StringBuilderCache.release(sb3), null);
                        } else {
                            try {
                                synchronized (assetManager) {
                                    int i2 = Build.VERSION.SDK_INT;
                                    if (i2 <= 23) {
                                        iIntValue = ((Integer) method.invoke(assetManager, str)).intValue();
                                    } else if (i2 <= 25) {
                                        iIntValue = ((Integer) method.invoke(assetManager, str, Boolean.FALSE)).intValue();
                                    } else {
                                        iIntValue = 0;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("AndroidResourcesManagerV1 >>> addAssetPathNative err, real invoke addAssetsPath err. , manager=");
                                        sb4.append(assetManager);
                                        sb4.append(", cookie=");
                                        sb4.append(iIntValue);
                                        LIZIZ(StringBuilderCache.release(sb4), null);
                                    }
                                    if (iIntValue > 0) {
                                        if (LIZLLL(assetManager)) {
                                            return true;
                                        }
                                    } else {
                                        StringBuilder sb42 = StringBuilderCache.get();
                                        sb42.append("AndroidResourcesManagerV1 >>> addAssetPathNative err, real invoke addAssetsPath err. , manager=");
                                        sb42.append(assetManager);
                                        sb42.append(", cookie=");
                                        sb42.append(iIntValue);
                                        LIZIZ(StringBuilderCache.release(sb42), null);
                                    }
                                }
                            } catch (Throwable th2) {
                                LIZIZ("AndroidResourcesManagerV1 >>> addAssetPathNative err, real invoke addAssetsPath err.", th2);
                            }
                        }
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("AndroidResourcesManagerV1 >>> addAssetPathWith err, manager or path is null. manager=");
                        sb5.append(assetManager);
                        sb5.append(", path=");
                        sb5.append(str);
                        LIZIZ(StringBuilderCache.release(sb5), null);
                    }
                    if (LIZJ(assetManager, str)) {
                        return true;
                    }
                    return false;
                }
            };
        } else {
            c21734019ux = new C21734019ux() { // from class: X.19uu
                public static final Method LIZIZ = C21733819uv.LIZJ(AssetManager.class, "addAssetPath", String.class);

                @Override // X.InterfaceC21734119uy
                public final boolean LIZ(AssetManager assetManager, String str) {
                    if (assetManager != null && str != null) {
                        Method method = LIZIZ;
                        if (method == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AndroidResourcesManagerV2 >>> addAssetPathWith err, method or field is null. sAddAssetPathMethod=");
                            sb3.append(method);
                            LIZIZ(StringBuilderCache.release(sb3), null);
                            return false;
                        }
                        try {
                            synchronized (assetManager) {
                                int iIntValue = ((Integer) method.invoke(assetManager, str)).intValue();
                                if (iIntValue <= 0) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("AndroidResourcesManagerV2 >>> addAssetPathWith err, real invoke addAssetsPath err. cookie=");
                                    sb4.append(iIntValue);
                                    LIZIZ(StringBuilderCache.release(sb4), null);
                                    return false;
                                }
                                return true;
                            }
                        } catch (Throwable th2) {
                            LIZIZ("AndroidResourcesManagerV2 >>> addAssetPathWith err, real invoke addAssetsPath err.", th2);
                            return false;
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("AndroidResourcesManagerV2 >>> addAssetPathWith err, manager or path is null. manager=");
                    sb5.append(assetManager);
                    sb5.append(", path=");
                    sb5.append(str);
                    LIZIZ(StringBuilderCache.release(sb5), null);
                    return false;
                }
            };
        }
        c21734019ux.LIZ = sReporter;
        if (i <= 23) {
            if (c21735119v8.LIZLLL == 0) {
                c21735019v73 = new C21735019v7() { // from class: X.19vH
                    public static final Object LIZLLL;
                    public static final Object LJ;
                    public static final Field LJFF;
                    public static final Field LJI;

                    static {
                        Field fieldLIZIZ;
                        Field fieldLIZIZ2 = C21733819uv.LIZIZ(ResourcesManager.class, "mActiveResources");
                        LJI = C21733819uv.LIZIZ(LoadedApk.class, "mSplitResDirs");
                        LJ = C21733819uv.LIZLLL(fieldLIZIZ2, ResourcesManager.getInstance());
                        LIZLLL = ResourcesManager.getInstance();
                        try {
                            fieldLIZIZ = C21733819uv.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl"), "mPackageInfo");
                        } catch (Exception unused) {
                            fieldLIZIZ = null;
                        }
                        LJFF = fieldLIZIZ;
                    }

                    @Override // X.InterfaceC21735519vC
                    public final boolean LIZ(Context context, String str) throws IllegalAccessException, IllegalArgumentException {
                        Field field;
                        Object obj;
                        Resources resources;
                        AssetManager assets;
                        Context baseContext;
                        if (context != null && !TextUtils.isEmpty(str)) {
                            Field field2 = LJFF;
                            if (field2 != null && (field = LJI) != null && (obj = LIZLLL) != null) {
                                AssetManager assets2 = context.getResources().getAssets();
                                boolean zLIZIZ = LIZIZ(assets2, str);
                                if (!zLIZIZ) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("ResourceAppendCacheManagerV1 >>> refreshCache err, addAssetPathWith is failed (Step1). assetManager=");
                                    sb3.append(assets2);
                                    sb3.append(", path=");
                                    sb3.append(str);
                                    LIZJ(StringBuilderCache.release(sb3), null);
                                    InterfaceC21735419vB interfaceC21735419vB2 = this.LIZJ;
                                    if (interfaceC21735419vB2 != null) {
                                        str = interfaceC21735419vB2.LIZ();
                                    } else {
                                        str = null;
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        zLIZIZ = LIZIZ(assets2, str);
                                    }
                                    if (!zLIZIZ) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("ResourceAppendCacheManagerV1 >>> refreshCache err, addAssetPathWith is failed (Step2). assetManager=");
                                        sb4.append(assets2);
                                        sb4.append(", path=");
                                        sb4.append(str);
                                        LIZJ(StringBuilderCache.release(sb4), null);
                                        return false;
                                    }
                                }
                                while ((context instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context).getBaseContext()) != null) {
                                    context = baseContext;
                                }
                                Object obj2 = field2.get(context);
                                Object obj3 = field.get(obj2);
                                if (obj3 instanceof String[]) {
                                    HashSet hashSet = new HashSet(Arrays.asList((Object[]) obj3));
                                    hashSet.add(str);
                                    field.set(obj2, hashSet.toArray(new String[0]));
                                } else {
                                    field.set(obj2, new String[]{str});
                                }
                                Object obj4 = LJ;
                                if (obj4 == null) {
                                    return true;
                                }
                                synchronized (obj) {
                                    for (Reference reference : ((ArrayMap) obj4).values()) {
                                        if (reference != null && (resources = (Resources) reference.get()) != null && (assets = resources.getAssets()) != null && !LIZIZ(assets, str)) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("ResourceAppendCacheManagerV1 >>> refreshCache err, mActiveResources's addAssetPathWith is failed. assetManager=");
                                            sb5.append(assets);
                                            sb5.append(", path=");
                                            sb5.append(str);
                                            LIZJ(StringBuilderCache.release(sb5), null);
                                            return false;
                                        }
                                    }
                                    return true;
                                }
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("ResourceAppendCacheManagerV1 >>> refreshCache err, method or filed is null., sPackageInfoField=");
                            sb6.append(field2);
                            sb6.append(", sSplitResDirsField=");
                            sb6.append(LJI);
                            sb6.append(", mLock=");
                            sb6.append(LIZLLL);
                            LIZJ(StringBuilderCache.release(sb6), null);
                            return false;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("ResourceAppendCacheManagerV1 >>> refreshCache err, context or path is null. context=");
                        sb7.append(context);
                        sb7.append(", path=");
                        sb7.append(str);
                        sb7.append(". ");
                        LIZJ(StringBuilderCache.release(sb7), null);
                        return false;
                    }
                };
            } else {
                c21735019v73 = new C21735019v7() { // from class: X.19vI
                    public static final Field LJFF = C21733819uv.LIZIZ(Resources.class, "mAccessLock");
                    public static final Field LJI = C21733819uv.LIZIZ(Resources.class, "mAssets");
                    public static final Object LJ = C21733819uv.LIZLLL(C21733819uv.LIZIZ(ResourcesManager.class, "mActiveResources"), ResourcesManager.getInstance());
                    public static final Object LIZLLL = ResourcesManager.getInstance();

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x0091 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x0069 A[SYNTHETIC] */
                    @Override // X.InterfaceC21735519vC
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZ(android.content.Context r8, java.lang.String r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
                        /*
                            Method dump skipped, instructions count: 304
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21736119vI.LIZ(android.content.Context, java.lang.String):boolean");
                    }
                };
            }
            resourceCacheManager = c21735019v73;
        } else if (i <= 27) {
            if (c21735119v8.LIZLLL == 0) {
                c21735019v72 = new C21735019v7() { // from class: X.19vE
                    public static final Object LIZLLL;
                    public static final Object LJ;
                    public static final Field LJFF;
                    public static final Field LJI = C21733819uv.LIZIZ(ResourcesImpl.class, "mAssets");
                    public static final Field LJII;
                    public static final Method LJIIIIZZ;
                    public static final Field LJIIIZ;

                    static {
                        Field fieldLIZIZ;
                        Field fieldLIZIZ2 = C21733819uv.LIZIZ(ResourcesManager.class, "mResourceImpls");
                        LJII = C21733819uv.LIZIZ(LoadedApk.class, "mSplitResDirs");
                        LJIIIIZZ = C21733819uv.LIZJ(ResourcesManager.class, "findKeyForResourceImplLocked", ResourcesImpl.class);
                        LJIIIZ = C21733819uv.LIZIZ(ResourcesKey.class, "mSplitResDirs");
                        LJ = C21733819uv.LIZLLL(fieldLIZIZ2, ResourcesManager.getInstance());
                        LIZLLL = ResourcesManager.getInstance();
                        try {
                            fieldLIZIZ = C21733819uv.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl"), "mPackageInfo");
                        } catch (Exception unused) {
                            fieldLIZIZ = null;
                        }
                        LJFF = fieldLIZIZ;
                    }

                    @Override // X.InterfaceC21735519vC
                    public final boolean LIZ(Context context, String str) throws IllegalAccessException, IllegalArgumentException {
                        Field field;
                        Object obj;
                        Object obj2;
                        String[] strArr;
                        AssetManager assetManager;
                        Context baseContext;
                        if (context != null && !TextUtils.isEmpty(str)) {
                            Field field2 = LJFF;
                            if (field2 != null && (field = LJII) != null && (obj = LIZLLL) != null && LJI != null && LJIIIIZZ != null && LJIIIZ != null) {
                                AssetManager assets = context.getResources().getAssets();
                                boolean zLIZIZ = LIZIZ(assets, str);
                                if (!zLIZIZ) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("ResourceAppendCacheManagerV2 >>> refreshCache err, addAssetPathWith is failed(Step1). assetManager=");
                                    sb3.append(assets);
                                    sb3.append(", path=");
                                    sb3.append(str);
                                    LIZJ(StringBuilderCache.release(sb3), null);
                                    InterfaceC21735419vB interfaceC21735419vB2 = this.LIZJ;
                                    if (interfaceC21735419vB2 != null) {
                                        str = interfaceC21735419vB2.LIZ();
                                    } else {
                                        str = null;
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        zLIZIZ = LIZIZ(assets, str);
                                    }
                                    if (!zLIZIZ) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("ResourceAppendCacheManagerV2 >>> refreshCache err, addAssetPathWith is failed (Step2). assetManager=");
                                        sb4.append(assets);
                                        sb4.append(", path=");
                                        sb4.append(str);
                                        LIZJ(StringBuilderCache.release(sb4), null);
                                        return false;
                                    }
                                }
                                while ((context instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context).getBaseContext()) != null) {
                                    context = baseContext;
                                }
                                Object obj3 = field2.get(context);
                                Object obj4 = field.get(obj3);
                                if (obj4 instanceof String[]) {
                                    HashSet hashSet = new HashSet(Arrays.asList((Object[]) obj4));
                                    hashSet.add(str);
                                    field.set(obj3, hashSet.toArray(new String[0]));
                                } else {
                                    field.set(obj3, new String[]{str});
                                }
                                Object obj5 = LJ;
                                if (obj5 == null) {
                                    return true;
                                }
                                synchronized (obj) {
                                    Iterator it = ((ArrayMap) obj5).entrySet().iterator();
                                    while (it.hasNext()) {
                                        Reference reference = (Reference) ((Map.Entry) it.next()).getValue();
                                        if (reference != null) {
                                            obj2 = reference.get();
                                            if (obj2 != null && (assetManager = (AssetManager) LJI.get(obj2)) != null && !LIZIZ(assetManager, str)) {
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("ResourceAppendCacheManagerV2 >>> refreshCache err, mResourceImpls's addAssetPathWith is failed. assetManager=");
                                                sb5.append(assetManager);
                                                sb5.append(", path=");
                                                sb5.append(str);
                                                LIZJ(StringBuilderCache.release(sb5), null);
                                                return false;
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                        Object objInvoke = LJIIIIZZ.invoke(ResourcesManager.getInstance(), obj2);
                                        if (objInvoke != null) {
                                            Field field3 = LJIIIZ;
                                            Object obj6 = field3.get(objInvoke);
                                            if (obj6 instanceof String[]) {
                                                strArr = (String[]) obj6;
                                            } else {
                                                strArr = new String[0];
                                            }
                                            HashSet hashSet2 = new HashSet(strArr.length + 1);
                                            hashSet2.addAll(Arrays.asList(strArr));
                                            hashSet2.addAll(Arrays.asList(str));
                                            field3.set(objInvoke, (String[]) hashSet2.toArray(new String[0]));
                                        }
                                    }
                                    return true;
                                }
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("ResourceAppendCacheManagerV2 >>> refreshCache err, method or filed is null. sPackageInfoField=");
                            sb6.append(field2);
                            sb6.append(" sSplitResDirsField=");
                            sb6.append(LJII);
                            sb6.append(", mLock=");
                            sb6.append(LIZLLL);
                            sb6.append(", sAssetsFiled=");
                            sb6.append(LJI);
                            sb6.append(", sFindKeyForResourceImplLockedMethod=");
                            sb6.append(LJIIIIZZ);
                            sb6.append(", sResourcesKeySplitResDirsField=");
                            sb6.append(LJIIIZ);
                            LIZJ(StringBuilderCache.release(sb6), null);
                            return false;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("ResourceAppendCacheManagerV2 >>> refreshCache err, context or path is null. context=");
                        sb7.append(context);
                        sb7.append(", path=");
                        sb7.append(str);
                        sb7.append(". ");
                        LIZJ(StringBuilderCache.release(sb7), null);
                        return false;
                    }
                };
            } else {
                c21735019v72 = new C21735019v7() { // from class: X.19vD
                    public static final Object LIZLLL;
                    public static final Object LJ;
                    public static final Object LJFF;
                    public static final Method LJI;
                    public static final Field LJII = C21733819uv.LIZIZ(ResourcesImpl.class, "mAssets");
                    public static final Field LJIIIIZZ = C21733819uv.LIZIZ(ResourcesImpl.class, "mConfiguration");
                    public static final Method LJIIIZ = C21733819uv.LIZJ(ResourcesImpl.class, "updateConfiguration", Configuration.class, DisplayMetrics.class, CompatibilityInfo.class);
                    public static final Field LJIIJ;
                    public static final Method LJIIJJI;

                    static {
                        Object objNewInstance;
                        Method methodLIZJ;
                        Field fieldLIZIZ = C21733819uv.LIZIZ(ResourcesManager.class, "mResourceImpls");
                        LJIIJ = fieldLIZIZ;
                        LJIIJJI = C21733819uv.LIZJ(Resources.class, "getImpl", new Class[0]);
                        LJ = C21733819uv.LIZLLL(fieldLIZIZ, ResourcesManager.getInstance());
                        LIZLLL = ResourcesManager.getInstance();
                        try {
                            objNewInstance = Array.newInstance((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.StringBlock"), 1);
                            methodLIZJ = C21733819uv.LIZJ(AssetManager.class, "makeStringBlocks", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("[Landroid.content.res.StringBlock;"));
                        } catch (Exception unused) {
                            objNewInstance = null;
                            methodLIZJ = null;
                        }
                        LJFF = objNewInstance;
                        LJI = methodLIZJ;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:83:0x00aa A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x0080 A[SYNTHETIC] */
                    @Override // X.InterfaceC21735519vC
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZ(android.content.Context r13, java.lang.String r14) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                        /*
                            Method dump skipped, instructions count: 396
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21735619vD.LIZ(android.content.Context, java.lang.String):boolean");
                    }
                };
            }
            resourceCacheManager = c21735019v72;
        } else {
            if (c21735119v8.LIZLLL == 0) {
                c21735019v7 = new C21735019v7() { // from class: X.19vF
                    public static final Object LIZLLL;
                    public static final Object LJ;
                    public static final Object LJFF;
                    public static final Object LJI;
                    public static final Object LJII;
                    public static final Field LJIIIIZZ;
                    public static final Constructor<?> LJIIIZ;
                    public static final Field LJIIJ;
                    public static final Field LJIIJJI;
                    public static final Method LJIIL;
                    public static final Field LJIILIIL;
                    public static final Field LJIILJJIL;
                    public static final Method LJIILL;
                    public static final Method LJIILLIIL;
                    public static final Method LJIIZILJ;
                    public static final Field LJIJ;
                    public static final Field LJIJI;
                    public static final Method LJIJJ;
                    public static final Field LJIJJLI;

                    static {
                        Field fieldLIZIZ;
                        Constructor<?> constructorLIZ;
                        Field fieldLIZIZ2 = C21733819uv.LIZIZ(ResourcesManager.class, "mCachedApkAssets");
                        LJIIJ = fieldLIZIZ2;
                        Field fieldLIZIZ3 = C21733819uv.LIZIZ(ResourcesManager.class, "mLoadedApkAssets");
                        Field fieldLIZIZ4 = C21733819uv.LIZIZ(ResourcesManager.class, "mResourceImpls");
                        LJIIJJI = fieldLIZIZ4;
                        LJIIL = C21733819uv.LIZJ(AssetManager.class, "ensureOpenLocked", new Class[0]);
                        LJIILIIL = C21733819uv.LIZIZ(AssetManager.class, "mObject");
                        LJIILJJIL = C21733819uv.LIZIZ(AssetManager.class, "mApkAssets");
                        LJIIZILJ = C21733819uv.LIZJ(AssetManager.class, "invalidateCachesLocked", Integer.TYPE);
                        LJIJ = C21733819uv.LIZIZ(LoadedApk.class, "mSplitResDirs");
                        LJIJI = C21733819uv.LIZIZ(ResourcesImpl.class, "mAssets");
                        LJIJJ = C21733819uv.LIZJ(ResourcesManager.class, "findKeyForResourceImplLocked", ResourcesImpl.class);
                        LJIJJLI = C21733819uv.LIZIZ(ResourcesKey.class, "mSplitResDirs");
                        Object objLIZLLL = C21733819uv.LIZLLL(fieldLIZIZ2, ResourcesManager.getInstance());
                        LJFF = objLIZLLL;
                        LJI = C21733819uv.LIZLLL(fieldLIZIZ3, ResourcesManager.getInstance());
                        LJII = C21733819uv.LIZLLL(fieldLIZIZ4, ResourcesManager.getInstance());
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 31 || (i2 == 30 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                            LIZLLL = C21733819uv.LIZLLL(C21733819uv.LIZIZ(ResourcesManager.class, "mLock"), ResourcesManager.getInstance());
                        } else {
                            LIZLLL = ResourcesManager.getInstance();
                        }
                        if (i2 >= 34 || (i2 == 33 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                            LJ = objLIZLLL;
                        } else {
                            LJ = LIZLLL;
                        }
                        try {
                            fieldLIZIZ = C21733819uv.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl"), "mPackageInfo");
                        } catch (Exception unused) {
                            fieldLIZIZ = null;
                        }
                        LJIIIIZZ = fieldLIZIZ;
                        if (C21734319v0.LIZ()) {
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ResourcesManager$ApkKey");
                                Class cls = Boolean.TYPE;
                                constructorLIZ = C21733819uv.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, String.class, cls, cls);
                            } catch (Exception unused2) {
                            }
                        } else {
                            constructorLIZ = null;
                        }
                        LJIIIZ = constructorLIZ;
                        Class cls2 = Long.TYPE;
                        Class cls3 = Boolean.TYPE;
                        Method methodLIZJ = C21733819uv.LIZJ(AssetManager.class, "nativeSetApkAssets", cls2, ApkAssets[].class, cls3);
                        LJIILL = methodLIZJ;
                        if (methodLIZJ != null) {
                            LJIILLIIL = null;
                        } else {
                            LJIILLIIL = C21733819uv.LIZJ(AssetManager.class, "nativeSetApkAssets", cls2, ApkAssets[].class, cls3, cls3);
                        }
                    }

                    public final boolean LIZLLL(AssetManager assetManager, ApkAssets apkAssets) {
                        Field field;
                        ApkAssets[] apkAssetsArr;
                        Method method;
                        Method method2 = LJIIL;
                        if (method2 != null && LJIILIIL != null && (field = LJIILJJIL) != null && LJIIZILJ != null) {
                            Method method3 = LJIILL;
                            if (method3 == null && (method = LJIILLIIL) == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ResourceAppendCacheManagerV3 >>> appendApkAssets err, method or filed is null(secondary)., sNativeSetApkAssetsMethod=");
                                sb3.append(method3);
                                sb3.append(", sNativeSetApkAssetsCompatMethod=");
                                sb3.append(method);
                                LIZJ(StringBuilderCache.release(sb3), null);
                                return false;
                            }
                            synchronized (assetManager) {
                                try {
                                    method2.invoke(assetManager, new Object[0]);
                                    try {
                                        apkAssetsArr = (ApkAssets[]) field.get(assetManager);
                                    } catch (Throwable unused) {
                                        apkAssetsArr = new ApkAssets[0];
                                    }
                                    int length = apkAssetsArr.length;
                                    for (ApkAssets apkAssets2 : apkAssetsArr) {
                                        if (apkAssets2 != null && apkAssets2.getAssetPath().equals(apkAssets.getAssetPath())) {
                                            return true;
                                        }
                                    }
                                    try {
                                        ApkAssets[] apkAssetsArr2 = (ApkAssets[]) Arrays.copyOf(apkAssetsArr, length + 1);
                                        apkAssetsArr2[length] = apkAssets;
                                        LJIILJJIL.set(assetManager, apkAssetsArr2);
                                        try {
                                            long jLongValue = ((Long) LJIILIIL.get(assetManager)).longValue();
                                            Method method4 = LJIILL;
                                            if (method4 != null) {
                                                method4.invoke(assetManager, Long.valueOf(jLongValue), apkAssetsArr2, Boolean.TRUE);
                                            } else {
                                                LJIILLIIL.invoke(assetManager, Long.valueOf(jLongValue), apkAssetsArr2, Boolean.TRUE, Boolean.FALSE);
                                            }
                                            try {
                                                LJIIZILJ.invoke(assetManager, -1);
                                                return true;
                                            } catch (Throwable th2) {
                                                LIZJ("ResourceAppendCacheManagerV3 >>> appendApkAssets err, invoke sInvalidateCachesLockedMethod err.", th2);
                                                return false;
                                            }
                                        } catch (Throwable th3) {
                                            LIZJ("ResourceAppendCacheManagerV3 >>> appendApkAssets err, invoke sNativeSetApkAssetsMethod err.", th3);
                                            return false;
                                        }
                                    } catch (Throwable th4) {
                                        LIZJ("ResourceAppendCacheManagerV3 >>> appendApkAssets err, invoke sApkAssetsField set err.", th4);
                                        return false;
                                    }
                                } catch (Throwable th5) {
                                    LIZJ("ResourceAppendCacheManagerV3 >>> appendApkAssets err, invoke sEnsureOpenLockedMethod err.", th5);
                                    return false;
                                }
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ResourceAppendCacheManagerV3 >>> appendApkAssets err, method or field is null. sEnsureOpenLockedMethod=");
                        sb4.append(method2);
                        sb4.append(", sObjectFiled=");
                        sb4.append(LJIILIIL);
                        sb4.append(", sApkAssetsField=");
                        sb4.append(LJIILJJIL);
                        sb4.append(", sInvalidateCachesLockedMethod=");
                        sb4.append(LJIIZILJ);
                        LIZJ(StringBuilderCache.release(sb4), null);
                        return false;
                    }

                    @Override // X.InterfaceC21735519vC
                    public final boolean LIZ(Context context, String str) throws IllegalAccessException, IllegalArgumentException {
                        Field field;
                        Field field2;
                        Object obj;
                        String[] strArr;
                        AssetManager assetManager;
                        Context baseContext;
                        if (context != null && !TextUtils.isEmpty(str)) {
                            Field field3 = LJIIIIZZ;
                            if (field3 != null && (field = LJIJ) != null && (field2 = LJIILJJIL) != null && LJ != null && LJIIIZ != null && LJFF != null && LJIIJ != null && LIZLLL != null && LJIJI != null && LJIIJJI != null && LJIJJLI != null && LJIJJ != null) {
                                AssetManager assets = context.getResources().getAssets();
                                boolean zLIZIZ = LIZIZ(assets, str);
                                if (!zLIZIZ) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("ResourceAppendCacheManagerV3 >>> refreshCache err, addAssetPathWith is failed. assetManager=");
                                    sb3.append(assets);
                                    sb3.append(", path=");
                                    sb3.append(str);
                                    LIZJ(StringBuilderCache.release(sb3), null);
                                    InterfaceC21735419vB interfaceC21735419vB2 = this.LIZJ;
                                    if (interfaceC21735419vB2 != null) {
                                        str = interfaceC21735419vB2.LIZ();
                                    } else {
                                        str = null;
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        zLIZIZ = LIZIZ(assets, str);
                                    }
                                    if (!zLIZIZ) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("ResourceAppendCacheManagerV3 >>> refreshCache err, addAssetPathWith is failed (Step2). assetManager=");
                                        sb4.append(assets);
                                        sb4.append(", path=");
                                        sb4.append(str);
                                        LIZJ(StringBuilderCache.release(sb4), null);
                                        return false;
                                    }
                                }
                                Context context2 = context;
                                while ((context2 instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context2).getBaseContext()) != null) {
                                    context2 = baseContext;
                                }
                                Object obj2 = field3.get(context2);
                                Object obj3 = field.get(obj2);
                                if (obj3 instanceof String[]) {
                                    HashSet hashSet = new HashSet(Arrays.asList((Object[]) obj3));
                                    hashSet.add(str);
                                    field.set(obj2, hashSet.toArray(new String[0]));
                                } else {
                                    field.set(obj2, new String[]{str});
                                }
                                for (ApkAssets apkAssets : (ApkAssets[]) field2.get(assets)) {
                                    if (str.equals(apkAssets.getAssetPath())) {
                                        synchronized (LJ) {
                                            Constructor<?> constructor = LJIIIZ;
                                            Boolean bool = Boolean.FALSE;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put((ArrayMap) LJFF, constructor.newInstance(str, bool, bool), C465460I6z.LIZ(LJIIJ, apkAssets));
                                        }
                                        Object obj4 = LJII;
                                        if (obj4 == null) {
                                            return true;
                                        }
                                        synchronized (LIZLLL) {
                                            Iterator it = ((ArrayMap) obj4).entrySet().iterator();
                                            while (it.hasNext()) {
                                                Reference reference = (Reference) ((Map.Entry) it.next()).getValue();
                                                if (reference != null) {
                                                    obj = reference.get();
                                                    if (obj != null && (assetManager = (AssetManager) LJIJI.get(obj)) != null && !LIZLLL(assetManager, apkAssets)) {
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("ResourceAppendCacheManagerV3 >>> refreshCache err, mResourceImpls's appendApkAssets is failed. assetManager=");
                                                        sb5.append(assetManager);
                                                        sb5.append(", path=");
                                                        sb5.append(str);
                                                        LIZJ(StringBuilderCache.release(sb5), null);
                                                        return false;
                                                    }
                                                } else {
                                                    obj = null;
                                                }
                                                Object objInvoke = LJIJJ.invoke(ResourcesManager.getInstance(), obj);
                                                if (objInvoke != null) {
                                                    Field field4 = LJIJJLI;
                                                    Object obj5 = field4.get(objInvoke);
                                                    if (obj5 instanceof String[]) {
                                                        strArr = (String[]) obj5;
                                                    } else {
                                                        strArr = new String[0];
                                                    }
                                                    HashSet hashSet2 = new HashSet(strArr.length + 1);
                                                    hashSet2.addAll(Arrays.asList(strArr));
                                                    hashSet2.addAll(Arrays.asList(str));
                                                    field4.set(objInvoke, (String[]) hashSet2.toArray(new String[0]));
                                                }
                                            }
                                            return true;
                                        }
                                    }
                                }
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("ResourceAppendCacheManagerV3 >>> refreshCache err, addAssetPathWith is failed. failed find already load apkAssets. assetManager=");
                                sb6.append(context.getResources().getAssets());
                                sb6.append(", path=");
                                sb6.append(str);
                                LIZJ(StringBuilderCache.release(sb6), null);
                                return false;
                            }
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("ResourceAppendCacheManagerV3 >>> refreshCache err, method or filed is null. sPackageInfoField=");
                            sb7.append(field3);
                            sb7.append(", sSplitResDirsField=");
                            sb7.append(LJIJ);
                            sb7.append(", sApkAssetsField=");
                            sb7.append(LJIILJJIL);
                            sb7.append(", mCacheLock=");
                            sb7.append(LJ);
                            sb7.append(", sAppKeyConstructor=");
                            sb7.append(LJIIIZ);
                            sb7.append(", mCachedApkAssets=");
                            sb7.append(LJFF);
                            sb7.append(", sCachedApkAssetsFiled=");
                            sb7.append(LJIIJ);
                            sb7.append(", mLock=");
                            sb7.append(LIZLLL);
                            sb7.append(", sResourceImplsFiled=");
                            sb7.append(LJIIJJI);
                            sb7.append(", sResourcesKeySplitResDirsField=");
                            sb7.append(LJIJJLI);
                            sb7.append(", sAssetsFiled=");
                            sb7.append(LJIJI);
                            sb7.append(", sFindKeyForResourceImplLockedMethod=");
                            sb7.append(LJIJJ);
                            LIZJ(StringBuilderCache.release(sb7), null);
                            return false;
                        }
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("ResourceAppendCacheManagerV3 >>> refreshCache err, context or path is null. context=");
                        sb8.append(context);
                        sb8.append(", path=");
                        sb8.append(str);
                        sb8.append(". ");
                        LIZJ(StringBuilderCache.release(sb8), null);
                        return false;
                    }
                };
            } else {
                c21735019v7 = new C21735019v7() { // from class: X.19vG
                    public static final Object LIZLLL;
                    public static final Object LJ;
                    public static final Object LJFF;
                    public static final Object LJI;
                    public static final Object LJII;
                    public static final Method LJIIIIZZ = C21733819uv.LIZJ(ApkAssets.class, "loadFromPath", String.class);
                    public static final Field LJIIIZ;
                    public static final Field LJIIJ;
                    public static final Method LJIIJJI;
                    public static final Method LJIIL;
                    public static final Field LJIILIIL;
                    public static final Field LJIILJJIL;
                    public static final Method LJIILL;
                    public static final Method LJIILLIIL;
                    public static final Method LJIIZILJ;

                    static {
                        Field fieldLIZIZ = C21733819uv.LIZIZ(ResourcesManager.class, "mCachedApkAssets");
                        LJIIIZ = fieldLIZIZ;
                        Field fieldLIZIZ2 = C21733819uv.LIZIZ(ResourcesManager.class, "mLoadedApkAssets");
                        Field fieldLIZIZ3 = C21733819uv.LIZIZ(ResourcesManager.class, "mResourceImpls");
                        LJIIJ = fieldLIZIZ3;
                        LJIIJJI = C21733819uv.LIZJ(ResourcesImpl.class, "getAssets", new Class[0]);
                        LJIIL = C21733819uv.LIZJ(AssetManager.class, "ensureOpenLocked", new Class[0]);
                        LJIILIIL = C21733819uv.LIZIZ(AssetManager.class, "mObject");
                        LJIILJJIL = C21733819uv.LIZIZ(AssetManager.class, "mApkAssets");
                        LJIIZILJ = C21733819uv.LIZJ(AssetManager.class, "invalidateCachesLocked", Integer.TYPE);
                        Object objLIZLLL = C21733819uv.LIZLLL(fieldLIZIZ, ResourcesManager.getInstance());
                        LJFF = objLIZLLL;
                        LJI = C21733819uv.LIZLLL(fieldLIZIZ2, ResourcesManager.getInstance());
                        LJII = C21733819uv.LIZLLL(fieldLIZIZ3, ResourcesManager.getInstance());
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 31 || (i2 == 30 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                            LIZLLL = C21733819uv.LIZLLL(C21733819uv.LIZIZ(ResourcesManager.class, "mLock"), ResourcesManager.getInstance());
                        } else {
                            LIZLLL = ResourcesManager.getInstance();
                        }
                        if (i2 >= 34 || (i2 == 33 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                            LJ = objLIZLLL;
                        } else {
                            LJ = LIZLLL;
                        }
                        Class cls = Long.TYPE;
                        Class cls2 = Boolean.TYPE;
                        Method methodLIZJ = C21733819uv.LIZJ(AssetManager.class, "nativeSetApkAssets", cls, ApkAssets[].class, cls2);
                        LJIILL = methodLIZJ;
                        if (methodLIZJ != null) {
                            LJIILLIIL = null;
                        } else {
                            LJIILLIIL = C21733819uv.LIZJ(AssetManager.class, "nativeSetApkAssets", cls, ApkAssets[].class, cls2, cls2);
                        }
                    }

                    @Override // X.InterfaceC21735519vC
                    public final boolean LIZ(Context context, String str) {
                        Object obj;
                        Object obj2;
                        AssetManager assetManager;
                        if (context != null && !TextUtils.isEmpty(str)) {
                            Method method = LJIIIIZZ;
                            if (method != null && (obj = LJ) != null && LJIIIZ != null && LIZLLL != null && LJIIJ != null && LJIIJJI != null) {
                                ApkAssets apkAssets = (ApkAssets) method.invoke(null, str);
                                Object obj3 = LJFF;
                                if (obj3 != null) {
                                    synchronized (obj) {
                                        ArrayMap arrayMap = (ArrayMap) obj3;
                                        ArrayList arrayList = new ArrayList();
                                        for (Map.Entry entry : arrayMap.entrySet()) {
                                            ApkAssets apkAssets2 = (ApkAssets) ((Reference) entry.getValue()).get();
                                            if (apkAssets2 != null && apkAssets2.getAssetPath().equals(apkAssets.getAssetPath())) {
                                                arrayList.add(entry.getKey());
                                            }
                                        }
                                        Reference referenceLIZ = C465460I6z.LIZ(LJIIIZ, apkAssets);
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, it.next(), referenceLIZ);
                                        }
                                    }
                                }
                                Object obj4 = LJI;
                                if (obj4 != null) {
                                    synchronized (LIZLLL) {
                                        ArrayList arrayList2 = new ArrayList(3);
                                        LruCache lruCache = (LruCache) obj4;
                                        for (Map.Entry entry2 : lruCache.snapshot().entrySet()) {
                                            ApkAssets apkAssets3 = (ApkAssets) entry2.getValue();
                                            if (apkAssets3 != null && apkAssets3.getAssetPath().equals(apkAssets.getAssetPath())) {
                                                arrayList2.add(entry2.getKey());
                                            }
                                        }
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            lruCache.put(it2.next(), apkAssets);
                                        }
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                Object obj5 = LJII;
                                if (obj5 != null) {
                                    synchronized (LIZLLL) {
                                        for (Reference reference : ((ArrayMap) obj5).values()) {
                                            if (reference != null && (obj2 = reference.get()) != null && (assetManager = (AssetManager) LJIIJJI.invoke(obj2, new Object[0])) != null) {
                                                if (LIZLLL(assetManager, apkAssets)) {
                                                    arrayList3.add(assetManager);
                                                } else {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("ResourceReplaceCacheManagerV3 >>> refreshCache err, mResourceImpls's repalceApkAssets is failed. assetManager=");
                                                    sb3.append(assetManager);
                                                    sb3.append(", path=");
                                                    sb3.append(str);
                                                    LIZJ(StringBuilderCache.release(sb3), null);
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                                AssetManager assets = context.getResources().getAssets();
                                if (arrayList3.contains(assets) || LIZLLL(assets, apkAssets)) {
                                    return true;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("ResourceReplaceCacheManagerV3 >>> refreshCache err, current context's AssetManager repalceApkAssets is failed. assetManager=");
                                sb4.append(assets);
                                sb4.append(", path=");
                                sb4.append(str);
                                LIZJ(StringBuilderCache.release(sb4), null);
                                return false;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ResourceReplaceCacheManagerV3 >>> refreshCache err, method or filed is null., sLoadFromPathMethod=");
                            sb5.append(method);
                            sb5.append(", mCacheLock=");
                            sb5.append(LJ);
                            sb5.append(", sCachedApkAssetsFiled=");
                            sb5.append(LJIIIZ);
                            sb5.append(", mLock=");
                            sb5.append(LIZLLL);
                            sb5.append(", sResourceImplsFiled=");
                            sb5.append(LJIIJ);
                            sb5.append(", sGetAssetsMethod=");
                            sb5.append(LJIIJJI);
                            LIZJ(StringBuilderCache.release(sb5), null);
                            return false;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("ResourceReplaceCacheManagerV3 >>> refreshCache err, context or path is null. context=");
                        sb6.append(context);
                        sb6.append(", path=");
                        sb6.append(str);
                        sb6.append(". ");
                        LIZJ(StringBuilderCache.release(sb6), null);
                        return false;
                    }

                    public final boolean LIZLLL(AssetManager assetManager, ApkAssets apkAssets) {
                        Field field;
                        ApkAssets[] apkAssetsArr;
                        Method method;
                        if (assetManager != null && apkAssets != null) {
                            Method method2 = LJIIL;
                            if (method2 != null && LJIILIIL != null && (field = LJIILJJIL) != null && LJIIZILJ != null) {
                                Method method3 = LJIILL;
                                if (method3 == null && (method = LJIILLIIL) == null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("ResourceReplaceCacheManagerV3 >>> repalceApkAssets err, method or filed is null(secondary)., sNativeSetApkAssetsMethod=");
                                    sb3.append(method3);
                                    sb3.append(", sNativeSetApkAssetsCompatMethod=");
                                    sb3.append(method);
                                    LIZJ(StringBuilderCache.release(sb3), null);
                                    return false;
                                }
                                synchronized (assetManager) {
                                    try {
                                        method2.invoke(assetManager, new Object[0]);
                                        try {
                                            apkAssetsArr = (ApkAssets[]) field.get(assetManager);
                                        } catch (Throwable unused) {
                                            apkAssetsArr = new ApkAssets[0];
                                        }
                                        int length = apkAssetsArr.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < length) {
                                                ApkAssets apkAssets2 = apkAssetsArr[i2];
                                                if (apkAssets2 != null && apkAssets2.getAssetPath().equals(apkAssets.getAssetPath())) {
                                                    apkAssetsArr[i2] = apkAssets;
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                        try {
                                            LJIILJJIL.set(assetManager, apkAssetsArr);
                                            try {
                                                long jLongValue = ((Long) LJIILIIL.get(assetManager)).longValue();
                                                Method method4 = LJIILL;
                                                if (method4 != null) {
                                                    method4.invoke(assetManager, Long.valueOf(jLongValue), apkAssetsArr, Boolean.TRUE);
                                                } else {
                                                    LJIILLIIL.invoke(assetManager, Long.valueOf(jLongValue), apkAssetsArr, Boolean.TRUE, Boolean.FALSE);
                                                }
                                                try {
                                                    LJIIZILJ.invoke(assetManager, -1);
                                                } catch (Throwable unused2) {
                                                    return false;
                                                }
                                            } catch (Throwable unused3) {
                                                return false;
                                            }
                                        } catch (Throwable unused4) {
                                            return false;
                                        }
                                    } catch (Throwable unused5) {
                                        return false;
                                    }
                                }
                                return true;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ResourceReplaceCacheManagerV3 >>> repalceApkAssets err, method or filed is null. sEnsureOpenLockedMethod=");
                            sb4.append(method2);
                            sb4.append(", sObjectFiled=");
                            sb4.append(LJIILIIL);
                            sb4.append(", sApkAssetsField=");
                            sb4.append(LJIILJJIL);
                            sb4.append(", sInvalidateCachesLockedMethod=");
                            sb4.append(LJIIZILJ);
                            LIZJ(StringBuilderCache.release(sb4), null);
                            return false;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("ResourceReplaceCacheManagerV3 >>> repalceApkAssets err, manager or replaceAssets is null. manager=");
                        sb5.append(assetManager);
                        sb5.append(", replaceAssets=");
                        sb5.append(apkAssets);
                        sb5.append(". ");
                        LIZJ(StringBuilderCache.release(sb5), null);
                        return false;
                    }
                };
            }
            resourceCacheManager = c21735019v7;
        }
        InterfaceC21735519vC interfaceC21735519vC = resourceCacheManager;
        InterfaceC21734419v1 interfaceC21734419v1 = sReporter;
        if (z2) {
            interfaceC21735419vB = c21735119v8.LJFF;
        }
        C21735019v7 c21735019v74 = (C21735019v7) interfaceC21735519vC;
        c21735019v74.LIZ = interfaceC21734419v1;
        c21735019v74.LIZIZ = c21734019ux;
        c21735019v74.LIZJ = interfaceC21735419vB;
        return true;
    }

    public static void report(String str, Throwable th) {
        if (sReporter != null) {
            sReporter.LIZ(str, th);
        }
    }

    public static boolean init(boolean z, C21735119v8 c21735119v8) {
        if (!sInit || z) {
            synchronized (Zootopia.class) {
                if (!sInit || z) {
                    sInitResult = initWithLock(c21735119v8);
                    sInit = true;
                }
            }
        }
        return sInitResult;
    }

    public static void init(String str, String str2, String str3, int i, long j) {
        native_init(str, str2, str3, i, j);
    }
}
