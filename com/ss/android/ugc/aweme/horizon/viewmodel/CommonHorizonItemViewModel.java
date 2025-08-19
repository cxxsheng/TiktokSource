package com.ss.android.ugc.aweme.horizon.viewmodel;

import X.C1657820t8L;
import X.C1660520tCh;
import X.InterfaceC1657780t8H;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonHorizonItemViewModel extends ViewModel {
    public Function0<Boolean> a;
    public Function0<? extends InterfaceC1657780t8H> b;
    public boolean c;
    public Function0<C1660520tCh> f;
    public HorizonItemViewModel h;
    public boolean d = true;
    public final QArchLiveData<Boolean> e = new QArchLiveData<>();
    public final QLiveData<Set<Integer>> g = new QLiveData<>();
    public final C1657820t8L<Integer> i = new C1657820t8L<>();
    public Function0<Long> j = AFLambdaS331S0000000_33.get$arr$(449);

    public final boolean Yk1() {
        HorizonItemViewModel horizonItemViewModel = this.h;
        if (horizonItemViewModel == null || !horizonItemViewModel.bl1()) {
            return false;
        }
        return true;
    }

    public final int getCurrentPosition() {
        HorizonItemViewModel horizonItemViewModel = this.h;
        if (horizonItemViewModel != null) {
            return horizonItemViewModel.getCurrentPosition();
        }
        return 0;
    }

    public final boolean Zk1() {
        C1657820t8L<Boolean> c1657820t8L;
        HorizonItemViewModel horizonItemViewModel = this.h;
        if (horizonItemViewModel != null && (c1657820t8L = horizonItemViewModel.e) != null) {
            return Intrinsics.areEqual(c1657820t8L.getValue(), Boolean.TRUE);
        }
        return false;
    }
}
