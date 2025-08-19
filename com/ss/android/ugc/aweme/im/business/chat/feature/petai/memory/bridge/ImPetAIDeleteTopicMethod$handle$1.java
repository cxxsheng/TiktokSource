package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import X.InterfaceC529690KjE;
import X.InterfaceC529700KjF;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImPetAIDeleteTopicMethod$handle$1", f = "ImPetAIDeleteTopicMethod.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImPetAIDeleteTopicMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC529700KjF> $callback;
    public final /* synthetic */ long $conShortId;
    public final /* synthetic */ InterfaceC529690KjE $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImPetAIDeleteTopicMethod$handle$1(long j, InterfaceC529690KjE interfaceC529690KjE, CompletionBlock<InterfaceC529700KjF> completionBlock, Continuation<? super ImPetAIDeleteTopicMethod$handle$1> continuation) {
        super(2, continuation);
        this.$conShortId = j;
        this.$params = interfaceC529690KjE;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImPetAIDeleteTopicMethod$handle$1(this.$conShortId, this.$params, this.$callback, continuation);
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
            PetAIServiceImpl.LIZ.getClass();
            MemoryManagerImpl memoryManagerImplLJII = PetAIServiceImpl.LJII();
            long j = this.$conShortId;
            this.$params.getConId();
            boolean zIsDeleteAllTopic = this.$params.isDeleteAllTopic();
            String topicId = this.$params.getTopicId();
            String topicTitle = this.$params.getTopicTitle();
            Map<String, Object> topic = this.$params.getTopic();
            this.label = 1;
            obj = memoryManagerImplLJII.LJIIIZ(j, zIsDeleteAllTopic, topicId, topicTitle, topic, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Number number = (Number) obj;
        if (number != null) {
            InterfaceC529700KjF interfaceC529700KjF = (InterfaceC529700KjF) XBridgeKTXKt.createXModel(InterfaceC529700KjF.class);
            interfaceC529700KjF.setStatusCode(number);
            CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, interfaceC529700KjF, null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "deleteTopic error", null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
