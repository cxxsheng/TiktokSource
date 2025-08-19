package com.bytedance.android.livesdk.utils;

import X.C1766370vxQ;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GaussAvatarHelper {
    public static final GaussAvatarHelper INSTANCE = new GaussAvatarHelper();

    public final Bitmap getGaussAvatarBitmap(Bitmap bitmap, int i, float f) {
        float f2;
        int i2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= 100 && height >= 100) {
            if (width >= 200 && height >= 200) {
                f2 = 0.1f;
            } else {
                f2 = 0.3f;
            }
        } else {
            f2 = 0.6f;
        }
        int iRound = Math.round(width * f2);
        int iRound2 = Math.round(height * f2);
        boolean z = false;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        if (f == 0.0f) {
            z = true;
        }
        if (!z) {
            float f3 = iRound;
            float f4 = iRound2;
            if (Math.abs((f3 / f4) - i) > 0.2f) {
                int i3 = (int) (f3 / f);
                if (i3 > iRound2) {
                    i2 = (int) (f4 * f);
                    i3 = iRound2;
                } else {
                    i2 = iRound;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i2) >> 1, (iRound2 - i3) >> 1, i2, i3);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                iRound2 = i3;
                iRound = i2;
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        C1766370vxQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, i);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }
}
