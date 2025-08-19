package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C565630M0g;
import Y.AObjectS280S0000000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFPageStateObserveComponent extends BaseComponent<ViewModel> {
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
        return "MPFPageStateObserveComponent";
    }

    public MPFPageStateObserveComponent() {
        new HashMap();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            abstractC21647719h2LIZ.ql1(getActivity(), new Observer() { // from class: X.03RB
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object tabName) {
                    Intrinsics.checkNotNullParameter(tabName, "tabName");
                    ((LinkedList) C943920aYt.LIZIZ).clear();
                }
            });
            abstractC21647719h2LIZ.Cl1(getActivity(), new AObjectS280S0000000_1(5));
        }
    }
}
