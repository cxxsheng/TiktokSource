package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.AbstractC1790550waQ;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC853130XSa;
import X.RunnableC1790650waa;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1", f = "PzContinuousShowUnConsumeLimit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1790950wb4 $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1(InterfaceC1790950wb4 interfaceC1790950wb4, Continuation<? super PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1> continuation) {
        super(2, continuation);
        this.$it = interfaceC1790950wb4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PzEngine pzEngine;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$it.state(), "show")) {
                InterfaceC1791130wbM interfaceC1791130wbMLJIIIIZZ = this.$it.LJIIIIZZ();
                if ((interfaceC1791130wbMLJIIIIZZ instanceof PzEngine) && (pzEngine = (PzEngine) interfaceC1791130wbMLJIIIIZZ) != null) {
                    final InterfaceC1790950wb4 interfaceC1790950wb4 = this.$it;
                    ThreadUtils.LIZIZ(new RunnableC1790650waa(pzEngine, new InterfaceC853130XSa() { // from class: X.0XSf
                        @Override // X.InterfaceC853130XSa
                        public final AbstractC853150XSc getName() {
                            return C853170XSe.LIZ;
                        }

                        @Override // X.InterfaceC853130XSa
                        public final InterfaceC1790950wb4 getParams() {
                            return interfaceC1790950wb4;
                        }
                    }));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove component, cid:");
                sb.append(this.$it.id());
                sb.append(" state:");
                sb.append(this.$it.state());
                AbstractC1790550waQ.LIZLLL("PzContinuousShowUnConsumeLimit", StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
