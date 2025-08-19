package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onEnterChat$1", f = "MemoryManagerImpl.kt", i = {}, l = {484, 485}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$onEnterChat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$onEnterChat$1(MemoryManagerImpl memoryManagerImpl, Conversation conversation, Continuation<? super MemoryManagerImpl$onEnterChat$1> continuation) {
        super(2, continuation);
        this.this$0 = memoryManagerImpl;
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$onEnterChat$1(this.this$0, this.$conversation, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            if (!NetworkStateManager.getInstance().LIZ()) {
                IMLog2.LIZJ(IMModuleTag.PETAI, "onEnterChat,network not available");
                return Unit.INSTANCE;
            }
            if (this.$conversation.getConversationShortId() == 0) {
                IMLog2.LIZJ(IMModuleTag.PETAI, "onEnterChat,conversationShortId=0");
                return Unit.INSTANCE;
            }
            MemoryManagerImpl memoryManagerImpl = this.this$0;
            Conversation conversation = this.$conversation;
            this.label = 1;
            if (memoryManagerImpl.LJJIJIIJIL(conversation, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MemoryManagerImpl memoryManagerImpl2 = this.this$0;
        Conversation conversation2 = this.$conversation;
        this.label = 2;
        if (memoryManagerImpl2.LJJII(conversation2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
