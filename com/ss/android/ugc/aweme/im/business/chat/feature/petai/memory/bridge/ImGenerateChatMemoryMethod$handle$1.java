package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import X.C521390KQc;
import X.InterfaceC521370KQa;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImGenerateChatMemoryMethod$handle$1", f = "ImGenerateChatMemoryMethod.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImGenerateChatMemoryMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $conShortId;
    public final /* synthetic */ InterfaceC521370KQa $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImGenerateChatMemoryMethod$handle$1(long j, InterfaceC521370KQa interfaceC521370KQa, Continuation<? super ImGenerateChatMemoryMethod$handle$1> continuation) {
        super(2, continuation);
        this.$conShortId = j;
        this.$params = interfaceC521370KQa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImGenerateChatMemoryMethod$handle$1(this.$conShortId, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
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
            long j = this.$conShortId;
            String conId = this.$params.getConId();
            String messageRange = this.$params.getMessageRange();
            if (this.$params.getNeedGenTopic()) {
                z = true;
            } else {
                z = false;
            }
            if (this.$params.getNeedGenArchive()) {
                z2 = true;
            } else {
                z2 = false;
            }
            C521390KQc c521390KQc = new C521390KQc(j, conId, messageRange, z, z2);
            PetAIServiceImpl.LIZ.getClass();
            MemoryManagerImpl memoryManagerImplLJII = PetAIServiceImpl.LJII();
            this.label = 1;
            if (memoryManagerImplLJII.LIZIZ(c521390KQc, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IMLog2.LIZ(IMModuleTag.PETAI, "ImGeneratePetAIChatMemoryMethod", null);
        return Unit.INSTANCE;
    }
}
