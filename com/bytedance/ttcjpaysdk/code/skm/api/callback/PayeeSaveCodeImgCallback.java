package com.bytedance.ttcjpaysdk.code.skm.api.callback;

import android.graphics.Bitmap;

/* loaded from: classes35.dex */
public interface PayeeSaveCodeImgCallback {

    public static final class DefaultImpls {
        public static void onGetImgResult(PayeeSaveCodeImgCallback payeeSaveCodeImgCallback, Bitmap bitmap) {
        }

        public static void onSaveImgResult(PayeeSaveCodeImgCallback payeeSaveCodeImgCallback, int i) {
        }
    }

    void onGetImgResult(Bitmap bitmap);

    void onSaveImgResult(int i);
}
