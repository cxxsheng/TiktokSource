package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1", f = "CloudAlbumInnerService.kt", i = {}, l = {983}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$addItemStateListenerForMob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumInnerService$addItemStateListenerForMob$1(CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$addItemStateListenerForMob$1> continuation) {
        super(2, continuation);
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$addItemStateListenerForMob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            final Flow<EcTaskItem> flowLJ = this.this$0.LJ();
            if (flowLJ != null) {
                final CloudAlbumInnerService cloudAlbumInnerService = this.this$0;
                Flow flowFlowOn = FlowKt.flowOn(new Flow<Pair<? extends List<? extends EcAsset>, ? extends EcTaskItem>>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Pair<? extends List<? extends EcAsset>, ? extends EcTaskItem>> flowCollector, Continuation continuation) {
                        Object objCollect = flowLJ.collect(new AnonymousClass2(flowCollector, cloudAlbumInnerService), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* loaded from: classes5.dex */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ CloudAlbumInnerService b;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2", f = "CloudAlbumInnerService.kt", i = {0}, l = {220, 219}, m = "emit", n = {"ecItem"}, s = {"L$1"})
                        /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public Object L$1;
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

                        public AnonymousClass2(FlowCollector flowCollector, CloudAlbumInnerService cloudAlbumInnerService) {
                            this.a = flowCollector;
                            this.b = cloudAlbumInnerService;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                            /*
                                r7 = this;
                                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L61
                                r6 = r9
                                com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2$1 r6 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                                int r2 = r6.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L61
                                int r2 = r2 - r1
                                r6.label = r2
                            L12:
                                java.lang.Object r1 = r6.result
                                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r6.label
                                r4 = 2
                                r3 = 1
                                if (r0 == 0) goto L28
                                if (r0 == r3) goto L46
                                if (r0 != r4) goto L67
                                kotlin.ResultKt.throwOnFailure(r1)
                            L25:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L28:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r2 = r7.a
                                cn.ever.cloud.sdk.entity.EcTaskItem r8 = (cn.ever.cloud.sdk.entity.EcTaskItem) r8
                                com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r1 = r7.b
                                java.lang.String r0 = r8.getAssetId()
                                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                                r6.L$0 = r2
                                r6.L$1 = r8
                                r6.label = r3
                                java.lang.Object r1 = r1.LJIL(r0, r6)
                                if (r1 != r5) goto L4f
                                return r5
                            L46:
                                java.lang.Object r8 = r6.L$1
                                java.lang.Object r2 = r6.L$0
                                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                                kotlin.ResultKt.throwOnFailure(r1)
                            L4f:
                                kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r8)
                                r0 = 0
                                r6.L$0 = r0
                                r6.L$1 = r0
                                r6.label = r4
                                java.lang.Object r0 = r2.emit(r1, r6)
                                if (r0 != r5) goto L25
                                return r5
                            L61:
                                com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2$1 r6 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1$2$1
                                r6.<init>(r9)
                                goto L12
                            L67:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addItemStateListenerForMob$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                if (flowFlowOn != null) {
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kan
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Boolean boolBoxBoolean;
                            int iIntValue;
                            Pair pair = (Pair) obj2;
                            List list = (List) pair.getFirst();
                            EcTaskItem ecTaskItem = (EcTaskItem) pair.getSecond();
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    boolBoxBoolean = Boxing.boxBoolean(((EcAsset) list.get(0)).isVideo());
                                } else {
                                    boolBoxBoolean = null;
                                }
                                if (ecTaskItem.getState() == 5) {
                                    EcMob.LJJIJ(0, ecTaskItem.getTaskKey(), ecTaskItem.getAssetId(), boolBoxBoolean, Integer.MIN_VALUE, null);
                                } else if (ecTaskItem.getState() == 4) {
                                    String taskKey = ecTaskItem.getTaskKey();
                                    String assetId = ecTaskItem.getAssetId();
                                    Integer errCode = ecTaskItem.getErrCode();
                                    if (errCode != null) {
                                        iIntValue = errCode.intValue();
                                    } else {
                                        iIntValue = Integer.MIN_VALUE;
                                    }
                                    EcMob.LJJIJ(1, taskKey, assetId, boolBoxBoolean, iIntValue, ecTaskItem.getErrMsg());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
