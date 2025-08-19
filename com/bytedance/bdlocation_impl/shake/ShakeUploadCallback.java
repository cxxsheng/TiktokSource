package com.bytedance.bdlocation_impl.shake;

import com.bytedance.bdlocation.callback.UploadCallback;
import com.bytedance.bdlocation.exception.BDLocationException;

/* loaded from: classes41.dex */
public interface ShakeUploadCallback extends UploadCallback {
    void onError(BDLocationException bDLocationException);

    void onSuccess();
}
