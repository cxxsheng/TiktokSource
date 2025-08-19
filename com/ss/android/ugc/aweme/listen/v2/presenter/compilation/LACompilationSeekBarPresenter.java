package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C03JC;
import X.C0YTX;
import X.C20140813kZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LACompilationSeekBarPresenter extends LABaseSeekBarPresenter {
    public Aweme B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationSeekBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter
    public final void p0(Aweme aweme) {
        String aid;
        Aweme aweme2 = this.B;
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
        this.B = aweme;
        super.p0(aweme);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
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
                mutableLiveData.observe(fragment, new C03JC(new ALambdaS513S0200000_40(this, c20140813kZ, 36)));
            }
        }
    }
}
