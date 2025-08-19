package com.ss.android.ugc.aweme.pad_impl.channel.cinema.section;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection", f = "GirdNormalSection.kt", i = {0}, l = {556}, m = "configHeadSection$suspendImpl", n = {"$this"}, s = {"L$0"})
/* loaded from: classes33.dex */
public final class GridNormalSection$configHeadSection$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GridNormalSection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridNormalSection$configHeadSection$1(GridNormalSection gridNormalSection, Continuation<? super GridNormalSection$configHeadSection$1> continuation) {
        super(continuation);
        this.this$0 = gridNormalSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GridNormalSection.LJIILL(this.this$0, this);
    }
}
