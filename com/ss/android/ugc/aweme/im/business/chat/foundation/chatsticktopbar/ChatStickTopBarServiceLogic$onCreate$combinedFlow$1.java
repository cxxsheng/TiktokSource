package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import com.bytedance.im.core.model.Conversation;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$onCreate$combinedFlow$1", f = "ChatStickTopBarServiceLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ChatStickTopBarServiceLogic$onCreate$combinedFlow$1 extends SuspendLambda implements Function3<Boolean, Conversation, Continuation<? super Pair<? extends Boolean, ? extends Conversation>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public ChatStickTopBarServiceLogic$onCreate$combinedFlow$1(Continuation<? super ChatStickTopBarServiceLogic$onCreate$combinedFlow$1> continuation) {
        super(3, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Boolean bool, Conversation conversation, Continuation<? super Pair<Boolean, ? extends Conversation>> continuation) {
        ChatStickTopBarServiceLogic$onCreate$combinedFlow$1 chatStickTopBarServiceLogic$onCreate$combinedFlow$1 = new ChatStickTopBarServiceLogic$onCreate$combinedFlow$1(continuation);
        chatStickTopBarServiceLogic$onCreate$combinedFlow$1.L$0 = bool;
        chatStickTopBarServiceLogic$onCreate$combinedFlow$1.L$1 = conversation;
        return chatStickTopBarServiceLogic$onCreate$combinedFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Conversation conversation, Continuation<? super Pair<? extends Boolean, ? extends Conversation>> continuation) {
        return invoke2(bool, conversation, (Continuation<? super Pair<Boolean, ? extends Conversation>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to(this.L$0, this.L$1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
