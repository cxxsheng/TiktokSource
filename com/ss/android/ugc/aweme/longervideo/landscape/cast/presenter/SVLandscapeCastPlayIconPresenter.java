package com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter;

import X.C094F;
import X.C1D7C;
import X.C20848816bT;
import X.C2264931DeC;
import X.C2273708om;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class SVLandscapeCastPlayIconPresenter extends LandscapeSimplePresenter {
    public final ICastService f;
    public final C094F g;
    public final Lazy h;
    public final Lazy i;

    public final Animator LLJZIJLIL() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVLandscapeCastPlayIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ICastService.Companion companion = ICastService.LIZ;
        this.f = companion.getInstance();
        this.g = companion.getInstance().getViewModel();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 358));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 357));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        C2264931DeC c2264931DeCLJII;
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLJII2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (CastUtils.LJFF(model) && !C1D7C.LIZ()) {
            return;
        }
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C094F c094f = this.g;
        if (c094f == null || (c2264931DeCLJII2 = c094f.LJII()) == null || c2264931DeCLJII2.getValue() == 0) {
            getView().setVisibility(8);
        }
        getQuery().clickListener(new ACListenerS42S0100000_4(this, 393));
        C094F c094f2 = this.g;
        if (c094f2 != null && (c20848816bTLIZ = c094f2.LIZ()) != null) {
            c20848816bTLIZ.observe(getQContext().lifecycleOwner(), new C2273708om(new ALambdaS130S1100000_4(this, aid, 24)));
        }
        C094F c094f3 = this.g;
        if (c094f3 != null && (c2264931DeCLJII = c094f3.LJII()) != null) {
            c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C2273708om(new ALambdaS130S1100000_4(this, aid, 25)));
        }
    }

    public final void LLL(final DuxImageView duxImageView, final int i) {
        if (LLJZIJLIL().isRunning()) {
            LLJZIJLIL().cancel();
        }
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Animator) value).isRunning()) {
            Object value2 = this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((Animator) value2).cancel();
        }
        LLJZIJLIL().removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(LLJZIJLIL(), new AnimatorListenerAdapter() { // from class: X.08Tp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                duxImageView.setImageResource(i);
                Object value3 = this.i.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((Animator) value3).start();
            }
        });
        LLJZIJLIL().start();
    }
}
