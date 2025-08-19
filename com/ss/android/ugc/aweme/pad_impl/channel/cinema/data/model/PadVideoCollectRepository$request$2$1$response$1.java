package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C1830380xcf;
import X.C192426109t;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository$request$2$1$response$1", f = "PadVideoCollectRepository.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class PadVideoCollectRepository$request$2$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1830380xcf>, Object> {
    public final /* synthetic */ int $action;
    public final /* synthetic */ C192426109t $holderData;
    public int label;
    public final /* synthetic */ PadVideoCollectRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoCollectRepository$request$2$1$response$1(PadVideoCollectRepository padVideoCollectRepository, C192426109t c192426109t, int i, Continuation<? super PadVideoCollectRepository$request$2$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = padVideoCollectRepository;
        this.$holderData = c192426109t;
        this.$action = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoCollectRepository$request$2$1$response$1(this.this$0, this.$holderData, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1830380xcf> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[PHI: r1 r10
      0x0073: PHI (r1v8 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:28:0x0071, B:26:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r10v6 com.bytedance.android.livesdkapi.depend.model.live.episode.Episode) = 
      (r10v4 com.bytedance.android.livesdkapi.depend.model.live.episode.Episode)
      (r10v8 com.bytedance.android.livesdkapi.depend.model.live.episode.Episode)
     binds: [B:28:0x0071, B:26:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository$request$2$1$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
