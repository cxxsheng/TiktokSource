package com.bytedance.sdk.xbridge.cn.runtime.depend;

import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;

/* loaded from: classes5.dex */
public interface IChooseMediaResultCallback {
    void onFailure(int i, String str);

    void onSuccess(XChooseMediaResults xChooseMediaResults, String str);
}
