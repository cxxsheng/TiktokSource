package com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover;

import X.C818160VwR;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewOnDemandX2CExperiment;
import com.ss.android.ugc.aweme.young.api.quick.IYoungLayoutService;
import java.util.HashSet;

/* loaded from: classes13.dex */
public final class YoungLayoutServiceImpl implements IYoungLayoutService {
    public static volatile YoungLayoutServiceImpl LIZ;

    public static YoungLayoutServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (YoungLayoutServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new YoungLayoutServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.young.api.quick.IYoungLayoutService
    public final void LIZ() {
        if (!GoneViewOnDemandX2CExperiment.LIZIZ && ((Boolean) GoneViewOnDemandX2CExperiment.LIZ.getValue()).booleanValue()) {
            GoneViewOnDemandX2CExperiment.LIZIZ = true;
            HashSet hashSet = (HashSet) C818160VwR.h;
            hashSet.add(Integer.valueOf(R.id.rvo));
            hashSet.add(Integer.valueOf(R.id.rvp));
        }
    }
}
