package com.bytedance.lighten.core.listener;

import android.graphics.Bitmap;

/* loaded from: classes30.dex */
public interface ITransform {
    String getKey();

    BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory);
}
