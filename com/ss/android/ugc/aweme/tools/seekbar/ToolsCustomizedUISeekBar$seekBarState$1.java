package com.ss.android.ugc.aweme.tools.seekbar;

import X.C2362561HTn;
import android.animation.Animator;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class ToolsCustomizedUISeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<ToolsSeekBarState.State, ToolsSeekBarState.Action, Unit> {
    public ToolsCustomizedUISeekBar$seekBarState$1(Object obj) {
        super(2, obj, ToolsCustomizedUISeekBar.class, "newState", "newState(Lcom/ss/android/ugc/aweme/tools/seekbar/ToolsSeekBarState$State;Lcom/ss/android/ugc/aweme/tools/seekbar/ToolsSeekBarState$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(ToolsSeekBarState.State state, ToolsSeekBarState.Action action) {
        invoke2(state, action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ToolsSeekBarState.State p0, ToolsSeekBarState.Action p1) {
        ToolsSeekBarAnimateState toolsSeekBarAnimateState;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = (ToolsCustomizedUISeekBar) this.receiver;
        Animator animator = toolsCustomizedUISeekBar.B;
        if (animator != null) {
            animator.cancel();
        }
        int i = C2362561HTn.LIZIZ[p0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    toolsCustomizedUISeekBar.LJFF(toolsCustomizedUISeekBar.u);
                    return;
                }
                return;
            }
            int i2 = C2362561HTn.LIZ[p1.ordinal()];
            if (i2 != 5) {
                if (i2 != 6 && i2 != 7) {
                    return;
                }
                if (toolsCustomizedUISeekBar.D) {
                    toolsSeekBarAnimateState = toolsCustomizedUISeekBar.v;
                } else {
                    toolsSeekBarAnimateState = toolsCustomizedUISeekBar.f13626t;
                }
                toolsCustomizedUISeekBar.LIZJ(toolsSeekBarAnimateState);
                return;
            }
            toolsCustomizedUISeekBar.D = true;
            toolsCustomizedUISeekBar.LIZJ(toolsCustomizedUISeekBar.v);
            return;
        }
        int i3 = C2362561HTn.LIZ[p1.ordinal()];
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                toolsCustomizedUISeekBar.LJFF(toolsCustomizedUISeekBar.f13626t);
                return;
            } else {
                toolsCustomizedUISeekBar.D = false;
                toolsCustomizedUISeekBar.LIZJ(toolsCustomizedUISeekBar.f13626t);
                return;
            }
        }
        toolsCustomizedUISeekBar.setProgressDrawable(toolsCustomizedUISeekBar.y);
        toolsCustomizedUISeekBar.setThumb(toolsCustomizedUISeekBar.z);
        ToolsSeekBarAnimateState toolsSeekBarAnimateState2 = toolsCustomizedUISeekBar.f13626t;
        toolsCustomizedUISeekBar.A = toolsSeekBarAnimateState2;
        toolsCustomizedUISeekBar.LIZJ(toolsSeekBarAnimateState2);
    }
}
