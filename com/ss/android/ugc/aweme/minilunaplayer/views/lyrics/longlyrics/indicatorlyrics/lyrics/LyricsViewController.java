package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics;

import X.AbstractC2198771Aum;
import X.C2198581AuT;
import X.C2198611AuW;
import X.C2198621AuX;
import X.InterfaceC2198891Auy;
import X.InterpolatorC299830BiM;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.IndicatorViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LongLyricsRecyclerView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS132S0201000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class LyricsViewController {
    public final InterfaceC2198891Auy LIZ;
    public final LongLyricsTheme LIZIZ;
    public LongLyricsRecyclerView LIZJ;
    public final Lazy LIZLLL;
    public volatile LyricView LJ;
    public Integer LJFF;
    public final Lazy LJI;
    public Animator LJII;
    public boolean LJIIIIZZ;

    public final C2198581AuT LIZIZ() {
        return (C2198581AuT) this.LIZLLL.getValue();
    }

    public final Integer LIZ() {
        Integer numLIZ;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int i;
        int iIntValue;
        InterfaceC2198891Auy interfaceC2198891Auy = this.LIZ;
        if (interfaceC2198891Auy != null && (numLIZ = interfaceC2198891Auy.LIZ()) != null) {
            int iIntValue2 = numLIZ.intValue();
            Collection collection = LIZIZ().a;
            LongLyricsRecyclerView longLyricsRecyclerView = this.LIZJ;
            if (longLyricsRecyclerView != null) {
                layoutManager = longLyricsRecyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                return null;
            }
            int i2 = (int) (iIntValue2 + (this.LIZIZ.w * 0.5f));
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return null;
            }
            int iAbs = Math.abs(viewFindViewByPosition.getTop());
            int i3 = 0;
            int i4 = 0;
            for (Object obj : collection) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) obj;
                if (i3 >= iFindFirstVisibleItemPosition) {
                    if (i3 == iFindFirstVisibleItemPosition) {
                        i = abstractC2198771Aum.LIZJ - iAbs;
                    } else {
                        i = abstractC2198771Aum.LIZJ;
                    }
                    i4 += i;
                    int i6 = C2198621AuX.LIZIZ[this.LIZIZ.y.ordinal()];
                    if (i6 != 1) {
                        if (i6 == 2) {
                            iIntValue = i2;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        iIntValue = ((Number) this.LJI.getValue()).intValue() + iIntValue2;
                    }
                    if (i4 > iIntValue) {
                        return Integer.valueOf(i3);
                    }
                }
                i3 = i5;
            }
        }
        return null;
    }

    public final void LIZJ(C2198611AuW c2198611AuW) {
        LongLyricsRecyclerView longLyricsRecyclerView = this.LIZJ;
        RecyclerView.LayoutManager layoutManager = null;
        if (longLyricsRecyclerView != null) {
            layoutManager = longLyricsRecyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            LyricView lyricView = this.LJ;
            if (lyricView != null) {
                lyricView.LIZJ();
            }
            Integer num = c2198611AuW.LIZIZ;
            if (num != null) {
                int iIntValue = num.intValue();
                View viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue);
                if (viewFindViewByPosition instanceof LyricView) {
                    LyricView lyricView2 = (LyricView) viewFindViewByPosition;
                    lyricView2.LIZIZ();
                    this.LJ = lyricView2;
                }
                if (!c2198611AuW.LIZJ) {
                    return;
                }
                LJ(iIntValue, true);
            }
        }
    }

    public final void LIZLLL(C2198611AuW c2198611AuW) {
        LinearLayoutManager linearLayoutManager;
        Integer num = c2198611AuW.LIZIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            if (this.LJFF != null) {
                float fIntValue = r0.intValue() * this.LIZIZ.u;
                this.LJIIIIZZ = true;
                LongLyricsRecyclerView longLyricsRecyclerView = this.LIZJ;
                RecyclerView.LayoutManager layoutManager = null;
                if (longLyricsRecyclerView != null) {
                    layoutManager = longLyricsRecyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue, (int) fIntValue);
                    final LongLyricsRecyclerView longLyricsRecyclerView2 = this.LIZJ;
                    if (longLyricsRecyclerView2 != null) {
                        final ALambdaS132S0201000_46 aLambdaS132S0201000_46 = new ALambdaS132S0201000_46(this, iIntValue, linearLayoutManager, 3);
                        final boolean z = false;
                        longLyricsRecyclerView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Auo
                            public final /* synthetic */ boolean a = true;

                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                if (this.a) {
                                    longLyricsRecyclerView2.removeOnLayoutChangeListener(this);
                                }
                                if (z) {
                                    View view2 = longLyricsRecyclerView2;
                                    final Function0<Unit> function0 = aLambdaS132S0201000_46;
                                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0JbG
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            function0.invoke();
                                        }
                                    });
                                    return;
                                }
                                aLambdaS132S0201000_46.invoke();
                            }
                        });
                    }
                }
            }
        }
    }

    public LyricsViewController(IndicatorViewController indicatorViewController, LongLyricsTheme mLyricsTheme) {
        Intrinsics.checkNotNullParameter(mLyricsTheme, "mLyricsTheme");
        this.LIZ = indicatorViewController;
        this.LIZIZ = mLyricsTheme;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 874));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(756));
    }

    public final void LJ(int i, boolean z) {
        Integer numLIZ;
        int iIntValue;
        LinearLayoutManager linearLayoutManager;
        int i2;
        int i3;
        int i4;
        Animator animator = this.LJII;
        if (animator != null) {
            animator.cancel();
        }
        RecyclerView.LayoutManager layoutManager = null;
        if (z) {
            if (this.LJFF != null) {
                iIntValue = (int) (r0.intValue() * this.LIZIZ.u);
            } else {
                return;
            }
        } else {
            InterfaceC2198891Auy interfaceC2198891Auy = this.LIZ;
            if (interfaceC2198891Auy != null && (numLIZ = interfaceC2198891Auy.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                return;
            }
        }
        Collection collection = LIZIZ().a;
        LongLyricsRecyclerView longLyricsRecyclerView = this.LIZJ;
        if (longLyricsRecyclerView != null) {
            layoutManager = longLyricsRecyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int i5 = (int) (iIntValue + (this.LIZIZ.w * 0.5f));
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                int iAbs = Math.abs(viewFindViewByPosition.getTop());
                if (iFindFirstVisibleItemPosition > 0) {
                    Iterator it = CollectionsKt___CollectionsKt.take(collection, iFindFirstVisibleItemPosition).iterator();
                    while (it.hasNext()) {
                        iAbs += ((AbstractC2198771Aum) it.next()).LIZJ;
                    }
                }
                if (!z && (i4 = C2198621AuX.LIZIZ[this.LIZIZ.y.ordinal()]) != 1) {
                    if (i4 == 2) {
                        iIntValue = i5;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                int i6 = iAbs + iIntValue;
                if (i > 0) {
                    i2 = 0;
                    int i7 = 0;
                    for (Object obj : CollectionsKt___CollectionsKt.take(collection, i + 1)) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) obj;
                        if (i7 == i) {
                            if (z) {
                                i3 = 0;
                            } else {
                                int i9 = C2198621AuX.LIZIZ[this.LIZIZ.y.ordinal()];
                                if (i9 == 1) {
                                    continue;
                                    i7 = i8;
                                } else if (i9 == 2) {
                                    i3 = (int) (abstractC2198771Aum.LIZJ / 2.0f);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                        } else {
                            i3 = abstractC2198771Aum.LIZJ;
                        }
                        i2 += i3;
                        i7 = i8;
                    }
                } else {
                    i2 = 0;
                }
                Pair pair = new Pair(Integer.valueOf(i6), Integer.valueOf(i2));
                final int iIntValue2 = ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iIntValue2);
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1Auf
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        float animatedFraction = it2.getAnimatedFraction();
                        Ref.FloatRef floatRef2 = floatRef;
                        float f = animatedFraction - floatRef2.element;
                        floatRef2.element = animatedFraction;
                        LongLyricsRecyclerView longLyricsRecyclerView2 = this.LIZJ;
                        if (longLyricsRecyclerView2 != null) {
                            longLyricsRecyclerView2.scrollBy(0, (int) (iIntValue2 * f));
                        }
                    }
                });
                InterpolatorC299830BiM interpolatorC299830BiM = LyricView.q;
                valueAnimatorOfInt.setInterpolator(LyricView.q);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.start();
                this.LJII = valueAnimatorOfInt;
            }
        }
    }
}
