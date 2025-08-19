package com.ss.android.ugc.aweme.ml.video.channel.inner;

import X.C1B3Z;
import X.C2202831B3e;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class MLVideoInnerFlowRepository {
    public final C1B3Z LIZ;
    public final DataFilterManager LIZIZ;
    public final InnerFlowParams LIZJ;
    public final Lazy LIZLLL;

    public FlowUseCase<C2202831B3e, MLViewChannelResponse> LIZ() {
        return this.LIZ;
    }

    public MLVideoInnerFlowRepository(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = new C1B3Z();
        this.LIZIZ = new DataFilterManager(ProfileManager.VERSION, true);
        this.LIZJ = new InnerFlowParams(aweme, false);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(444));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r7, int r8, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$1
            if (r0 == 0) goto L6f
            r4 = r9
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$1 r4 = (com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L75
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L28
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams r1 = r6.LIZJ
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r0 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.REFRESH
            if (r7 != r0) goto L6d
            r0 = 1
        L33:
            r1.LJ = r0
            r1.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r1.LJFF = r7
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams r0 = r6.LIZJ
            r0.LJIIIZ = r8
            com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase r1 = r6.LIZ()
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams r0 = r6.LIZJ
            X.1B3e r0 = r0.LIZIZ()
            kotlinx.coroutines.flow.Flow r1 = r1.LIZIZ(r0)
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$2 r0 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$2
            r2 = 0
            r0.<init>(r6, r2)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.onStart(r1, r0)
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1 r0 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$$inlined$transform$1
            r0.<init>(r1, r2, r6, r7)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.flow(r0)
            r4.label = r3
            java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r0, r4)
            if (r1 != r5) goto L22
            return r5
        L6d:
            r0 = 0
            goto L33
        L6f:
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$1 r4 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository$getImmersionData$1
            r4.<init>(r6, r9)
            goto L12
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository.LIZIZ(com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
