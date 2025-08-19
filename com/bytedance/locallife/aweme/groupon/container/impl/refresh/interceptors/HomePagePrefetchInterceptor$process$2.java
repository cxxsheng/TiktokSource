package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.C370490EXs;
import X.C972460bIv;
import X.C972830bJW;
import X.C973460bKX;
import X.C973550bKg;
import X.C976320bP9;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor$process$2", f = "HomePagePrefetchInterceptor.kt", i = {0, 1}, l = {74, 99, 120}, m = "invokeSuspend", n = {"params", "grouponPreloadViewModel"}, s = {"L$0", "L$0"})
/* loaded from: classes17.dex */
public final class HomePagePrefetchInterceptor$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C370490EXs>, Object> {
    public final /* synthetic */ GrouponRefreshEngine $engine;
    public final /* synthetic */ C972460bIv $trace;
    public Object L$0;
    public int label;
    public final /* synthetic */ HomePagePrefetchInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomePagePrefetchInterceptor$process$2(C972460bIv c972460bIv, GrouponRefreshEngine grouponRefreshEngine, HomePagePrefetchInterceptor homePagePrefetchInterceptor, Continuation<? super HomePagePrefetchInterceptor$process$2> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.$engine = grouponRefreshEngine;
        this.this$0 = homePagePrefetchInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomePagePrefetchInterceptor$process$2(this.$trace, this.$engine, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C370490EXs> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor$process$2$3", f = "HomePagePrefetchInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor$process$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ GrouponRefreshEngine $engine;
        public final /* synthetic */ C976320bP9 $grouponPreloadViewModel;
        public final /* synthetic */ C973460bKX $struct;
        public final /* synthetic */ C972460bIv $trace;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C972460bIv c972460bIv, GrouponRefreshEngine grouponRefreshEngine, C973460bKX c973460bKX, C976320bP9 c976320bP9, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$trace = c972460bIv;
            this.$engine = grouponRefreshEngine;
            this.$struct = c973460bKX;
            this.$grouponPreloadViewModel = c976320bP9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$trace, this.$engine, this.$struct, this.$grouponPreloadViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C976320bP9 c976320bP9;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C972460bIv c972460bIv = this.$trace;
                if (c972460bIv != null) {
                    C972460bIv.LIZ(c972460bIv, "HomePagePrefetchInterceptor_Main");
                }
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.$engine.LIZ);
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJJJJZ(System.currentTimeMillis());
                }
                C973460bKX c973460bKX = this.$struct;
                if (c973460bKX != null && (c976320bP9 = this.$grouponPreloadViewModel) != null) {
                    c976320bP9.a.setValue(c973460bKX);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor$process$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
