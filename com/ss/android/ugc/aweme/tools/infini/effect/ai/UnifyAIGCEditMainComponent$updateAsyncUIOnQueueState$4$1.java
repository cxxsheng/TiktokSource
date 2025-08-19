package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKT;
import X.C0GKX;
import X.C2274291DtI;
import X.C418330GLs;
import X.C694510R5y;
import X.InterfaceC417940GKf;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1", f = "UnifyAIGCEditMainComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GKX $status;
    public int label;
    public final /* synthetic */ UnifyAIGCEditMainComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1(C0GKX c0gkx, UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, Continuation<? super UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1> continuation) {
        super(2, continuation);
        this.$status = c0gkx;
        this.this$0 = unifyAIGCEditMainComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1(this.$status, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String string = ((C0GKT) this.$status).LIZ;
            if (!StringExtKt.isNotNullOrEmpty(string) || string == null) {
                string = C2274291DtI.LJ(this.this$0).getString(R.string.__res_0x7f110447);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            InterfaceC417940GKf interfaceC417940GKfO0 = this.this$0.O0();
            if (interfaceC417940GKfO0 != null && (c694510R5yLLLLJI = interfaceC417940GKfO0.LLLLJI()) != null) {
                c694510R5yLLLLJI.LJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, string, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, ((C0GKT) this.$status).LIZLLL, 1529));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
