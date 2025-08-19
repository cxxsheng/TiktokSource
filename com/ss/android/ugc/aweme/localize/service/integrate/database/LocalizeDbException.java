package com.ss.android.ugc.aweme.localize.service.integrate.database;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeDbException extends Exception {
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final boolean isDbInnerError() {
        if (this.errorCode > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDbException(String msg, int i) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorCode = i;
    }
}
