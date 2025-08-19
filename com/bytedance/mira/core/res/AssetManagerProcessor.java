package com.bytedance.mira.core.res;

import X.C02TI;
import X.C02TL;
import X.C457930Hqm;
import X.C458540Hrl;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class AssetManagerProcessor {
    public static final Map<String, Integer> LIZIZ = new HashMap();
    public final LinkedHashMap<String, Integer> LIZ;

    public AssetManagerProcessor() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        this.LIZ = linkedHashMap;
        linkedHashMap.put(Mira.LIZ.getApplicationInfo().sourceDir, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AssetManager assetManager;
        try {
            assetManager = (AssetManager) AssetManager.class.newInstance();
        } catch (Exception e) {
            assetManager = null;
            MiraLogger.LIZIZ(null, "Execute 'AssetManager.class.newInstance()' failed. ", e);
        }
        ArrayList arrayList = (ArrayList) C458540Hrl.LIZ(assetManager);
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LIZIZ.put(it.next(), 0);
            }
        }
    }

    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.LIZ) {
            Iterator<Map.Entry<String, Integer>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
            return sb.toString();
        }
    }

    public static void LIZ(AssetManager assetManager, String str) throws NoSuchMethodException, SecurityException {
        int iIntValue;
        Method methodLIZ = C02TI.LIZ(AssetManager.class, "addAssetPath", String.class);
        if (methodLIZ != null) {
            int i = 3;
            while (true) {
                int i2 = i - 1;
                if (i >= 0) {
                    try {
                        iIntValue = ((Integer) methodLIZ.invoke(assetManager, str)).intValue();
                    } catch (Exception unused) {
                        MiraLogger.LIZIZ("mira/load", "AssetManagerProcessor invoke AssetManager.addAssetPath() failed.", null);
                    }
                    if (iIntValue != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AssetManagerProcessor invoke AssetManager.addAssetPath() success, cookie = ");
                        sb.append(iIntValue);
                        sb.append(", path = ");
                        sb.append(str);
                        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AssetManagerProcessor invoke AssetManager.addAssetPath() failed, cookie = ");
                    sb2.append(iIntValue);
                    MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), null);
                    i = i2;
                } else {
                    return;
                }
            }
        } else {
            MiraLogger.LIZIZ("mira/load", "AssetManagerProcessor reflect AssetManager.addAssetPath() failed.", null);
        }
    }

    public final void LIZLLL(AssetManager assetManager, String str) {
        if (Build.VERSION.SDK_INT <= 25) {
            LIZIZ(assetManager, str);
            try {
            } catch (Throwable th) {
                MiraLogger.LIZIZ(null, "containsPath error. ", th);
            }
            if (C457930Hqm.LIZIZ()) {
                Object[] objArr = (Object[]) C02TI.LIZLLL(assetManager, "getApkAssets", new Object[0]);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        if (TextUtils.equals((String) C02TI.LIZLLL(obj, "getAssetPath", new Object[0]), str)) {
                            break;
                        }
                    }
                    LIZ(assetManager, str);
                } else {
                    LIZ(assetManager, str);
                }
            } else {
                int iIntValue = ((Integer) C02TI.LIZLLL(assetManager, "getStringBlockCount", new Object[0])).intValue();
                int i = 0;
                while (i < iIntValue) {
                    i++;
                    if (TextUtils.equals((String) C02TI.LIZLLL(assetManager, "getCookieName", Integer.valueOf(i)), str)) {
                        break;
                    }
                }
                LIZ(assetManager, str);
            }
        } else {
            LIZ(assetManager, str);
        }
        synchronized (this.LIZ) {
            this.LIZ.put(str, 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetManagerProcessor updateAssetManager, newAssetManager=");
        sb.append(assetManager);
        sb.append(", assets=");
        sb.append(C458540Hrl.LIZIZ(assetManager));
        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(AssetManager assetManager, String str) {
        int iIntValue;
        int length;
        int i = 3;
        while (true) {
            int i2 = i - 1;
            if (i >= 0) {
                try {
                    synchronized (assetManager) {
                        for (int i3 = 0; i3 < 3; i3++) {
                            int i4 = Build.VERSION.SDK_INT;
                            if (i4 <= 23) {
                                iIntValue = ((Integer) C02TI.LJ(assetManager, "addAssetPathNative", new Object[]{str}, new Class[]{String.class})).intValue();
                            } else if (i4 <= 25) {
                                iIntValue = ((Integer) C02TI.LJ(assetManager, "addAssetPathNative", new Object[]{str, Boolean.FALSE}, new Class[]{String.class, Boolean.TYPE})).intValue();
                            } else {
                                continue;
                            }
                            if (iIntValue != 0) {
                                Object objLIZIZ = C02TL.LIZIZ(assetManager, "mStringBlocks");
                                if (objLIZIZ != null) {
                                    length = Array.getLength(objLIZIZ);
                                } else {
                                    length = 0;
                                }
                                int iIntValue2 = ((Integer) C02TI.LIZLLL(assetManager, "getStringBlockCount", new Object[0])).intValue();
                                Object objNewInstance = Array.newInstance(objLIZIZ.getClass().getComponentType(), iIntValue2);
                                for (int i5 = 0; i5 < iIntValue2; i5++) {
                                    if (i5 < length) {
                                        Array.set(objNewInstance, i5, Array.get(objLIZIZ, i5));
                                    } else {
                                        Array.set(objNewInstance, i5, C02TI.LIZJ(objLIZIZ.getClass().getComponentType(), new Object[]{Long.valueOf(((Long) C02TI.LJ(assetManager, "getNativeStringBlock", new Object[]{Integer.valueOf(i5)}, new Class[]{Integer.TYPE})).longValue()), Boolean.TRUE}, new Class[]{Long.TYPE, Boolean.TYPE}));
                                    }
                                }
                                C02TL.LJ(assetManager, "mStringBlocks", objNewInstance);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AssetManagerProcessor appendAssetPathSafely success, sourceDir = ");
                                sb.append(str);
                                MiraLogger.LJ("mira/load", StringBuilderCache.release(sb));
                                return;
                            }
                        }
                        return;
                    }
                } catch (Exception e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AssetManagerProcessor appendAssetPathSafely failed, sourceDir = ");
                    sb2.append(str);
                    MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), e);
                    i = i2;
                }
            } else {
                return;
            }
        }
    }
}
