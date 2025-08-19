package com.lynx.tasm.ui.image.helper;

import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.lynx.tasm.ui.image.ImageResizeMethod;

/* loaded from: classes32.dex */
public class ImageResizeUtils {
    public static boolean shouldResize(ImageSource imageSource, ImageResizeMethod imageResizeMethod) {
        if (imageSource == null) {
            return false;
        }
        if (imageResizeMethod == ImageResizeMethod.AUTO) {
            if (!UriUtil.isLocalContentUri(imageSource.getUri()) && !UriUtil.isLocalFileUri(imageSource.getUri())) {
                return false;
            }
            return true;
        }
        if (imageResizeMethod != ImageResizeMethod.RESIZE) {
            return false;
        }
        return true;
    }

    public static ResizeOptions getResizeOptions(int i, int i2, int i3, int i4) {
        if (i3 > 0 && i4 > 0 && Math.abs(i - i3) <= 1 && Math.abs(i2 - i4) <= 1) {
            return new ResizeOptions(i3, i4);
        }
        return new ResizeOptions(i, i2);
    }
}
