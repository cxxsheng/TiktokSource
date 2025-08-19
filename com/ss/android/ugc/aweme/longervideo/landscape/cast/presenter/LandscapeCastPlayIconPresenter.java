package com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter;

import X.C1D7C;
import X.C2273608ol;
import X.C2297808sf;
import X.C2307808uH;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LandscapeCastPlayIconPresenter extends LandscapeSimplePresenter {
    public final Lazy f;
    public final Lazy g;

    public final Animator LLJZIJLIL() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeCastPlayIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 356));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 355));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (CastUtils.LJFF(model) && !C1D7C.LIZ()) {
            if (!Intrinsics.areEqual(LLJLIL().q4.getValue(), Boolean.TRUE)) {
                getView().setVisibility(8);
            }
            getQuery().clickListener(new ACListenerS42S0100000_4(this, 392));
            LLJLLL().f1303t.observe(getQContext().lifecycleOwner(), new C2273608ol(new ALambdaS888S0100000_4(this, 320)));
            LLJLLL().v.observe(getQContext().lifecycleOwner(), new C2273608ol(new ALambdaS888S0100000_4(this, 321)));
            C2307808uH.LIZ(getQuery(), C2297808sf.LJIIIIZZ);
        }
    }

    public final void LLL(final DuxImageView duxImageView, final int i) {
        if (LLJZIJLIL().isRunning()) {
            LLJZIJLIL().cancel();
        }
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Animator) value).isRunning()) {
            Object value2 = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((Animator) value2).cancel();
        }
        LLJZIJLIL().removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(LLJZIJLIL(), new AnimatorListenerAdapter() { // from class: X.08nF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                duxImageView.setImageResource(i);
                Object value3 = this.g.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((Animator) value3).start();
            }
        });
        LLJZIJLIL().start();
    }
}
