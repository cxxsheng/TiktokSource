package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C1166204aX;
import X.C144500a8;
import X.C1662670tGA;
import X.C1662890tGW;
import X.InterfaceC1658360t9D;
import Y.AObjectS170S0100000_33;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchVHPresenter extends CommonVHPresenter {
    public final CoverImageView p;
    public final FrameLayout q;
    public final View r;
    public IPinchViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1658360t9D f7804t;
    public final C1662670tGA u;
    public final AObjectS170S0100000_33 v;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        ViewExtensionsKt.LJIIIIZZ(this.r);
        this.o.al1(this.p);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJII() {
        FragmentActivity activity;
        String eventType;
        Fragment fragment = this.k.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (eventType = this.k.getEventType()) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            this.s = feedPinchService.getPinchViewModel(activity, eventType);
            Fragment feedItemFragment = this.k.getFeedItemFragment();
            if (feedItemFragment == null) {
                feedItemFragment = this.k.getFragment();
            }
            this.f7804t = feedPinchService.getPinchItemViewModel(feedItemFragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        IPinchViewModel iPinchViewModel;
        super.LIZLLL(z);
        if (C144500a8.LIZ && (iPinchViewModel = this.s) != null) {
            iPinchViewModel.TM(this.v);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchVHPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.p = (CoverImageView) this.e.LIZIZ(R.id.cover);
        FrameLayout frameLayout = (FrameLayout) this.e.LIZIZ(R.id.pr2);
        this.q = frameLayout;
        this.r = this.e.LIZIZ(R.id.td1);
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662670tGA.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
        this.u = (C1662670tGA) viewModel;
        this.o.al1(frameLayout);
        this.v = new AObjectS170S0100000_33(this, 34);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.r.setVisibility(0);
        this.o.al1(this.p);
        this.u.f3594m.LIZJ(this.d, new C1166204aX(new ALambdaS917S0100000_33(this, 119)));
        IPinchViewModel iPinchViewModel = this.s;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(this.d, this.v);
        }
    }
}
