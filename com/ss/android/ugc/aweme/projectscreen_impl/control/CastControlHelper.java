package com.ss.android.ugc.aweme.projectscreen_impl.control;

import X.AbstractC2264811De0;
import X.C094J;
import X.C1175604c3;
import X.C2049607tj;
import X.C20848816bT;
import X.C2264831De2;
import X.C2264851De4;
import X.C2264871De6;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.InterfaceC460310Huc;
import android.view.KeyEvent;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CastControlHelper implements InterfaceC460310Huc {
    public static final CastControlHelper a = new CastControlHelper();
    public static final C2264831De2 b = new C2264831De2();
    public static boolean c;

    public final void LIZIZ() {
        if (c) {
            return;
        }
        c = true;
        C2264881De7 c2264881De7 = C2264881De7.LIZ;
        C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
        if (c2264931DeC != null) {
            c2264931DeC.observeForever(new C1175604c3(AFLambdaS407S0000000_48.get$arr$(142)));
        }
        C2264931DeC<C2264901De9> c2264931DeC2 = C2264881De7.LJIILL;
        if (c2264931DeC2 != null) {
            c2264931DeC2.observeForever(new C1175604c3(AFLambdaS407S0000000_48.get$arr$(143)));
        }
        C20848816bT<C2049607tj> c20848816bT = C2264881De7.LIZIZ;
        if (c20848816bT != null) {
            c20848816bT.observeForever(new C1175604c3(AFLambdaS356S0000000_4.get$arr$(530)));
        }
        C2264931DeC<C094J> c2264931DeC3 = C2264881De7.LJIILIIL;
        if (c2264931DeC3 != null) {
            c2264931DeC3.observeForever(new C1175604c3(AFLambdaS407S0000000_48.get$arr$(144)));
        }
        C2264931DeC<Boolean> c2264931DeC4 = C2264881De7.LJIJJ;
        if (c2264931DeC4 != null) {
            c2264931DeC4.observeForever(new C1175604c3(AFLambdaS407S0000000_48.get$arr$(145)));
        }
    }

    public final AbstractC2264811De0 LIZ(C2264901De9 castParams) {
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        int i = castParams.LJI;
        if (i == 108) {
            return new C2264871De6(castParams);
        }
        if (i != 109 && i != 101) {
            return new C2264851De4(castParams);
        }
        return new C2264851De4(castParams);
    }

    @Override // X.InterfaceC460310Huc
    public final boolean onKeyEvent(KeyEvent event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            return false;
        }
        ICastService companion = ICastService.LIZ.getInstance();
        C2264901De9 value = C2264881De7.LJIIIIZZ.getValue();
        if (value != null && (aweme = value.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid)) {
            if (event.getKeyCode() == 25 && event.getAction() == 0) {
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                ICastSourceImpl castSourceImpl = castSourceUIManager.getCastSourceImpl();
                if (castSourceImpl != null) {
                    castSourceImpl.subVolume(0);
                }
                ICastSourcePlayControlListener hostPlayControlListener = castSourceUIManager.getHostPlayControlListener();
                if (hostPlayControlListener != null) {
                    hostPlayControlListener.onAdjustVolumeFromHost(false);
                }
                return true;
            }
            if (event.getKeyCode() == 24 && event.getAction() == 0) {
                CastSourceUIManager castSourceUIManager2 = CastSourceUIManager.INSTANCE;
                ICastSourceImpl castSourceImpl2 = castSourceUIManager2.getCastSourceImpl();
                if (castSourceImpl2 != null) {
                    castSourceImpl2.addVolume(0);
                }
                ICastSourcePlayControlListener hostPlayControlListener2 = castSourceUIManager2.getHostPlayControlListener();
                if (hostPlayControlListener2 != null) {
                    hostPlayControlListener2.onAdjustVolumeFromHost(true);
                }
                return true;
            }
        }
        return false;
    }
}
