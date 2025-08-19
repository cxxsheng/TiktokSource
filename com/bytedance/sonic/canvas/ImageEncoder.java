package com.bytedance.sonic.canvas;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ImageEncoder {
    public static final Companion LIZ = new Companion();

    @JvmStatic
    public static final byte[] encodeImage(ByteBuffer byteBuffer, int i, int i2, int i3, float f) {
        return LIZ.encodeImage(byteBuffer, i, i2, i3, f);
    }

    public static final class Companion {
        @JvmStatic
        public final byte[] encodeImage(ByteBuffer pixels, int i, int i2, int i3, float f) {
            Bitmap.CompressFormat compressFormat;
            Intrinsics.checkNotNullParameter(pixels, "pixels");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(pixels.capacity());
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(pixels);
            if (i3 != 0) {
                if (i3 != 1) {
                    return null;
                }
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(compressFormat, (int) (100 * f), byteArrayOutputStream)) {
                return null;
            }
            return byteArrayOutputStream.toByteArray();
        }
    }
}
