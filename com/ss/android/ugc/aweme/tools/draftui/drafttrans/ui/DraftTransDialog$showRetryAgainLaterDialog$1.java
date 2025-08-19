package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog", f = "DraftTransDialog.kt", i = {0}, l = {208}, m = "showRetryAgainLaterDialog", n = {"linkType"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class DraftTransDialog$showRetryAgainLaterDialog$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public DraftTransDialog$showRetryAgainLaterDialog$1(Continuation<? super DraftTransDialog$showRetryAgainLaterDialog$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DraftTransDialog.LJI(null, null, this);
    }
}
