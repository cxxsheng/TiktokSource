package com.ss.android.ugc.aweme.album.importpipeline.tasks.image;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TarotDraftCopyException extends IllegalStateException {
    public final String msg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TarotDraftCopyException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
    }
}
