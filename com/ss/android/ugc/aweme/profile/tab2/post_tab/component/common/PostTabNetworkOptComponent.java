package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C00E5;
import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C2262381Da5;
import X.C2262931Day;
import X.C511410Juq;
import X.C533500KpN;
import X.InterfaceC2263591Dc2;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class PostTabNetworkOptComponent extends AbsPostTabComponent implements InterfaceC2263591Dc2 {
    public static final /* synthetic */ Collection h;
    public final TransmitHandler e;
    public final int f;
    public final Function1<Pair<Integer, Integer>, Unit> g;

    static {
        ArrayList arrayList = new ArrayList(3);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(203, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabNetworkOptComponent";
    }

    @Override // X.InterfaceC2263591Dc2
    public final void uF0() {
        if (WeakNetUISwitchABNew.LIZ()) {
            this.e.postDelayed(new Runnable() { // from class: X.0i4t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJIJJLI()) {
                        C20175513qA.LIZ().LIZJ(C13Q2.LIZ().LIZIZ, TTNetInit.getEffectiveConnectionType(), 4, C13Q2.LIZ().LIZ);
                    } else {
                        C20175513qA.LIZ().LIZJ(C13Q2.LIZ().LIZIZ, TTNetInit.getEffectiveConnectionType(), 5, C13Q2.LIZ().LIZ);
                    }
                }
            }, this.f);
        }
    }

    public PostTabNetworkOptComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PostTabNetworkOptComponent_<init>_mHandlerPost");
        this.e = transmitHandler;
        this.f = 3000;
        this.g = new ALambdaS932S0100000_48(this, 384);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C2262381Da5 c2262381Da5;
        Boolean boolValueOf = null;
        if (i == 201) {
            Fragment fragment = this.b;
            if (fragment != null) {
                C2262931Day c2262931DayLJIIL = LJIIL();
                if (c2262931DayLJIIL != null && (c2262381Da5 = c2262931DayLJIIL.LIZLLL) != null) {
                    boolValueOf = Boolean.valueOf(c2262381Da5.LJIJJ);
                }
                boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
                if (C00E5.LIZ) {
                    C533500KpN.LIZIZ.observe(fragment, new C511410Juq(this.g));
                    return;
                } else {
                    C533500KpN.LIZIZ.observe(fragment, new C511410Juq(new ALambdaS112S0110000_48(zLIZIZ, this, 13)));
                    return;
                }
            }
            return;
        }
        if (i == 202) {
            if (C00E5.LIZ) {
                C533500KpN.LIZIZ.removeObserver(new C511410Juq(this.g));
            }
        } else if (i == 203) {
            QmiHandler.removeCallbacksAndMessages2(this.e, null);
        }
    }
}
