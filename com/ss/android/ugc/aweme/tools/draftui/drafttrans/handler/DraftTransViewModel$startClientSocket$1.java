package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel", f = "DraftTransViewModel.kt", i = {0, 0, 0}, l = {521}, m = "startClientSocket", n = {"this", "stage", "isRetry"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$startClientSocket$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$startClientSocket$1(DraftTransViewModel draftTransViewModel, Continuation<? super DraftTransViewModel$startClientSocket$1> continuation) {
        super(continuation);
        this.this$0 = draftTransViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Bl1(null, null, false, null, this);
    }
}
