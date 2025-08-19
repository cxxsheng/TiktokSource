package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DeleteRequest {
    public DraftDeleteFrom deleteFrom;

    public final DraftDeleteFrom getDeleteFrom() {
        DraftDeleteFrom draftDeleteFrom = this.deleteFrom;
        if (draftDeleteFrom != null) {
            return draftDeleteFrom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteFrom");
        return null;
    }

    public final void setDeleteFrom(DraftDeleteFrom draftDeleteFrom) {
        Intrinsics.checkNotNullParameter(draftDeleteFrom, "<set-?>");
        this.deleteFrom = draftDeleteFrom;
    }
}
