package com.ss.android.ugc.aweme.playlet.pocket;

import X.C1697460uAH;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAdDuplicateExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesFlowDataSet extends FlowAwemeSet {
    public final String LJ;

    public SeriesFlowDataSet() {
        this(0);
    }

    public /* synthetic */ SeriesFlowDataSet(int i) {
        this("1008611");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesFlowDataSet(String uniqueKey) {
        super(AFLambdaS391S0000000_33.get$arr$(232));
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LJ = uniqueKey;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet
    public final boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy = PlayletAdDuplicateExperiment.LIZIZ;
        if (((C1697460uAH) lazy.getValue()).LIZ() && ((C1697460uAH) lazy.getValue()).LIZIZ() == 0 && aweme.isAd()) {
            return false;
        }
        return true;
    }
}
