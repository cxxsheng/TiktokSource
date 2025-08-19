package com.ss.android.ugc.aweme.commercialize.search.element.component;

import X.C0YOX;
import X.C874940YDx;
import X.C877570YOa;
import X.C879230YUk;
import X.C960403iR;
import Y.AObjectS159S0100000_21;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdBottomBarElement;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdBottomBarManager;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public final class SearchAdBottomBarElement extends C877570YOa {
    public boolean LJ;
    public boolean LJFF;
    public final Lazy LJI;

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZJ() {
        LJIJJLI();
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZLLL() {
        LJIJJLI();
    }

    public final SearchAdBottomBarManager LJIJJ() {
        return (SearchAdBottomBarManager) this.LJI.getValue();
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void onResume() {
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ != null) {
            searchAdBottomBarManagerLJIJJ.LIZJ(LJIIZILJ(), this.LIZJ);
        }
    }

    public final void LJIJJLI() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLJIILLIIL;
        Aweme aweme = this.LIZJ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if ((C879230YUk.LJIIIZ(awemeRawAdLIZIZ) || this.LJ) && (awemeRawAdLJIILLIIL = LJIILLIIL()) != null) {
            long showLabelSeconds = awemeRawAdLJIILLIIL.getShowLabelSeconds() * 1000;
            this.LIZ.LIZJ.LIZ(showLabelSeconds, new Runnable() { // from class: X.0YTq
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.jvm.functions.Function0<kotlin.Unit>] */
                @Override // java.lang.Runnable
                public final void run() {
                    SearchAdBottomBar searchAdBottomBar;
                    final BaseSearchBottomPresenter baseSearchBottomPresenter;
                    SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = this.a.LJIJJ();
                    if (searchAdBottomBarManagerLJIJJ != null && (searchAdBottomBar = searchAdBottomBarManagerLJIJJ.LJ) != null && (baseSearchBottomPresenter = searchAdBottomBar.l) != null) {
                        SearchAdBottomBar searchAdBottomBar2 = baseSearchBottomPresenter.LIZ;
                        if (searchAdBottomBar2.getMargin() != 0) {
                            int margin = searchAdBottomBar2.getMargin();
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(margin, 0);
                            final int i = margin / 2;
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = baseSearchBottomPresenter.LIZJ;
                            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0YTr
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                    int iIntValue = ((Integer) animatedValue).intValue();
                                    baseSearchBottomPresenter.LIZ.setMargin(iIntValue);
                                    if (iIntValue >= i) {
                                        Function0<Unit> function0 = objectRef.element;
                                        if (function0 != null) {
                                            function0.invoke();
                                        }
                                        objectRef.element = null;
                                    }
                                }
                            });
                            valueAnimatorOfInt.setDuration(300L);
                            valueAnimatorOfInt.setTarget(baseSearchBottomPresenter);
                            valueAnimatorOfInt.start();
                            baseSearchBottomPresenter.LJIIIZ();
                        }
                    }
                }
            });
            if (this.LJFF) {
                return;
            }
            long jMax = Math.max(showLabelSeconds, awemeRawAdLJIILLIIL.getShowButtonColorSeconds() * 1000);
            if (jMax == 0) {
                this.LJFF = true;
                SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = LJIJJ();
                if (searchAdBottomBarManagerLJIJJ != null) {
                    searchAdBottomBarManagerLJIJJ.LIZIZ(true);
                    return;
                }
                return;
            }
            this.LIZ.LIZJ.LIZ(jMax, new Runnable() { // from class: X.0YOq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchAdBottomBarElement searchAdBottomBarElement = this.a;
                    searchAdBottomBarElement.LJFF = true;
                    SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ2 = searchAdBottomBarElement.LJIJJ();
                    if (searchAdBottomBarManagerLJIJJ2 != null) {
                        searchAdBottomBarManagerLJIJJ2.LIZIZ(false);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdBottomBarElement(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, searchAdElementParam, 18));
        C960403iR c960403iR = searchAdElementParam.LIZIZ;
        if (c960403iR != null) {
            c960403iR.LIZ("lynx_bottom_load_fail", new AObjectS159S0100000_21(this, 135));
        }
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        SearchAdBottomBar searchAdBottomBar;
        SearchAdBottomBar searchAdBottomBar2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        this.LJ = false;
        this.LJFF = false;
        LJIJJ();
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ != null && (searchAdBottomBar2 = searchAdBottomBarManagerLJIJJ.LJFF) != null) {
            searchAdBottomBar2.setVisibility(8);
        }
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ2 = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ2 != null && (searchAdBottomBar = searchAdBottomBarManagerLJIJJ2.LJI) != null) {
            searchAdBottomBar.setVisibility(8);
        }
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ3 = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ3 != null) {
            searchAdBottomBarManagerLJIJJ3.LIZ(aweme, this.LJ);
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void onViewDetachedFromWindow(View v) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.LIZJ;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!C879230YUk.LJIIIZ(awemeRawAdLIZIZ) && !this.LJ) {
            return;
        }
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ != null) {
            searchAdBottomBarManagerLJIJJ.LIZLLL();
        }
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
        }
        if (C879230YUk.LJIIJ(awemeRawAdLIZIZ2) || this.LJ) {
            this.LIZ.LIZLLL.LJI();
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        FrameLayout frameLayout;
        View view;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJFF = false;
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = LJIJJ();
        if (searchAdBottomBarManagerLJIJJ != null) {
            searchAdBottomBarManagerLJIJJ.LIZJ(LJIIZILJ(), aweme);
        }
        if (C879230YUk.LJIIJ(LJIILLIIL()) || this.LJ) {
            SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ2 = LJIJJ();
            if (searchAdBottomBarManagerLJIJJ2 != null && (view = searchAdBottomBarManagerLJIJJ2.LIZ) != null) {
                C874940YDx.LIZ(searchAdBottomBarManagerLJIJJ2.LJ, view, false);
            }
            SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ3 = LJIJJ();
            if (searchAdBottomBarManagerLJIJJ3 != null && (frameLayout = searchAdBottomBarManagerLJIJJ3.LJII) != null) {
                this.LIZ.LIZLLL.LJ(frameLayout);
            }
        }
    }
}
