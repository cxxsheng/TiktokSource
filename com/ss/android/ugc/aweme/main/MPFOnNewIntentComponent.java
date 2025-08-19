package com.ss.android.ugc.aweme.main;

import X.C039G;
import X.C0O4J;
import X.C0O4K;
import X.C1318760kJT;
import X.C1BSP;
import X.C1BSQ;
import X.C1BSR;
import X.C21635019ez;
import X.C2208631BPm;
import X.C788130Up6;
import X.InterfaceC1277160jEN;
import Y.AObserverS273S0100000_46;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFOnNewIntentComponent extends BaseComponent<ViewModel> implements C1BSR {
    public static final /* synthetic */ Collection c;
    public final C1BSP a = new C1BSP();
    public final C1BSQ b = new InterfaceC1277160jEN() { // from class: X.1BSQ
        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            this.a.getClass();
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestory"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFOnNewIntentComponent";
    }

    @Override // X.C1BSR
    public final void ua0(C21635019ez components) {
        Intrinsics.checkNotNullParameter(components, "components");
        C2208631BPm.LIZIZ.LIZLLL("MPFOnNewIntentComponent", "initOnNewIntentChain");
        C1BSP c1bsp = this.a;
        c1bsp.getClass();
        String[] strArr = {"MPFColdLandingComponent", "MPFMessageTabComponent"};
        int i = 0;
        do {
            C0O4J c0o4jLJII = components.LJII(strArr[i]);
            if (c0o4jLJII != null) {
                ((ArrayList) c1bsp.LIZ).add(c0o4jLJII);
            }
            i++;
        } while (i < 2);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        boolean z2 = false;
        if (i == 101) {
            C2208631BPm c2208631BPm = C2208631BPm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate:");
            if (getFragment() != null) {
                z2 = true;
            }
            sb.append(z2);
            c2208631BPm.LIZLLL("MPFOnNewIntentComponent", StringBuilderCache.release(sb));
            Fragment fragment = getFragment();
            if (fragment != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LJ(C1BSR.class, this, fragment);
                return;
            }
            return;
        }
        if (i == 102) {
            C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getFragment()).al1("onNewIntent", new AObserverS273S0100000_46(this, 36), false);
            HomepageComplexServiceImpl.LIZ().LJIILJJIL(this.b);
        } else if (i == 103) {
            HomepageComplexServiceImpl.LIZ().LJFF().LIZ(this.b);
        } else if (i == 104) {
            C2208631BPm.LIZIZ.LIZLLL("MPFOnNewIntentComponent", "onDestroy");
            ((ArrayList) this.a.LIZ).clear();
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C1BSR.class, this);
        }
    }
}
