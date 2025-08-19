package com.bytedance.pangle.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class j {
    public static volatile ArrayList<String> a;
    public static String b;

    public static List<String> a() {
        AssetManager assetManager;
        try {
            assetManager = (AssetManager) AssetManager.class.newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.uti.j", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/resources_pangle", "Execute 'AssetManager.class.newInstance()' failed. ", e);
            assetManager = null;
        }
        return a(assetManager);
    }

    public static synchronized List<String> b() {
        if (a == null) {
            synchronized (j.class) {
                if (a == null) {
                    a = new ArrayList<>();
                    boolean z = false;
                    if (i.c()) {
                        try {
                            Resources resources = Zeus.getAppApplication().getResources();
                            a.add(Zeus.getAppApplication().createPackageContext(resources.getString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "android:string/config_webViewPackageName", "string", "android")), 0).getApplicationInfo().sourceDir);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.pan24.uti.j", "b", "java/lang/Exception", ProfileManager.VERSION);
                            ZeusLogger.w("Zeus/load_pangle", "getWebViewPaths1 failed.", e);
                        }
                    } else if (i.h()) {
                        try {
                            Object objInvokeStaticMethod = MethodUtils.invokeStaticMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebViewFactory"), "getWebViewContextAndSetProvider", new Object[0]);
                            int i = Build.VERSION.SDK_INT;
                            if (i >= 29 || (i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                                z = true;
                            }
                            if (z) {
                                Collections.addAll(a, a(((Context) objInvokeStaticMethod).getApplicationInfo()));
                            } else {
                                a.add(((Context) objInvokeStaticMethod).getApplicationInfo().sourceDir);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.pan24.uti.j", "b", "java/lang/Exception", ProfileManager.VERSION);
                            ZeusLogger.w("Zeus/load_pangle", "getWebViewPaths2 failed.", e2);
                        }
                    }
                }
            }
        }
        return a;
    }

    public static String b(AssetManager assetManager) {
        List<String> listA = a(assetManager);
        StringBuilder sb = new StringBuilder("[");
        if (listA.size() > 0) {
            Iterator<String> it = listA.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(" , ");
            }
            sb.delete(sb.lastIndexOf(" , "), sb.length());
        }
        sb.append("]");
        return sb.toString();
    }

    public static List<String> a(AssetManager assetManager) {
        ArrayList arrayList = new ArrayList();
        if (assetManager == null) {
            return arrayList;
        }
        try {
            if (i.j()) {
                Object[] objArr = (Object[]) MethodUtils.invokeMethod(assetManager, "getApkAssets", new Object[0]);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        arrayList.add((String) MethodUtils.invokeMethod(obj, "getAssetPath", new Object[0]));
                    }
                }
            } else {
                int iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "getStringBlockCount", new Object[0])).intValue();
                for (int i = 0; i < iIntValue; i++) {
                    try {
                        String str = (String) MethodUtils.invokeMethod(assetManager, "getCookieName", Integer.valueOf(i + 1));
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.uti.j", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/resources_pangle", "ResUtils GetAssetsPaths error. ", th);
        }
        return arrayList;
    }

    public static String[] a(ApplicationInfo applicationInfo) {
        String[] strArr;
        try {
            strArr = (String[]) com.bytedance.pangle.b.b.a.a((Class<?>) ApplicationInfo.class, "resourceDirs").get(applicationInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.uti.j", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/load_pangle", "get resourceDirs failed.", th);
            strArr = new String[0];
        }
        String[][] strArr2 = {applicationInfo.splitSourceDirs, applicationInfo.sharedLibraryFiles, strArr};
        ArrayList arrayList = new ArrayList(10);
        String str = applicationInfo.sourceDir;
        if (str != null) {
            arrayList.add(str);
        }
        for (int i = 0; i < 3; i++) {
            String[] strArr3 = strArr2[i];
            if (strArr3 != null) {
                arrayList.addAll(Arrays.asList(strArr3));
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static boolean a(AssetManager assetManager, String str) {
        try {
            if (i.j()) {
                Object[] objArr = (Object[]) MethodUtils.invokeMethod(assetManager, "getApkAssets", new Object[0]);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        if (TextUtils.equals((String) MethodUtils.invokeMethod(obj, "getAssetPath", new Object[0]), str)) {
                            return true;
                        }
                    }
                }
            } else {
                int iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "getStringBlockCount", new Object[0])).intValue();
                int i = 0;
                while (i < iIntValue) {
                    i++;
                    if (TextUtils.equals((String) MethodUtils.invokeMethod(assetManager, "getCookieName", Integer.valueOf(i)), str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.uti.j", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/resources_pangle", "containsPath error. ", th);
        }
        return false;
    }
}
