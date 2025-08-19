package com.facebook.imagepipeline.animated.factory;

import X.InterfaceC1886110z4Y;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.drawable.DrawableFactory;

/* loaded from: classes32.dex */
public interface AnimatedFactory {
    DrawableFactory getAnimatedDrawableFactory(Context context);

    InterfaceC1886110z4Y getGifDecoder(Bitmap.Config config);

    InterfaceC1886110z4Y getHeifDecoder(Bitmap.Config config);

    InterfaceC1886110z4Y getWebPDecoder(Bitmap.Config config);
}
