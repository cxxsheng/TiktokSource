package com.ss.android.ugc.aweme.ad.video;

import X.C145N;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.video.utils.AdVideoBrandResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1$result$1", f = "AdVideoBrandPresenter.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AdVideoBrandPresenter$onRequestData$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AdVideoBrandResponse>, Object> {
    public int label;
    public final /* synthetic */ C145N this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdVideoBrandPresenter$onRequestData$1$result$1(C145N c145n, Continuation<? super AdVideoBrandPresenter$onRequestData$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = c145n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdVideoBrandPresenter$onRequestData$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AdVideoBrandResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1$result$1$1", f = "AdVideoBrandPresenter.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1$result$1$1, reason: invalid class name */
    /* loaded from: classes36.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AdVideoBrandResponse>, Object> {
        public int label;
        public final /* synthetic */ C145N this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C145N c145n, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c145n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AdVideoBrandResponse> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0051 A[PHI: r7
          0x0051: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:37:0x004f, B:35:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r2 = 1
                if (r0 == 0) goto Lf
                if (r0 != r2) goto L77
                kotlin.ResultKt.throwOnFailure(r10)
            Le:
                return r10
            Lf:
                kotlin.ResultKt.throwOnFailure(r10)
                X.145N r0 = r9.this$0
                X.0tlP r3 = r0.k
                if (r3 == 0) goto L75
                com.ss.ugc.aweme.LVideoBriefStruct r0 = r3.a
                if (r0 == 0) goto L75
                com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
                if (r0 == 0) goto L75
                com.ss.ugc.aweme.AlbumAdInfo r0 = r0.adInfo
                if (r0 == 0) goto L75
                com.ss.ugc.aweme.AlbumAdScene r0 = r0.adBefore
                if (r0 == 0) goto L75
                int r4 = r0.adType
            L2a:
                if (r3 == 0) goto L73
                com.ss.ugc.aweme.LVideoBriefStruct r0 = r3.a
                if (r0 == 0) goto L73
                com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
                if (r0 == 0) goto L73
                com.ss.ugc.aweme.AlbumAdInfo r0 = r0.adInfo
                if (r0 == 0) goto L73
                com.ss.ugc.aweme.AlbumAdScene r0 = r0.adUnderVideo
                if (r0 == 0) goto L73
                int r5 = r0.adType
            L3e:
                java.lang.String r8 = ""
                if (r3 == 0) goto L4e
                com.ss.ugc.aweme.LVideoBriefStruct r0 = r3.a
                if (r0 == 0) goto L4e
                com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
                if (r0 == 0) goto L4e
                java.lang.String r7 = r0.albumId
                if (r7 != 0) goto L51
            L4e:
                r7 = r8
                if (r3 == 0) goto L5e
            L51:
                com.ss.ugc.aweme.LVideoBriefStruct r0 = r3.a
                if (r0 == 0) goto L5e
                com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
                if (r0 == 0) goto L5e
                java.lang.String r0 = r0.episodeId
                if (r0 == 0) goto L5e
                r8 = r0
            L5e:
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.video.utils.AdVideoBrandNetworkUtils.LIZ
                java.lang.String r6 = "long_video"
                r9.label = r2
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.video.utils.AdVideoBrandNetworkUtils.LIZ
                java.lang.Object r3 = r0.getValue()
                com.ss.android.ugc.aweme.ad.video.utils.AdVideBrandApi r3 = (com.ss.android.ugc.aweme.ad.video.utils.AdVideBrandApi) r3
                java.lang.Object r10 = r3.getAdVideoBrand(r4, r5, r6, r7, r8, r9)
                if (r10 != r1) goto Le
                return r1
            L73:
                r5 = 0
                goto L3e
            L75:
                r4 = 3
                goto L2a
            L77:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1$result$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
