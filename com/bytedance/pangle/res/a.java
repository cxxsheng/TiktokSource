package com.bytedance.pangle.res;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.util.i;
import com.bytedance.pangle.util.j;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a {
    public static Map<String, Integer> a = new HashMap();
    public LinkedHashMap<String, Integer> b;

    public a() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        this.b = linkedHashMap;
        linkedHashMap.put(Zeus.getAppApplication().getApplicationInfo().sourceDir, 0);
    }

    static {
        List<String> listA = j.a();
        if (listA != null && listA.size() > 0) {
            Iterator<String> it = listA.iterator();
            while (it.hasNext()) {
                a.put(it.next(), 0);
            }
        }
    }

    private AssetManager a(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        List<String> listA = j.a(assetManager);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (String str2 : listA) {
            if (!a.containsKey(str2) && !this.b.containsKey(str2) && !str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        ZeusLogger.i("Zeus/load_pangle", "AssetManagerProcessor newAssetManager, runtimeAdditionalAssets path = ".concat(String.valueOf(str)));
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.BaiduAssetManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            ZeusLogger.i("Zeus/load_pangle", "AssetManagerProcessor newAssetManager = ".concat(String.valueOf(assetManager2)));
            synchronized (this.b) {
                for (Map.Entry<String, Integer> entry : this.b.entrySet()) {
                    if (!a.containsKey(entry.getKey())) {
                        sb.append(entry.getKey());
                        b(assetManager2, entry.getKey(), false);
                    }
                }
            }
            if (!sb.toString().contains(Zeus.getAppApplication().getApplicationInfo().sourceDir)) {
                b(assetManager2, Zeus.getAppApplication().getApplicationInfo().sourceDir, false);
                ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor newAssetManager lost host path : " + a.containsKey(Zeus.getAppApplication().getApplicationInfo().sourceDir));
            }
            sb.append(str);
            b(assetManager2, str, false);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    sb.append(str3);
                    b(assetManager2, str3, false);
                }
            }
            if (i.d() && !sb.toString().toLowerCase().contains("webview")) {
                try {
                    Resources resources = Zeus.getAppApplication().getResources();
                    String str4 = Zeus.getAppApplication().createPackageContext(resources.getString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "android:string/config_webViewPackageName", "string", "android")), 0).getApplicationInfo().sourceDir;
                    if (!TextUtils.isEmpty(str4)) {
                        b(assetManager2, str4, false);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.res28.a", "a", "java/lang/Exception", ProfileManager.VERSION);
                    ZeusLogger.errReport("Zeus/load_pangle", "AssetManagerProcessor newAssetManager appendAsset webview failed.", e);
                }
            }
            assetManager = assetManager2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pan24.res28.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/load_pangle", "AssetManagerProcessor newAssetManager failed.", e2);
            b(assetManager, str, false);
        }
        try {
            MethodUtils.invokeMethod(assetManager, "ensureStringBlocks", new Object[0]);
            ZeusLogger.i("Zeus/load_pangle", "AssetManagerProcessor ensureStringBlocks");
            return assetManager;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pan24.res28.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/load_pangle", "AssetManagerProcessor ensureStringBlocks failed.", e3);
            return assetManager;
        }
    }

    public final AssetManager a(AssetManager assetManager, String str, boolean z) {
        if (str.endsWith(".frro")) {
            ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor updateAssetManager skip frro. ".concat(str));
            return assetManager;
        }
        if (i.a()) {
            if (i.e()) {
                c(assetManager, str, z);
                if (!j.a(assetManager, str)) {
                    b(assetManager, str, z);
                }
            } else {
                b(assetManager, str, z);
            }
        } else {
            assetManager = a(assetManager, str);
        }
        synchronized (this.b) {
            this.b.put(str, 0);
        }
        return assetManager;
    }

    public static AssetManager b(AssetManager assetManager, String str, boolean z) {
        String str2;
        int iIntValue;
        String str3 = "addAssetPath";
        if (!z) {
            str2 = "addAssetPath";
        } else {
            str2 = "addAssetPathAsSharedLibrary";
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 30 || (i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0)) && !z && str.startsWith("/product/overlay/")) {
            str2 = "addOverlayPath";
        }
        Method accessibleMethod = MethodUtils.getAccessibleMethod(AssetManager.class, str2, String.class);
        if (accessibleMethod == null && z) {
            accessibleMethod = MethodUtils.getAccessibleMethod(AssetManager.class, "addAssetPath", String.class);
            ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor AssetManager.addAssetPath() invoke addAssetPathAsSharedLibrary failed. use addAssetPath.");
        } else {
            str3 = str2;
        }
        if (accessibleMethod != null) {
            int i2 = 3;
            while (true) {
                int i3 = i2 - 1;
                if (i2 < 0) {
                    break;
                }
                try {
                    iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(accessibleMethod, assetManager, new Object[]{str})).intValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.res28.a", "b", "java/lang/Exception", ProfileManager.VERSION);
                    ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor invoke AssetManager.addAssetPath() failed. asSharedLibrary = " + z + ", methodName = " + str3, e);
                }
                if (iIntValue != 0) {
                    ZeusLogger.i("Zeus/load_pangle", "AssetManagerProcessor invoke AssetManager.addAssetPath() success, cookie = " + iIntValue + ", path = " + str);
                    return assetManager;
                }
                ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor invoke AssetManager.addAssetPath() failed, cookie = " + iIntValue + " " + str);
                i2 = i3;
            }
        } else {
            ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor reflect AssetManager.addAssetPath() failed. addAssetPathMethod == null. asSharedLibrary = " + z + " methodName:" + str3);
        }
        return assetManager;
    }

    public static AssetManager c(AssetManager assetManager, String str, boolean z) {
        int length;
        int i = 3;
        Throwable th = null;
        int i2 = 3;
        loop0: while (true) {
            int i3 = i2 - 1;
            if (i2 < 0) {
                break;
            }
            try {
                synchronized (assetManager) {
                    int i4 = 0;
                    int iIntValue = 0;
                    while (true) {
                        if (i4 < i) {
                            if (i.c()) {
                                iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "addAssetPathNative", new Object[]{str}, new Class[]{String.class})).intValue();
                            } else {
                                int i5 = Build.VERSION.SDK_INT;
                                if (i5 >= 24 && i5 <= 25) {
                                    iIntValue = ((Integer) MethodUtils.invokeMethod(assetManager, "addAssetPathNative", new Object[]{str, Boolean.valueOf(z)}, new Class[]{String.class, Boolean.TYPE})).intValue();
                                } else {
                                    i4++;
                                }
                            }
                            if (iIntValue == 0) {
                                i4++;
                            } else {
                                Object field = FieldUtils.readField(assetManager, "mStringBlocks");
                                if (field != null) {
                                    length = Array.getLength(field);
                                } else {
                                    length = 0;
                                }
                                int iIntValue2 = ((Integer) MethodUtils.invokeMethod(assetManager, "getStringBlockCount", new Object[0])).intValue();
                                Object objNewInstance = Array.newInstance(field.getClass().getComponentType(), iIntValue2);
                                for (int i6 = 0; i6 < iIntValue2; i6++) {
                                    if (i6 < length) {
                                        Array.set(objNewInstance, i6, Array.get(field, i6));
                                    } else {
                                        Array.set(objNewInstance, i6, MethodUtils.invokeConstructor(field.getClass().getComponentType(), new Object[]{Long.valueOf(((Long) MethodUtils.invokeMethod(assetManager, "getNativeStringBlock", new Object[]{Integer.valueOf(i6)}, new Class[]{Integer.TYPE})).longValue()), Boolean.TRUE}, new Class[]{Long.TYPE, Boolean.TYPE}));
                                    }
                                }
                                FieldUtils.writeField(assetManager, "mStringBlocks", objNewInstance);
                                ZeusLogger.d("Zeus/load_pangle", "AssetManagerProcessor appendAssetPathSafely success, sourceDir = ".concat(String.valueOf(str)));
                            }
                        } else {
                            ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor invoke AssetManager.appendAssetPathSafely() failed, cookie = " + iIntValue + " " + str);
                            break loop0;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.pan24.res28.a", "c", "java/lang/Throwable", ProfileManager.VERSION);
                i2 = i3;
                i = 3;
            }
        }
        if (th != null) {
            if (!TextUtils.equals(Build.BRAND.toLowerCase(), "samsung")) {
                ZeusLogger.errReport("Zeus/load_pangle", "AssetManagerProcessor appendAssetPathSafely failed, sourceDir = ".concat(String.valueOf(str)), th);
            }
            ZeusLogger.w("Zeus/load_pangle", "AssetManagerProcessor appendAssetPathSafely failed, sourceDir = ".concat(String.valueOf(str)), th);
        }
        return assetManager;
    }
}
