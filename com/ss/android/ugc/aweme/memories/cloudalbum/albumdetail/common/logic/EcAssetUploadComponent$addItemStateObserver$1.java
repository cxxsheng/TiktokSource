package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import cn.ever.cloud.sdk.EverCloudSdk;
import cn.ever.cloud.sdk.api.UploadApi;
import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1", f = "EcAssetUploadComponent.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAssetUploadComponent$addItemStateObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $assetId;
    public int label;
    public final /* synthetic */ EcAssetUploadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetUploadComponent$addItemStateObserver$1(EcAssetUploadComponent ecAssetUploadComponent, String str, Continuation<? super EcAssetUploadComponent$addItemStateObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAssetUploadComponent;
        this.$assetId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAssetUploadComponent$addItemStateObserver$1(this.this$0, this.$assetId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Flow<EcTaskItem> itemState;
        UploadApi uploadApi;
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
            CloudAlbumInnerService cloudAlbumInnerServiceS0 = this.this$0.s0();
            long j = this.this$0.t0().LIZIZ;
            String assetId = this.$assetId;
            cloudAlbumInnerServiceS0.getClass();
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            EverCloudSdk everCloudSdk = cloudAlbumInnerServiceS0.LIZ;
            Flow flowFlowOn = null;
            if (everCloudSdk != null && (uploadApi = everCloudSdk.getUploadApi()) != null) {
                itemState = uploadApi.getItemState(String.valueOf(j), assetId);
            } else {
                itemState = null;
            }
            String str = this.$assetId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcAssetUploadComponent [addItemStateObserver]: UploadApi()?.getItemState return for assetId: ");
            sb.append(str);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            if (itemState == null) {
                C501180JeL.LIZ("EcAssetUploadComponent [addItemStateObserver]: failed cause flow is null");
            } else {
                String str2 = this.$assetId;
                final EcAssetUploadComponent ecAssetUploadComponent = this.this$0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcAssetUploadComponent [addItemStateObserver]: add map to flow for assetId: ");
                sb2.append(str2);
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                flowFlowOn = FlowKt.flowOn(new Flow<Pair<? extends EcAsset, ? extends EcTaskItem>>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Pair<? extends EcAsset, ? extends EcTaskItem>> flowCollector, Continuation continuation) {
                        Object objCollect = itemState.collect(new AnonymousClass2(flowCollector, ecAssetUploadComponent), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ EcAssetUploadComponent b;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2", f = "EcAssetUploadComponent.kt", i = {0}, l = {221, 219}, m = "emit", n = {"taskItem"}, s = {"L$1"})
                        /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector, EcAssetUploadComponent ecAssetUploadComponent) {
                            this.a = flowCollector;
                            this.b = ecAssetUploadComponent;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                            /*
                                r9 = this;
                                boolean r0 = r11 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto Lbb
                                r6 = r11
                                com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2$1 r6 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                                int r2 = r6.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto Lbb
                                int r2 = r2 - r1
                                r6.label = r2
                            L12:
                                java.lang.Object r1 = r6.result
                                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r6.label
                                java.lang.String r8 = "EcAssetUploadComponent ItemStateObserved assetId: "
                                r7 = 2
                                r2 = 1
                                if (r0 == 0) goto L2a
                                if (r0 == r2) goto L72
                                if (r0 != r7) goto Lc2
                                kotlin.ResultKt.throwOnFailure(r1)
                            L27:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L2a:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r4 = r9.a
                                cn.ever.cloud.sdk.entity.EcTaskItem r10 = (cn.ever.cloud.sdk.entity.EcTaskItem) r10
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                r1.append(r8)
                                java.lang.String r0 = r10.getAssetId()
                                r1.append(r0)
                                java.lang.String r0 = " taskKey: "
                                r1.append(r0)
                                java.lang.String r0 = r10.getTaskKey()
                                r1.append(r0)
                                java.lang.String r0 = " try to fetch updated EcAsset"
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                X.C501180JeL.LIZ(r0)
                                com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent r0 = r9.b
                                com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r1 = r0.s0()
                                java.lang.String r0 = r10.getAssetId()
                                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                                r6.L$0 = r4
                                r6.L$1 = r10
                                r6.label = r2
                                java.lang.Object r1 = r1.LJIL(r0, r6)
                                if (r1 != r5) goto L7d
                                return r5
                            L72:
                                java.lang.Object r10 = r6.L$1
                                cn.ever.cloud.sdk.entity.EcTaskItem r10 = (cn.ever.cloud.sdk.entity.EcTaskItem) r10
                                java.lang.Object r4 = r6.L$0
                                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                                kotlin.ResultKt.throwOnFailure(r1)
                            L7d:
                                java.util.List r1 = (java.util.List) r1
                                r3 = 0
                                if (r1 == 0) goto Lb9
                                r0 = 0
                                java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
                            L87:
                                kotlin.Pair r2 = kotlin.TuplesKt.to(r0, r10)
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                r1.append(r8)
                                java.lang.String r0 = r10.getAssetId()
                                r1.append(r0)
                                java.lang.String r0 = " fetched updated EcAsset: "
                                r1.append(r0)
                                java.lang.Object r0 = r2.getFirst()
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                X.C501180JeL.LIZ(r0)
                                r6.L$0 = r3
                                r6.L$1 = r3
                                r6.label = r7
                                java.lang.Object r0 = r4.emit(r2, r6)
                                if (r0 != r5) goto L27
                                return r5
                            Lb9:
                                r0 = r3
                                goto L87
                            Lbb:
                                com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2$1 r6 = new com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1$2$1
                                r6.<init>(r11)
                                goto L12
                            Lc2:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addItemStateObserver$1$invokeSuspend$lambda$2$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
            }
            C501180JeL.LIZ("EcAssetUploadComponent [addItemStateObserver]: to collect flow for assetId: " + this.$assetId);
            if (flowFlowOn != null) {
                final EcAssetUploadComponent ecAssetUploadComponent2 = this.this$0;
                final String str3 = this.$assetId;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kal
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Pair pair = (Pair) obj2;
                        EcAsset ecAsset = (EcAsset) pair.getFirst();
                        EcTaskItem ecTaskItem = (EcTaskItem) pair.getSecond();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("EcAssetUploadComponent itemStateObserved item: ");
                        sb3.append(ecAsset);
                        sb3.append(" state: ");
                        sb3.append(ecTaskItem.getState());
                        C501180JeL.LIZ(StringBuilderCache.release(sb3));
                        EcTaskStatus ecTaskStatus = ecAssetUploadComponent2.g;
                        String assetId2 = null;
                        if (ecTaskStatus != EcTaskStatus.RUNNING && ecTaskStatus != EcTaskStatus.PAUSED) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("EcAssetUploadComponent itemStateObserved: task is done/fail/idle/cancel, notify item state ");
                            sb4.append(ecTaskItem.getState());
                            sb4.append(" for ");
                            if (ecAsset != null) {
                                assetId2 = ecAsset.getAssetId();
                            }
                            sb4.append(assetId2);
                            C501180JeL.LIZ(StringBuilderCache.release(sb4));
                            ecAssetUploadComponent2.u0(str3, ecTaskItem, ecAsset);
                        } else {
                            C528810Kho c528810Kho = EcItemStatus.Companion;
                            int state = ecTaskItem.getState();
                            c528810Kho.getClass();
                            if (C528810Kho.LIZ(state) != EcItemStatus.FAILED) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("EcAssetUploadComponent itemStateObserved: task is running, notify item state ");
                                sb5.append(ecTaskItem.getState());
                                sb5.append(" for ");
                                if (ecAsset != null) {
                                    assetId2 = ecAsset.getAssetId();
                                }
                                sb5.append(assetId2);
                                C501180JeL.LIZ(StringBuilderCache.release(sb5));
                                ecAssetUploadComponent2.u0(str3, ecTaskItem, ecAsset);
                            } else {
                                C501180JeL.LIZ("EcAssetUploadComponent itemStateObserved: task is running, do not notify failed");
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
        return Unit.INSTANCE;
    }
}
