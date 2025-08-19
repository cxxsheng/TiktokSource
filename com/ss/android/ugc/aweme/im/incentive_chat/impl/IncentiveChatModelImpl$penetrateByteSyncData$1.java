package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$penetrateByteSyncData$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {1660}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$penetrateByteSyncData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizType;
    public final /* synthetic */ String $content;
    public final /* synthetic */ String $dataStr;
    public final /* synthetic */ IncentiveChatModelImpl.Source $source;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$penetrateByteSyncData$1(String str, String str2, IncentiveChatModelImpl incentiveChatModelImpl, IncentiveChatModelImpl.Source source, String str3, Continuation<? super IncentiveChatModelImpl$penetrateByteSyncData$1> continuation) {
        super(2, continuation);
        this.$bizType = str;
        this.$dataStr = str2;
        this.this$0 = incentiveChatModelImpl;
        this.$source = source;
        this.$content = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$penetrateByteSyncData$1(this.$bizType, this.$dataStr, this.this$0, this.$source, this.$content, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1 incentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1 = new IncentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1(this.$bizType, this.$dataStr, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, incentiveChatModelImpl$penetrateByteSyncData$1$conversationId$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) objWithContext;
        if (str2 != null) {
            IncentiveChatModelImpl incentiveChatModelImpl = this.this$0;
            IncentiveChatModelImpl.Source source = this.$source;
            String str3 = this.$content;
            boolean zLLIFFJFJJ = ConversationExtKt.LLIFFJFJJ(str2);
            if (source == IncentiveChatModelImpl.Source.ByteSync) {
                str = str3;
            } else {
                str = null;
            }
            if (source != IncentiveChatModelImpl.Source.CommandMessage && source != IncentiveChatModelImpl.Source.P2P) {
                str3 = null;
            }
            IncentiveChatModelImpl.LJJJLZIJ(incentiveChatModelImpl, str2, zLLIFFJFJJ, null, str, str3, 4);
        }
        return Unit.INSTANCE;
    }
}
