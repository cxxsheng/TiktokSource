package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CutBasePostprocessor extends BasePostprocessor {
    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
        boolean z;
        int width;
        int width2;
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
        if (sourceBitmap.getWidth() >= sourceBitmap.getHeight()) {
            z = true;
            width = sourceBitmap.getHeight();
        } else {
            z = false;
            width = sourceBitmap.getWidth();
        }
        int i = (int) (width / 1.2d);
        int height = (width - i) / 2;
        if (z) {
            width2 = (sourceBitmap.getWidth() - i) / 2;
        } else {
            width2 = height;
            height = (sourceBitmap.getHeight() - i) / 2;
        }
        return CloseableReference.cloneOrNull(bitmapFactory.createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(sourceBitmap, width2, height, i, i, null, false)));
    }
}
