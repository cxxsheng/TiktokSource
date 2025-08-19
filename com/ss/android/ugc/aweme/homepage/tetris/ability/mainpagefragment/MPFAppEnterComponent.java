package com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C847103Co;
import X.C847203Cp;
import X.InterfaceC1277160jEN;
import android.os.Bundle;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MPFAppEnterComponent extends BaseComponent<C847103Co> {
    public static final /* synthetic */ Collection b;
    public final C847203Cp a = new InterfaceC1277160jEN() { // from class: X.03Cp
        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            this.a.getViewModel().a.setValue(Boolean.FALSE);
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
            this.a.getViewModel().a.setValue(Boolean.TRUE);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAppEnterComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            AppStateReporter.LJI().LIZJ(this.a);
        } else if (i == 102) {
            AppStateReporter.LJI().LIZ(this.a);
        }
    }
}
