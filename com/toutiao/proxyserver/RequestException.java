package com.toutiao.proxyserver;

import java.io.IOException;

/* loaded from: classes36.dex */
public class RequestException extends IOException {
    public int errorCode;

    public RequestException(String str) {
        super(str);
        this.errorCode = 1;
    }

    public RequestException(String str, int i) {
        super(str);
        this.errorCode = i;
    }
}
