package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C679700Qeb;
import X.C679730Qee;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$4", f = "ImCompileFlowControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ImCompileFlowControl$saveToLocalUseTask$4 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IFlowResultCallback $callback;
    public final /* synthetic */ C679730Qee $saveLocalParams;
    public int label;
    public final /* synthetic */ C679700Qeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImCompileFlowControl$saveToLocalUseTask$4(IFlowResultCallback iFlowResultCallback, C679730Qee c679730Qee, C679700Qeb c679700Qeb, Continuation<? super ImCompileFlowControl$saveToLocalUseTask$4> continuation) {
        super(3, continuation);
        this.$callback = iFlowResultCallback;
        this.$saveLocalParams = c679730Qee;
        this.this$0 = c679700Qeb;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new ImCompileFlowControl$saveToLocalUseTask$4(this.$callback, this.$saveLocalParams, this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IFlowResultCallback iFlowResultCallback = this.$callback;
            String shootWay = this.$saveLocalParams.LIZIZ.getEditReportModel().getShootWay();
            this.this$0.getClass();
            FlowPage flowPage = FlowPage.EDITOR;
            this.this$0.getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, shootWay, flowPage, "EditorCompileFlowControl", true, -1, null, null, 64, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
