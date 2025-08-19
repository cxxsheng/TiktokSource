package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view;

import X.C843240Wvn;
import X.C843250Wvo;
import android.animation.Animator;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.SeekBarState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final /* synthetic */ class EPSeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<SeekBarState.State, SeekBarState.Action, Unit> {
    public EPSeekBar$seekBarState$1(Object obj) {
        super(2, obj, EPSeekBar.class, "newState", "newState(Lcom/bytedance/ies/ugc/aweme/classroom/player/seekbar/view/SeekBarState$State;Lcom/bytedance/ies/ugc/aweme/classroom/player/seekbar/view/SeekBarState$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(SeekBarState.State state, SeekBarState.Action action) {
        invoke2(state, action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SeekBarState.State p0, SeekBarState.Action p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        EPSeekBar ePSeekBar = (EPSeekBar) this.receiver;
        if (ePSeekBar.l) {
            if (ePSeekBar.n) {
                Animator animator = ePSeekBar.h;
                if (animator != null) {
                    animator.cancel();
                }
                int i = C843250Wvo.LIZIZ[p0.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                ePSeekBar.LIZLLL(ePSeekBar.c);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        int i2 = C843250Wvo.LIZ[p1.ordinal()];
                        if (i2 != 5) {
                            if (i2 != 6 && i2 != 7) {
                                return;
                            }
                            ePSeekBar.LIZLLL(ePSeekBar.b);
                            return;
                        }
                        TimonTransmit.android_view_View_removeCallbacks(ePSeekBar, ePSeekBar.E);
                        ePSeekBar.LIZIZ(ePSeekBar.b);
                        return;
                    }
                    int i3 = C843250Wvo.LIZ[p1.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2 && i3 != 3) {
                            if (i3 != 4) {
                                return;
                            }
                            ePSeekBar.LIZLLL(ePSeekBar.a);
                            return;
                        }
                        ePSeekBar.LIZIZ(ePSeekBar.a);
                        return;
                    }
                    ePSeekBar.setProgressDrawable(ePSeekBar.q);
                    ePSeekBar.setThumb(ePSeekBar.r);
                    C843240Wvn c843240Wvn = ePSeekBar.a;
                    ePSeekBar.B = c843240Wvn;
                    ePSeekBar.LIZIZ(c843240Wvn);
                    return;
                }
                ePSeekBar.LIZIZ(ePSeekBar.d);
                return;
            }
            int i4 = C843250Wvo.LIZIZ[p0.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            ePSeekBar.LIZIZ(ePSeekBar.c);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    ePSeekBar.LIZIZ(ePSeekBar.b);
                    return;
                }
                ePSeekBar.LIZIZ(ePSeekBar.a);
                return;
            }
            ePSeekBar.LIZIZ(ePSeekBar.d);
        }
    }
}
