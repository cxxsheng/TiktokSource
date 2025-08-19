package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQI;
import X.C529510Kiw;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.DeleteTopicResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.MemoryStorageModelsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$deleteTopic$2$1$1", f = "MemoryManagerImpl.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$deleteTopic$2$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $convShortId;
    public final /* synthetic */ String $convShortIdStr;
    public final /* synthetic */ boolean $isDeleteAllTopic;
    public final /* synthetic */ C529510Kiw $memoriesData;
    public final /* synthetic */ DeleteTopicResponse $response;
    public final /* synthetic */ String $topicId;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$deleteTopic$2$1$1(C529510Kiw c529510Kiw, boolean z, String str, DeleteTopicResponse deleteTopicResponse, MemoryManagerImpl memoryManagerImpl, String str2, long j, Continuation<? super MemoryManagerImpl$deleteTopic$2$1$1> continuation) {
        super(1, continuation);
        this.$memoriesData = c529510Kiw;
        this.$isDeleteAllTopic = z;
        this.$topicId = str;
        this.$response = deleteTopicResponse;
        this.this$0 = memoryManagerImpl;
        this.$convShortIdStr = str2;
        this.$convShortId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MemoryManagerImpl$deleteTopic$2$1$1(this.$memoriesData, this.$isDeleteAllTopic, this.$topicId, this.$response, this.this$0, this.$convShortIdStr, this.$convShortId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            MemoryStorageModelsKt.LIZ(this.$memoriesData, this.$isDeleteAllTopic, this.$topicId, this.$response.LJJLIIIJLJLI());
            MemoryManagerImpl memoryManagerImpl = this.this$0;
            String str = this.$convShortIdStr;
            C529510Kiw c529510Kiw = this.$memoriesData;
            final long j = this.$convShortId;
            C0KQI c0kqi = new C0KQI(j) { // from class: X.0KQG
            };
            this.label = 1;
            if (memoryManagerImpl.LJFF(str, c529510Kiw, c0kqi, true, false, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
