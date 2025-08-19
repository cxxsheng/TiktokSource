package com.ss.android.ugc.aweme.pad_impl.feed.module;

import X.C1348700l5l;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadBusinessControlModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PadBusinessControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1348700l5l() { // from class: X.0thV
            @Override // X.C1348700l5l
            public final void LJJIJLIJ(Fragment fragment) {
                IPinchViewModel pinchViewModel;
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                if (fragmentActivityActivity != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityActivity, this.i)) != null) {
                    pinchViewModel.V30(getQContext().lifecycleOwner(), new AObjectS170S0100000_33(fragmentActivityActivity, 422));
                }
            }
        };
    }

    public PadBusinessControlModule(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
