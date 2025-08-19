package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import android.media.ExifInterface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes5.dex */
public final class VideoComposerHelperV2 {
    public static final VideoComposerHelperV2 LIZ = new VideoComposerHelperV2();

    public static int LIZ(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, 1);
        }
        Object[] objArr = {str, 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(929973555);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, 1);
    }
}
