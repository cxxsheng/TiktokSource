package com.ss.android.ugc.aweme.musiclist.bottompanel;

import X.C1AQW;
import X.InterfaceC2199651AwC;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS65S0100000_28;
import Y.ACListenerS82S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicBottomPanelViewController implements IMusicBottomPanelViewController {
    public static final /* synthetic */ int LJIL = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, ReportExperiment.MASK_REPORT));
    public ViewGroup LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public SimpleDraweeView LJFF;
    public SimpleDraweeView LJI;
    public ImageView LJII;
    public DuxTextView LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public DuxTextView LJIIJ;
    public ProgressBar LJIIJJI;
    public FrameLayout LJIIL;
    public DuxTextView LJIILIIL;
    public boolean LJIILJJIL;
    public float LJIILL;
    public InterfaceC2199651AwC LJIILLIIL;
    public View.OnClickListener LJIIZILJ;
    public View.OnClickListener LJIJ;
    public View.OnClickListener LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;

    public static MusicBottomPanelViewController LJII() {
        return new MusicBottomPanelViewController();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void hide() {
        LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void pause() {
        LJIIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void play() {
        LJIIJ(true);
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LIZJ() {
        View view = this.LIZJ;
        if (view != null) {
            view.setVisibility(8);
            InterfaceC2199651AwC interfaceC2199651AwC = this.LJIILLIIL;
            if (interfaceC2199651AwC != null) {
                interfaceC2199651AwC.onDismiss(view);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void detach() {
        ViewGroup viewGroup;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIILLIIL = null;
        View view = this.LIZJ;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void prepare() {
        ProgressBar progressBar = this.LJIIJJI;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ImageView imageView = this.LJII;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        show();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void stop() {
        View view = this.LIZJ;
        if (view != null && view.getVisibility() == 0) {
            ((Handler) this.LIZ.getValue()).sendEmptyMessageDelayed(1, 500L);
        }
    }

    public final void LJIIIIZZ() {
        final View view = this.LIZJ;
        if (view != null) {
            float height = view.getHeight();
            view.setTranslationY(0.0f);
            view.animate().setInterpolator(new FastOutSlowInInterpolator()).translationY(height).setDuration(333L).setListener(new AnimatorListenerAdapter() { // from class: X.04XI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }
            }).start();
            InterfaceC2199651AwC interfaceC2199651AwC = this.LJIILLIIL;
            if (interfaceC2199651AwC != null) {
                interfaceC2199651AwC.onDismiss(view);
            }
        }
    }

    public final void LJIIIZ() {
        View view = this.LIZJ;
        if (view != null) {
            view.setTranslationY(view.getHeight());
            view.animate().setInterpolator(new FastOutSlowInInterpolator()).translationY(0.0f).setDuration(333L).setListener(null).start();
            InterfaceC2199651AwC interfaceC2199651AwC = this.LJIILLIIL;
            if (interfaceC2199651AwC != null) {
                interfaceC2199651AwC.LIZ(view);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void show() {
        QmiHandler.removeMessages2((Handler) this.LIZ.getValue(), 1);
        final View view = this.LIZJ;
        if (view != null && view.getVisibility() != 0) {
            view.setVisibility(0);
            if (view.getHeight() != 0 && view.getWidth() != 0) {
                LJIIIZ();
            } else {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1AwB
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        this.LJIILL = view.getWidth();
                        this.LJIIIZ();
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LIZ(ACListenerS53S0100000_16 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJ = listener;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LIZIZ(ACListenerS65S0100000_28 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJI = listener;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LJ(C1AQW createdListener) {
        Intrinsics.checkNotNullParameter(createdListener, "createdListener");
        this.LJIILLIIL = createdListener;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LJI(ACListenerS82S0100000_46 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIZILJ = listener;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void attach(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZIZ = parent;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r6) {
        /*
            r5 = this;
            android.widget.ProgressBar r1 = r5.LJIIJJI
            if (r1 == 0) goto L9
            r0 = 8
            r1.setVisibility(r0)
        L9:
            android.widget.ImageView r1 = r5.LJII
            if (r1 == 0) goto L11
            r0 = 0
            r1.setVisibility(r0)
        L11:
            android.widget.ImageView r1 = r5.LJII
            if (r1 == 0) goto L21
            if (r6 == 0) goto La9
            boolean r0 = r5.LJIJJLI
            if (r0 == 0) goto L9b
            r0 = 2131253271(0x7f085817, float:1.812324E38)
        L1e:
            r1.setImageResource(r0)
        L21:
            android.widget.ImageView r1 = r5.LJII
            r4 = 2131842882(0x7f115742, float:1.9319113E38)
            r3 = 2131842884(0x7f115744, float:1.9319117E38)
            r2 = 0
            if (r1 == 0) goto L3f
            android.view.ViewGroup r0 = r5.LIZIZ
            if (r6 == 0) goto L8c
            if (r0 == 0) goto L99
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getString(r4)
        L3c:
            r1.setContentDescription(r0)
        L3f:
            com.facebook.drawee.view.SimpleDraweeView r1 = r5.LJFF
            if (r1 == 0) goto L56
            android.view.ViewGroup r0 = r5.LIZIZ
            if (r6 == 0) goto L7d
            if (r0 == 0) goto L8a
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getString(r4)
        L53:
            r1.setContentDescription(r0)
        L56:
            com.facebook.drawee.view.SimpleDraweeView r1 = r5.LJI
            if (r1 == 0) goto L6d
            if (r6 == 0) goto L6e
            android.view.ViewGroup r0 = r5.LIZIZ
            if (r0 == 0) goto L6a
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L6a
            java.lang.String r2 = r0.getString(r4)
        L6a:
            r1.setContentDescription(r2)
        L6d:
            return
        L6e:
            android.view.ViewGroup r0 = r5.LIZIZ
            if (r0 == 0) goto L6a
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L6a
            java.lang.String r2 = r0.getString(r3)
            goto L6a
        L7d:
            if (r0 == 0) goto L8a
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getString(r3)
            goto L53
        L8a:
            r0 = r2
            goto L53
        L8c:
            if (r0 == 0) goto L99
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getString(r3)
            goto L3c
        L99:
            r0 = r2
            goto L3c
        L9b:
            boolean r0 = r5.LJIJJ
            if (r0 == 0) goto La4
            r0 = 2131248492(0x7f08456c, float:1.8113547E38)
            goto L1e
        La4:
            r0 = 2131248499(0x7f084573, float:1.811356E38)
            goto L1e
        La9:
            boolean r0 = r5.LJIJJLI
            if (r0 == 0) goto Lb2
            r0 = 2131253274(0x7f08581a, float:1.8123246E38)
            goto L1e
        Lb2:
            boolean r0 = r5.LJIJJ
            if (r0 == 0) goto Lbb
            r0 = 2131248493(0x7f08456d, float:1.8113549E38)
            goto L1e
        Lbb:
            r0 = 2131248486(0x7f084566, float:1.8113534E38)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.bottompanel.MusicBottomPanelViewController.LJIIJ(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    public final void LIZLLL(long j, long j2) {
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(0);
        }
        if (j > 0 && j2 > 0 && j < j2) {
            View view2 = this.LJ;
            if (view2 != null) {
                view2.setTranslationX((-this.LJIILL) * (1 - (j / j2)));
                return;
            }
            return;
        }
        View view3 = this.LJ;
        if (view3 == null) {
            return;
        }
        view3.setTranslationX(-this.LJIILL);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0387  */
    @Override // com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.shortvideo.model.MusicModel r15, boolean r16, boolean r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.bottompanel.MusicBottomPanelViewController.LJFF(com.ss.android.ugc.aweme.shortvideo.model.MusicModel, boolean, boolean):void");
    }
}
