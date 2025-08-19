package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C529400Kil;
import X.C529450Kiq;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.AggrInfoResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$handleAggrInfoResponse$2", f = "MemoryManagerImpl.kt", i = {}, l = {629, 631}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$handleAggrInfoResponse$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ AggrInfoResponse $aggrInfo;
    public final /* synthetic */ boolean $checkEncryptKey;
    public final /* synthetic */ String $convShortId;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$handleAggrInfoResponse$2(AggrInfoResponse aggrInfoResponse, MemoryManagerImpl memoryManagerImpl, String str, boolean z, Continuation<? super MemoryManagerImpl$handleAggrInfoResponse$2> continuation) {
        super(1, continuation);
        this.$aggrInfo = aggrInfoResponse;
        this.this$0 = memoryManagerImpl;
        this.$convShortId = str;
        this.$checkEncryptKey = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MemoryManagerImpl$handleAggrInfoResponse$2(this.$aggrInfo, this.this$0, this.$convShortId, this.$checkEncryptKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numLJ;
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
            C529400Kil c529400KilLJJLIIJ = this.$aggrInfo.LJJLIIJ();
            if (c529400KilLJJLIIJ != null && (numLJ = c529400KilLJJLIIJ.LJ()) != null && numLJ.intValue() == 0 && c529400KilLJJLIIJ.LIZLLL() != null) {
                MemoryManagerImpl memoryManagerImpl = this.this$0;
                String str = this.$convShortId;
                this.label = 1;
                if (memoryManagerImpl.LJIJ(str, c529400KilLJJLIIJ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        C529450Kiq c529450KiqLJJLIIIJLJLI = this.$aggrInfo.LJJLIIIJLJLI();
        if (c529450KiqLJJLIIIJLJLI != null) {
            MemoryManagerImpl memoryManagerImpl2 = this.this$0;
            String str2 = this.$convShortId;
            boolean z = this.$checkEncryptKey;
            this.label = 2;
            if (memoryManagerImpl2.LJIILLIIL(c529450KiqLJJLIIIJLJLI, str2, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
