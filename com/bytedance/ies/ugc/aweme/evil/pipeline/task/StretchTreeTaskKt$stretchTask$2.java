package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.StretchTreeTaskKt$stretchTask$2", f = "StretchTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class StretchTreeTaskKt$stretchTask$2 extends SuspendLambda implements Function1<Continuation<? super EvilStretchTree>, Object> {
    public final /* synthetic */ Card $card;
    public final /* synthetic */ PreCreateNodeView $preCreateNodeView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StretchTreeTaskKt$stretchTask$2(Card card, PreCreateNodeView preCreateNodeView, Continuation continuation) {
        super(1, continuation);
        this.$card = card;
        this.$preCreateNodeView = preCreateNodeView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new StretchTreeTaskKt$stretchTask$2(this.$card, this.$preCreateNodeView, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super EvilStretchTree> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.StretchTreeTaskKt$stretchTask$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
