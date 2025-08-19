package com.bytedance.caijing.sdk.infra.base.api.fresco;

import android.graphics.drawable.Animatable;

/* loaded from: classes32.dex */
public interface ImageLoadListener {

    public static final class DefaultImpls {
        public static void onFinalImageSetWithSize(ImageLoadListener imageLoadListener, String str, Animatable animatable, Integer num, Integer num2) {
        }
    }

    void onFailure(String str, Throwable th);

    void onFinalImageSet(String str, Animatable animatable);

    void onFinalImageSetWithSize(String str, Animatable animatable, Integer num, Integer num2);
}
