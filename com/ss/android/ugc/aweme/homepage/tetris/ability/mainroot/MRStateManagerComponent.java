package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C565630M0g;
import Y.AObjectS178S0100000_41;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MRStateManagerComponent extends BaseComponent<ViewModel> {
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
        return "MRStateManagerComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        FragmentActivity activity;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (fragment = getFragment()) != null && (activity = fragment.getActivity()) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(activity).ql1(activity, new AObjectS178S0100000_41(activity, 0));
        }
    }
}
