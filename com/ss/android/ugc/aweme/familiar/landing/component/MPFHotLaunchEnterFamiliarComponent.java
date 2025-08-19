package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C039G;
import X.C0O4K;
import X.C2253801D3f;
import X.C2254131D4m;
import X.InterfaceC1277160jEN;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes44.dex */
public final class MPFHotLaunchEnterFamiliarComponent extends BaseComponent<ViewModel> implements InterfaceC1277160jEN {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHotLaunchEnterFamiliarComponent";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        if (FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity())) {
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJIIJ("session_terminate", "");
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        if (FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity())) {
            C2253801D3f c2253801D3f = new C2253801D3f();
            c2253801D3f.LIZ = "hot_launch";
            C2254131D4m.LIZ.LJIIIZ(c2253801D3f);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
        } else if (i == 102) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZ(this);
        }
    }
}
