package com.bytedance.fresco.nativeheif;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class HeifData {
    public final byte[] data;
    public final int error;
    public final int height;
    public final boolean isVvif;
    public final int width;

    public HeifData(int i) {
        this.error = i;
    }

    public Bitmap newBitmap(Bitmap.Config config) {
        int i;
        int i2;
        byte[] bArr = this.data;
        if (bArr != null && bArr.length > 0 && (i = this.width) > 0 && (i2 = this.height) > 0) {
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(this.data));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    public HeifData(byte[] bArr, int i, int i2, boolean z) {
        this.data = bArr;
        this.width = i;
        this.height = i2;
        this.isVvif = z;
    }
}
