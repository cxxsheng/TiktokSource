package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversation$4", f = "ConversationUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ConversationUtilKt$findConversation$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Conversation>, Object> {
    public final /* synthetic */ long $convShortId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationUtilKt$findConversation$4(long j, Continuation<? super ConversationUtilKt$findConversation$4> continuation) {
        super(2, continuation);
        this.$convShortId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConversationUtilKt$findConversation$4(this.$convShortId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Conversation> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return C1723450uqC.LIZ().LJIILJJIL(this.$convShortId);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
