package com.ss.android.ugc.aweme.hybrid.monitor.utils;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.util.Arrays;

/* loaded from: classes30.dex */
public class PixBlankDetector {
    public final int LIZ;

    public PixBlankDetector() {
        this(0);
    }

    public PixBlankDetector(int i) {
        this.LIZ = i;
    }

    public boolean doDetect(Bitmap bitmap) {
        if (bitmap == null) {
            return true;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = this.LIZ;
        if (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel == 0) {
            iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
        }
        int[] iArr = new int[width];
        Arrays.fill(iArr, iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel);
        int[] iArr2 = new int[width];
        int i = 0;
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr2, 0, width, 0, i, width, 1);
            if (!Arrays.equals(iArr, iArr2)) {
                return false;
            }
            i++;
        } while (i < height);
        return true;
    }
}
