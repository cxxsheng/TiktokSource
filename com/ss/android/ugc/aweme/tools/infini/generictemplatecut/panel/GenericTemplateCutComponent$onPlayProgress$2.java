package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$onPlayProgress$2", f = "GenericTemplateCutComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class GenericTemplateCutComponent$onPlayProgress$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $clipDuration;
    public final /* synthetic */ long $progress;
    public int label;
    public final /* synthetic */ GenericTemplateCutComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateCutComponent$onPlayProgress$2(long j, GenericTemplateCutComponent genericTemplateCutComponent, long j2, Continuation<? super GenericTemplateCutComponent$onPlayProgress$2> continuation) {
        super(2, continuation);
        this.$progress = j;
        this.this$0 = genericTemplateCutComponent;
        this.$clipDuration = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericTemplateCutComponent$onPlayProgress$2(this.$progress, this.this$0, this.$clipDuration, continuation);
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
            long j = this.$progress;
            GenericTemplateCutComponent genericTemplateCutComponent = this.this$0;
            int i = genericTemplateCutComponent.f13376t;
            if (j >= i + this.$clipDuration) {
                genericTemplateCutComponent.z0(i, genericTemplateCutComponent.u);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
