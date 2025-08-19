package com.bytedance.ies.android.loki_component.locator;

import X.AbstractC1574710qyI;
import X.C1519230pWo;
import X.C1574410qxo;
import X.C1574420qxp;
import X.C1574430qxq;
import X.C1575120qyx;
import X.C1575130qyy;
import X.C359001Kv;
import X.InterfaceC1574910qyc;
import X.InterfaceC1575020qyn;
import X.InterfaceC1575040qyp;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class LokiLayoutModifier implements InterfaceC1574910qyc {
    public static final HashSet<Class<? extends Object>> LIZJ = SetsKt__SetsKt.hashSetOf(C1575130qyy.class, C1575120qyx.class, C1574430qxq.class, C1574420qxp.class, C1574410qxo.class);
    public final Lazy LIZ;
    public final InterfaceC1575040qyp LIZIZ;

    public LokiLayoutModifier(InterfaceC1575040qyp layoutViewProvider) {
        Intrinsics.checkNotNullParameter(layoutViewProvider, "layoutViewProvider");
        this.LIZIZ = layoutViewProvider;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 139));
    }

    @Override // X.InterfaceC1574910qyc
    public final <T> void LIZ(final IComponentView view, final AbstractC1574710qyI<T> event) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(view, event);
            return;
        }
        if (!(view instanceof View)) {
            obj = null;
        } else {
            obj = view;
        }
        View view2 = (View) obj;
        if (view2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0qyg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(view, event);
            }
        });
    }

    public final <T> void LIZIZ(IComponentView iComponentView, AbstractC1574710qyI<T> abstractC1574710qyI) {
        int i = 0;
        C1519230pWo.LIZ(20, "bus_process", "LokiLayoutModifier.handleEventInMainThread", null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", abstractC1574710qyI.getClass())));
        Class<?> cls = abstractC1574710qyI.getClass();
        Object obj = null;
        if (Intrinsics.areEqual(cls, C1575130qyy.class)) {
            T tLIZ = abstractC1574710qyI.LIZ();
            if ((tLIZ instanceof C359001Kv) && tLIZ != null && iComponentView.getLokiLayoutParams().getComponentIndex() == 0) {
                throw null;
            }
            return;
        }
        if (Intrinsics.areEqual(cls, C1575120qyx.class)) {
            T tLIZ2 = abstractC1574710qyI.LIZ();
            if ((tLIZ2 instanceof C359001Kv) && tLIZ2 != null && iComponentView.getLokiLayoutParams().getComponentIndex() == 0) {
                throw null;
            }
            return;
        }
        if (Intrinsics.areEqual(cls, C1574430qxq.class)) {
            T tLIZ3 = abstractC1574710qyI.LIZ();
            if (tLIZ3 instanceof LokiLayoutParams) {
                obj = tLIZ3;
            }
            LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) obj;
            if (lokiLayoutParams != null && lokiLayoutParams.getComponentIndex() == iComponentView.getLokiLayoutParams().getComponentIndex()) {
                LokiLogger.LIZ("LokiLayoutModifier", "relayout now");
                ((InterfaceC1575020qyn) this.LIZ.getValue()).LIZ(iComponentView.realView(), lokiLayoutParams, iComponentView);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cls, C1574410qxo.class)) {
            View viewRealView = iComponentView.realView();
            T tLIZ4 = abstractC1574710qyI.LIZ();
            if (tLIZ4 != null) {
                viewRealView.setAlpha(((Float) tLIZ4).floatValue());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        if (Intrinsics.areEqual(cls, C1574420qxp.class)) {
            View viewRealView2 = iComponentView.realView();
            T tLIZ5 = abstractC1574710qyI.LIZ();
            if (tLIZ5 != null) {
                if (!((Boolean) tLIZ5).booleanValue()) {
                    i = 4;
                }
                viewRealView2.setVisibility(i);
                iComponentView.LIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }
}
