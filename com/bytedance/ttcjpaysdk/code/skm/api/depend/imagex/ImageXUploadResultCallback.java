package com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex;

/* loaded from: classes35.dex */
public interface ImageXUploadResultCallback {

    public static final class DefaultImpls {
        public static void onComplete(ImageXUploadResultCallback imageXUploadResultCallback) {
        }
    }

    void onComplete();

    void onFail(String str, int i);

    void onSuccess(String str);
}
