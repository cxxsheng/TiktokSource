package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C2248691Ct6;
import X.C788130Up6;
import X.InterfaceC2248321CsV;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes44.dex */
public final class MPFSuperEntranceHelperComponent extends ViewBaseComponent<ViewModel> implements InterfaceC2248321CsV {
    public static final /* synthetic */ Collection e;
    public final C2248691Ct6 d = new C2248691Ct6();

    static {
        ArrayList arrayList = new ArrayList(4);
        e = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(203, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(204, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // X.InterfaceC2248321CsV
    public final void Pd() {
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), e);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFSuperEntranceHelperComponent";
    }

    @Override // X.InterfaceC2248301CsT
    public final void LIZIZ() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.LIZIZ();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJIIIIZZ() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final PlusStatus getSpecialPlusV2Status() {
        return this.d.getSpecialPlusV2Status();
    }

    @Override // X.InterfaceC2248301CsT
    public final void onDestroy() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.onDestroy();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void onPause() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.onPause();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void onResume() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.onResume();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean LJIIJ() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            return c2248691Ct6.LJIIJ();
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean Td() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            return c2248691Ct6.Td();
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean getSpecialPlusPopIsShowing() {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            return c2248691Ct6.getSpecialPlusPopIsShowing();
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLL(boolean z) {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.LJLLL(z);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLJ(boolean z) {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.LJLLJ(false);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void Rd(String str, Long l) {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.Rd(str, l);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void Sd(String str, Long l) {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.Sd(str, l);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LIZJ(int i, String str, boolean z) {
        C2248691Ct6 c2248691Ct6 = this.d;
        if (c2248691Ct6 != null) {
            c2248691Ct6.LIZJ(i, str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2248321CsV.class, this, activity);
            return;
        }
        if (i == 202) {
            onPause();
            return;
        }
        if (i == 203) {
            onResume();
        } else if (i == 204) {
            onDestroy();
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC2248321CsV.class, this);
        }
    }
}
