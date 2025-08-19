package com.ss.android.ugc.aweme.homepage.ui.inflate;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.DegradeViewInflateAB;
import com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate;

/* loaded from: classes21.dex */
public class X2CFragmentMain extends BaseX2CParallelInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "X2CFragmentMain";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final boolean recycleOnDestroy() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        if (DegradeViewInflateAB.LIZ()) {
            return new int[]{R.layout.__res_0x7f0d153d};
        }
        return new int[]{R.layout.__res_0x7f0d153d, R.layout.__res_0x7f0d154a};
    }
}
