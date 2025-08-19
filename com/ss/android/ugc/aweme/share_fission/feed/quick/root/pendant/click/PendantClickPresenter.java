package com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.click;

import X.C992003nX;
import X.C992703ne;
import Y.AConsumerS89S0100000_1;
import Y.AObserverS235S0100000_1;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;

/* loaded from: classes12.dex */
public final class PendantClickPresenter extends QPresenter {
    public View a;
    public LottieAnimationView b;
    public boolean c;

    public PendantClickPresenter() {
        C992703ne c992703ne = ShareFissionFeedVM.s;
        this.c = ShareFissionFeedVM.s.LIZ.getBoolean("share_fission_click_guide_key", false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<String> qLiveData;
        Observable<Unit> observableThrottleClick;
        View viewViewNullable = getQuery().find(R.id.s94).viewNullable();
        this.a = viewViewNullable;
        if (viewViewNullable != null && (observableThrottleClick = ViewKt.throttleClick(viewViewNullable, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS89S0100000_1(new ALambdaS474S0200000_1(qModel, this, 30), 23), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(402), 23));
        }
        this.b = (LottieAnimationView) getQuery().find(R.id.dvp).viewNullable();
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null && (shareFissionFeedVMLIZ = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ.d) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 42), false);
        }
    }
}
