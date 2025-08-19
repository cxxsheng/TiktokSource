package com.ss.android.vesdk.runtime;

import X.C1765120vvP;
import X.C2317791FhG;
import X.InterfaceC1765640vwF;
import android.content.res.AssetManager;
import com.bef.effectsdk.FileResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.vesdk.VEException;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;

/* loaded from: classes30.dex */
public class VEEffectConfig {
    public static final String TAG;
    public static String sCacheDir;
    public static InterfaceC1765640vwF sCommonFinder;
    public static AssetManager sEffectAssetManager;
    public static ResourceFinder sFinder;

    public static native void nativeConfigEffect(boolean z, AssetManager assetManager, String str, String str2);

    public static native void nativeEnableAlgoParamisForce(boolean z, boolean z2);

    public static native void nativeEnableEffectAudioManagerCallback(boolean z);

    public static native void nativeEnableEffectRT(boolean z);

    public static native void nativeEnableMakeupSegmentation(boolean z);

    public static native String nativeGetABConfigList();

    public static native void nativeSetABConfigValue(String str, boolean z, int i, float f, String str2, int i2);

    public static native void nativeSetABbUseBuildinAmazing(boolean z);

    public static native void nativeSetCacheDir(String str);

    public static native void nativeSetEffectAsynAPI(boolean z);

    public static native void nativeSetEffectForceDetectFace(boolean z);

    public static native void nativeSetEffectJsonConfig(String str);

    public static native void nativeSetEffectLogLevel(int i);

    public static native void nativeSetEffectMaxMemoryCache(int i);

    public static native void nativeSetEffectSyncTimeDomain(boolean z);

    public static native void nativeSetEnableStickerAmazing(boolean z);

    public static native void nativeSetShareDir(String str);

    public static native void nativeSetSysFontPaths(String[] strArr);

    public static native void nativeUseNewEffectAlgorithmApi(boolean z);

    public static native void nativesetEnableStickerReleaseTexture(boolean z);

    public static String getCacheDir() {
        return sCacheDir;
    }

    public static String getABConfigList() {
        return nativeGetABConfigList();
    }

    static {
        TENativeLibsLoader.loadLibrary();
        TAG = "VEEffectConfig";
        sEffectAssetManager = null;
        sFinder = new FileResourceFinder("");
        sCacheDir = "";
    }

    public static boolean enableAssetManager(AssetManager assetManager) {
        sEffectAssetManager = assetManager;
        return true;
    }

    public static void enableEffectAudioManagerCallback(boolean z) {
        nativeEnableEffectAudioManagerCallback(z);
    }

    public static void enableMakeupSegmentation(boolean z) {
        nativeEnableMakeupSegmentation(z);
    }

    public static void setCommonResourceFinder(InterfaceC1765640vwF interfaceC1765640vwF) {
        sCommonFinder = interfaceC1765640vwF;
    }

    public static void setEffectAsynAPI(boolean z) {
        nativeSetEffectAsynAPI(z);
    }

    public static void setEffectForceDetectFace(boolean z) {
        nativeSetEffectForceDetectFace(z);
    }

    public static void setEffectSyncTimeDomain(boolean z) {
        nativeSetEffectSyncTimeDomain(z);
    }

    public static void setEnableStickerAmazing(boolean z) {
        nativeSetEnableStickerAmazing(z);
    }

    public static void setEnableStickerReleaseTexture(boolean z) {
        nativesetEnableStickerReleaseTexture(z);
    }

    public static void setResourceFinder(ResourceFinder resourceFinder) {
        sFinder = resourceFinder;
    }

    public static void setSysFontPaths(String[] strArr) {
        nativeSetSysFontPaths(strArr);
    }

    public static void setUseNewEffectAlgorithmApi(boolean z) {
        nativeUseNewEffectAlgorithmApi(z);
    }

    public static boolean enableEffectRT(boolean z) {
        nativeEnableEffectRT(z);
        return true;
    }

