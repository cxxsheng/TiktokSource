package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel", f = "DraftTransViewModel.kt", i = {}, l = {396}, m = "startServerSocket", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$startServerSocket$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$startServerSocket$1(DraftTransViewModel draftTransViewModel, Continuation<? super DraftTransViewModel$startServerSocket$1> continuation) {
        super(continuation);
        this.this$0 = draftTransViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Cl1(this);
    }
}
