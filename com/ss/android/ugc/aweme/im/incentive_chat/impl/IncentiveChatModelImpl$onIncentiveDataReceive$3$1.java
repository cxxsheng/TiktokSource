package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0KOJ;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$onIncentiveDataReceive$3$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$onIncentiveDataReceive$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizType;
    public final /* synthetic */ long $dataTimestamp;
    public final /* synthetic */ C0KOJ $it;
    public final /* synthetic */ String $mobScenePrefix;
    public final /* synthetic */ long $processStartTime;
    public final /* synthetic */ long $publishTimeStamp;
    public final /* synthetic */ long $receiveServerTime;
    public final /* synthetic */ IncentiveChatModelImpl.Source $source;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$onIncentiveDataReceive$3$1(IncentiveChatModelImpl incentiveChatModelImpl, C0KOJ c0koj, IncentiveChatModelImpl.Source source, long j, long j2, String str, String str2, long j3, long j4, Continuation<? super IncentiveChatModelImpl$onIncentiveDataReceive$3$1> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatModelImpl;
        this.$it = c0koj;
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
        return new IncentiveChatModelImpl$onIncentiveDataReceive$3$1(this.this$0, this.$it, this.$source, this.$dataTimestamp, this.$publishTimeStamp, this.$mobScenePrefix, this.$bizType, this.$receiveServerTime, this.$processStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$onIncentiveDataReceive$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
