package com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad;

import X.C1654060t2H;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21417318ky;
import X.C21417818l3;
import X.C951690alQ;
import Y.AObjectS181S0100000_44;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NormalAdShowPresenter extends BasePendantPresenter {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new Function0<Observer<Boolean>>() { // from class: com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.NormalAdShowPresenter$selectObserver$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Observer<Boolean> invoke() {
            return new AObjectS181S0100000_44(this.this$0, 29);
        }
    });
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new Function0<Observer<Object>>() { // from class: com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.NormalAdShowPresenter$showObserver$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Observer<Object> invoke() {
            return new AObjectS181S0100000_44(this.this$0, 30);
        }
    });

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
    public final void U(Aweme aweme, String str, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
    public final boolean V(QModel qModel) {
        return C21417818l3.LIZIZ(C21417818l3.LIZ(qModel), "2");
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
    public final void T(C21417318ky model) {
        C1673740tY1 c1673740tY1;
        QLiveData<Object> qLiveData;
        C1673830tYA<Boolean> c1673830tYA;
        QLiveData<Object> qLiveData2;
        C1673830tYA<Boolean> c1673830tYA2;
        Intrinsics.checkNotNullParameter(model, "model");
        C1654060t2H c1654060t2H = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(model.d, null, true);
        if (viewModelProviderLIZ != null) {
            c1673740tY1 = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class);
        } else {
            c1673740tY1 = null;
        }
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(model.d, null, true);
        if (viewModelProviderLIZ2 != null) {
            c1654060t2H = (C1654060t2H) viewModelProviderLIZ2.get(C1654060t2H.class);
        }
        androidx.lifecycle.Observer<? super Boolean> observer = (androidx.lifecycle.Observer) this.d.getValue();
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.d) != null) {
            c1673830tYA2.removeObserver(observer);
        }
        androidx.lifecycle.Observer<Object> observer2 = (androidx.lifecycle.Observer) this.e.getValue();
        if (c1654060t2H != null && (qLiveData2 = c1654060t2H.a) != null) {
            qLiveData2.removeObserver(observer2);
        }
        androidx.lifecycle.Observer<? super Boolean> observer3 = (androidx.lifecycle.Observer) this.d.getValue();
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
            c1673830tYA.observe(model.d, observer3, false);
        }
        androidx.lifecycle.Observer<Object> observer4 = (androidx.lifecycle.Observer) this.e.getValue();
        if (c1654060t2H != null && (qLiveData = c1654060t2H.a) != null) {
            qLiveData.observe(model.d, observer4);
        }
    }
}
