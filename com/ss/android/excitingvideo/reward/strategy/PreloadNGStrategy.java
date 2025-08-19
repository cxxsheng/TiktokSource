package com.ss.android.excitingvideo.reward.strategy;

import X.C21431718nI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PreloadNGStrategy extends AbsNextRewardInfoStrategy {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadNGStrategy(C21431718nI config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    @Override // com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$1
            if (r0 == 0) goto L57
            r7 = r9
            com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$1 r7 = (com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r4 = 2
            r0 = 1
            if (r1 == 0) goto L30
            if (r1 == r0) goto L28
            if (r1 != r4) goto L5d
            java.lang.Object r3 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            return r3
        L28:
            java.lang.Object r2 = r7.L$0
            com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy r2 = (com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r7.L$0 = r8
            r7.label = r0
            java.lang.Object r6 = r8.LJFF(r7)
            if (r6 != r5) goto L3e
            return r5
        L3e:
            r2 = r8
        L3f:
            r3 = r6
            com.ss.android.excitingvideo.morereward.INextRewardListener$ResultParams r3 = (com.ss.android.excitingvideo.morereward.INextRewardListener.ResultParams) r3
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L27
            com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$2 r1 = new com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$2
            r0 = 0
            r1.<init>(r2, r3, r0)
            r7.L$0 = r3
            r7.label = r4
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r7)
            if (r0 != r5) goto L27
            return r5
        L57:
            com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$1 r7 = new com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$1
            r7.<init>(r8, r9)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
