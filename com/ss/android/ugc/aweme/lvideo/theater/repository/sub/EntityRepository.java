package com.ss.android.ugc.aweme.lvideo.theater.repository.sub;

import X.C09I5;
import X.C09I6;
import X.C09J8;
import X.C09J9;
import X.InterfaceC2383809Fp;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.repository.TheaterApiV2;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class EntityRepository {
    public final MutableStateFlow<C09I5<List<InterfaceC2383809Fp>>> LIZ;
    public final StateFlow<C09I5<List<InterfaceC2383809Fp>>> LIZIZ;
    public final C09J8 LIZJ;
    public boolean LIZLLL;
    public int LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.09J8] */
    public EntityRepository(final TheaterApiV2 api) {
        Intrinsics.checkNotNullParameter(api, "api");
        MutableStateFlow<C09I5<List<InterfaceC2383809Fp>>> MutableStateFlow = StateFlowKt.MutableStateFlow(C09I6.LIZIZ);
        this.LIZ = MutableStateFlow;
        this.LIZIZ = FlowKt.asStateFlow(MutableStateFlow);
        this.LIZJ = new FlowUseCase<C09J9, BlockListResp>(api) { // from class: X.09J8
            public final TheaterApiV2 LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZIZ = api;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<BlockListResp>> LIZ(C09J9 c09j9) {
                C09J9 parameters = c09j9;
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                return ResultKt.LIZ(this.LIZIZ.getAmonV1(parameters.LIZ, parameters.LIZIZ, parameters.LIZJ, parameters.LIZLLL, Integer.valueOf(parameters.LJ), parameters.LJFF));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1] */
    public final EntityRepository$refreshHistory$$inlined$map$1 LIZIZ(String id, PageEntityType requestType, int i, String scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        final Flow flowOnEach = FlowKt.onEach(LIZIZ(new C09J9(id, requestType.getValue(), 10, 0, i, scene)), new EntityRepository$refreshHistory$1(System.currentTimeMillis(), null));
        return new Flow<BlockBeanInfo>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super BlockBeanInfo> flowCollector, Continuation continuation) {
                Object objCollect = flowOnEach.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2", f = "EntityRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L77
                        r7 = r11
                        com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2$1 r7 = (com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                        int r2 = r7.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L77
                        int r2 = r2 - r1
                        r7.label = r2
                    L12:
                        java.lang.Object r1 = r7.result
                        java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r7.label
                        r8 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r8) goto L7d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r5 = r9.a
                        X.09I5 r10 = (X.C09I5) r10
                        java.lang.Object r0 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(r10)
                        com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp r0 = (com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp) r0
                        r4 = 0
                        if (r0 == 0) goto L6c
                        java.util.List r0 = r0.getBlockList()
                        if (r0 == 0) goto L6c
                        java.util.Iterator r3 = r0.iterator()
                    L3f:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L75
                        java.lang.Object r2 = r3.next()
                        r0 = r2
                        com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo r0 = (com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo) r0
                        int r1 = r0.getBlockStyle()
                        com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle r0 = com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle.History
                        int r0 = r0.getValue()
                        if (r1 != r0) goto L3f
                    L58:
                        com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo r2 = (com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo) r2
                        if (r2 == 0) goto L6c
                        java.lang.Object r0 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(r10)
                        com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse r0 = (com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse) r0
                        if (r0 == 0) goto L68
                        com.ss.android.ugc.aweme.feed.model.LogPbBean r4 = r0.getLogPB()
                    L68:
                        r2.setLogPb(r4)
                        r4 = r2
                    L6c:
                        r7.label = r8
                        java.lang.Object r0 = r5.emit(r4, r7)
                        if (r0 != r6) goto L22
                        return r6
                    L75:
                        r2 = r4
                        goto L58
                    L77:
                        com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2$1 r7 = new com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1$2$1
                        r7.<init>(r11)
                        goto L12
                    L7d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$refreshHistory$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }

    public final Flow<C09I5<BlockListResp>> LIZ(String id, PageEntityType requestType, int i, LoadType loadType, String scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (loadType == LoadType.REFRESH) {
            this.LJ = 0;
        }
        return ResultKt.LJI(FlowKt.onEach(LIZIZ(new C09J9(id, requestType.getValue(), 20, this.LJ, i, scene)), new EntityRepository$getEntity$1(System.currentTimeMillis(), loadType, null)), new ALambdaS477S0200000_4(loadType, this, 92));
    }
}
