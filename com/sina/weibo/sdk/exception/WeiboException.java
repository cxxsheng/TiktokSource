package com.sina.weibo.sdk.exception;

/* loaded from: classes3.dex */
public class WeiboException extends RuntimeException {
    public static final long serialVersionUID = 475022994858770424L;

    public WeiboException() {
    }

    public WeiboException(Throwable th) {
        super(th);
    }

    public WeiboException(String str) {
        super(str);
    }

    public WeiboException(String str, Throwable th) {
        super(str, th);
    }
}
