package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SecretException extends Exception {
    public final String toastMsg;

    public final String getToastMsg() {
        return this.toastMsg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecretException(String toastMsg) {
        super(toastMsg);
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        this.toastMsg = toastMsg;
    }
}
