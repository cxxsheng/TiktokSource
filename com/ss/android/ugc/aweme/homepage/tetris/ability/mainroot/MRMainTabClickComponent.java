package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C19WO;
import X.C21538219Ar;
import X.C2401111IsM;
import X.C565630M0g;
import X.C783820Ui9;
import X.C788130Up6;
import X.InterfaceC2209291BSa;
import X.InterfaceC848203Cz;
import X.InterfaceC994480bsR;
import Y.AObjectS141S0100000_1;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.ui.interaction.ScrollBasicChecker;
import com.ss.android.ugc.aweme.homepage.ui.interaction.ScrollFullChecker;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MRMainTabClickComponent extends BaseComponent<C783820Ui9> implements C19WO {
    public static final /* synthetic */ Collection d;
    public AbstractC21647719h2 a;
    public ScrollBasicChecker b;
    public ScrollFullChecker c;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRMainTabClickComponent";
    }

    @Override // X.C19WO
    public final void Fl0() {
        AbstractC21647719h2 abstractC21647719h2 = this.a;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            abstractC21647719h2 = null;
        }
        abstractC21647719h2.Ol1("MRMainTabClickComponent#performHomeTabClick", true);
        Vo();
        Rl();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC848203Cz interfaceC848203Cz = (InterfaceC848203Cz) C788130Up6.LJFF(InterfaceC848203Cz.class, activity);
        if (interfaceC848203Cz != null) {
            interfaceC848203Cz.I81();
        }
    }

    @Override // X.C19WO
    public final void Rl() {
        ActivityResultCaller curFragment = C0M1D.LIZ(getActivity()).getCurFragment();
        C21538219Ar c21538219Ar = null;
        if (curFragment != null && (curFragment instanceof InterfaceC2209291BSa)) {
            if (C2401111IsM.LIZIZ.LLJJIJIIJIL(((InterfaceC2209291BSa) curFragment).u2())) {
                AbstractC21647719h2 abstractC21647719h2 = this.a;
                if (abstractC21647719h2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                    abstractC21647719h2 = null;
                }
                ScrollFullChecker scrollFullChecker = this.c;
                if (scrollFullChecker == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollFullChecker");
                } else {
                    c21538219Ar = scrollFullChecker;
                }
                abstractC21647719h2.Pl1(c21538219Ar);
                return;
            }
        }
        AbstractC21647719h2 abstractC21647719h22 = this.a;
        if (abstractC21647719h22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            abstractC21647719h22 = null;
        }
        ScrollBasicChecker scrollBasicChecker = this.b;
        if (scrollBasicChecker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollBasicChecker");
        } else {
            c21538219Ar = scrollBasicChecker;
        }
        abstractC21647719h22.Pl1(c21538219Ar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C19WO
    public final void Vo() {
        String strF1;
        InterfaceC994480bsR interfaceC994480bsR;
        AbstractC21647719h2 abstractC21647719h2 = this.a;
        C21538219Ar c21538219Ar = null;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            abstractC21647719h2 = null;
        }
        Fragment fragmentYk1 = abstractC21647719h2.Yk1();
        if (fragmentYk1 instanceof InterfaceC994480bsR) {
            InterfaceC994480bsR interfaceC994480bsR2 = (InterfaceC994480bsR) fragmentYk1;
            if (Intrinsics.areEqual("FeedFamiliarFragment", interfaceC994480bsR2.f1()) || Intrinsics.areEqual("FeedFollowFragment", interfaceC994480bsR2.f1())) {
                AbstractC21647719h2 abstractC21647719h22 = this.a;
                if (abstractC21647719h22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                    abstractC21647719h22 = null;
                }
                ScrollBasicChecker scrollBasicChecker = this.b;
                if (scrollBasicChecker == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollBasicChecker");
                } else {
                    c21538219Ar = scrollBasicChecker;
                }
                abstractC21647719h22.Pl1(c21538219Ar);
                return;
            }
        }
        if (fragmentYk1 == 0) {
            AbstractC21647719h2 abstractC21647719h23 = this.a;
            if (abstractC21647719h23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                abstractC21647719h23 = null;
            }
            ScrollFullChecker scrollFullChecker = this.c;
            if (scrollFullChecker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollFullChecker");
            } else {
                c21538219Ar = scrollFullChecker;
            }
            abstractC21647719h23.Pl1(c21538219Ar);
            return;
        }
        if (!(fragmentYk1 instanceof InterfaceC2209291BSa)) {
            AbstractC21647719h2 abstractC21647719h24 = this.a;
            if (abstractC21647719h24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                abstractC21647719h24 = null;
            }
            ScrollFullChecker scrollFullChecker2 = this.c;
            if (scrollFullChecker2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollFullChecker");
            } else {
                c21538219Ar = scrollFullChecker2;
            }
            abstractC21647719h24.Pl1(c21538219Ar);
            return;
        }
        FragmentActivity activity = fragmentYk1.getActivity();
        if (activity == null) {
            return;
        }
        IMFPageAbility.LLZ.getClass();
        ActivityResultCaller activityResultCallerLIZ = IMFPageAbility.Companion.LIZ(activity);
        if ((activityResultCallerLIZ instanceof InterfaceC994480bsR) && (interfaceC994480bsR = (InterfaceC994480bsR) activityResultCallerLIZ) != null) {
            strF1 = interfaceC994480bsR.f1();
        } else {
            strF1 = null;
        }
        if (Intrinsics.areEqual(strF1, "NearByFragment") && FamiliarTabService.INSTANCE.cornerExtensionsService().LIZ()) {
            AbstractC21647719h2 abstractC21647719h25 = this.a;
            if (abstractC21647719h25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                abstractC21647719h25 = null;
            }
            ScrollBasicChecker scrollBasicChecker2 = this.b;
            if (scrollBasicChecker2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollBasicChecker");
            } else {
                c21538219Ar = scrollBasicChecker2;
            }
            abstractC21647719h25.Pl1(c21538219Ar);
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC848203Cz interfaceC848203Cz = (InterfaceC848203Cz) C788130Up6.LJFF(InterfaceC848203Cz.class, activity);
        if (interfaceC848203Cz != null && interfaceC848203Cz.GN()) {
            return;
        }
        AbstractC21647719h2 abstractC21647719h26 = this.a;
        if (abstractC21647719h26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            abstractC21647719h26 = null;
        }
        ScrollFullChecker scrollFullChecker3 = this.c;
        if (scrollFullChecker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollFullChecker");
        } else {
            c21538219Ar = scrollFullChecker3;
        }
        abstractC21647719h26.Pl1(c21538219Ar);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C19WO.class, this, activity);
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g.getClass();
            this.a = C565630M0g.LIZ(activity2);
            this.b = new ScrollBasicChecker(getActivity());
            FragmentActivity activity3 = getActivity();
            ScrollBasicChecker scrollBasicChecker = this.b;
            AbstractC21647719h2 abstractC21647719h2 = null;
            if (scrollBasicChecker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollBasicChecker");
                scrollBasicChecker = null;
            }
            this.c = new ScrollFullChecker(activity3, scrollBasicChecker);
            AbstractC21647719h2 abstractC21647719h22 = this.a;
            if (abstractC21647719h22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                abstractC21647719h2 = abstractC21647719h22;
            }
            abstractC21647719h2.ql1(getActivity(), new AObjectS141S0100000_1(this, 84));
        }
    }
}
