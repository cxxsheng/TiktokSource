package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class BaseRequest {
    public Function2<? super AwemeDraft, ? super Continuation<? super Unit>, ? extends Object> onPreSave;
    public final DraftSaveFrom saveFrom;

    public final Function2<AwemeDraft, Continuation<? super Unit>, Object> getOnPreSave() {
        return this.onPreSave;
    }

    public final DraftSaveFrom getSaveFrom() {
        return this.saveFrom;
    }

    public final void setOnPreSave(Function2<? super AwemeDraft, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.onPreSave = function2;
    }

    public BaseRequest(DraftSaveFrom saveFrom) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        this.saveFrom = saveFrom;
    }
}
