package com.ss.android.ugc.aweme.lego.inflate;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.DegradeViewInflateAB;
import com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate;

/* loaded from: classes21.dex */
public class SwipUpGuideInflate extends BaseX2CParallelInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return "SwipUpGuideInflate";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public boolean recycleOnDestroy() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public int[] layoutResId() {
        if (DegradeViewInflateAB.LIZ()) {
            return new int[0];
        }
        return new int[]{R.layout.__res_0x7f0d09ce};
    }
}
