package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.C0SE0;
import X.C0SG4;
import X.C679730Qee;
import X.C749590TLu;
import X.C756080TeV;
import X.C756680TfT;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$1", f = "InfiniQuickSaveComponent.kt", i = {}, l = {1058}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InfiniQuickSaveComponent$saveToLocalUseTask$1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C679730Qee $saveLocalParams;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$saveToLocalUseTask$1(InfiniQuickSaveComponent infiniQuickSaveComponent, C679730Qee c679730Qee, Continuation<? super InfiniQuickSaveComponent$saveToLocalUseTask$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniQuickSaveComponent;
        this.$saveLocalParams = c679730Qee;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniQuickSaveComponent$saveToLocalUseTask$1 infiniQuickSaveComponent$saveToLocalUseTask$1 = new InfiniQuickSaveComponent$saveToLocalUseTask$1(this.this$0, this.$saveLocalParams, continuation);
        infiniQuickSaveComponent$saveToLocalUseTask$1.L$0 = obj;
        return infiniQuickSaveComponent$saveToLocalUseTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            InfiniQuickSaveComponent infiniQuickSaveComponent = this.this$0;
            C679730Qee c679730Qee = this.$saveLocalParams;
            infiniQuickSaveComponent.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0SE0 c0se0 = new C0SE0(infiniQuickSaveComponent.a, TuplesKt.to(Integer.valueOf(infiniQuickSaveComponent.ik().k20().width()), Integer.valueOf(infiniQuickSaveComponent.ik().k20().height())), false, 12);
            List<InterfaceC741680SwN> listLJJIJLIJ = c679730Qee.LIZJ;
            if (listLJJIJLIJ == null) {
                listLJJIJLIJ = c679730Qee.LIZ.LJJIJLIJ();
            }
            c0se0.LIZLLL(listLJJIJLIJ);
            C756080TeV c756080TeV = C756080TeV.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker compile cost = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c756080TeV.LIZIZ("prepareTask", StringBuilderCache.release(sb));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C756680TfT.LIZ(new C756680TfT(), c679730Qee.LIZIZ, c679730Qee.LIZ, (C0SG4) infiniQuickSaveComponent.g.getValue(infiniQuickSaveComponent, InfiniQuickSaveComponent.A[4]));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("packs nle store cost = ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            c756080TeV.LIZIZ("prepareTask", StringBuilderCache.release(sb2));
            new C749590TLu(c679730Qee.LIZ).LIZ();
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            this.label = 1;
            if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
