package com.bytedance.ies.argus.api;

import X.C1524000peV;
import X.C1524010peW;
import X.InterfaceC1524380pf7;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.strategy.ContainerStrategyEngine;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusContainerDelegate$asyncCalculateRouterRisk$$inlined$verify$1", f = "ArgusContainerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class ArgusContainerDelegate$asyncCalculateRouterRisk$$inlined$verify$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity$inlined;
    public final /* synthetic */ InterfaceC1524380pf7 $aspect;
    public final /* synthetic */ C1524010peW $params$inlined;
    public final /* synthetic */ boolean $saveEvent;
    public int label;
    public final /* synthetic */ ArgusContainerDelegate this$0;
    public final /* synthetic */ BaseEventCenter this$0$inline_fun;
    public final /* synthetic */ BaseEventCenter.VerifyHandler this$0$inline_fun$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusContainerDelegate$asyncCalculateRouterRisk$$inlined$verify$1(boolean z, BaseEventCenter baseEventCenter, InterfaceC1524380pf7 interfaceC1524380pf7, Continuation continuation, BaseEventCenter.VerifyHandler verifyHandler, C1524010peW c1524010peW, Activity activity, ArgusContainerDelegate argusContainerDelegate) {
        super(2, continuation);
        this.$saveEvent = z;
        this.$aspect = interfaceC1524380pf7;
        this.this$0$inline_fun$1 = verifyHandler;
        this.$params$inlined = c1524010peW;
        this.$activity$inlined = activity;
        this.this$0 = argusContainerDelegate;
        this.this$0$inline_fun = baseEventCenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusContainerDelegate$asyncCalculateRouterRisk$$inlined$verify$1(this.$saveEvent, this.this$0$inline_fun, this.$aspect, continuation, this.this$0$inline_fun$1, this.$params$inlined, this.$activity$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle extras;
        String simpleName;
        Intent intent;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = this.this$0$inline_fun$1.LIZIZ;
            AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY;
            aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, "");
            BaseEventCenter.VerifyHandler verifyHandler = this.this$0$inline_fun$1;
            AspectContext<PARAMS, REWRITE_PAYLOAD> context = verifyHandler.LIZIZ;
            verifyHandler.LIZIZ();
            C1524010peW c1524010peW = this.$params$inlined;
            if (c1524010peW.LIZJ == ArgusContainerCreateType.Activity) {
                Activity activity = this.$activity$inlined;
                if (activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null) {
                    extras = this.$params$inlined.LJ;
                }
            } else {
                extras = c1524010peW.LJ;
            }
            Activity activity2 = this.$activity$inlined;
            if (activity2 != null) {
                simpleName = activity2.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            C1524000peV c1524000peV = this.this$0.LIZ;
            c1524000peV.LJIIIZ(extras, simpleName);
            c1524000peV.LJIIJ(this.$params$inlined.LIZIZ);
            ContainerStrategyEngine containerStrategyEngine = (ContainerStrategyEngine) this.this$0.LIZJ.getValue();
            containerStrategyEngine.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            containerStrategyEngine.LIZ.LIZ(context);
            context.LJIIJ.LIZJ = new ALambdaS556S0200000_31(this.this$0, context, 27);
            this.this$0$inline_fun$1.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, "");
            if (this.$saveEvent) {
                this.this$0$inline_fun.LJ.put(this.$aspect, Boxing.boxBoolean(true));
                this.this$0$inline_fun.LIZLLL.remove(this.$aspect);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
