package com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol;

import X.AbstractC1307410k1A;
import X.C1307400k19;
import X.C1307460k1F;
import X.C1318760kJT;
import X.C1865690yXc;
import X.InterfaceC1306000jyt;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.panel.TeenAlbumFeedPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenAlbumPlayControlContext {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final TeenAlbumFeedPanel LIZ;
    public boolean LIZIZ;
    public final float LIZJ;
    public final Lazy LIZLLL;
    public AbstractC1307410k1A LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final void LIZLLL() {
        this.LJ.LIZIZ();
    }

    public final TeenAlbumFeedViewHolder LIZJ() {
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = this.LIZ.LLIIIL();
        if (interfaceC1306000jytLLIIIL instanceof TeenAlbumFeedViewHolder) {
            return (TeenAlbumFeedViewHolder) interfaceC1306000jytLLIIIL;
        }
        return null;
    }

    public final void LIZ(AbstractC1307410k1A state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJ = state;
        state.LIZIZ = this.LIZIZ;
    }

    public final void LIZIZ(int i) {
        if (i != 301) {
            if (i == 302) {
                this.LIZIZ = true;
            }
        } else {
            this.LIZIZ = false;
        }
        this.LJ.LIZ(new C1307460k1F(i));
    }

    public final void LJ(C1307400k19 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        QmiHandler.removeCallbacks2((Handler) this.LIZLLL.getValue(), action);
    }

    public TeenAlbumPlayControlContext(TeenAlbumFeedPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
        AhaUtil.Companion.getClass();
        this.LIZJ = C1865690yXc.LIZ(50.0f);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS306S0000000_10.get$arr$(266));
        this.LJ = new AbstractC1307410k1A(this) { // from class: X.0k1C
            @Override // X.AbstractC1307410k1A
            public final void LIZ(C1307460k1F event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.AbstractC1307410k1A
            public final void LIZIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playControlContext");
            }
        };
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 675));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 676));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 674));
        this.LJIIIIZZ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 673));
        panel.getClass();
        panel.z = this;
    }

    public final void LJFF(boolean z) {
        ImageView imageView;
        if (TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.LJIIIIZZ.getValue())) {
            return;
        }
        if (z) {
            final ImageView imageView2 = this.LIZ.x;
            float f = -this.LIZJ;
            if (imageView2 != null && imageView2.getVisibility() != 0) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "translationY", f, 0.0f);
                objectAnimatorOfFloat2.setDuration(350L);
                objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.5f));
                AnimatorSet animatorSet = new AnimatorSet();
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.04XR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        imageView2.setVisibility(0);
                    }
                });
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSet.start();
                return;
            }
            return;
        }
        ImageView imageView3 = this.LIZ.x;
        if ((imageView3 != null && imageView3.getVisibility() == 8) || (imageView = this.LIZ.x) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    public final void LJI(Object obj, String key) {
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(key, "key");
        TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ = LIZJ();
        if (teenAlbumFeedViewHolderLIZJ != null && (c1318760kJT = teenAlbumFeedViewHolderLIZJ.z) != null) {
            c1318760kJT.bl1(obj, key);
        }
    }
}
