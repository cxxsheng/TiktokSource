package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.livephoto;

import X.C1025120cfr;
import X.C1655810t56;
import X.InterfaceC1658360t9D;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentLivePhotoPinchPresenter extends MomentSyncPresenter {
    public MomentRoundedImageView n;
    public C1655810t56 o;
    public IPinchViewModel p;
    public InterfaceC1658360t9D q;

    public StoryMomentLivePhotoPinchPresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1655810t56 c1655810t56 = this.o;
        if (c1655810t56 != null) {
            c1655810t56.H = new ALambdaS860S0100000_29(this, 206);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentRoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dx__res_0x7f0a1da6);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        this.o = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, itemFragment);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        this.p = feedPinchService.getPinchViewModel(itemFragment.getActivity(), this.j);
        this.q = feedPinchService.getPinchItemViewModel(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<String> hideCover;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s5) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 56));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (hideCover = feedItemFragmentVM2.getHideCover()) != null) {
            hideCover.observe(fragment, new AObserverS259S0100000_29(this, 57));
        }
        IPinchViewModel iPinchViewModel = this.p;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragment, new AObjectS166S0100000_29(this, 92));
        }
    }
}
