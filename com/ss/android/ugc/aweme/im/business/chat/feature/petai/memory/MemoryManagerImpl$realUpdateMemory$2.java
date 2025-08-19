package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQI;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$2", f = "MemoryManagerImpl.kt", i = {0, 1}, l = {1136, 1142}, m = "invokeSuspend", n = {"it", "convShortId"}, s = {"L$1", "J$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$realUpdateMemory$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $convShortIdStr;
    public final /* synthetic */ boolean $isAdd;
    public final /* synthetic */ C0KQI $refreshEvent;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$realUpdateMemory$2(C0KQI c0kqi, boolean z, String str, MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$realUpdateMemory$2> continuation) {
        super(2, continuation);
        this.$refreshEvent = c0kqi;
        this.$isAdd = z;
        this.$convShortIdStr = str;
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$realUpdateMemory$2(this.$refreshEvent, this.$isAdd, this.$convShortIdStr, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L3c
            if (r0 == r1) goto L54
            if (r0 != r3) goto L8c
            long r1 = r6.J$0
            kotlin.ResultKt.throwOnFailure(r7)
        L13:
            com.bytedance.im.core.model.Conversation r7 = (com.bytedance.im.core.model.Conversation) r7
            if (r7 == 0) goto L39
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r0 = r6.this$0
            java.lang.String r5 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJ(r7)
            if (r5 == 0) goto L39
            java.util.concurrent.ConcurrentHashMap r4 = r0.LJIILL()
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJJ(r5)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r3.<init>(r1, r0)
            r4.put(r5, r3)
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0KQI r5 = r6.$refreshEvent
            if (r5 == 0) goto L6c
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r0 = r6.this$0
            r6.L$0 = r0
            r6.L$1 = r5
            r6.label = r1
            r1 = 100
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r6)
            if (r1 != r4) goto L5d
            return r4
        L54:
            java.lang.Object r5 = r6.L$1
            java.lang.Object r0 = r6.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl) r0
            kotlin.ResultKt.throwOnFailure(r7)
        L5d:
            kotlin.Lazy r0 = r0.LJII
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.flow.MutableSharedFlow r0 = (kotlinx.coroutines.flow.MutableSharedFlow) r0
            boolean r0 = r0.tryEmit(r5)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L6c:
            boolean r0 = r6.$isAdd
            if (r0 == 0) goto L39
            java.lang.String r0 = r6.$convShortIdStr
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L94
            long r1 = r0.longValue()
            r0 = 0
            r6.L$0 = r0
            r6.L$1 = r0
            r6.J$0 = r1
            r6.label = r3
            java.lang.Object r7 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZ(r1, r6)
            if (r7 != r4) goto L13
            return r4
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$realUpdateMemory$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
