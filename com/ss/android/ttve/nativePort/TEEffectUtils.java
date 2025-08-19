package com.ss.android.ttve.nativePort;

import X.C1765280vvf;
import android.graphics.Bitmap;
import java.util.Map;

/* loaded from: classes30.dex */
public class TEEffectUtils {

    public interface ImageListener {
        void onData(int[] iArr, int i, int i2, int i3);
    }

    public interface QrImageListener {
        void onData(int[] iArr, int i, int i2, int i3);
    }

    public static native String getAudioAECModelName();

    public static native String getAudioAECResnet44KModelName();

    public static native String getEffectVersion();

    public static String getTaintSceneDetectModelName() {
        return "lens_taint_scene_detect";
    }

    public static native int nativeClearDiskCache(int i, int i2);

    public static native int nativeGetQREncodedData(String str, int[] iArr, ImageListener imageListener);

    public static native int nativeGetQREncodedDataWithWH(String str, int i, int i2, int[] iArr, QrImageListener qrImageListener);

    public static native String nativeGetScriptSegmentPreload(String str);

    public static native boolean nativeResizeImageWithEffect2(Bitmap bitmap, Bitmap bitmap2, boolean z);

    public static native int nativeSetDiskCacheDirectory(String str);

    public static native int nativeSetGlobalAllowedPaths(String[] strArr);

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public static String getScriptSegmentPreload(String str) {
        return nativeGetScriptSegmentPreload(str);
    }

    public static int setDiskCacheDirectory(String str) {
        return nativeSetDiskCacheDirectory(str);
    }

    public static int setGlobalAllowedPaths(String[] strArr) {
        return nativeSetGlobalAllowedPaths(strArr);
    }

    public static int clearDiskCache(C1765280vvf c1765280vvf) {
        return nativeClearDiskCache(c1765280vvf.LIZ, c1765280vvf.LIZIZ);
    }

    public static boolean resizeImageWithEffect(Bitmap bitmap, Bitmap bitmap2, boolean z) {
        return nativeResizeImageWithEffect2(bitmap, bitmap2, z);
    }

    public static int getQREncodedData(String str, Map<Integer, Integer> map, ImageListener imageListener) {
        int[] iArr;
        if (map != null) {
            iArr = new int[map.size() * 2];
            int i = 0;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                iArr[i] = entry.getKey().intValue();
                iArr[i + 1] = entry.getValue().intValue();
                i += 2;
            }
        } else {
            iArr = null;
        }
        return nativeGetQREncodedData(str, iArr, imageListener);
    }

    public static int getQREncodedData(String str, int i, int i2, Map<Integer, Integer> map, QrImageListener qrImageListener) {
        int[] iArr;
        if (map != null) {
            iArr = new int[map.size() * 2];
            int i3 = 0;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                iArr[i3] = entry.getKey().intValue();
                iArr[i3 + 1] = entry.getValue().intValue();
                i3 += 2;
            }
        } else {
            iArr = null;
        }
        return nativeGetQREncodedDataWithWH(str, i, i2, iArr, qrImageListener);
    }
}
