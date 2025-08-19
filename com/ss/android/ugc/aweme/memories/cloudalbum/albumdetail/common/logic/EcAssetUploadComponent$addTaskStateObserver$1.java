package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import cn.ever.cloud.sdk.entity.EcTask;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$addTaskStateObserver$1", f = "EcAssetUploadComponent.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAssetUploadComponent$addTaskStateObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EcAssetUploadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetUploadComponent$addTaskStateObserver$1(EcAssetUploadComponent ecAssetUploadComponent, Continuation<? super EcAssetUploadComponent$addTaskStateObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAssetUploadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAssetUploadComponent$addTaskStateObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOn;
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
            Flow<EcTask> flowLJFF = this.this$0.s0().LJFF(this.this$0.t0().LIZIZ);
            if (flowLJFF != null) {
                flowFlowOn = FlowKt.flowOn(flowLJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
            } else {
                flowFlowOn = null;
            }
            EcAssetUploadComponent ecAssetUploadComponent = this.this$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcAssetUploadComponent [addTaskStateObserver]: getUploadApi()?.getTaskState return for albumId: ");
            sb.append(ecAssetUploadComponent.t0().LIZIZ);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            if (flowFlowOn == null) {
                C501180JeL.LIZ("EcAssetUploadComponent [addTaskStateObserver]: failed cause flow is null");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EcAssetUploadComponent [addTaskStateObserver]: to collect flow for albumId: ");
            sb2.append(this.this$0.t0().LIZIZ);
            C501180JeL.LIZ(StringBuilderCache.release(sb2));
            if (flowFlowOn != null) {
                final EcAssetUploadComponent ecAssetUploadComponent2 = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kft
                    /* JADX WARN: Removed duplicated region for block: B:106:0x0256  */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x028d  */
                    /* JADX WARN: Removed duplicated region for block: B:130:0x02c4  */
                    /* JADX WARN: Removed duplicated region for block: B:144:0x0304  */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x030d  */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x0316  */
                    /* JADX WARN: Removed duplicated region for block: B:161:0x03a9  */
                    /* JADX WARN: Removed duplicated region for block: B:175:0x03e0  */
                    /* JADX WARN: Removed duplicated region for block: B:185:0x040b  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0148  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x0151  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x015a  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x0163  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x016c  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0175  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x01c2  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x01f3  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x0224  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r16, kotlin.coroutines.Continuation r17) {
                        /*
                            Method dump skipped, instructions count: 1077
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C527620Kft.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
