package com.bytedance.bdp.appbase.netapi.base;

/* loaded from: classes4.dex */
public interface RequestCallback<T> {
    void onResult(NetResult<T> netResult);
}
