package com.ss.android.ugc.aweme.specact.homepage;

import X.C039G;
import X.C0O4K;
import X.C1BTA;
import Y.ARunnableS340S0100000_1;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class HpSpecactMPFComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "HpSpecactMPFComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            HpSpecactDecoupleHelper hpSpecactDecoupleHelper = HpSpecactDecoupleHelper.LIZ;
            if (fragment != null) {
                C1BTA.LIZIZ.LJIILIIL(new ARunnableS340S0100000_1(hpSpecactDecoupleHelper, 5));
                SpecActServiceImpl.LJIILJJIL().LIZJ(fragment);
            }
        }
    }
}
