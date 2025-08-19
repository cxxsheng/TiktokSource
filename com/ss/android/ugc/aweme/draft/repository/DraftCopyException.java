package com.ss.android.ugc.aweme.draft.repository;

import X.C427300GiT;
import java.io.IOException;
import kotlin.jvm.JvmStatic;

/* loaded from: classes2.dex */
public final class DraftCopyException extends IOException {
    public static final C427300GiT Companion = new C427300GiT();
    public String errorHandlerName;

    @JvmStatic
    public static final boolean isDiskFull(String str) {
        Companion.getClass();
        return C427300GiT.LIZIZ(str);
    }

    public final String getErrorHandlerName() {
        return this.errorHandlerName;
    }

    public DraftCopyException(String str) {
        super(str);
    }

    public final void setErrorHandlerName(String str) {
        this.errorHandlerName = str;
    }

    public DraftCopyException(String str, Throwable th) {
        super(str, th);
    }
}
