package com.bytedance.caijing.sdk.infra.base.api.fresco;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;

/* loaded from: classes32.dex */
public interface FrescoGifService extends ICJService {
    Uri buildUriFromFresco(int i);

    boolean cacheExist(String str);

    void downloadImage(Context context, String str, CJCallback<ImageMeta> cJCallback);

    void frescoInitialize(Context context);

    Bitmap getCacheImageWithUrl(Context context, String str);

    ImageView getSimpleDraweeView(Context context);

    ImageView getSimpleDraweeView(Context context, ImageOptions imageOptions);

    void loadCircleImage(ImageView imageView, String str, Drawable drawable, ImageLoadListener imageLoadListener);

    void loadImage(ImageView imageView, String str, ImageLoadListener imageLoadListener);

    void preLoad(Context context, String str);

    void startGif(Context context, ImageView imageView, Uri uri, Drawable drawable, int i, FrescoGifListener frescoGifListener);
}
