package com.bytedance.ies.argus.api;

import X.C1523320pdP;
import X.C1523910peM;
import X.C1524000peV;
import X.C1524010peW;
import X.C1524030peY;
import X.C1524110peg;
import X.InterfaceC1523310pdO;
import X.InterfaceC1524230pes;
import X.InterfaceC1524260pev;
import X.InterfaceC1524380pf7;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusGlobalAspect;
import com.bytedance.ies.argus.bean.AspectConfigItem;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.strategy.ContainerStrategyEngine;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes26.dex */
public final class ArgusContainerDelegate {
    public final C1524000peV LIZ = new C1524000peV();
    public final C1523910peM LIZIZ = new Object() { // from class: X.0peM
    };
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 152));

    public final void LIZJ(C1523320pdP params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1523310pdO interfaceC1523310pdO = this.LIZ.LJIILJJIL;
        if (interfaceC1523310pdO != null) {
            params.LIZJ = interfaceC1523310pdO;
            params.LIZLLL = interfaceC1523310pdO.LIZIZ();
        }
        BaseEventCenter.VerifyHandler verifyHandler = new BaseEventCenter.VerifyHandler(this.LIZ.LIZLLL, ArgusGlobalAspect.MOTION_ON_TOUCH, params);
        verifyHandler.LIZJ(ArgusReportPlatform.NONE);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandler.LIZIZ;
        aspectContext.LJ = false;
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
        aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
        AspectContext<PARAMS, REWRITE_PAYLOAD> context = verifyHandler.LIZIZ;
        verifyHandler.LIZIZ();
        ContainerStrategyEngine containerStrategyEngine = (ContainerStrategyEngine) this.LIZJ.getValue();
        containerStrategyEngine.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        containerStrategyEngine.LIZ.LIZ(context);
        verifyHandler.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
        verifyHandler.LIZ(null);
        verifyHandler.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Activity activity, C1524010peW params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(activity, params);
        if (activity instanceof InterfaceC1524230pes) {
            ((InterfaceC1524230pes) activity).setSecureMonitorEventListener(new InterfaceC1524260pev() { // from class: X.0pen
                @Override // X.InterfaceC1524260pev
                public void onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.LIZ.LIZJ(new C1523320pdP(event, null, 6));
                }
            });
        }
    }

    public final void LIZ(Activity activity, C1524010peW params) {
        boolean zAreEqual;
        String simpleName;
        Intent intent;
        AspectConfigItem aspectConfigItem;
        Intrinsics.checkNotNullParameter(params, "params");
        BaseEventCenter baseEventCenter = this.LIZ.LIZLLL;
        ArgusContainerAspect argusContainerAspect = ArgusContainerAspect.CONTAINER_CREATED;
        if (!baseEventCenter.LIZIZ(argusContainerAspect)) {
            BaseEventCenter.VerifyHandler verifyHandler = new BaseEventCenter.VerifyHandler(this.LIZ.LIZLLL, argusContainerAspect, params);
            verifyHandler.LIZLLL = true;
            C1524110peg c1524110peg = (C1524110peg) verifyHandler.LIZIZ.LIZLLL.getValue();
            if (c1524110peg != null && (aspectConfigItem = c1524110peg.LIZIZ) != null) {
                zAreEqual = Intrinsics.areEqual(aspectConfigItem.LIZ(), Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            boolean z = true ^ zAreEqual;
            AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandler.LIZIZ;
            aspectContext.LJ = z;
            if (z) {
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
                aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
                BaseEventCenter baseEventCenter2 = verifyHandler.LJ;
                InterfaceC1524380pf7 interfaceC1524380pf7 = verifyHandler.LIZ;
                boolean z2 = verifyHandler.LIZLLL;
                Deferred<?> deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) baseEventCenter2.LIZIZ.getValue(), null, null, new ArgusContainerDelegate$asyncCalculateRouterRisk$$inlined$verify$1(z2, baseEventCenter2, interfaceC1524380pf7, null, verifyHandler, params, activity, this), 3, null);
                if (z2) {
                    baseEventCenter2.LIZLLL.put(interfaceC1524380pf7, deferredAsync$default);
                }
                verifyHandler.LIZ(deferredAsync$default);
                verifyHandler.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
                C1524030peY.LJFF(verifyHandler.LIZIZ(), ArgusCommonVerifyReason.ASYNC_PASS_FIRST, null, 6);
                return;
            }
            AspectContext.Companion.TraceType traceType2 = AspectContext.Companion.TraceType.ASPECT_VERIFY;
            aspectContext.LIZJ(traceType2, AspectContext.Companion.TraceStage.START, null);
            AspectContext<PARAMS, REWRITE_PAYLOAD> context = verifyHandler.LIZIZ;
            verifyHandler.LIZIZ();
            if (params.LIZJ != ArgusContainerCreateType.Activity || activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null) {
                Bundle extras = params.LJ;
                if (activity == null) {
                    simpleName = null;
                }
                C1524000peV c1524000peV = this.LIZ;
                c1524000peV.LJIIIZ(extras, simpleName);
                c1524000peV.LJIIJ(params.LIZIZ);
                ContainerStrategyEngine containerStrategyEngine = (ContainerStrategyEngine) this.LIZJ.getValue();
                containerStrategyEngine.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                containerStrategyEngine.LIZ.LIZ(context);
                context.LJIIJ.LIZJ = new ALambdaS556S0200000_31(this, context, 27);
                verifyHandler.LIZIZ.LIZJ(traceType2, AspectContext.Companion.TraceStage.END, null);
                verifyHandler.LIZ(null);
                verifyHandler.LIZIZ();
            }
            simpleName = activity.getClass().getSimpleName();
            C1524000peV c1524000peV2 = this.LIZ;
            c1524000peV2.LJIIIZ(extras, simpleName);
            c1524000peV2.LJIIJ(params.LIZIZ);
            ContainerStrategyEngine containerStrategyEngine2 = (ContainerStrategyEngine) this.LIZJ.getValue();
            containerStrategyEngine2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            containerStrategyEngine2.LIZ.LIZ(context);
            context.LJIIJ.LIZJ = new ALambdaS556S0200000_31(this, context, 27);
            verifyHandler.LIZIZ.LIZJ(traceType2, AspectContext.Companion.TraceStage.END, null);
            verifyHandler.LIZ(null);
            verifyHandler.LIZIZ();
        }
    }
}