    public static boolean setABbUseBuildinAmazing(boolean z) {
        nativeSetABbUseBuildinAmazing(z);
        return true;
    }

    public static void setCacheDir(String str) {
        sCacheDir = str;
        nativeSetCacheDir(str);
    }

    public static boolean setEffectJsonConfig(String str) {
        nativeSetEffectJsonConfig(str);
        return true;
    }

    public static boolean setEffectLogLevel(int i) {
        nativeSetEffectLogLevel(i);
        return true;
    }

    public static boolean setEffectMaxMemoryCache(int i) {
        nativeSetEffectMaxMemoryCache(i);
        return true;
    }

    public static boolean setShareDir(String str) {
        nativeSetShareDir(str);
        return true;
    }

    public static String getNativeCommonResourceDir(long j) {
        InterfaceC1765640vwF interfaceC1765640vwF = sCommonFinder;
        if (interfaceC1765640vwF == null) {
            C1765120vvP.LIZJ(TAG, "getNativeFinder is null");
            return "";
        }
        interfaceC1765640vwF.getClass();
        return C2317791FhG.LJ;
    }

    public static long getNativeFinder(long j) {
        ResourceFinder resourceFinder = sFinder;
        if (resourceFinder != null) {
            return resourceFinder.createNativeResourceFinder(j);
        }
        throw new VEException(-1, "Error call finder related interface.");
    }

    public static long getNativeCommonResourceFinder(long j) {
        if (sCommonFinder == null) {
            C1765120vvP.LIZJ(TAG, "[CommonResource]getNativeFinder is null");
            return 0L;
        }
        C1765120vvP.LIZJ(TAG, "[CommonResource][Get insert finder]");
        sCommonFinder.getClass();
        return AlgorithmResourceManager.getInstance().getResourceFinder().getCommonResourceFinder();
    }

    public static void releaseNativeCommonResourceFinder(long j) {
        if (j == 0) {
            C1765120vvP.LIZJ(TAG, "getNativeFinder effectHandler is null");
            return;
        }
        if (sCommonFinder == null) {
            C1765120vvP.LIZJ(TAG, "getNativeFinder is null");
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNativeCommonFinder effectHandler ");
        sb.append(sCommonFinder.getClass().getCanonicalName());
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        sCommonFinder.getClass();
    }

    public static void releaseNativeFinder(long j) {
        if (j == 0) {
            C1765120vvP.LIZJ(TAG, "getNativeFinder effectHandler is null");
            return;
        }
        if (sFinder != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNativeFinder effectHandler ");
            sb.append(sFinder.getClass().getCanonicalName());
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
            sFinder.release(j);
            return;
        }
        throw new VEException(-1, "Error call finder related interface.");
    }

    public static void enableAlgoParamIsForce(boolean z, boolean z2) {
        nativeEnableAlgoParamisForce(z, z2);
    }

    public static void configEffect(String str, String str2) {
        boolean z;
        if (sFinder != null) {
            z = true;
        } else {
            z = false;
        }
        nativeConfigEffect(z, sEffectAssetManager, str, str2);
    }

    public static void setABConfigValue(String str, Object obj, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && (obj instanceof String)) {
                        nativeSetABConfigValue(str, false, 0, 0.0f, (String) obj, i);
                        return;
                    }
                    return;
                }
                if (!(obj instanceof Float) && !(obj instanceof Double)) {
                    return;
                }
                nativeSetABConfigValue(str, false, 0, ((Number) obj).floatValue(), null, i);
                return;
            }
            if (!(obj instanceof Integer) && !(obj instanceof Long)) {
                return;
            }
            nativeSetABConfigValue(str, false, ((Number) obj).intValue(), 0.0f, null, i);
            return;
        }
        if (!(obj instanceof Boolean)) {
            return;
        }
        nativeSetABConfigValue(str, ((Boolean) obj).booleanValue(), 0, 0.0f, null, i);
    }
}
