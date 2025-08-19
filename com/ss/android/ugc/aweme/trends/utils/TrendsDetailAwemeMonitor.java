package com.ss.android.ugc.aweme.trends.utils;

import X.C1177604cN;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeMonitor {
    public final FragmentActivity LIZ;
    public final TrendsDetailActivityPageData LIZIZ;
    public final ViewModelProvider LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;
    public final Lazy LJII;

    public final void LIZ() {
        MutableLiveData<TrendsAwemeList> mutableLiveData;
        MutableLiveData<TrendsDetailNetworkState> mutableLiveData2;
        TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = (TrendsDetailAwemeViewModel) this.LIZLLL.getValue();
        if (trendsDetailAwemeViewModel != null && (mutableLiveData2 = trendsDetailAwemeViewModel.f) != null) {
            mutableLiveData2.observe(this.LIZ, new C1177604cN(new ALambdaS912S0100000_28(this, 624)));
        }
        TrendsDetailAwemeViewModel trendsDetailAwemeViewModel2 = (TrendsDetailAwemeViewModel) this.LIZLLL.getValue();
        if (trendsDetailAwemeViewModel2 != null && (mutableLiveData = trendsDetailAwemeViewModel2.e) != null) {
            mutableLiveData.observe(this.LIZ, new C1177604cN(new ALambdaS912S0100000_28(this, 625)));
        }
    }

    public TrendsDetailAwemeMonitor(FragmentActivity activity, TrendsDetailActivityPageData trendsDetailActivityPageData, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = trendsDetailActivityPageData;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 1002));
        this.LJFF = 1;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(699));
    }
}
