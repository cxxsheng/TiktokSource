package com.ss.android.ugc.aweme.flux.builder;

import X.C791750Uuw;
import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel;
import java.util.Iterator;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder$handle$5", f = "FluxComponentBuilder.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxComponentBuilder$handle$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<FluxComponentWrapper> $asyncCreateList;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ FluxComponentBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentBuilder$handle$5(List<FluxComponentWrapper> list, FluxComponentBuilder fluxComponentBuilder, Continuation<? super FluxComponentBuilder$handle$5> continuation) {
        super(2, continuation);
        this.$asyncCreateList = list;
        this.this$0 = fluxComponentBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FluxComponentBuilder$handle$5(this.$asyncCreateList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FluxComponentBuilder fluxComponentBuilder;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$1;
                fluxComponentBuilder = (FluxComponentBuilder) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<FluxComponentWrapper> list = this.$asyncCreateList;
            fluxComponentBuilder = this.this$0;
            it = list.iterator();
        }
        while (it.hasNext()) {
            FluxComponentWrapper fluxComponentWrapper = (FluxComponentWrapper) it.next();
            FluxDataCoreViewModel fluxDataCoreViewModelLIZ = fluxComponentBuilder.LIZ();
            C791750Uuw c791750Uuw = fluxComponentBuilder.LIZ;
            this.L$0 = fluxComponentBuilder;
            this.L$1 = it;
            this.label = 1;
            if (fluxComponentWrapper.LIZ(fluxDataCoreViewModelLIZ, c791750Uuw, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
