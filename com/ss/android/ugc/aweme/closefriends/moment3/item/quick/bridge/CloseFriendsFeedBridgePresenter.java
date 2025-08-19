package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge;

import X.C862503Im;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsFeedBridgePresenter extends MomentSyncPresenter {
    public CloseFriendsFeedBridgePresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
            qArchLiveData.observe(fragment, new C862503Im(new ALambdaS913S0100000_29(this, 185)), true);
        }
    }
}
