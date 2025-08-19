package com.ss.android.ugc.aweme.longvideo;

import X.C086A;
import X.C2273808on;
import X.C2337008yz;
import X.C2337208z1;
import X.C818150VwQ;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public abstract class AbsLVFeedPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 464));

    public boolean U() {
        return this instanceof C086A;
    }

    public abstract void bind(VideoItemParams videoItemParams);

    public final C2337208z1 T() {
        return (C2337208z1) this.a.getValue();
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            bind((VideoItemParams) qModel);
        }
    }

    @Override // X.C818150VwQ
    public void observeVM(Fragment fragment) {
        C2337208z1 c2337208z1T;
        NextLiveData<C2337008yz> nextLiveData;
        super.observeVM(fragment);
        if (U() && (c2337208z1T = T()) != null && (nextLiveData = c2337208z1T.a) != null) {
            nextLiveData.observe(this.videoItemParams.feedItemFragment, new C2273808on(new ALambdaS477S0200000_4(this, fragment, 84)));
        }
    }
}
