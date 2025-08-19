package com.ss.android.ugc.aweme.im.sdk.chat.gameinvite;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OpenPlatformRoomInfoException extends RuntimeException {
    public final int errCode;
    public final String errMsg;

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformRoomInfoException(int i, String errMsg) {
        super(errMsg);
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.errCode = i;
        this.errMsg = errMsg;
    }
}
