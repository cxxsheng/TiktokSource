package com.ss.android.ugc.aweme.session.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DatabaseException extends RuntimeException {
    public DatabaseException() {
        this(null, null);
    }

    public DatabaseException(String str) {
        this(str, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DatabaseException(Throwable cause) {
        this(cause.toString(), cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public DatabaseException(String str, Throwable th) {
        super(str, th);
    }
}
