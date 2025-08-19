package com.bytedance.ies.xelement;

import X.C839830WqI;
import android.content.Context;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.ProgressBar;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.ALambdaS1006S0100000_20;

/* loaded from: classes14.dex */
public final class LynxSeekerManager extends LynxUI<C839830WqI> {
    @LynxProp(name = "currentDuration")
    public final void setProgress(int i) {
        ((ProgressBar) this.mView).setProgress(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        C839830WqI c839830WqI = new C839830WqI(context);
        c839830WqI.setStateReporter(new ALambdaS1006S0100000_20(this, 0));
        return c839830WqI;
    }

    @LynxProp(name = "duration")
    public final void setDuration(int i) {
        this.mView.setEnabled(true);
        ((AbsSeekBar) this.mView).setMax(i);
    }
}
