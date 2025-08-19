package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncDBByColdStart$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {898, 908}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$syncDBByColdStart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $groupBizCode;
    public final /* synthetic */ int $privateBizCode;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$syncDBByColdStart$1(int i, int i2, IncentiveChatModelImpl incentiveChatModelImpl, Continuation<? super IncentiveChatModelImpl$syncDBByColdStart$1> continuation) {
        super(2, continuation);
        this.$privateBizCode = i;
        this.$groupBizCode = i2;
        this.this$0 = incentiveChatModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$syncDBByColdStart$1(this.$privateBizCode, this.$groupBizCode, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f A[Catch: all -> 0x01b2, Exception -> 0x01b4, TRY_LEAVE, TryCatch #6 {Exception -> 0x01b4, all -> 0x01b2, blocks: (B:16:0x0067, B:18:0x006f, B:21:0x00b3), top: B:98:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3 A[Catch: all -> 0x01b2, Exception -> 0x01b4, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x01b4, all -> 0x01b2, blocks: (B:16:0x0067, B:18:0x006f, B:21:0x00b3), top: B:98:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0252  */
    /* JADX WARN: Type inference failed for: r6v7, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncDBByColdStart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation> r10, boolean r11, boolean r12, java.util.Map.Entry<java.lang.String, ? extends androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation>> r13) {
        /*
            java.lang.Object r1 = r13.getKey()
            r0 = r10
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r1)
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r2 = (com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation) r2
            if (r2 == 0) goto L8b
            java.lang.Object r4 = r13.getValue()
            androidx.lifecycle.LiveData r4 = (androidx.lifecycle.LiveData) r4
            java.lang.Object r5 = r4.getValue()
            com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r5 = (com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation) r5
            if (r5 == 0) goto L74
            java.lang.String r1 = r5.getRelationId()
            java.lang.String r0 = r2.getRelationId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L74
            long r8 = r2.getLastUpdateTime()
            long r6 = r5.getLastUpdateTime()
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L74
            r3 = 0
            if (r11 == 0) goto L56
            java.lang.String r1 = r2.getConversationId()
            if (r1 == 0) goto L56
            int r0 = r1.length()
            if (r0 == 0) goto L56
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJIILL(r1, r3)
            if (r0 == 0) goto L56
            boolean r0 = r0.isGroupChat()
            if (r0 != 0) goto L74
        L56:
            if (r12 == 0) goto L8c
            java.lang.String r1 = r2.getConversationId()
            if (r1 == 0) goto L8c
            int r0 = r1.length()
            if (r0 == 0) goto L8c
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJIILL(r1, r3)
            if (r0 == 0) goto L8c
            boolean r0 = r0.isSingleChat()
            if (r0 == 0) goto L8c
        L74:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "need delete relation:"
            r1.append(r0)
            java.lang.String r0 = r2.getRelationId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        L8b:
            return
        L8c:
            java.util.List r0 = r2.getIdentityList()
            if (r0 == 0) goto Lce
            java.util.List r0 = r2.getIdentityList()
            if (r0 == 0) goto Lcc
            int r1 = r0.size()
        L9c:
            java.util.List r0 = r5.getIdentityList()
            if (r0 == 0) goto La6
            int r3 = r0.size()
        La6:
            if (r1 <= r3) goto Lce
            r4.postValue(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncDBByColdStart, use DB relation "
            r1.append(r0)
            java.lang.Object r0 = r13.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        Lc4:
            java.lang.Object r0 = r13.getKey()
            r10.remove(r0)
            return
        Lcc:
            r1 = 0
            goto L9c
        Lce:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncDBByColdStart ,not change "
            r1.append(r0)
            java.lang.Object r0 = r13.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            goto Lc4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncDBByColdStart$1.LIZ(java.util.Map, boolean, boolean, java.util.Map$Entry):void");
    }
}
