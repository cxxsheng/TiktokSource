package com.huawei.hms.common.api;

import com.huawei.hms.common.Feature;

/* loaded from: classes3.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    public final Feature feature;

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.feature + " is unsupported";
    }

    public UnsupportedApiCallException(Feature feature) {
        this.feature = feature;
    }
}
