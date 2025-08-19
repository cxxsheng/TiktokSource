package com.ss.ugc.android.smartscan.jni;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ImageBufferExtKt {
    public static final native long getBitmapData(Bitmap bitmap);

    public static final native void setBitmapData(long j, Bitmap bitmap);

    public static final Bitmap convertToBitmap(ImageBuffer imageBuffer) {
        Bitmap bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(imageBuffer.getWidth(), imageBuffer.getHeight(), Bitmap.Config.ARGB_8888);
        setBitmapData(SWIGTYPE_p_unsigned_char.getCPtr(imageBuffer.getData()), bitmap);
        Intrinsics.checkExpressionValueIsNotNull(bitmap, "bitmap");
        return bitmap;
    }

    public static final ImageBuffer convertToImageBuffer(Bitmap bitmap) {
        ImageBuffer imageBuffer = new ImageBuffer();
        imageBuffer.setWidth(bitmap.getWidth());
        imageBuffer.setHeight(bitmap.getHeight());
        SmartScanJNI.ImageBuffer_data_set(ImageBuffer.getCPtr(imageBuffer), imageBuffer, getBitmapData(bitmap));
        return imageBuffer;
    }
}
