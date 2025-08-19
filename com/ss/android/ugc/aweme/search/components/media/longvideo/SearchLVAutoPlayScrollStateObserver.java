package com.ss.android.ugc.aweme.search.components.media.longvideo;

import X.C0Y9X;
import X.C2146908Mm;
import X.InterfaceC872110Y3a;
import X.InterfaceC873680Y9b;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.search.components.absettings.StaggerAutoPlayFirstLongVideoOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchLVAutoPlayScrollStateObserver extends C0Y9X {
    public Function0<? extends InterfaceC872110Y3a> k;
    public Function0<? extends InterfaceC873680Y9b> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Integer> f12096m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(495));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(496));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return "search_long_video";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.f12096m;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        super.LJIJ();
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        InterfaceC873680Y9b interfaceC873680Y9bInvoke;
        View view;
        View view2;
        View view3;
        Function0<? extends InterfaceC873680Y9b> function0 = this.l;
        if (function0 != null) {
            interfaceC873680Y9bInvoke = function0.invoke();
        } else {
            interfaceC873680Y9bInvoke = null;
        }
        if (((Boolean) StaggerAutoPlayFirstLongVideoOpt.LIZ.getValue()).booleanValue()) {
            if ((interfaceC873680Y9bInvoke instanceof View) && (view3 = (View) interfaceC873680Y9bInvoke) != null) {
                return view3;
            }
            if (interfaceC873680Y9bInvoke == null) {
                return null;
            }
            return interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ();
        }
        Function0<Integer> function02 = this.f12096m;
        if (function02 != null && function02.invoke().intValue() == 0 && (interfaceC873680Y9bInvoke instanceof View) && (view2 = (View) interfaceC873680Y9bInvoke) != null) {
            int i = 0;
            View viewLIZ = view2;
            while (view2.getParent() != null && i < 50) {
                i++;
                if (viewLIZ instanceof AnnieXLynxView) {
                    return viewLIZ;
                }
                if (viewLIZ != null) {
                    viewLIZ = C2146908Mm.LIZ(viewLIZ);
                } else {
                    viewLIZ = null;
                }
            }
        }
        if ((interfaceC873680Y9bInvoke instanceof View) && (view = (View) interfaceC873680Y9bInvoke) != null) {
            return view;
        }
        if (interfaceC873680Y9bInvoke == null) {
            return null;
        }
        return interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ;
        InterfaceC873680Y9b interfaceC873680Y9bInvoke;
        Function0<? extends InterfaceC873680Y9b> function0 = this.l;
        if (function0 != null && (interfaceC873680Y9bInvoke = function0.invoke()) != null) {
            viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ();
        } else {
            viewLJJLIIIJLLLLLLLZ = null;
        }
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.n.getValue());
            ((Rect) this.o.getValue()).set(((int[]) this.n.getValue())[0], ((int[]) this.n.getValue())[1], ((int[]) this.n.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.n.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        } else {
            ((Rect) this.o.getValue()).set(0, 0, 0, 0);
        }
        return (Rect) this.o.getValue();
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        super.LJIJJLI(i);
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(50L);
        }
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        super.LJJI(i);
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(50L);
        }
    }
}
