package com.bytedance.ies.bullet.redirect.data;

import X.C548010LUm;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RedirectException extends Exception {
    public static final C548010LUm Companion = new Object() { // from class: X.0LUm
    };
    public final int code;
    public final Exception exception;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectException(int i, String msg, Exception exc) {
        super(msg, exc);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.exception = exc;
    }
}
