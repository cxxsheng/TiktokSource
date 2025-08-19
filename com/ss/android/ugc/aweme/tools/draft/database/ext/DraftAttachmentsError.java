package com.ss.android.ugc.aweme.tools.draft.database.ext;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftAttachmentsError extends Throwable {
    public final String extra;
    public final String msg;

    public final String getExtra() {
        return this.extra;
    }

    public final String getMsg() {
        return this.msg;
    }

    public DraftAttachmentsError(String msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        this.extra = str;
    }
}
