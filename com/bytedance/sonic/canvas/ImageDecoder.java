package com.bytedance.sonic.canvas;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImageDecoder {
    public static final Companion LIZ = new Companion();

    @JvmStatic
    public static final Bitmap decodeImage(byte[] bArr, int i, int i2) {
        return LIZ.decodeImage(bArr, i, i2);
    }

    public static final class Companion {
        @JvmStatic
        public final Bitmap decodeImage(byte[] byteArray, int i, int i2) {
            Intrinsics.checkNotNullParameter(byteArray, "byteArray");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPremultiplied = false;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, i, i2, options);
        }
    }
}
