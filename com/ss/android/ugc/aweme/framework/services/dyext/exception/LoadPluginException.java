package com.ss.android.ugc.aweme.framework.services.dyext.exception;

/* loaded from: classes47.dex */
public final class LoadPluginException extends Exception {
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public LoadPluginException(int i) {
        this.errorCode = i;
    }
}
