package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GN0;
import X.C0GN6;
import X.C2274291DtI;
import X.C416920GGh;
import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$clickRetry$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$clickRetry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C416920GGh $retryData;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$clickRetry$1(InfiniAICreationNewComponent infiniAICreationNewComponent, C416920GGh c416920GGh, Continuation<? super InfiniAICreationNewComponent$clickRetry$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$retryData = c416920GGh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$clickRetry$1(this.this$0, this.$retryData, continuation);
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
            C0GN0 c0gn0 = RetryManager.LIZJ;
            Activity activityLJ = C2274291DtI.LJ(this.this$0);
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            CreationData creationData = this.this$0.getCreationData();
            final C416920GGh c416920GGh = this.$retryData;
            final InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
            C0GN6 c0gn6 = new C0GN6() { // from class: X.0GK9
                @Override // X.C0GN6
                public final void LIZIZ() {
                    InfiniAICreationNewComponent infiniAICreationNewComponent2 = infiniAICreationNewComponent;
                    infiniAICreationNewComponent2.getClass();
                    Log.INSTANCE.d("sumauto", "retryDirect");
                    if (AIGCRetryConfig.LIZ()) {
                        InterfaceC417940GKf interfaceC417940GKfP0 = infiniAICreationNewComponent2.P0();
                        if (interfaceC417940GKfP0 != null) {
                            interfaceC417940GKfP0.RC0(null, null, false);
                        }
                        Lazy lazy = RetryManager.LIZ;
                        AIProcessResultForRetryHandler.LIZJ(infiniAICreationNewComponent2.B0());
                    }
                    infiniAICreationNewComponent2.d1(true);
                }

                @Override // X.C0GN6
                public final void LIZ(C0GN7 uiStatus) {
                    InterfaceC417940GKf interfaceC417940GKfP0;
                    C694510R5y<C418330GLs> c694510R5yLLLLJI;
                    Intrinsics.checkNotNullParameter(uiStatus, "uiStatus");
                    if ((uiStatus instanceof C0GN8) && (interfaceC417940GKfP0 = infiniAICreationNewComponent.P0()) != null && (c694510R5yLLLLJI = interfaceC417940GKfP0.LLLLJI()) != null) {
                        c694510R5yLLLLJI.LJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, C2274291DtI.LJ(infiniAICreationNewComponent).getString(R.string.__res_0x7f11b4ee), (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, c416920GGh, 1529));
                    }
                }
            };
            c0gn0.getClass();
            C0GN0.LIZ(activityLJ, lifecycleScope, creationData, c416920GGh, c0gn6).LIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
