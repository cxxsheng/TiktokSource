package com.ss.android.ugc.aweme.follow.tetris.component;

import X.AbstractC21647719h2;
import X.AnonymousClass1464;
import X.C039G;
import X.C0O4K;
import X.C146F;
import X.C1BS2;
import X.C2397141Ilx;
import X.C565630M0g;
import X.InterfaceC2209201BRr;
import X.InterfaceC2209261BRx;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS151S0110000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MFFollowComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public AbstractC21647719h2 a;
    public final AnonymousClass1464 b = new InterfaceC2209261BRx() { // from class: X.1464
        @Override // X.InterfaceC2209261BRx
        public final void LIZIZ(int i, int i2, int i3) {
        }

        @Override // X.InterfaceC2209261BRx
        public final void LIZJ() {
        }

        @Override // X.InterfaceC2209261BRx
        public final void LIZ(int i, int i2, int i3, C1B2O c1b2o) {
            if (!AnonymousClass1415.LIZ() && i2 == 1) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = this.LIZ.getActivity();
                c788130Up6.getClass();
                InterfaceC1021860cab interfaceC1021860cab = (InterfaceC1021860cab) C788130Up6.LJFF(InterfaceC1021860cab.class, activity);
                if (interfaceC1021860cab != null) {
                    interfaceC1021860cab.Ck();
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_SET_USER_VISIBLE_HINT, false, "onUserVisibleHint"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFFollowComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        Object objS4;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            this.a = C565630M0g.LIZ(activity);
            C146F iMFPageChangeStateAbility = EzHomePage.INSTANCE.getIMFPageChangeStateAbility();
            if (iMFPageChangeStateAbility != null) {
                iMFPageChangeStateAbility.yh0(this.b);
                return;
            }
            return;
        }
        if (i == 102) {
            C146F iMFPageChangeStateAbility2 = EzHomePage.INSTANCE.getIMFPageChangeStateAbility();
            if (iMFPageChangeStateAbility2 != null) {
                iMFPageChangeStateAbility2.vG0(this.b);
                return;
            }
            return;
        }
        if (i == 103) {
            if (bundle != null) {
                z2 = bundle.getBoolean("isVisibleToUser");
            } else {
                z2 = false;
            }
            AbstractC21647719h2 abstractC21647719h2 = this.a;
            if (abstractC21647719h2 != null) {
                Intrinsics.checkNotNull(abstractC21647719h2);
                Fragment fragmentRl1 = abstractC21647719h2.Rl1();
                if (fragmentRl1 != null && C2397141Ilx.LIZIZ.LJJLIIIJILLIZJL().LIZ(fragmentRl1)) {
                    C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                    if (iMFViewPagerAbility != null && (objS4 = iMFViewPagerAbility.S4()) != null && (objS4 instanceof InterfaceC2209201BRr)) {
                        ((InterfaceC2209201BRr) objS4).Dd("homepage_follow", new ALambdaS151S0110000_40(fragmentRl1, z2, 1));
                    } else {
                        fragmentRl1.setUserVisibleHint(z2);
                    }
                }
            }
        }
    }
}
