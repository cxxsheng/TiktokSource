package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InvisibleSaveRequest extends SaveRequest {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvisibleSaveRequest(DraftSaveFrom saveFrom) {
        super(saveFrom);
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
    }
}
