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
public final class HeifExifUtil {

    public static class HeifExifUtilAndroidN {
        /* renamed from: com_facebook_imageutils_HeifExifUtil$HeifExifUtilAndroidN_-2065495216_android_media_ExifInterface_getAttributeInt, reason: not valid java name */
        public static int m682x5f1b82f0(ExifInterface exifInterface, String str, int i) {
            if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
                return exifInterface.getAttributeInt(str, i);
            }
            Object[] objArr = {str, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
                return exifInterface.getAttributeInt(str, i);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
            extraInfo.setHashTokenValue(-2065495216);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
        }

        public static int getOrientation(InputStream inputStream) {
            try {
                return m682x5f1b82f0(new ExifInterface(inputStream), "Orientation", 1);
            } catch (IOException e) {
                FLog.d("HeifExifUtil", "Failed reading Heif Exif orientation -> ignoring", (Throwable) e);
                return 0;
            } catch (Throwable th) {
                FLog.d("HeifExifUtil", "System api err, Failed reading Heif Exif orientation -> ignoring", th);
                return 0;
            }
        }
    }

    public static int LIZ(InputStream inputStream) {
        if (Build.VERSION.SDK_INT >= 24) {
            return HeifExifUtilAndroidN.getOrientation(inputStream);
        }
        FLog.d("HeifExifUtil", "Trying to read Heif Exif information before Android N -> ignoring");
        return 0;
    }
}
