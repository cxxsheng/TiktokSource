package com.ss.android.ugc.aweme.wavepublish;

/* loaded from: classes11.dex */
public final class DebugPublishPrivacyPermissionSetFailed extends Throwable {
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public DebugPublishPrivacyPermissionSetFailed() {
        super("DebugPublishPrivacyPermissionSetFailed");
        this.errorCode = -2333;
    }
}
