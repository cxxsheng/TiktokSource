package com.ss.android.excitingvideo.reward.strategy;

import X.C0LSJ;
import X.C18P7;
import X.C21431718nI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HostSideLedOneStageStrategy extends AbsNextRewardInfoStrategy {
    public final C18P7 LIZIZ;
    public final C0LSJ LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    @Override // com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy$provideNextRewardResult$1
            if (r0 == 0) goto L56
            r7 = r9
            com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy$provideNextRewardResult$1 r7 = (com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy$provideNextRewardResult$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L56
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 0
            r3 = 1
            r2 = 2
            if (r0 == 0) goto L2f
            if (r0 == r3) goto L27
            if (r0 != r2) goto L5c
            kotlin.ResultKt.throwOnFailure(r6)
        L26:
            return r6
        L27:
            java.lang.Object r1 = r7.L$0
            com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy r1 = (com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            X.18O4 r1 = new X.18O4
            X.0LSJ r0 = r8.LIZJ
            java.lang.String r0 = r0.LIZ
            r1.<init>(r4, r0, r3, r3)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r6 = r8.LIZLLL(r1, r7)
            if (r6 != r5) goto L46
            return r5
        L46:
            r1 = r8
        L47:
            X.18O6 r6 = (X.C18O6) r6
            X.18P7 r0 = r1.LIZIZ
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r6 = r1.LIZJ(r6, r0, r7)
            if (r6 != r5) goto L26
            return r5
        L56:
            com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy$provideNextRewardResult$1 r7 = new com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy$provideNextRewardResult$1
            r7.<init>(r8, r9)
            goto L12
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostSideLedOneStageStrategy(C21431718nI config, C18P7 oneStageAbility, C0LSJ rewardContext) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(oneStageAbility, "oneStageAbility");
        Intrinsics.checkNotNullParameter(rewardContext, "rewardContext");
        this.LIZIZ = oneStageAbility;
        this.LIZJ = rewardContext;
    }
}
