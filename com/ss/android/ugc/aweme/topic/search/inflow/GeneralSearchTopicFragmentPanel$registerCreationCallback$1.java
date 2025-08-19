package com.ss.android.ugc.aweme.topic.search.inflow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel", f = "GeneralSearchTopicFragmentPanel.kt", i = {0, 1}, l = {195, 197}, m = "registerCreationCallback", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GeneralSearchTopicFragmentPanel$registerCreationCallback$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GeneralSearchTopicFragmentPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralSearchTopicFragmentPanel$registerCreationCallback$1(GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel, Continuation<? super GeneralSearchTopicFragmentPanel$registerCreationCallback$1> continuation) {
        super(continuation);
        this.this$0 = generalSearchTopicFragmentPanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A(false, this);
    }
}
