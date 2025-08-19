package com.lynx.fresco;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.tasm.ui.image.ImageUtils;

/* loaded from: classes32.dex */
public class FrescoImagePrefetchHelper {
    public static DataSource<Void> prefetchImageToBitmapCache(String str, Bitmap.Config config, Object obj) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return null;
        }
        return Fresco.getImagePipeline().prefetchToBitmapCache(ImageUtils.getImageRequestBuilder(uri, config, false).build(), obj);
    }
}
