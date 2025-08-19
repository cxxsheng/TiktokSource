package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import X.C1148920ftX;
import X.C1251120iYN;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl$onBizLaunchModeInfoUpdate$1", f = "SdkImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class HostAbilityImpl$onBizLaunchModeInfoUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1148920ftX $bizLaunchModeInfo;
    public final /* synthetic */ C1251120iYN $launchInfo;
    public int label;
    public final /* synthetic */ HostAbilityImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostAbilityImpl$onBizLaunchModeInfoUpdate$1(HostAbilityImpl hostAbilityImpl, C1251120iYN c1251120iYN, C1148920ftX c1148920ftX, Continuation<? super HostAbilityImpl$onBizLaunchModeInfoUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = hostAbilityImpl;
        this.$launchInfo = c1251120iYN;
        this.$bizLaunchModeInfo = c1148920ftX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HostAbilityImpl$onBizLaunchModeInfoUpdate$1(this.this$0, this.$launchInfo, this.$bizLaunchModeInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092 A[PHI: r9
      0x0092: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String) binds: [B:16:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl$onBizLaunchModeInfoUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
