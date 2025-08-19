package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C03JD;
import X.C0YTX;
import X.C1348220l4z;
import X.C20140813kZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LACompilationShootPresenter extends C1348220l4z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationShootPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C1348220l4z, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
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
                mutableLiveData.observe(fragment, new C03JD(new ALambdaS501S0200000_28(this, c20140813kZ, 45)));
            }
        }
    }
}
