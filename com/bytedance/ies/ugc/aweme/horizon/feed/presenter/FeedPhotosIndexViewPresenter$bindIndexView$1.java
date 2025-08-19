package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.C1660490tCe;
import X.C3254017x;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes28.dex */
public /* synthetic */ class FeedPhotosIndexViewPresenter$bindIndexView$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public FeedPhotosIndexViewPresenter$bindIndexView$1(Object obj) {
        super(0, obj, FeedPhotosIndexViewPresenter.class, "canIndexViewShow", "canIndexViewShow()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        FeedPhotosIndexViewPresenter feedPhotosIndexViewPresenter = (FeedPhotosIndexViewPresenter) this.receiver;
        IPinchViewModel iPinchViewModel = feedPhotosIndexViewPresenter.n;
        boolean z = true;
        if ((iPinchViewModel != null && iPinchViewModel.Eg1()) || ((C1660490tCe.LJIIJJI(feedPhotosIndexViewPresenter.j) && !C3254017x.LIZ) || FeedModuleServiceImpl.LIZ().isSearchLongBarVisible(feedPhotosIndexViewPresenter.c))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
