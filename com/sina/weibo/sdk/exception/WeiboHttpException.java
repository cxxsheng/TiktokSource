package com.sina.weibo.sdk.exception;

/* loaded from: classes3.dex */
public class WeiboHttpException extends WeiboException {
    public static final long serialVersionUID = 1;
    public final int mStatusCode;

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public WeiboHttpException(String str, int i) {
        super(str);
        this.mStatusCode = i;
    }
}
