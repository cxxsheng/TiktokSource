package com.bytedance.sdk.xbridge.cn.runtime.depend;

import android.content.Context;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;

/* loaded from: classes5.dex */
public interface IHostMediaDepend {
    void handleJsInvoke(Context context, XChooseMediaParams xChooseMediaParams, IChooseMediaResultCallback iChooseMediaResultCallback);
}
