package com.ss.android.ugc.pendant;

import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C849303Dk;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes12.dex */
public final class MFPendantComponent extends BaseComponent<ViewModel> {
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
        return "MFPendantComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                FestivalF2Impl.LJ().LIZIZ(fragment);
            }
            ALog.d("MFPendantComponent", "onViewCreated");
            C0M4G.LIZ(getActivity()).p.observe(getActivity(), new C849303Dk(AFLambdaS353S0000000_1.get$arr$(491)));
        }
    }
}
