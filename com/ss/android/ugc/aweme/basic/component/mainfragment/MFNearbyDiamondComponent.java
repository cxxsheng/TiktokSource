package com.ss.android.ugc.aweme.basic.component.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1005440cA7;
import X.C212900lA;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes17.dex */
public final class MFNearbyDiamondComponent extends BaseComponent<ViewModel> {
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
        return "MFNearbyDiamondComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && BaseMainPageExperimentHelper.LIZJ()) {
            C1005440cA7 c1005440cA7 = C1005440cA7.LIZ;
            if (!C1005440cA7.LIZIZ) {
                C1005440cA7.LIZIZ = true;
                NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
                nearbyByteSyncManager.LIZ(2, c1005440cA7);
                if (C212900lA.LIZ) {
                    nearbyByteSyncManager.LIZ(1, c1005440cA7);
                }
            }
        }
    }
}
