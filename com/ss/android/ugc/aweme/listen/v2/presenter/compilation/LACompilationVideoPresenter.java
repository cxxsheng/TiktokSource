package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C0YTL;
import X.C0YTP;
import X.C0YTR;
import X.C0YTW;
import X.C0YTX;
import X.C20140813kZ;
import X.C20202513uW;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.RoundImageView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LACompilationVideoPresenter extends ListenAwemeBasePresenter {
    public ViewPager2 i;
    public C0YTR j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f10984m;

    public final VideoSurfaceHolder e0() {
        C0YTP c0ytpD0 = d0();
        if (!(c0ytpD0 instanceof C0YTP) || c0ytpD0 == null) {
            return null;
        }
        return c0ytpD0.c;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void c0() {
        RoundImageView roundImageView;
        C0YTP c0ytpD0 = d0();
        if (c0ytpD0 != null && (roundImageView = c0ytpD0.b) != null) {
            roundImageView.setVisibility(0);
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LJIIJ((C0YTL) this.l.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Boolean> nextLiveData;
        super.onUnBind();
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (nextLiveData = listenAwemeFragmentVMU.p) != null) {
            nextLiveData.removeObserver(this.f10984m);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        C20140813kZ c20140813kZ;
        ListenAwemeNewPlayer listenAwemeNewPlayerX;
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = X();
        if (listenAwemeNewPlayerX2 != null) {
            listenAwemeNewPlayerX2.LIZ((C0YTL) this.l.getValue());
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX3 = X();
        if (listenAwemeNewPlayerX3 != null) {
            c20140813kZ = listenAwemeNewPlayerX3.LJIILJJIL;
        } else {
            c20140813kZ = null;
        }
        if (Intrinsics.areEqual(c20140813kZ, this.b) && (listenAwemeNewPlayerX = X()) != null) {
            VideoSurfaceHolder videoSurfaceHolderE0 = e0();
            C20202513uW c20202513uW = ListenAwemeNewPlayer.LJJIJIIJIL;
            listenAwemeNewPlayerX.LJIJJ(videoSurfaceHolderE0, false);
        }
    }

    public final C0YTP d0() {
        ListenFeedCompilationItem listenFeedCompilationItem;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C20140813kZ c20140813kZ = this.b;
        if (!(c20140813kZ instanceof ListenFeedCompilationItem) || (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) == null) {
            return null;
        }
        long j = listenFeedCompilationItem.k;
        C0YTR c0ytr = this.j;
        if (c0ytr == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(c0ytr.LLLLIL(j));
        if (numValueOf.intValue() < 0) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        RecyclerView recyclerViewLIZJ = C0YTW.LIZJ(this.i);
        if (recyclerViewLIZJ != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerViewLIZJ.findViewHolderForAdapterPosition(iIntValue);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C0YTP)) {
            return null;
        }
        return (C0YTP) viewHolderFindViewHolderForAdapterPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationVideoPresenter(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 773));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 774));
        this.f10984m = new AObjectS159S0100000_21(this, 312);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        NextLiveData<Boolean> nextLiveData;
        C0YTR c0ytr;
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n34);
        if (viewPager2 != null) {
            this.i = viewPager2;
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter instanceof C0YTR) {
                c0ytr = (C0YTR) adapter;
            } else {
                c0ytr = null;
            }
            this.j = c0ytr;
        }
        C0YTX c0ytx = (C0YTX) this.k.getValue();
        if (c0ytx != null) {
            c0ytx.c = new LACompilationVideoPresenter$onBind$2(this);
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (nextLiveData = listenAwemeFragmentVMU.p) != null) {
            nextLiveData.observeForever(this.f10984m, false);
        }
    }
}
