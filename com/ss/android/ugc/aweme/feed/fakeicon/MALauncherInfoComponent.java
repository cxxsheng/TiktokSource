package com.ss.android.ugc.aweme.feed.fakeicon;

import X.C039G;
import X.C0I7A;
import X.C0I7C;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.experiment.FakeIconExperimentV2;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MALauncherInfoComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MALauncherInfoComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (((Boolean) FakeIconExperimentV2.LIZJ.getValue()).booleanValue()) {
                C0I7C.a.LIZLLL(getActivity().getIntent());
            }
        } else if (i == 102 && ((Boolean) FakeIconExperimentV2.LIZJ.getValue()).booleanValue()) {
            C0I7A c0i7a = C0I7A.LIZ;
            C0I7A.LIZ();
        }
    }
}
