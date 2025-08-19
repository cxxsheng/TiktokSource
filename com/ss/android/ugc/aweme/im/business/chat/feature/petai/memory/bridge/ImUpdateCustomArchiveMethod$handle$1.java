package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import X.C0KQS;
import X.C0KQU;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImUpdateCustomArchiveMethod$handle$1", f = "ImUpdateCustomArchiveMethod.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImUpdateCustomArchiveMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<C0KQS> $callback;
    public final /* synthetic */ long $conShortId;
    public final /* synthetic */ C0KQU $params;
    public final /* synthetic */ long $userIdLong;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImUpdateCustomArchiveMethod$handle$1(long j, C0KQU c0kqu, long j2, CompletionBlock<C0KQS> completionBlock, Continuation<? super ImUpdateCustomArchiveMethod$handle$1> continuation) {
        super(2, continuation);
        this.$conShortId = j;
        this.$params = c0kqu;
        this.$userIdLong = j2;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImUpdateCustomArchiveMethod$handle$1(this.$conShortId, this.$params, this.$userIdLong, this.$callback, continuation);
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
            String conId = this.$params.getConId();
            long j2 = this.$userIdLong;
            boolean enable = this.$params.getEnable();
            String content = this.$params.getContent();
            this.label = 1;
            obj = memoryManagerImplLJII.LJJIJIL(j, conId, j2, enable, content, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        Number number = (Number) pair.getFirst();
        String str = (String) pair.getSecond();
        if (number != null) {
            CompletionBlock<C0KQS> completionBlock = this.$callback;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KQS.class);
            ((C0KQS) xBaseModelCreateXModel).setStatusCode(number);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        } else {
            CompletionBlock<C0KQS> completionBlock2 = this.$callback;
            if (str == null) {
                str = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
