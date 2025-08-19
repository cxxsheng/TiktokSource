package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1855820yHh;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$queryDbRelationProgress$1", f = "IncentiveChatModelImpl.kt", i = {0}, l = {1904}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$queryDbRelationProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ boolean $isGroup;
    public final /* synthetic */ MutableLiveData<C1855820yHh> $mutableLiveData;
    public long J$0;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$queryDbRelationProgress$1(IncentiveChatModelImpl incentiveChatModelImpl, String str, MutableLiveData<C1855820yHh> mutableLiveData, boolean z, Continuation<? super IncentiveChatModelImpl$queryDbRelationProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatModelImpl;
        this.$conversationId = str;
        this.$mutableLiveData = mutableLiveData;
        this.$isGroup = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$queryDbRelationProgress$1(this.this$0, this.$conversationId, this.$mutableLiveData, this.$isGroup, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 0
            r6 = 1
            if (r0 == 0) goto L7e
            if (r0 != r6) goto La9
            long r3 = r8.J$0
            kotlin.ResultKt.throwOnFailure(r9)
        L11:
            X.0yHh r9 = (X.C1855820yHh) r9
            if (r9 == 0) goto L7c
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r1 = r8.this$0
            androidx.lifecycle.MutableLiveData<X.0yHh> r0 = r8.$mutableLiveData
            java.lang.Object r0 = r0.getValue()
            X.0yHh r0 = (X.C1855820yHh) r0
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl.LJJLIIIJJIZ(r0, r9)
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r1 = r8.this$0
            boolean r0 = r8.$isGroup
            java.util.concurrent.ConcurrentHashMap r1 = r1.LJJJJIZL(r0)
            java.lang.String r0 = r8.$conversationId
            java.lang.Object r0 = r1.get(r0)
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            if (r0 == 0) goto L40
            java.lang.Object r5 = r0.getValue()
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r5 = (com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation) r5
        L40:
            boolean r0 = X.C1855640yHP.LIZLLL(r5)
            if (r0 == 0) goto L7a
            r7 = 1
            androidx.lifecycle.MutableLiveData<X.0yHh> r0 = r8.$mutableLiveData
            r0.setValue(r9)
        L4c:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "queryDbProgress cost="
            r5.append(r0)
            long r1 = r1 - r3
            r5.append(r1)
            java.lang.String r0 = ",foundrecord="
            r5.append(r0)
            if (r9 != 0) goto L65
            r6 = 0
        L65:
            r5.append(r6)
            java.lang.String r0 = ",update="
            r5.append(r0)
            r5.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            r7 = 0
            goto L4c
        L7c:
            r7 = 0
            goto L4c
        L7e:
            kotlin.ResultKt.throwOnFailure(r9)
            long r3 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r1 = r8.this$0
            java.lang.String r0 = r8.$conversationId
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r0 = r1.LJJIJIL(r0)
            if (r0 == 0) goto Lb1
            java.lang.String r2 = r0.getRelationId()
            if (r2 == 0) goto Lb1
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1 r0 = new com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1
            r0.<init>(r2, r5)
            r8.J$0 = r3
            r8.label = r6
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r8)
            if (r9 != r7) goto L11
            return r7
        La9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$queryDbRelationProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
