package com.lynx.tasm.ui.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;

/* loaded from: classes32.dex */
public class ImageLoaderCallback {
    public boolean isPendingLoad() {
        return false;
    }

    public void onImageDstSize(int i, int i2) {
    }

    public void onImageLoadFailed(String str) {
    }

    public void onImageLoadFailed(String str, int i, int i2) {
    }

    public void onImageLoadSuccess(int i, int i2) {
    }

    public void onImageStartLoad() {
    }

    public void onImageLoadFailed(LynxError lynxError, int i, int i2) {
        String strRelease;
        if (lynxError != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lynxError.getSummaryMessage());
            sb.append(": ");
            sb.append(lynxError.getRootCause());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        onImageLoadFailed(strRelease, i, i2);
    }
}
