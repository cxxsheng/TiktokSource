package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.ext;

import X.C1025120cfr;
import X.C1074500dxV;
import X.C1328480kZ9;
import X.InterfaceC1401710mTG;
import X.InterfaceC860503Hs;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentOtherBizPresenter extends MomentSyncPresenter {
    public final Lazy n;
    public final Lazy o;

    public StoryMomentOtherBizPresenter() {
        super(0);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 204));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 203));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        C1025120cfr c1025120cfr = this.d.feedItemFragment;
        if (c1025120cfr != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC1401710mTG.class, (InterfaceC860503Hs) this.n.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1401710mTG.class, (InterfaceC860503Hs) this.n.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<C1074500dxV> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.z4) != null) {
            qLiveData.observe(fragment, (Observer) this.o.getValue());
        }
    }
}
