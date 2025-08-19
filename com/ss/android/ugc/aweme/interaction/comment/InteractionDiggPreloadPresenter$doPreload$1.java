package com.ss.android.ugc.aweme.interaction.comment;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter", f = "InteractionDiggPreloadPresenter.kt", i = {0, 0, 0}, l = {BaseNotice.CREATOR}, m = "doPreload", n = {"this", "aid", "diggPreloadUidList"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class InteractionDiggPreloadPresenter$doPreload$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InteractionDiggPreloadPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionDiggPreloadPresenter$doPreload$1(InteractionDiggPreloadPresenter interactionDiggPreloadPresenter, Continuation<? super InteractionDiggPreloadPresenter$doPreload$1> continuation) {
        super(continuation);
        this.this$0 = interactionDiggPreloadPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.V(null, null, this);
    }
}
