package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GK4;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$processAfterServerResult$2", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$processAfterServerResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GK4 $aigcLoraGeneData;
    public final /* synthetic */ List<String> $downloadPaths;
    public final /* synthetic */ List<String> $resultPaths;
    public final /* synthetic */ boolean $updatePacks;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$processAfterServerResult$2(boolean z, InfiniAICreationNewComponent infiniAICreationNewComponent, List<String> list, List<String> list2, C0GK4 c0gk4, Continuation<? super InfiniAICreationNewComponent$processAfterServerResult$2> continuation) {
        super(2, continuation);
        this.$updatePacks = z;
        this.this$0 = infiniAICreationNewComponent;
        this.$resultPaths = list;
        this.$downloadPaths = list2;
        this.$aigcLoraGeneData = c0gk4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$processAfterServerResult$2(this.$updatePacks, this.this$0, this.$resultPaths, this.$downloadPaths, this.$aigcLoraGeneData, continuation);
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
            if (this.$updatePacks) {
                InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
                SynRequestStatus synRequestStatus = SynRequestStatus.SUCCESS;
                synRequestStatus.setLoraData(this.$aigcLoraGeneData);
                InfiniAICreationNewComponent.n1(infiniAICreationNewComponent, synRequestStatus);
                this.this$0.g1(null, this.$resultPaths, this.$downloadPaths);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
