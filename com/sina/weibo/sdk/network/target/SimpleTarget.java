package com.sina.weibo.sdk.network.target;

import com.sina.weibo.sdk.network.base.WbResponse;

/* loaded from: classes3.dex */
public abstract class SimpleTarget extends BaseTarget {
    public abstract void onSuccess(String str);

    @Override // com.sina.weibo.sdk.network.target.Target
    public final void onRequestSuccess(Object obj) {
        onSuccess(String.valueOf(obj));
    }

    @Override // com.sina.weibo.sdk.network.target.Target
    public String transResponse(WbResponse wbResponse) {
        return wbResponse.body().string();
    }
}
