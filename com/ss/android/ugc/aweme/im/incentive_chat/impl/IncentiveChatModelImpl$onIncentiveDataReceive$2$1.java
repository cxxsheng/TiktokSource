package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0FQE;
import X.C0KDX;
import X.C1855030yGQ;
import X.C1855750yHa;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0000400_36;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$onIncentiveDataReceive$2$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$onIncentiveDataReceive$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizType;
    public final /* synthetic */ long $dataTimestamp;
    public final /* synthetic */ C0KDX $it;
    public final /* synthetic */ String $mobScenePrefix;
    public final /* synthetic */ long $processStartTime;
    public final /* synthetic */ long $publishTimeStamp;
    public final /* synthetic */ long $receiveServerTime;
    public final /* synthetic */ IncentiveChatModelImpl.Source $source;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$onIncentiveDataReceive$2$1(IncentiveChatModelImpl incentiveChatModelImpl, C0KDX c0kdx, IncentiveChatModelImpl.Source source, long j, long j2, String str, String str2, long j3, long j4, Continuation<? super IncentiveChatModelImpl$onIncentiveDataReceive$2$1> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatModelImpl;
        this.$it = c0kdx;
        this.$source = source;
        this.$dataTimestamp = j;
        this.$publishTimeStamp = j2;
        this.$mobScenePrefix = str;
        this.$bizType = str2;
        this.$receiveServerTime = j3;
        this.$processStartTime = j4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$onIncentiveDataReceive$2$1(this.this$0, this.$it, this.$source, this.$dataTimestamp, this.$publishTimeStamp, this.$mobScenePrefix, this.$bizType, this.$receiveServerTime, this.$processStartTime, continuation);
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
            C0KDX c0kdx = this.$it;
            IncentiveChatModelImpl.Source source = this.$source;
            incentiveChatModelImpl.getClass();
            C1855750yHa c1855750yHaLIZ = c0kdx.LIZ();
            if (c1855750yHaLIZ != null) {
                incentiveChatModelImpl.LJJLIIIJ(c0kdx.LIZIZ(), c1855750yHaLIZ, source.name());
            }
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleQuotaAdd incentive chat quota change， UID：");
            sb.append(C0FQE.LIZ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (Math.min(this.$dataTimestamp, this.$publishTimeStamp) > PlatformAbility.LIZIZ.getBootLog().LIZIZ()) {
                C1855030yGQ c1855030yGQ = C1855030yGQ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.$mobScenePrefix);
                sb2.append(this.$bizType);
                c1855030yGQ.LIZ(StringBuilderCache.release(sb2), null, new ALambdaS0S0000400_36(this.$receiveServerTime, this.$publishTimeStamp, this.$processStartTime, this.$dataTimestamp, 0), true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
