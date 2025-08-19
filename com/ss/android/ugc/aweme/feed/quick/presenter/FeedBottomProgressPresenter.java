package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1321470kNq;
import X.C094F;
import X.C1075890dzk;
import X.C1652980t0X;
import X.C1653930t24;
import X.C1653940t25;
import X.C1655810t56;
import X.C2264931DeC;
import X.C930703de;
import X.RunnableC1669700tRV;
import Y.AObjectS170S0100000_33;
import Y.AObserverS397S0200000_33;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LoadingAnimDelayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public class FeedBottomProgressPresenter extends FeedKtAsyncPresenter {
    public boolean q;
    public LineProgressBar r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10025t;
    public boolean v;
    public final long u = 300;
    public final AObjectS170S0100000_33 w = new AObjectS170S0100000_33(this, 206);
    public final RunnableC1669700tRV x = new Runnable() { // from class: X.0tRV
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            String aid;
            LineProgressBar lineProgressBar;
            if (!this.a.f10025t) {
                return;
            }
            ICastService companion = ICastService.LIZ.getInstance();
            Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            if (!companion.LJIIL(aid) && (lineProgressBar = this.a.r) != null) {
                lineProgressBar.startAnimation();
            }
        }
    };
    public final LoadingAnimDelayHelper y = new LoadingAnimDelayHelper();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (!this.f10037m) {
            return;
        }
        getQuery().LJJ(new ALambdaS864S0100000_33(this, 393));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        if (!this.f10037m) {
            return;
        }
        getQuery().LJJ(new ALambdaS864S0100000_33(this, 394));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJJ(new ALambdaS864S0100000_33(this, 395));
        this.y.LIZIZ(LJJIJLIJ());
    }

    public final void LJJJJLI() {
        if (this.v) {
            C1652980t0X c1652980t0X = C1653930t24.LIZ;
            if (c1652980t0X.LIZLLL() && c1652980t0X.LIZJ() && C1653940t25.LIZJ()) {
                return;
            }
        }
        this.y.LIZJ(LJJIJLIJ());
        this.f10025t = false;
        LineProgressBar lineProgressBar = this.r;
        if (lineProgressBar != null) {
            lineProgressBar.stopAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJJL(QModel qModel) {
        this.r = (LineProgressBar) getQuery().LJIIJ(R.id.ot2).LJJIJIL();
        LoadingAnimDelayHelper loadingAnimDelayHelper = this.y;
        LJJIJLIJ();
        loadingAnimDelayHelper.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment feedItemFragment) {
        C2264931DeC c2264931DeCLJII;
        QArchLiveData<C1075890dzk> qArchLiveData;
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (r0 == 0) {
            return;
        }
        objectRef.element = r0;
        r0.k.observe(feedItemFragment, new AbstractC1321470kNq<String>() { // from class: X.0tRZ
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                FeedBottomProgressPresenter feedBottomProgressPresenter = this.a;
                if (feedBottomProgressPresenter.f10037m) {
                    feedBottomProgressPresenter.s = true;
                }
            }
        });
        ((FeedItemFragmentVM) objectRef.element).f10066m.observe(feedItemFragment, new AbstractC1321470kNq<String>() { // from class: X.0tRY
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                String data = str;
                Intrinsics.checkNotNullParameter(data, "data");
                FeedBottomProgressPresenter feedBottomProgressPresenter = this.a;
                if (feedBottomProgressPresenter.f10037m) {
                    feedBottomProgressPresenter.getQuery().LJJ(new ALambdaS209S1100000_33(data, this.a, 12));
                }
            }
        });
        ((FeedItemFragmentVM) objectRef.element).U.observe(feedItemFragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0tRX
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                FeedBottomProgressPresenter feedBottomProgressPresenter = this.a;
                if (feedBottomProgressPresenter.f10037m) {
                    feedBottomProgressPresenter.getQuery().LJJ(new ALambdaS144S0110000_33(zBooleanValue, this.a, 3));
                }
            }
        });
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().asyncVmOfFragment(C1655810t56.class, feedItemFragment);
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(feedItemFragment, new Observer() { // from class: X.0tRW
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C1075890dzk c1075890dzk = (C1075890dzk) obj;
                    FeedBottomProgressPresenter feedBottomProgressPresenter = this.a;
                    if (feedBottomProgressPresenter.f10037m) {
                        feedBottomProgressPresenter.getQuery().LJJ(new ALambdaS558S0200000_33(c1075890dzk, this.a, 33));
                    }
                }
            });
        }
        if (C1653940t25.LIZJ()) {
            ((FeedItemFragmentVM) objectRef.element).Q5.observe(feedItemFragment, new C930703de(new ALambdaS917S0100000_33(this, 294)));
            ((FeedItemFragmentVM) objectRef.element).N5.observe(feedItemFragment, new AObserverS397S0200000_33(this, objectRef, 5));
        }
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c2264931DeCLJII = viewModel.LJII()) != null) {
            c2264931DeCLJII.observe(feedItemFragment, new C930703de(new ALambdaS917S0100000_33(this, 295)));
        }
        ((FeedItemFragmentVM) objectRef.element).k.observe(feedItemFragment, this.w);
    }
}
