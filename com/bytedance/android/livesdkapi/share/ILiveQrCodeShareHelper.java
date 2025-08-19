package com.bytedance.android.livesdkapi.share;

import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.ImageModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface ILiveQrCodeShareHelper {

    public static final class DefaultImpls {
        public static void setSavePicBitmap(ILiveQrCodeShareHelper iLiveQrCodeShareHelper, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        }
    }

    void LIZ(String str);

    void LIZLLL(Bitmap bitmap);

    Object LJFF(String str);

    void LJI(ImageModel imageModel);

    void LJII(ImageModel imageModel);

    void LJIIIIZZ(String str);

    String getRelatedReviewContent();

    void setSavePicBitmap(Bitmap bitmap);
}
