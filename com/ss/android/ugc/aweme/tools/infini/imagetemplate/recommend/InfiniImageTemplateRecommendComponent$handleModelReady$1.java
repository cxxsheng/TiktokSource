package com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend;

import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend.InfiniImageTemplateRecommendComponent$handleModelReady$1", f = "InfiniImageTemplateRecommendComponent.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniImageTemplateRecommendComponent$handleModelReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ Long $startTime;
    public int label;
    public final /* synthetic */ InfiniImageTemplateRecommendComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageTemplateRecommendComponent$handleModelReady$1(InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent, Ref.ObjectRef<Job> objectRef, Long l, Continuation<? super InfiniImageTemplateRecommendComponent$handleModelReady$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniImageTemplateRecommendComponent;
        this.$job = objectRef;
        this.$startTime = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniImageTemplateRecommendComponent$handleModelReady$1(this.this$0, this.$job, this.$startTime, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            ILASDKInitializer.LIZ.getClass();
            SharedFlow sharedFlowLIZ = ILASDKInitializer.LIZ();
            final InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent = this.this$0;
            final Ref.ObjectRef<Job> objectRef = this.$job;
            final Long l = this.$startTime;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0R9Q
                /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r15, kotlin.coroutines.Continuation r16) {
                    /*
                        Method dump skipped, instructions count: 289
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0R9Q.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (sharedFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
