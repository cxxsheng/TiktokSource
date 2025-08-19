package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.DeleteTopicResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$deleteTopic$2", f = "MemoryManagerImpl.kt", i = {}, l = {356, 357, 358}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$deleteTopic$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $convShortId;
    public final /* synthetic */ String $convShortIdStr;
    public final /* synthetic */ boolean $isDeleteAllTopic;
    public final /* synthetic */ DeleteTopicResponse $response;
    public final /* synthetic */ String $topicId;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$deleteTopic$2(MemoryManagerImpl memoryManagerImpl, String str, boolean z, String str2, DeleteTopicResponse deleteTopicResponse, long j, Continuation<? super MemoryManagerImpl$deleteTopic$2> continuation) {
        super(2, continuation);
        this.this$0 = memoryManagerImpl;
        this.$convShortIdStr = str;
        this.$isDeleteAllTopic = z;
        this.$topicId = str2;
        this.$response = deleteTopicResponse;
        this.$convShortId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$deleteTopic$2(this.this$0, this.$convShortIdStr, this.$isDeleteAllTopic, this.$topicId, this.$response, this.$convShortId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r8 = r18
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r5 = r17
            int r1 = r5.label
            r3 = 3
            r7 = 2
            r0 = 1
            if (r1 == 0) goto L1b
            if (r1 == r0) goto L29
            if (r1 == r7) goto L3d
            if (r1 != r3) goto L60
            kotlin.ResultKt.throwOnFailure(r8)
        L18:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            r5.label = r0
            r0 = 50
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r4) goto L2c
            return r4
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
        L2c:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r0 = r5.this$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r6 = r0.LIZ
            java.lang.String r2 = r5.$convShortIdStr
            r5.label = r7
            r1 = 1
            r0 = 1
            java.lang.Object r8 = r6.LJ(r2, r0, r1, r5)
            if (r8 != r4) goto L40
            return r4
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
        L40:
            X.0Kiw r8 = (X.C529510Kiw) r8
            if (r8 == 0) goto L18
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r12 = r5.this$0
            java.lang.String r13 = r5.$convShortIdStr
            boolean r9 = r5.$isDeleteAllTopic
            java.lang.String r10 = r5.$topicId
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.DeleteTopicResponse r11 = r5.$response
            long r14 = r5.$convShortId
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$deleteTopic$2$1$1 r7 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$deleteTopic$2$1$1
            r16 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16)
            r5.label = r3
            java.lang.Object r0 = r12.LJ(r13, r7, r5)
            if (r0 != r4) goto L18
            return r4
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$deleteTopic$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
