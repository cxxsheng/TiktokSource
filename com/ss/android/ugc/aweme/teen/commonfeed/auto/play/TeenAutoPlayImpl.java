package com.ss.android.ugc.aweme.teen.commonfeed.auto.play;

import X.C1308860k3V;
import X.C1308930k3c;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAutoPlayImpl implements TeenAutoPlayApi {
    public static volatile TeenAutoPlayImpl LIZ;

    public static TeenAutoPlayImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenAutoPlayImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenAutoPlayImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi
    public final void refreshAutoPlayEnableState() {
        C1308860k3V.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi
    public final boolean isExperimentEnable() {
        C1308930k3c c1308930k3c = TeenEnableAutoPlayExperiment.LIZ;
        return TeenEnableAutoPlayExperiment.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi
    public final boolean getEnableState() {
        MutableLiveData<Boolean> mutableLiveData = C1308860k3V.LIZ;
        return Intrinsics.areEqual(C1308860k3V.LIZ.getValue(), Boolean.TRUE);
    }
}
