package com.facebook.imageutils;

import android.media.ExifInterface;
import android.os.Build;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.facebook.common.logging.FLog;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes5.dex */
public final class DngExifUtil {
    public static final String LIZ = DngExifUtil.class.getSimpleName();

    public static class DngExifUtilAndroidN {
        /* renamed from: com_facebook_imageutils_DngExifUtil$DngExifUtilAndroidN_-60564058_android_media_ExifInterface_getAttributeInt, reason: not valid java name */
        public static int m681xac91febc(ExifInterface exifInterface, String str, int i) {
            if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
                return exifInterface.getAttributeInt(str, i);
            }
            Object[] objArr = {str, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
                return exifInterface.getAttributeInt(str, i);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
            extraInfo.setHashTokenValue(-60564058);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
        }

        public static int getOrientation(InputStream inputStream) {
            try {
                return m681xac91febc(new ExifInterface(inputStream), "Orientation", 1);
            } catch (IOException e) {
                FLog.d(DngExifUtil.LIZ, "Failed reading Dng Exif orientation -> ignoring", (Throwable) e);
                return 0;
            }
        }
    }

    public static int LIZ(InputStream inputStream) {
        if (Build.VERSION.SDK_INT >= 24) {
            return DngExifUtilAndroidN.getOrientation(inputStream);
        }
        FLog.d(LIZ, "Trying to read Dng Exif information before Android N -> ignoring");
        return 0;
    }
}
