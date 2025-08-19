package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1855640yHP;
import X.C1855820yHh;
import com.im.platform.PlatformAbility;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$onIncentiveDataReceive$4$1$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$onIncentiveDataReceive$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizType;
    public final /* synthetic */ String $it;
    public final /* synthetic */ String $mobScenePrefix;
    public final /* synthetic */ long $processStartTime;
    public final /* synthetic */ C1855820yHh $progress;
    public final /* synthetic */ long $publishTimeStamp;
    public final /* synthetic */ long $receiveServerTime;
    public final /* synthetic */ IncentiveChatModelImpl.Source $source;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$onIncentiveDataReceive$4$1$1(IncentiveChatModelImpl incentiveChatModelImpl, String str, C1855820yHh c1855820yHh, IncentiveChatModelImpl.Source source, long j, String str2, String str3, long j2, long j3, Continuation<? super IncentiveChatModelImpl$onIncentiveDataReceive$4$1$1> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatModelImpl;
        this.$it = str;
        this.$progress = c1855820yHh;
        this.$source = source;
        this.$publishTimeStamp = j;
        this.$mobScenePrefix = str2;
        this.$bizType = str3;
        this.$receiveServerTime = j2;
        this.$processStartTime = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$onIncentiveDataReceive$4$1$1(this.this$0, this.$it, this.$progress, this.$source, this.$publishTimeStamp, this.$mobScenePrefix, this.$bizType, this.$receiveServerTime, this.$processStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IncentiveChatModelImpl incentiveChatModelImpl = this.this$0;
            String str = this.$it;
            incentiveChatModelImpl.LJJLI(str, ConversationExtKt.LLIFFJFJJ(str), this.$progress, C1855640yHP.LIZLLL(this.this$0.LJJIJIL(this.$it)), this.$source.name(), 3);
            if (Math.min(this.$progress.LJI(), Math.min(this.$progress.LJIILIIL(), this.$publishTimeStamp)) > PlatformAbility.LIZIZ.getBootLog().LIZIZ()) {
                IncentiveChatModelImpl.LJJJJZI(this.$mobScenePrefix, this.$bizType, this.$receiveServerTime, this.$publishTimeStamp, this.$processStartTime, this.$progress);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
