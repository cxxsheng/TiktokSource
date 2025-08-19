package com.bytedance.locallife.poi.newdetail.widget.seekbar;

import X.C2362611HTs;
import android.animation.Animator;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.SeekBarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public /* synthetic */ class PoiSeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<SeekBarState.State, SeekBarState.Action, Unit> {
    public PoiSeekBar$seekBarState$1(Object obj) {
        super(2, obj, PoiSeekBar.class, "newState", "newState(Lcom/bytedance/locallife/poi/newdetail/widget/seekbar/SeekBarState$State;Lcom/bytedance/locallife/poi/newdetail/widget/seekbar/SeekBarState$Action;)V", 0);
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
        PoiSeekBar poiSeekBar = (PoiSeekBar) this.receiver;
        if (poiSeekBar.i) {
            if (poiSeekBar.k) {
                Animator animator = poiSeekBar.f8052t;
                if (animator != null) {
                    animator.cancel();
                }
                int i = C2362611HTs.LIZIZ[p0.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                poiSeekBar.LJI(poiSeekBar.getDragStyleConfig());
                            }
                        } else {
                            int i2 = C2362611HTs.LIZ[p1.ordinal()];
                            if (i2 != 5) {
                                if (i2 == 6 || i2 == 7) {
                                    poiSeekBar.LJI(poiSeekBar.getActiveStyleConfig());
                                }
                            } else {
                                TimonTransmit.android_view_View_removeCallbacks(poiSeekBar, poiSeekBar.H);
                                poiSeekBar.LIZJ(poiSeekBar.getActiveStyleConfig());
                            }
                        }
                    } else {
                        int i3 = C2362611HTs.LIZ[p1.ordinal()];
                        if (i3 != 1 && i3 != 2 && i3 != 3) {
                            if (i3 == 4) {
                                poiSeekBar.LJI(poiSeekBar.getDefaultStyleConfig());
                            }
                        } else {
                            poiSeekBar.LIZJ(poiSeekBar.getDefaultStyleConfig());
                        }
                    }
                } else {
                    poiSeekBar.LIZJ(poiSeekBar.getFrozenStyleConfig());
                }
            } else {
                poiSeekBar.LIZLLL(p0);
            }
            poiSeekBar.B.LIZ(poiSeekBar.G.LIZJ, p0, p1);
        }
    }
}
