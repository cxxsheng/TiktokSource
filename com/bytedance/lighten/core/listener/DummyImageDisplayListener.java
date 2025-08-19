package com.bytedance.lighten.core.listener;

import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;

/* loaded from: classes2.dex */
public abstract class DummyImageDisplayListener implements ImageDisplayListener {
    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onIntermediateImageFailed(Uri uri, Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onRelease(Uri uri) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onStart(Uri uri, View view) {
    }
}
