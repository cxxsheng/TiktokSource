package com.ss.android.ugc.aweme.feed.quick.presenter.poi;

import X.AbstractC1321470kNq;
import X.C08F1;
import X.C1025120cfr;
import X.C1670270tSQ;
import X.C813820VpR;
import X.C818550Vx4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public final class FeedPoiSpuCardPresenter extends FeedKtAsyncPresenter {
    public BulletContainerView q;
    public final C818550Vx4 r = new IBulletLifeCycle.Base() { // from class: X.0Vx4
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            BulletContainerView bulletContainerView = this.a.q;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiLynxLayout");
                bulletContainerView = null;
            }
            bulletContainerView.setVisibility(8);
        }
    };
    public final C08F1 s = new AnimatorListenerAdapter() { // from class: X.08F1
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            String aid;
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.a.LJJJ() && this.a.LJJIZ().feedItemFragment != null && !this.a.LJJIZ().feedItemFragment.isDetached()) {
                QContext qContext = this.a.getQContext();
                C1025120cfr feedItemFragment = this.a.LJJIZ().feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).P2;
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                    aid = "";
                }
                qLiveData.setValue(aid);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    static {
        new Object() { // from class: X.0Vx5
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        EventBusWrapper.register(this);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        QLiveData<Boolean> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).y2;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0p1B
            /* JADX WARN: Removed duplicated region for block: B:53:0x0136 A[PHI: r1
              0x0136: PHI (r1v8 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:52:0x0134, B:50:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC1321470kNq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Boolean r17) {
                /*
                    Method dump skipped, instructions count: 329
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1499620p1B.LIZ(java.lang.Object):void");
            }
        });
    }

    @Subscribe
    public final void hideWithAnim(C813820VpR event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJJ() && LJJIZ().feedItemFragment != null) {
            FragmentActivity activity = LJJIZ().feedItemFragment.getActivity();
            if (activity == null) {
                return;
            }
            Aweme aweme = ((C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class)).e;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid2 = awemeLJJIJLIJ.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
        }
        getQuery().LJJ(new ALambdaS850S0100000_19(this, 470));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().LJJ(new ALambdaS558S0200000_33(this, qModel, 35));
    }
}
