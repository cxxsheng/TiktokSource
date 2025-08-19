package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RestoreRequest {
    public Function1<? super BriefAwemeDraft, Boolean> filter;
    public DraftQueryFrom queryFrom;
    public DraftLoadFrom restoreFrom;

    public final Function1<BriefAwemeDraft, Boolean> getFilter() {
        return this.filter;
    }

    public final DraftQueryFrom getQueryFrom() {
        return this.queryFrom;
    }

    public final DraftLoadFrom getRestoreFrom() {
        DraftLoadFrom draftLoadFrom = this.restoreFrom;
        if (draftLoadFrom != null) {
            return draftLoadFrom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("restoreFrom");
        return null;
    }

    public final void setFilter(Function1<? super BriefAwemeDraft, Boolean> function1) {
        this.filter = function1;
    }

    public final void setQueryFrom(DraftQueryFrom draftQueryFrom) {
        this.queryFrom = draftQueryFrom;
    }

    public final void setRestoreFrom(DraftLoadFrom draftLoadFrom) {
        Intrinsics.checkNotNullParameter(draftLoadFrom, "<set-?>");
        this.restoreFrom = draftLoadFrom;
    }
}
