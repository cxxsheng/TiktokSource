package com.bytedance.android.shopping.orderlist.search.viewmodel;

import X.C0E05;
import X.C0E0U;
import X.C359640Dwd;
import X.C361620Dzp;
import X.C361680Dzv;
import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultViewModel extends JediViewModel<OrderSearchResultState> {
    public PageFinder a;
    public final C361680Dzv b = new C361680Dzv(null);
    public final C361620Dzp c = new C361620Dzp(this);
    public final C359640Dwd d = new C359640Dwd(this);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(641));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new OrderSearchResultState(true);
    }

    public final C0E0U Zk1() {
        return (C0E0U) this.e.getValue();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        String str = this.b.LIZJ;
        if (str != null) {
            C0E05.LJFF.remove(str);
        }
    }

    public final void Yk1(Context context, C0E05 c0e05) {
        Intrinsics.checkNotNullParameter(context, "context");
        OrderCommonErrorMonitorKt.LIZJ(this.d, "OrderSearchViewModel-queryData", new ALambdaS281S0300000_7(c0e05, this, context, 64));
    }
}
