package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C1184770gpM;
import X.C1197360h9f;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1204110hKY;
import X.C1206010hNc;
import X.C1206020hNd;
import X.InterfaceC1206070hNi;
import Y.AObserverS256S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class QueryImageStatePresenter extends BaseQueryCardPresenter {
    public boolean i;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 630));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 629));
    public final AObserverS256S0100000_26 j = new AObserverS256S0100000_26(this, 54);
    public final AObserverS256S0100000_26 k = new AObserverS256S0100000_26(this, 53);

    public final C1206020hNd Z() {
        return (C1206020hNd) this.h.getValue();
    }

    public final C1204110hKY a0() {
        return (C1204110hKY) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.i = false;
        b0();
    }

    public final void b0() {
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Float> nextLiveData;
        C1204110hKY c1204110hKYA0 = a0();
        if (c1204110hKYA0 != null && (nextLiveData = c1204110hKYA0.e) != null) {
            nextLiveData.removeObserver(this.j);
        }
        C1204110hKY c1204110hKYA02 = a0();
        if (c1204110hKYA02 != null && (mutableLiveData = c1204110hKYA02.a) != null) {
            mutableLiveData.removeObserver(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    public final void Y(QueryBindingStateViewModel.BindStat data) {
        boolean z;
        C1184770gpM<Float> c1184770gpM;
        C1204110hKY c1204110hKYA0;
        NextLiveData<Boolean> nextLiveData;
        C1204110hKY c1204110hKYA02;
        Float value;
        SearchAiQueryData searchAiQueryDataU;
        AiCardClientDataHolder localData;
        C1197360h9f c1197360h9f;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Float> nextLiveData2;
        C1184770gpM<Float> c1184770gpM2;
        NextLiveData<Float> nextLiveData3;
        C1200530hEm c1200530hEmLIZLLL;
        C1202560hI3 c1202560hI3Yk1;
        C1202610hI8 c1202610hI8;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1206010hNc.LIZ[data.ordinal()] == 1 && !this.i) {
            this.i = true;
            InterfaceC1206070hNi interfaceC1206070hNiV = V();
            if (interfaceC1206070hNiV != null && (c1200530hEmLIZLLL = interfaceC1206070hNiV.LIZLLL()) != null && (c1202560hI3Yk1 = c1200530hEmLIZLLL.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk1.LIZJ) != null && c1202610hI8.LJIILLIIL == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && (c1204110hKYA0 = a0()) != null && (nextLiveData = c1204110hKYA0.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (c1204110hKYA02 = a0()) != null && !c1204110hKYA02.Yk1()) {
                C1204110hKY c1204110hKYA03 = a0();
                if (c1204110hKYA03 != null && (nextLiveData3 = c1204110hKYA03.e) != null) {
                    value = nextLiveData3.getValue();
                } else {
                    value = null;
                }
                if (!Intrinsics.areEqual(value, 1.0f) && (searchAiQueryDataU = U()) != null && (localData = searchAiQueryDataU.getLocalData()) != null && (c1197360h9f = localData.b) != null && c1197360h9f.LJIIIZ) {
                    C1204110hKY c1204110hKYA04 = a0();
                    if (c1204110hKYA04 != null && (nextLiveData2 = c1204110hKYA04.e) != null) {
                        nextLiveData2.removeObserver(this.j);
                        nextLiveData2.observe(getQContext().lifecycleOwner(), this.j);
                        C1206020hNd c1206020hNdZ = Z();
                        if (c1206020hNdZ != null && (c1184770gpM2 = c1206020hNdZ.a) != null) {
                            c1184770gpM2.setValue(nextLiveData2.getValue());
                        }
                    }
                    C1204110hKY c1204110hKYA05 = a0();
                    if (c1204110hKYA05 != null && (mutableLiveData = c1204110hKYA05.a) != null) {
                        mutableLiveData.removeObserver(this.k);
                        mutableLiveData.observe(getQContext().lifecycleOwner(), this.k);
                    }
                    C1206020hNd c1206020hNdZ2 = Z();
                    if (c1206020hNdZ2 != null) {
                        c1206020hNdZ2.b = true;
                        return;
                    }
                    return;
                }
            }
            C1206020hNd c1206020hNdZ3 = Z();
            if (c1206020hNdZ3 != null && (c1184770gpM = c1206020hNdZ3.a) != null) {
                c1184770gpM.setValue(Float.valueOf(1.0f));
            }
            C1206020hNd c1206020hNdZ4 = Z();
            if (c1206020hNdZ4 == null) {
                return;
            }
            c1206020hNdZ4.b = false;
        }
    }
}
