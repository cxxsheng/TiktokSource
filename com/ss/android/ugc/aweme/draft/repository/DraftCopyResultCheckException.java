package com.ss.android.ugc.aweme.draft.repository;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftCopyResultCheckException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftCopyResultCheckException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
