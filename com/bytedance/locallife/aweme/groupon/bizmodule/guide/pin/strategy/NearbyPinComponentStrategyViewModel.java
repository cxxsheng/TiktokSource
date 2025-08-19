package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy;

import X.AbstractC976330bPA;
import X.InterfaceC981920bYB;
import Y.AComparatorS804S0100000_23;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.TreeSet;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPinComponentStrategyViewModel extends AbstractC976330bPA {
    public final MutableLiveData<InterfaceC981920bYB> a = new MutableLiveData<>();
    public final TreeSet<InterfaceC981920bYB> b = new TreeSet<>(new AComparatorS804S0100000_23(AFLambdaS436S0000000_23.get$arr$(1), 1));
    public final MutableLiveData<Integer> c = new MutableLiveData<>(0);

    @Override // X.AbstractC976330bPA
    public final void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }

    public final void Yk1(InterfaceC981920bYB strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.b.add(strategy);
        this.c.setValue(Integer.valueOf(this.b.size()));
    }
}
