package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GK4;
import X.C2274291DtI;
import X.C419290GPk;
import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$processAfterServerResult$4", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$processAfterServerResult$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GK4 $aigcLoraGeneData;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$processAfterServerResult$4(InfiniAICreationNewComponent infiniAICreationNewComponent, C0GK4 c0gk4, Continuation<? super InfiniAICreationNewComponent$processAfterServerResult$4> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$aigcLoraGeneData = c0gk4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$processAfterServerResult$4(this.this$0, this.$aigcLoraGeneData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        String strLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
            SynRequestStatus synRequestStatus = SynRequestStatus.FAILURE;
            C0GK4 c0gk4 = this.$aigcLoraGeneData;
            Activity activityLJ = C2274291DtI.LJ(infiniAICreationNewComponent);
            Integer numBoxInt2 = null;
            if (c0gk4 != null) {
                numBoxInt = Boxing.boxInt(c0gk4.LIZJ());
            } else {
                numBoxInt = null;
            }
            String strValueOf = String.valueOf(numBoxInt);
            if (c0gk4 != null) {
                strLIZ = c0gk4.LIZ();
            } else {
                strLIZ = null;
            }
            synRequestStatus.setErrorMsg(C419290GPk.LIZ(activityLJ, strValueOf, strLIZ));
            if (c0gk4 != null) {
                numBoxInt2 = Boxing.boxInt(c0gk4.LIZJ());
            }
            synRequestStatus.setErrorCode(numBoxInt2);
            synRequestStatus.setLoraData(c0gk4);
            InfiniAICreationNewComponent.n1(infiniAICreationNewComponent, synRequestStatus);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
