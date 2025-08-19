package com.ss.android.ugc.aweme.draft.repository;

import X.C429090GlM;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftLoadFailException extends IOException {
    public C429090GlM draftRestoreResult;

    public final C429090GlM getDraftRestoreResult() {
        return this.draftRestoreResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftLoadFailException(C429090GlM draftRestoreResult) {
        super(draftRestoreResult.LIZIZ);
        Intrinsics.checkNotNullParameter(draftRestoreResult, "draftRestoreResult");
        this.draftRestoreResult = draftRestoreResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftLoadFailException(C429090GlM draftRestoreResult, Throwable th) {
        super(draftRestoreResult.LIZIZ, th);
        Intrinsics.checkNotNullParameter(draftRestoreResult, "draftRestoreResult");
        this.draftRestoreResult = draftRestoreResult;
    }
}
