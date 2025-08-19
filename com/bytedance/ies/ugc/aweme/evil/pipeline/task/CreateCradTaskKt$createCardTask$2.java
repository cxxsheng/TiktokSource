package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1868200ybf;
import X.C1868540ycD;
import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$2", f = "createCradTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class CreateCradTaskKt$createCardTask$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ NativeCard $card;
    public final /* synthetic */ C1868540ycD $loadContext;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateCradTaskKt$createCardTask$2(C1868540ycD c1868540ycD, NativeCard nativeCard, Continuation continuation) {
        super(1, continuation);
        this.$loadContext = c1868540ycD;
        this.$card = nativeCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new CreateCradTaskKt$createCardTask$2(this.$loadContext, this.$card, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868540ycD c1868540ycD = this.$loadContext;
            NativeCard card = this.$card;
            c1868540ycD.getClass();
            Intrinsics.checkNotNullParameter(card, "card");
            c1868540ycD.LIZ = C1868200ybf.LIZ(c1868540ycD.LJFF, card, c1868540ycD.LJIIJ, c1868540ycD.LJIIL);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
