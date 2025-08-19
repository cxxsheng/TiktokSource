package com.ss.android.ugc.aweme.base.module.player.mob;

import X.C865370XqO;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoPlayMobPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 106));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 108));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 107));

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.E) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), (Observer) this.j.getValue());
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.F) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), (Observer) this.k.getValue());
        }
    }
}
