package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C03JB;
import X.C0YTX;
import X.C20140813kZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LACompilationFavouritePresenter extends ListenAwemeFavouritePresenter {

    /* renamed from: m, reason: collision with root package name */
    public Aweme f10983m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationFavouritePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter
    public final void d0(Aweme aweme) {
        String aid;
        Aweme aweme2 = this.f10983m;
        String aid2 = null;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            return;
        }
        this.f10983m = aweme;
        super.d0(aweme);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        ViewModel viewModel;
        MutableLiveData<Long> mutableLiveData;
        super.Z(c20140813kZ);
        Fragment fragment = getFragment();
        if (fragment != null) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                viewModel = new ViewModelProvider(fragment2).get((Class<ViewModel>) C0YTX.class);
            } else {
                viewModel = null;
            }
            C0YTX c0ytx = (C0YTX) viewModel;
            if (c0ytx != null && (mutableLiveData = c0ytx.a) != null) {
                mutableLiveData.observe(fragment, new C03JB(new ALambdaS501S0200000_28(this, c20140813kZ, 44)));
            }
        }
    }
}
