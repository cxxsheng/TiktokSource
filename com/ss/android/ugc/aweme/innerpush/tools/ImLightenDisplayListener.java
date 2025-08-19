package com.ss.android.ugc.aweme.innerpush.tools;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;

/* loaded from: classes32.dex */
public interface ImLightenDisplayListener extends ImageDisplayListener {

    public static final class DefaultImpls {
        public static void onComplete(ImLightenDisplayListener imLightenDisplayListener, Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        }

        public static void onFailed(ImLightenDisplayListener imLightenDisplayListener, Uri uri, View view, Throwable th) {
        }

        public static void onIntermediateImageFailed(ImLightenDisplayListener imLightenDisplayListener, Uri uri, Throwable th) {
        }

        public static void onIntermediateImageSet(ImLightenDisplayListener imLightenDisplayListener, Uri uri, ImageInfo imageInfo) {
        }

        public static void onRelease(ImLightenDisplayListener imLightenDisplayListener, Uri uri) {
        }

        public static void onStart(ImLightenDisplayListener imLightenDisplayListener, Uri uri, View view) {
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable);

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onFailed(Uri uri, View view, Throwable th);

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onIntermediateImageFailed(Uri uri, Throwable th);

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onIntermediateImageSet(Uri uri, ImageInfo imageInfo);

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onRelease(Uri uri);

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    void onStart(Uri uri, View view);
}
