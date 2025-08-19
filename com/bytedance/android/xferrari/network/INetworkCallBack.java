package com.bytedance.android.xferrari.network;

import X.C1824690xTU;
import java.util.List;

/* loaded from: classes31.dex */
public interface INetworkCallBack<T> {
    void onError(C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list);

    void onSuccess(T t2, List<? extends XQNameValuePair> list);
}
