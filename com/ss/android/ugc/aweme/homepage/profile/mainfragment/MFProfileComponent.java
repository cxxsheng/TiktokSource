package com.ss.android.ugc.aweme.homepage.profile.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C03OG;
import X.C0O4K;
import X.C565630M0g;
import X.C788130Up6;
import Y.AObjectS63S0200000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MFProfileComponent extends BaseComponent<ViewModel> implements C03OG {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFProfileComponent";
    }

    @Override // X.C03OG
    public final boolean WZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(C03OG.class, this, activity);
            return;
        }
        if (i == 102) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity2);
            abstractC21647719h2LIZ.ul1(getActivity(), new AObjectS63S0200000_1(this, abstractC21647719h2LIZ, 7));
        }
    }
}
