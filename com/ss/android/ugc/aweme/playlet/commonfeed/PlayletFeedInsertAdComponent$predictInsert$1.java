package com.ss.android.ugc.aweme.playlet.commonfeed;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent", f = "PlayletFeedInsertAdComponent.kt", i = {}, l = {350}, m = "predictInsert", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletFeedInsertAdComponent$predictInsert$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletFeedInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletFeedInsertAdComponent$predictInsert$1(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, Continuation<? super PlayletFeedInsertAdComponent$predictInsert$1> continuation) {
        super(continuation);
        this.this$0 = playletFeedInsertAdComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJLLJ(null, this);
    }
}
