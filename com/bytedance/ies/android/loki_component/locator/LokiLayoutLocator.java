package com.bytedance.ies.android.loki_component.locator;

import X.C12ZD;
import X.C1574880qyZ;
import X.InterfaceC1574910qyc;
import X.InterfaceC1574920qyd;
import X.InterfaceC1575020qyn;
import X.InterfaceC1575030qyo;
import X.InterfaceC1575040qyp;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class LokiLayoutLocator implements InterfaceC1575030qyo {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 138));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 137));
    public final InterfaceC1575040qyp LIZJ;

    @Override // X.InterfaceC1575030qyo
    public final InterfaceC1574910qyc LIZJ() {
        return (InterfaceC1574910qyc) this.LIZIZ.getValue();
    }

    public LokiLayoutLocator(InterfaceC1575040qyp interfaceC1575040qyp) {
        this.LIZJ = interfaceC1575040qyp;
    }

    @Override // X.InterfaceC1575050qyq
    public final void LIZ(InterfaceC1574920qyd view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewRealView = view.realView();
        String slotName = view.getLokiLayoutParams().getSlotName();
        ViewGroup viewGroupKa = this.LIZJ.Ka(slotName);
        if (viewGroupKa != null) {
            if (viewRealView.getParent() == null) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layout remove error: view alreadyRemoved, locateAnchor=");
                sb.append(slotName);
                LokiLogger.LIZIZ("LokiLayoutLocator", StringBuilderCache.release(sb), null);
                return;
            }
            Lazy lazy2 = LokiLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("layout remove success, locateAnchor=");
            sb2.append(slotName);
            LokiLogger.LIZ("LokiLayoutLocator", StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupKa, viewRealView);
            view.clearLayoutChangeListener();
        }
    }

    @Override // X.InterfaceC1575050qyq
    public final void LIZIZ(final InterfaceC1574920qyd view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewRealView = view.realView();
        String slotName = view.getLokiLayoutParams().getSlotName();
        ViewGroup viewGroupKa = this.LIZJ.Ka(slotName);
        if (viewGroupKa != null) {
            if (Intrinsics.areEqual(viewRealView.getParent(), viewGroupKa)) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layout ignore: view alreadyAdded， locateAnchor=");
                sb.append(slotName);
                LokiLogger.LIZIZ("LokiLayoutLocator", StringBuilderCache.release(sb), null);
                return;
            }
            view.clearLayoutChangeListener();
            C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
            if (c1574880qyZLIZ != null && c1574880qyZLIZ.LIZIZ()) {
                LIZLLL(view);
            } else {
                TimonTransmit.android_view_View_post(viewGroupKa, new Runnable() { // from class: X.0qyj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL(view);
                    }
                });
            }
        }
    }

    public final void LIZLLL(InterfaceC1574920qyd interfaceC1574920qyd) {
        View viewRealView = interfaceC1574920qyd.realView();
        LokiLayoutParams lokiLayoutParams = interfaceC1574920qyd.getLokiLayoutParams();
        String slotName = lokiLayoutParams.getSlotName();
        ViewGroup viewGroupKa = this.LIZJ.Ka(slotName);
        if (viewGroupKa != null) {
            ((InterfaceC1575020qyn) this.LIZ.getValue()).LIZ(viewRealView, lokiLayoutParams, interfaceC1574920qyd);
            ViewParent parent = viewRealView.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRealView);
            }
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layout success: view will be added, locateAnchor=");
            sb.append(slotName);
            LokiLogger.LIZ("LokiLayoutLocator", StringBuilderCache.release(sb));
            if (lokiLayoutParams.isMatchParentMode()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current is match parent mode, slot = ");
                sb2.append(slotName);
                LokiLogger.LIZ("LokiLayoutLocator", StringBuilderCache.release(sb2));
                viewGroupKa.addView(viewRealView, new ViewGroup.LayoutParams(-1, -1));
                interfaceC1574920qyd.LIZIZ();
                return;
            }
            viewGroupKa.addView(viewRealView);
            interfaceC1574920qyd.LIZIZ();
        }
    }
}
