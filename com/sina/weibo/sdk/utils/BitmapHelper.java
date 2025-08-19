package com.sina.weibo.sdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class BitmapHelper {
    public static boolean verifyBitmap(byte[] bArr) {
        return verifyBitmap(new ByteArrayInputStream(bArr));
    }

    public static int getSampleSizeOfNotTooLarge(Rect rect) {
        double dWidth = ((rect.width() * rect.height()) * 2.0d) / 5242880.0d;
        if (dWidth >= 1.0d) {
            return (int) dWidth;
        }
        return 1;
    }

    public static boolean makesureSizeNotTooLarge(Rect rect) {
        if (rect.width() * rect.height() * 2 > 5242880) {
            return false;
        }
        return true;
    }

    public static boolean verifyBitmap(String str) {
        try {
            return verifyBitmap(new FileInputStream(str));
        } catch (FileNotFoundException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean verifyBitmap(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
        try {
            inputStream.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (options.outHeight <= 0 || options.outWidth <= 0) {
            return false;
        }
        return true;
    }

    public static int getSampleSizeAutoFitToScreen(int i, int i2, int i3, int i4) {
        if (i2 != 0 && i != 0) {
            return Math.min(Math.max(i3 / i, i4 / i2), Math.max(i4 / i, i3 / i2));
        }
        return 1;
    }
}
