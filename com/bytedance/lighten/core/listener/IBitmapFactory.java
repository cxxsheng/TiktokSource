package com.bytedance.lighten.core.listener;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public interface IBitmapFactory {
    BitmapSupplier LIZ(int i, int i2, Bitmap.Config config);

    BitmapSupplier createBitmap(Bitmap bitmap);

    BitmapSupplier createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4);
}
