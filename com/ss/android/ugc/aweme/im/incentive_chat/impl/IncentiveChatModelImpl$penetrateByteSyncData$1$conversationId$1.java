package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0KOJ;
import X.C1855820yHh;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $bizType;
    public final /* synthetic */ String $dataStr;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1(String str, String str2, Continuation<? super IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1> continuation) {
        super(2, continuation);
        this.$bizType = str;
        this.$dataStr = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1(this.$bizType, this.$dataStr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChatRelation chatRelationLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$bizType, "relation_reload_data")) {
                C0KOJ c0koj = (C0KOJ) GsonUtil.LJ(C0KOJ.class, this.$dataStr);
                if (c0koj == null || (chatRelationLIZ = c0koj.LIZ()) == null) {
                    return null;
                }
                return chatRelationLIZ.getConversationId();
            }
            C1855820yHh c1855820yHh = (C1855820yHh) GsonUtil.LJ(C1855820yHh.class, this.$dataStr);
            if (c1855820yHh == null) {
                return null;
            }
            return c1855820yHh.LIZJ();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
