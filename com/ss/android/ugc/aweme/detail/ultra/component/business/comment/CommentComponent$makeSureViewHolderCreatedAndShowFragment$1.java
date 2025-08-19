package com.ss.android.ugc.aweme.detail.ultra.component.business.comment;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentComponent$makeSureViewHolderCreatedAndShowFragment$1", f = "CommentComponent.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommentComponent$makeSureViewHolderCreatedAndShowFragment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $commentPageType;
    public final /* synthetic */ int $count;
    public final /* synthetic */ String $refId;
    public int label;
    public final /* synthetic */ CommentComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentComponent$makeSureViewHolderCreatedAndShowFragment$1(CommentComponent commentComponent, Aweme aweme, int i, String str, int i2, Continuation<? super CommentComponent$makeSureViewHolderCreatedAndShowFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = commentComponent;
        this.$aweme = aweme;
        this.$commentPageType = i;
        this.$refId = str;
        this.$count = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentComponent$makeSureViewHolderCreatedAndShowFragment$1(this.this$0, this.$aweme, this.$commentPageType, this.$refId, this.$count, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(50L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CommentComponent commentComponent = this.this$0;
        Aweme aweme = this.$aweme;
        commentComponent.LJIJJ(this.$refId, this.$commentPageType, this.$count + 1, aweme);
        return Unit.INSTANCE;
    }
}
