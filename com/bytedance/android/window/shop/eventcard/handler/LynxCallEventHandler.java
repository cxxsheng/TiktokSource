package com.bytedance.android.window.shop.eventcard.handler;

import X.C610250Nps;
import X.InterfaceC610270Npu;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LynxCallEventHandler implements InterfaceC610270Npu {
    public final ECWindowViewModel LIZ;
    public boolean LIZIZ;
    public final List<Runnable> LIZJ;

    @Override // X.InterfaceC610270Npu
    public final void release() {
        ((ArrayList) this.LIZJ).clear();
    }

    public LynxCallEventHandler(ECWindowViewModel shopViewModel) {
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        this.LIZ = shopViewModel;
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC610270Npu
    public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (i == 1) {
            this.LIZIZ = true;
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((ArrayList) this.LIZJ).clear();
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final boolean LIZIZ(final ECLynxCard card, final C610250Nps params, final Function1<? super String, Boolean> consumeBlocked) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(consumeBlocked, "consumeBlocked");
        if (!this.LIZIZ) {
            ((ArrayList) this.LIZJ).add(new Runnable() { // from class: X.0Npt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(card, params, consumeBlocked);
                }
            });
            return false;
        }
        Boolean boolInvoke = consumeBlocked.invoke(params.LIZIZ);
        this.LIZ.nl1(new ALambdaS288S0300000_14(card, params, boolInvoke, 31));
        if (boolInvoke == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }
}
