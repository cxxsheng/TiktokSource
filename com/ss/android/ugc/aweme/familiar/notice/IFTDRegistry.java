package com.ss.android.ugc.aweme.familiar.notice;

import X.C1D3Z;
import X.C1D44;
import X.C1D4K;
import X.C1D4L;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes44.dex */
public interface IFTDRegistry extends C1D44 {
    void LIZ(String str);

    void LIZIZ();

    C1D4L LIZJ(C1D3Z c1d3z, C1D4K c1d4k);

    boolean LIZLLL(C1D3Z c1d3z, C1D4K c1d4k);

    void LJ(Aweme aweme);

    int getPriority();

    FamiliarDotType getType();
}
