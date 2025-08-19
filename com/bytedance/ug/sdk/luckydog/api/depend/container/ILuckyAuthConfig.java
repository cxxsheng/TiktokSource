package com.bytedance.ug.sdk.luckydog.api.depend.container;

import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IAuthCallback;

/* loaded from: classes19.dex */
public interface ILuckyAuthConfig {
    void authAlipay(String str, IAuthCallback iAuthCallback);

    void authWechat(IAuthCallback iAuthCallback);
}
