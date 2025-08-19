package com.sina.weibo.sdk.network;

import com.sina.weibo.sdk.network.base.RequestResult;
import com.sina.weibo.sdk.network.target.Target;

/* loaded from: classes3.dex */
public interface IRequestService {
    <T> RequestCancelable asyncRequest(IRequestParam iRequestParam, Target<T> target);

    RequestResult request(IRequestParam iRequestParam);

    <T> T request(IRequestParam iRequestParam, Class<T> cls);
}
