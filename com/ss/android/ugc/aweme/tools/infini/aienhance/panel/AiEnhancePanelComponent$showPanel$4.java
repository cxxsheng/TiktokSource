package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import X.C0U93;
import X.C1373290ljQ;
import X.C768780Tyz;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent$showPanel$4", f = "AiEnhancePanelComponent.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AiEnhancePanelComponent$showPanel$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $aipCacheReady;
    public final /* synthetic */ boolean $lazyShowPanel;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ String $traceId;
    public int label;
    public final /* synthetic */ AiEnhancePanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhancePanelComponent$showPanel$4(AiEnhancePanelComponent aiEnhancePanelComponent, long j, boolean z, boolean z2, String str, Continuation<? super AiEnhancePanelComponent$showPanel$4> continuation) {
        super(2, continuation);
        this.this$0 = aiEnhancePanelComponent;
        this.$startTime = j;
        this.$lazyShowPanel = z;
        this.$aipCacheReady = z2;
        this.$traceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiEnhancePanelComponent$showPanel$4(this.this$0, this.$startTime, this.$lazyShowPanel, this.$aipCacheReady, this.$traceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0U93 c0u93LIZLLL;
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
            AiEnhancePanelComponent aiEnhancePanelComponent = this.this$0;
            long j = this.$startTime;
            this.label = 1;
            if (aiEnhancePanelComponent.x0(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.$lazyShowPanel) {
            AiEnhancePanelComponent aiEnhancePanelComponent2 = this.this$0;
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) aiEnhancePanelComponent2.g.getValue(aiEnhancePanelComponent2, AiEnhancePanelComponent.u[3]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
                c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.AE_ENHANCE);
            }
            aiEnhancePanelComponent2.show();
            aiEnhancePanelComponent2.setState(AFLambdaS387S0000000_29.get$arr$(250));
        }
        this.this$0.z0(this.$startTime, this.$traceId, this.$aipCacheReady);
        return Unit.INSTANCE;
    }
}
