package com.ss.android.ugc.aweme.compliance.business.privacydialog.util;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PrivacyDialogBusinessException extends RuntimeException {
    public Throwable e;
    public String msg;

    public final Throwable getE() {
        return this.e;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setE(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<set-?>");
        this.e = th;
    }

    public final void setMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.msg = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyDialogBusinessException(String msg, Throwable e) {
        super(msg, e);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        this.msg = msg;
        this.e = e;
    }
}
