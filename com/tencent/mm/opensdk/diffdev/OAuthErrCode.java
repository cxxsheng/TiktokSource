package com.tencent.mm.opensdk.diffdev;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public enum OAuthErrCode {
    WechatAuth_Err_OK(0),
    WechatAuth_Err_NormalErr(-1),
    WechatAuth_Err_NetworkErr(-2),
    WechatAuth_Err_JsonDecodeErr(-3),
    WechatAuth_Err_Cancel(-4),
    WechatAuth_Err_Timeout(-5),
    WechatAuth_Err_Auth_Stopped(-6);

    public int code;

    OAuthErrCode(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OAuthErrCode:");
        sb.append(this.code);
        return StringBuilderCache.release(sb);
    }
}
