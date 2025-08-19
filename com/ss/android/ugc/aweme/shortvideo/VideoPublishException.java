package com.ss.android.ugc.aweme.shortvideo;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;

/* loaded from: classes11.dex */
public class VideoPublishException extends RuntimeException {
    public boolean isUserNetworkBad;

    public boolean isUserNetworkBad() {
        return this.isUserNetworkBad;
    }

    public boolean isCauseByApiServerException() {
        return getCause() instanceof ApiServerException;
    }

    public boolean isCauseByNoSpaceLeft() {
        if (!(getCause() instanceof SynthetiseException) || ((SynthetiseException) getCause()).getCode() != 100101) {
            return false;
        }
        return true;
    }

    public VideoPublishException(Throwable th) {
        super(th);
    }

    public VideoPublishException(Throwable th, boolean z) {
        super(th);
        this.isUserNetworkBad = z;
    }
}
