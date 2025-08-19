package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GQV;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS108S1300000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1", f = "AIGCUgcFusionToolsUIComponent.kt", i = {0}, l = {590}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC568000M9j $mediaItem;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, InterfaceC568000M9j interfaceC568000M9j, Continuation<? super AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
        this.$mediaItem = interfaceC568000M9j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1 aIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1 = new AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1(this.this$0, this.$mediaItem, continuation);
        aIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1.L$0 = obj;
        return aIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objYY0 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(objYY0);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objYY0);
            coroutineScope = (CoroutineScope) this.L$0;
            C0GQV c0gqvU0 = this.this$0.u0();
            IMediaItem iMediaItem = (IMediaItem) this.$mediaItem;
            this.L$0 = coroutineScope;
            this.label = 1;
            objYY0 = c0gqvU0.YY0(iMediaItem, this);
            if (objYY0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) objYY0;
        AIGCUgcFusionChecker.LIZIZ(this.this$0.getActivity(), CollectionsKt__CollectionsKt.arrayListOf(str), new ALambdaS893S0100000_9(this.this$0, 356), new ALambdaS108S1300000_9(coroutineScope, this.$mediaItem, str, this.this$0, 0));
        return Unit.INSTANCE;
    }
}
