package com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar;

import X.C2362481HTf;
import X.InterfaceC2362521HTj;
import android.animation.Animator;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenSeekBarState;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class TeenCustomizedUISeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<TeenSeekBarState.State, TeenSeekBarState.Action, Unit> {
    public TeenCustomizedUISeekBar$seekBarState$1(Object obj) {
        super(2, obj, TeenCustomizedUISeekBar.class, "newState", "newState(Lcom/ss/android/ugc/aweme/teen/commonfeed/ui/seekbar/TeenSeekBarState$State;Lcom/ss/android/ugc/aweme/teen/commonfeed/ui/seekbar/TeenSeekBarState$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(TeenSeekBarState.State state, TeenSeekBarState.Action action) {
        invoke2(state, action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TeenSeekBarState.State p0, TeenSeekBarState.Action p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        TeenCustomizedUISeekBar teenCustomizedUISeekBar = (TeenCustomizedUISeekBar) this.receiver;
        Animator animator = teenCustomizedUISeekBar.G;
        if (animator != null) {
            animator.cancel();
        }
        int i = C2362481HTf.LIZIZ[p0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    teenCustomizedUISeekBar.LJFF(teenCustomizedUISeekBar.A);
                    Iterator<InterfaceC2362521HTj> it = teenCustomizedUISeekBar.f12935m.iterator();
                    while (it.hasNext()) {
                        it.next().LJ();
                    }
                    return;
                }
                return;
            }
            int i2 = C2362481HTf.LIZ[p1.ordinal()];
            if (i2 != 5) {
                if (i2 == 6 || i2 == 7) {
                    teenCustomizedUISeekBar.LJFF(teenCustomizedUISeekBar.z);
                }
            } else if (teenCustomizedUISeekBar.x) {
                teenCustomizedUISeekBar.LIZJ(teenCustomizedUISeekBar.z);
            }
            Iterator<InterfaceC2362521HTj> it2 = teenCustomizedUISeekBar.f12935m.iterator();
            while (it2.hasNext()) {
                it2.next().LIZJ();
            }
            return;
        }
        int i3 = C2362481HTf.LIZ[p1.ordinal()];
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3) {
                if (i3 == 4) {
                    teenCustomizedUISeekBar.LJFF(teenCustomizedUISeekBar.y);
                }
            } else {
                teenCustomizedUISeekBar.LIZJ(teenCustomizedUISeekBar.y);
            }
        } else {
            teenCustomizedUISeekBar.setProgressDrawable(teenCustomizedUISeekBar.D);
            teenCustomizedUISeekBar.setThumb(teenCustomizedUISeekBar.E);
            TeenSeekBarAnimateState teenSeekBarAnimateState = teenCustomizedUISeekBar.y;
            teenCustomizedUISeekBar.F = teenSeekBarAnimateState;
            teenCustomizedUISeekBar.LIZJ(teenSeekBarAnimateState);
        }
        Iterator<InterfaceC2362521HTj> it3 = teenCustomizedUISeekBar.f12935m.iterator();
        while (it3.hasNext()) {
            it3.next().LJFF();
        }
    }
}
