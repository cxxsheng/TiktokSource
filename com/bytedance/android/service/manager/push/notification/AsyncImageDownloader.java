package com.bytedance.android.service.manager.push.notification;

import X.C451280Hg3;
import X.InterfaceC451330Hg8;
import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public interface AsyncImageDownloader extends InterfaceC451330Hg8 {
    void asyncDownloadImage(C451280Hg3 c451280Hg3, ImageDownloadCallback imageDownloadCallback);

    @Override // X.InterfaceC451330Hg8
    /* synthetic */ Bitmap downloadImage(C451280Hg3 c451280Hg3);
}
