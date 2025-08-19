package com.ss.android.ugc.aweme.discover.commodity.helper;

import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommodityCardParam implements ISearchCommodityLynxParam {
    public final SearchGridCommodityFragment LIZ;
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

    public SearchCommodityCardParam(SearchGridCommodityFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 203));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, CameraPositionSearchWaitTime.DEFAULT));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 202));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(181));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 201));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(182));
    }
}
