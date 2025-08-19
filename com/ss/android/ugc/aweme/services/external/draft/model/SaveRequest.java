package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SaveRequest extends BaseRequest {
    public boolean notify;

    public final boolean getNotify() {
        return this.notify;
    }

    public final void setNotify(boolean z) {
        this.notify = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRequest(DraftSaveFrom saveFrom) {
        super(saveFrom);
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        this.notify = true;
    }
}
