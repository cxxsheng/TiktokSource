package com.hihonor.mcs.media.datacenter.thumbmanager;

import android.graphics.Bitmap;

/* loaded from: classes43.dex */
public interface ThumbResultCallback {
    void onThumbRequestFailed(String str, String str2, int i, int i2);

    void onThumbRequestSuccess(String str, String str2, int i, Bitmap bitmap);
}
