package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1", f = "MomentDraftDataNode.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MomentDraftDataNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1(MomentDraftDataNode momentDraftDataNode, Continuation<? super MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1> continuation) {
        super(2, continuation);
        this.this$0 = momentDraftDataNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1(this.this$0, continuation);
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
            MomentDraftDataNode momentDraftDataNode = this.this$0;
            this.label = 1;
            if (momentDraftDataNode.LJIILL(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
