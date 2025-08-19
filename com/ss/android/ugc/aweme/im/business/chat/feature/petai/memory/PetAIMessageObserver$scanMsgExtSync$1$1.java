package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQP;
import X.C529970Kjg;
import X.InterfaceC525370KcG;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.PetAIMessageObserver$scanMsgExtSync$1$1", f = "MemoryManagerImpl.kt", i = {}, l = {1471}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PetAIMessageObserver$scanMsgExtSync$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $msg;
    public int label;
    public final /* synthetic */ C529970Kjg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetAIMessageObserver$scanMsgExtSync$1$1(Message message, C529970Kjg c529970Kjg, Continuation<? super PetAIMessageObserver$scanMsgExtSync$1$1> continuation) {
        super(2, continuation);
        this.$msg = message;
        this.this$0 = c529970Kjg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PetAIMessageObserver$scanMsgExtSync$1$1(this.$msg, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onGetMessage,needSyncByExt,msgId=");
            sb.append(this.$msg.getMsgId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC525370KcG interfaceC525370KcG = this.this$0.c;
            long conversationShortId = this.$msg.getConversationShortId();
            if (this.$msg.isSelf()) {
                i = 1;
            } else {
                i = 2;
            }
            C0KQP c0kqp = new C0KQP(conversationShortId, i) { // from class: X.0KQM
            };
            this.label = 1;
            if (interfaceC525370KcG.LIZJ(c0kqp, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
