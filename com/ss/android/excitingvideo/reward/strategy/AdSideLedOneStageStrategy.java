package com.ss.android.excitingvideo.reward.strategy;

import X.C18P7;
import X.C21431718nI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AdSideLedOneStageStrategy extends AbsNextRewardInfoStrategy {
    public final C18P7 LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    @Override // com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy$provideNextRewardResult$1
            if (r0 == 0) goto L7c
            r8 = r11
            com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy$provideNextRewardResult$1 r8 = (com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy$provideNextRewardResult$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r9 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 0
            r5 = 1
            r4 = 2
            r3 = 3
            if (r0 == 0) goto L3e
            if (r0 == r5) goto L36
            if (r0 == r4) goto L2a
            if (r0 != r3) goto L82
            kotlin.ResultKt.throwOnFailure(r9)
        L29:
            return r9
        L2a:
            java.lang.Object r0 = r8.L$1
            com.ss.android.excitingvideo.morereward.INextRewardListener$ResultParams r0 = (com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams) r0
            java.lang.Object r2 = r8.L$0
            com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy r2 = (com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L36:
            java.lang.Object r2 = r8.L$0
            com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy r2 = (com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4d
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.L$0 = r10
            r8.label = r5
            java.lang.Object r9 = r10.LJFF(r8)
            if (r9 != r7) goto L4c
            return r7
        L4c:
            r2 = r10
        L4d:
            com.ss.android.excitingvideo.morereward.INextRewardListener$ResultParams r9 = (com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams) r9
            boolean r0 = r9.LIZ
            if (r0 == 0) goto L29
            X.18O4 r1 = new X.18O4
            java.lang.String r0 = r9.LJ
            r1.<init>(r0, r6, r5, r4)
            r8.L$0 = r2
            r8.L$1 = r9
            r8.label = r4
            java.lang.Object r1 = r2.LIZLLL(r1, r8)
            if (r1 != r7) goto L67
            return r7
        L67:
            r0 = r9
            r9 = r1
        L69:
            X.18O6 r9 = (X.C18O6) r9
            r9.LIZJ = r0
            X.18P7 r0 = r2.LIZIZ
            r8.L$0 = r6
            r8.L$1 = r6
            r8.label = r3
            java.lang.Object r9 = r2.LIZJ(r9, r0, r8)
            if (r9 != r7) goto L29
            return r7
        L7c:
            com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy$provideNextRewardResult$1 r8 = new com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy$provideNextRewardResult$1
            r8.<init>(r10, r11)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSideLedOneStageStrategy(C21431718nI config, C18P7 oneStageAbility) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(oneStageAbility, "oneStageAbility");
        this.LIZIZ = oneStageAbility;
    }
}
