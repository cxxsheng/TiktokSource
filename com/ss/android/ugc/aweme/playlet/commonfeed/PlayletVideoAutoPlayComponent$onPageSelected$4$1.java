package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1693640u47;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent$onPageSelected$4$1", f = "PlayletVideoAutoPlayComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletVideoAutoPlayComponent$onPageSelected$4$1 extends SuspendLambda implements Function2<C1693640u47, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayletVideoAutoPlayComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletVideoAutoPlayComponent$onPageSelected$4$1(PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent, Continuation<? super PlayletVideoAutoPlayComponent$onPageSelected$4$1> continuation) {
        super(2, continuation);
        this.this$0 = playletVideoAutoPlayComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletVideoAutoPlayComponent$onPageSelected$4$1 playletVideoAutoPlayComponent$onPageSelected$4$1 = new PlayletVideoAutoPlayComponent$onPageSelected$4$1(this.this$0, continuation);
        playletVideoAutoPlayComponent$onPageSelected$4$1.L$0 = obj;
        return playletVideoAutoPlayComponent$onPageSelected$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1693640u47 c1693640u47, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1693640u47, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LLIIIL((C1693640u47) this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
