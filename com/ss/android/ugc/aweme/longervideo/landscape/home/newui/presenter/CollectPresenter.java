package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter;

import X.C1341130ktY;
import X.C2266508nc;
import X.C2297808sf;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.LandscapeCollectViewProxy;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CollectPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;
    public LandscapeFeedItem v;
    public Aweme w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Aweme aweme = this.w;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            if (aweme.isCopyRightLongVideo()) {
                ILongVideoPlusService.LIZ.getClass();
                if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme)) {
                    return;
                }
            }
            ((CollectClient) this.u.getValue()).LJIIIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 370));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem2 = (LandscapeFeedItem) qModel;
        this.v = landscapeFeedItem2;
        if (landscapeFeedItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        } else {
            landscapeFeedItem = landscapeFeedItem2;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        this.w = aweme;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            if (aweme.isCopyRightLongVideo()) {
                ILongVideoPlusService.LIZ.getClass();
                if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme)) {
                    return;
                }
            }
            CollectClient collectClient = (CollectClient) this.u.getValue();
            LandscapeCollectViewProxy landscapeCollectViewProxy = new LandscapeCollectViewProxy((C2266508nc) view);
            Aweme aweme2 = landscapeFeedItem2.getAweme();
            Intrinsics.checkNotNull(aweme2);
            collectClient.LIZ(landscapeCollectViewProxy, new C1341130ktY(aweme2), LLJZ().g1, LLJZ().T1, getQContext().lifecycleOwner());
            if (LandscapeLayoutUIOpt.LIZ()) {
                Query query = getQuery();
                int i = C2297808sf.LJIIJ;
                query.expandTouchSize(0, i, 0, i);
            } else {
                Query query2 = getQuery();
                int i2 = C2297808sf.LJIIIIZZ;
                query2.expandTouchSize(0, i2, 0, i2);
            }
        }
    }
}
