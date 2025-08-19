package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C098S;
import X.C10XK;
import X.C1DZD;
import X.C2262381Da5;
import X.C2262741Daf;
import X.C2262761Dah;
import X.C2262931Day;
import X.InterfaceC19307810Yv;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262851Daq;
import X.InterfaceC2262891Dau;
import X.InterfaceC2262901Dav;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263251DbU;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;

/* loaded from: classes44.dex */
public abstract class AbsPostTabComponent extends AbsTabComponent {
    public final InterfaceC2263171DbM LJIIIZ() {
        return (InterfaceC2263171DbM) LIZJ(InterfaceC2263171DbM.class);
    }

    public final C2262381Da5 LJIIJ() {
        C2262931Day c2262931DayLJIIL = LJIIL();
        if (c2262931DayLJIIL != null) {
            return c2262931DayLJIIL.LIZLLL;
        }
        return null;
    }

    public final C2262931Day LJIIL() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.TK0();
        }
        return null;
    }

    public PostAwemeAdapter LJIILIIL() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.getAwemeAdapter();
        }
        return null;
    }

    public RecyclerView LJIILJJIL() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.LJIJI();
        }
        return null;
    }

    public final String LJIILL() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.getPreviousPage();
        }
        return null;
    }

    public final ProfileViewModel LJIIZILJ() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.Mh();
        }
        return null;
    }

    public final InterfaceC2263251DbU LJIJ() {
        return (InterfaceC2263251DbU) LIZJ(InterfaceC2263251DbU.class);
    }

    public final C2262761Dah LJIL() {
        C2262931Day c2262931DayLJIIL = LJIIL();
        if (c2262931DayLJIIL != null) {
            return c2262931DayLJIIL.LIZJ;
        }
        return null;
    }

    public final InterfaceC2262851Daq LJJ() {
        return (InterfaceC2262851Daq) LIZJ(InterfaceC2262851Daq.class);
    }

    public final C2262741Daf LJJIFFI() {
        C2262931Day c2262931DayLJIIL = LJIIL();
        if (c2262931DayLJIIL != null) {
            return c2262931DayLJIIL.LIZIZ;
        }
        return null;
    }

    public final int LJJJ() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.LJJJ();
        }
        return 0;
    }

    public final InterfaceC2262811Dam QK0() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.QK0();
        }
        return null;
    }

    public final Context getContext() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getContext();
        }
        return null;
    }

    public final AbsPostAwemeModel oT() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.oT();
        }
        return null;
    }

    public final InterfaceC2262901Dav yb() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.yb();
        }
        return null;
    }

    public final boolean LJIJJLI() {
        Boolean boolIsMyProfile;
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            boolIsMyProfile = c1dzdPy.isMyProfile();
        } else {
            boolIsMyProfile = null;
        }
        return C098S.LIZIZ(boolIsMyProfile);
    }

    public final boolean isViewValid() {
        AbsFragment absFragment;
        Fragment fragment = this.b;
        Boolean boolValueOf = null;
        if ((fragment instanceof AbsFragment) && (absFragment = (AbsFragment) fragment) != null) {
            boolValueOf = Boolean.valueOf(absFragment.isViewValid());
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public final C1DZD py() {
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null) {
            return interfaceC19307810Yv.py();
        }
        return null;
    }

    public PostLocateAwemePresenter ce1() {
        if (C10XK.LIZ(this)) {
            InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) LIZJ(InterfaceC2262891Dau.class);
            if (interfaceC2262891Dau != null) {
                return interfaceC2262891Dau.N51();
            }
            return null;
        }
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.v00();
        }
        return null;
    }

    public final Fragment VW0(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (!(fragment instanceof BasePandaFragment)) {
            return VW0(fragment.getParentFragment());
        }
        return fragment;
    }
}
