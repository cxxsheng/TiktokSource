package com.ss.android.ugc.aweme.bizmodule.c2feed.feed;

import X.AbstractC976890bQ4;
import X.C973590bKk;
import X.C973620bKn;
import X.C973840bL9;
import X.InterfaceC973680bKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2FeedRequester$Companion$refresh$3", f = "NearbyC2FeedRequester.kt", i = {0}, l = {67, 83}, m = "invokeSuspend", n = {"pullType"}, s = {"I$0"})
/* loaded from: classes17.dex */
public final class NearbyC2FeedRequester$Companion$refresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NearbyC2FeedData<NearbyC2CardData>>, Object> {
    public final /* synthetic */ InterfaceC973680bKt $c2Context;
    public final /* synthetic */ AbstractC976890bQ4 $feedRequestVM;
    public final /* synthetic */ NearbyC2FmpManager $fmpManager;
    public final /* synthetic */ C973590bKk<C973840bL9> $params;
    public final /* synthetic */ C973620bKn $requestExtraParams;
    public int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2FeedRequester$Companion$refresh$3(C973590bKk<C973840bL9> c973590bKk, NearbyC2FmpManager nearbyC2FmpManager, InterfaceC973680bKt interfaceC973680bKt, C973620bKn c973620bKn, AbstractC976890bQ4 abstractC976890bQ4, Continuation<? super NearbyC2FeedRequester$Companion$refresh$3> continuation) {
        super(2, continuation);
        this.$params = c973590bKk;
        this.$fmpManager = nearbyC2FmpManager;
        this.$c2Context = interfaceC973680bKt;
        this.$requestExtraParams = c973620bKn;
        this.$feedRequestVM = abstractC976890bQ4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2FeedRequester$Companion$refresh$3(this.$params, this.$fmpManager, this.$c2Context, this.$requestExtraParams, this.$feedRequestVM, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NearbyC2FeedData<NearbyC2CardData>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[PHI: r8
      0x0013: PHI (r8v7 java.lang.Object) = (r8v4 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x007f, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws org.json.JSONException {
        /*
            r15 = this;
            r8 = r16
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r1 = 2
            r4 = 1
            if (r0 == 0) goto L14
            if (r0 == r4) goto L4e
            if (r0 != r1) goto L82
            kotlin.ResultKt.throwOnFailure(r8)
        L13:
            return r8
        L14:
            kotlin.ResultKt.throwOnFailure(r8)
            X.0bOY r3 = X.C975950bOY.LIZ
            X.0bKk<X.0bL9> r0 = r15.$params
            X.0bKl r0 = r0.LIZ
            r3.getClass()
            int r12 = X.C975950bOY.LIZIZ(r0)
            if (r12 != 0) goto L35
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r0 = r15.$fmpManager
            if (r0 == 0) goto L2d
            r0.LJJI()
        L2d:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r3 = r15.$fmpManager
            if (r3 == 0) goto L35
            r0 = 0
            r3.LJJJJ(r0)
        L35:
            int r0 = X.C973580bKj.LIZ()
            if (r0 == 0) goto L56
            X.0bKt r0 = r15.$c2Context
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r3 = r0.getPageType()
            r15.I$0 = r12
            r15.label = r4
            java.lang.String r0 = "feed_passive_refresh"
            java.lang.Object r8 = com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.LifeRealtimeUserActionsHelper.LIZ(r3, r12, r0, r15)
            if (r8 != r2) goto L53
            return r2
        L4e:
            int r12 = r15.I$0
            kotlin.ResultKt.throwOnFailure(r8)
        L53:
            java.lang.String r8 = (java.lang.String) r8
            goto L57
        L56:
            r8 = 0
        L57:
            X.0bKq r5 = new X.0bKq
            X.0bKn r4 = r15.$requestExtraParams
            java.lang.String r6 = r4.LIZ
            java.lang.String r7 = r4.LIZIZ
            X.0bKk<X.0bL9> r3 = r15.$params
            X.0bKl r0 = r3.LIZ
            java.lang.String r9 = r0.LIZLLL
            int r10 = r4.LIZJ
            ReqParams r0 = r3.LIZJ
            X.0bL9 r0 = (X.C973840bL9) r0
            X.0bLA r0 = r0.LIZJ
            java.lang.String r11 = r0.LJ
            r5.<init>(r6, r7, r8, r9, r10, r11)
            X.0bQ4 r10 = r15.$feedRequestVM
            X.0bKt r11 = r15.$c2Context
            X.0bKk<X.0bL9> r13 = r15.$params
            r15.label = r1
            r14 = r5
            java.lang.Object r8 = r10.Yk1(r11, r12, r13, r14, r15)
            if (r8 != r2) goto L13
            return r2
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2FeedRequester$Companion$refresh$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
