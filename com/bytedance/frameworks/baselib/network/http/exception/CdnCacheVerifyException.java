package com.bytedance.frameworks.baselib.network.http.exception;

import java.io.IOException;

/* loaded from: classes3.dex */
public class CdnCacheVerifyException extends IOException {
    public CdnCacheVerifyException() {
    }

    public CdnCacheVerifyException(String str) {
        super(str);
    }

    public CdnCacheVerifyException(Throwable th) {
        initCause(th);
    }

    public CdnCacheVerifyException(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
