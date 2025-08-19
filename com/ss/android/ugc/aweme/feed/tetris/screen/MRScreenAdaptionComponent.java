package com.ss.android.ugc.aweme.feed.tetris.screen;

import X.C039G;
import X.C0O4K;
import X.C1298540jmr;
import X.C1302550jtK;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes22.dex */
public final class MRScreenAdaptionComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final C1298540jmr a = new C1298540jmr();

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "onBeforeSuperViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_ON_CONFIGURATION_CHANGED, false, "beforeOnConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRScreenAdaptionComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1302550jtK c1302550jtK;
        FragmentActivity activity;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                this.a.LIZIZ(activity);
                return;
            }
            return;
        }
        if (i == 102 && (c039g instanceof C1302550jtK) && (c1302550jtK = (C1302550jtK) c039g) != null) {
            this.a.LIZ(getActivity(), c1302550jtK.LIZ);
        }
    }
}
