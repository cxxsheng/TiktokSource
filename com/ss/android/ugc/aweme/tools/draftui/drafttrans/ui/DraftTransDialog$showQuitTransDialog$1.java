package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog", f = "DraftTransDialog.kt", i = {0}, l = {224}, m = "showQuitTransDialog", n = {"linkType"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class DraftTransDialog$showQuitTransDialog$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public DraftTransDialog$showQuitTransDialog$1(Continuation<? super DraftTransDialog$showQuitTransDialog$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DraftTransDialog.LJ(null, null, this);
    }
}
