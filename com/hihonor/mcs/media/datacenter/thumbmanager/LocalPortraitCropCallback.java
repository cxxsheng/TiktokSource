package com.hihonor.mcs.media.datacenter.thumbmanager;

import android.graphics.Bitmap;

/* loaded from: classes43.dex */
public interface LocalPortraitCropCallback {
    void onPortraitCropFailed(String str, int i);

    void onPortraitCropSuccess(String str, Bitmap bitmap);
}
