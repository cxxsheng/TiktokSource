package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog", f = "DraftTransDialog.kt", i = {}, l = {99}, m = "showReceiverVersionMismatchDialog", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransDialog$showReceiverVersionMismatchDialog$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public DraftTransDialog$showReceiverVersionMismatchDialog$1(Continuation<? super DraftTransDialog$showReceiverVersionMismatchDialog$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DraftTransDialog.LJFF(null, this);
    }
}
