package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1754270vdu;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$inChatRoom$2", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IncentiveChatModelImpl$inChatRoom$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$inChatRoom$2(Conversation conversation, Continuation<? super IncentiveChatModelImpl$inChatRoom$2> continuation) {
        super(2, continuation);
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$inChatRoom$2(this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String conversationId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SessionInfo sessionInfoLJJIZ = C1754270vdu.LIZIZ().LJJIZ(ActivityStack.getTopActivity(), true, true);
            if (sessionInfoLJJIZ != null) {
                conversationId = sessionInfoLJJIZ.getConversationId();
            } else {
                conversationId = null;
            }
            return Boxing.boxBoolean(Intrinsics.areEqual(conversationId, this.$conversation.getConversationId()));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
