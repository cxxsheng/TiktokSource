package com.ss.android.ugc.aweme.listen.v2.presenter;

import X.C03J9;
import X.C0YTX;
import X.C20140813kZ;
import X.C20199613u3;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeCompilationActionPresenter extends C20199613u3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeCompilationActionPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C20199613u3, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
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
                mutableLiveData.observe(fragment, new C03J9(new ALambdaS924S0100000_40(this, 163)));
            }
        }
    }
}
