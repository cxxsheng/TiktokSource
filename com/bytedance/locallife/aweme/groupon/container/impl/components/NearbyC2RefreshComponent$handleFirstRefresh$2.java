package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C972350bIk;
import X.C972830bJW;
import X.C973460bKX;
import X.C973550bKg;
import X.C973590bKk;
import X.C975700bO9;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$handleFirstRefresh$2", f = "NearbyC2RefreshComponent.kt", i = {}, l = {260, 283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent$handleFirstRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2PrefetchType $c2PrefetchType;
    public final /* synthetic */ C972350bIk<C973460bKX, C975700bO9> $config;
    public final /* synthetic */ C973590bKk<C975700bO9> $params;
    public int label;
    public final /* synthetic */ NearbyC2RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshComponent$handleFirstRefresh$2(NearbyC2PrefetchType nearbyC2PrefetchType, NearbyC2RefreshComponent nearbyC2RefreshComponent, C972350bIk<C973460bKX, C975700bO9> c972350bIk, C973590bKk<C975700bO9> c973590bKk, Continuation<? super NearbyC2RefreshComponent$handleFirstRefresh$2> continuation) {
        super(2, continuation);
        this.$c2PrefetchType = nearbyC2PrefetchType;
        this.this$0 = nearbyC2RefreshComponent;
        this.$config = c972350bIk;
        this.$params = c973590bKk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshComponent$handleFirstRefresh$2(this.$c2PrefetchType, this.this$0, this.$config, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$handleFirstRefresh$2$2", f = "NearbyC2RefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$handleFirstRefresh$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C972350bIk<C973460bKX, C975700bO9> $config;
        public final /* synthetic */ C973460bKX $data;
        public final /* synthetic */ long $homepageRequestEnd;
        public int label;
        public final /* synthetic */ NearbyC2RefreshComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, NearbyC2RefreshComponent nearbyC2RefreshComponent, C972350bIk<C973460bKX, C975700bO9> c972350bIk, C973460bKX c973460bKX, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$homepageRequestEnd = j;
            this.this$0 = nearbyC2RefreshComponent;
            this.$config = c972350bIk;
            this.$data = c973460bKX;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$homepageRequestEnd, this.this$0, this.$config, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.this$0.a.getPageType());
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJJJJZ(System.currentTimeMillis());
                }
                this.$config.LIZIZ.LJLJL(this.$data);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$handleFirstRefresh$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
