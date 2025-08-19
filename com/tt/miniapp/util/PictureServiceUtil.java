package com.tt.miniapp.util;

import android.app.Activity;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PictureServiceUtil {
    public static final PictureServiceUtil INSTANCE = new PictureServiceUtil();

    public final float getScale(float f, Activity activity) {
        if (f <= 0.0f || activity == null) {
            return 1.0f;
        }
        return Math.min(f / Math.min(WindowAdapterUtil.getScreenAvailableWidth(activity), DensityUtil.getScreenHeight(activity)), 1.0f);
    }

    public final Bitmap cropTopBottomBar(Activity activity, Bitmap srcBitmap, int[] topBottomHeightArray, float f) {
        int iCeil;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(topBottomHeightArray, "topBottomHeightArray");
        if (topBottomHeightArray.length >= 2 && activity != null) {
            int i = topBottomHeightArray[0];
            if (i < 0) {
                i = 0;
            }
            int i2 = topBottomHeightArray[1];
            if (i2 < 0) {
                i2 = 0;
            }
            int iCeil2 = (int) Math.ceil(i * f);
            int iCeil3 = (int) Math.ceil(i2 * f);
            int height = srcBitmap.getHeight();
            if (1 > iCeil2 || iCeil2 >= height) {
                iCeil2 = 0;
            }
            int i3 = height - iCeil2;
            if (1 <= iCeil3 && iCeil3 < i3) {
                i3 -= iCeil3;
            }
            if (UIUtils.isNavigationBarExist(activity)) {
                iCeil = (int) Math.ceil(UIUtils.getBottomNavBarHeight(activity) * f);
            } else {
                iCeil = 0;
            }
            int i4 = i3 - iCeil;
            if (i4 <= 0) {
                return srcBitmap;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, iCeil2, srcBitmap.getWidth(), i4);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(srcBitmap, …tmap.width, resultHeight)");
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return srcBitmap;
    }
}
