package com.ss.android.ugc.aweme.o.oseekbar.view;

import X.C1682560tmF;
import android.animation.Animator;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public /* synthetic */ class OSeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<SeekBarState.State, SeekBarState.Action, Unit> {
    public OSeekBar$seekBarState$1(Object obj) {
        super(2, obj, OSeekBar.class, "newState", "newState(Lcom/ss/android/ugc/aweme/o/oseekbar/view/SeekBarState$State;Lcom/ss/android/ugc/aweme/o/oseekbar/view/SeekBarState$Action;)V", 0);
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
        OSeekBar oSeekBar = (OSeekBar) this.receiver;
        if (oSeekBar.i) {
            if (oSeekBar.k) {
                Animator animator = oSeekBar.u;
                if (animator != null) {
                    animator.cancel();
                }
                int i = C1682560tmF.LIZIZ[p0.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                oSeekBar.LJII(oSeekBar.getDragStyleConfig());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            switch (C1682560tmF.LIZ[p1.ordinal()]) {
                                case 6:
                                    TimonTransmit.android_view_View_removeCallbacks(oSeekBar, oSeekBar.N);
                                    oSeekBar.LIZLLL(oSeekBar.getActiveStyleConfig());
                                    break;
                                case 7:
                                case 8:
                                    oSeekBar.LJII(oSeekBar.getActiveStyleConfig());
                                    break;
                                case 9:
                                    oSeekBar.LJII(oSeekBar.getActiveStyleConfig());
                                    if (oSeekBar.f11469J) {
                                        TimonTransmit.android_view_View_removeCallbacks(oSeekBar, oSeekBar.N);
                                        TimonTransmit.android_view_View_postDelayed(oSeekBar, oSeekBar.N, oSeekBar.j);
                                        break;
                                    }
                                    break;
                            }
                        }
                    } else {
                        int i2 = C1682560tmF.LIZ[p1.ordinal()];
                        if (i2 != 1 && i2 != 2 && i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    oSeekBar.LIZLLL(oSeekBar.getDefaultStyleConfig());
                                    TimonTransmit.android_view_View_removeCallbacks(oSeekBar, oSeekBar.N);
                                }
                            } else {
                                oSeekBar.LJII(oSeekBar.getDefaultStyleConfig());
                            }
                        } else {
                            oSeekBar.LIZLLL(oSeekBar.getDefaultStyleConfig());
                        }
                    }
                } else {
                    oSeekBar.LIZLLL(oSeekBar.getFrozenStyleConfig());
                }
            } else {
                oSeekBar.LJFF(p0);
            }
            oSeekBar.G.LIZ(oSeekBar.M.LIZJ, p0, p1);
        }
    }
}
