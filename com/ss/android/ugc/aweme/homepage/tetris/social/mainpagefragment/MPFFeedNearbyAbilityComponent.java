package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1BSL;
import X.C2002107m4;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1000440c23;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MPFFeedNearbyAbilityComponent extends BaseComponent<ViewModel> implements InterfaceC1000440c23 {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFeedNearbyAbilityComponent";
    }

    @Override // X.InterfaceC1000440c23
    public final boolean Qd() {
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            return iMPFPageAbility.Qd();
        }
        return false;
    }

    @Override // X.InterfaceC1000440c23
    public final boolean Ac1() {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity).isCurrentPager("page_feed");
    }

    @Override // X.InterfaceC1000440c23
    public final void Ka1() {
        if (getActivity() instanceof IMainActivity) {
            C2002107m4.cl1(getActivity(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC1000440c23.class, this, activity);
        }
    }
}
