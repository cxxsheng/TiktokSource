package com.ss.android.ugc.aweme.share_fission.feed.quick.root.top_guide.back;

import X.C992003nX;
import X.C992703ne;
import Y.AConsumerS89S0100000_1;
import Y.AObserverS382S0200000_1;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class BackPresenter extends QPresenter {
    public boolean a;

    public BackPresenter() {
        C992703ne c992703ne = ShareFissionFeedVM.s;
        this.a = ShareFissionFeedVM.s.LIZ.getBoolean("share_fission_feed_retain_pop_up", false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<String> qLiveData;
        if (qModel instanceof C992003nX) {
            c992003nX = (C992003nX) qModel;
        } else {
            c992003nX = null;
        }
        ViewKt.throttleClick(getView(), 1024L).subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(c992003nX, 272), 24), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(403), 24));
        if (c992003nX != null && (shareFissionFeedVMLIZ = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ.j) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS382S0200000_1(c992003nX, this, 10), false);
        }
    }
}
