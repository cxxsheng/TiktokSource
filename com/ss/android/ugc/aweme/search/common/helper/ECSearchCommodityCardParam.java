package com.ss.android.ugc.aweme.search.common.helper;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchCommodityCardParam implements ISearchCommodityLynxParam {
    public final Fragment LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final String getCommodityCenterTheme() {
        return (String) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final String getCurrentTabName() {
        return (String) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final int getIsLandscapeInt() {
        return ((Number) this.LJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final int getScreenWidthToDp() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final String getSearchEnterFrom() {
        return (String) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam
    public final String getSearchPageEnterFrom() {
        return (String) this.LJI.getValue();
    }

    public ECSearchCommodityCardParam(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 880));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 877));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 879));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(862));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 878));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(474));
    }
}
