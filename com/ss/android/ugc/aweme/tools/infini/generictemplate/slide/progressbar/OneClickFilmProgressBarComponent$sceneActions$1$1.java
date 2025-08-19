package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar;

import X.C1373030lj0;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class OneClickFilmProgressBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public OneClickFilmProgressBarComponent$sceneActions$1$1(Object obj) {
        super(1, obj, OneClickFilmProgressBarComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        OneClickFilmProgressBarComponent oneClickFilmProgressBarComponent = (OneClickFilmProgressBarComponent) this.receiver;
        oneClickFilmProgressBarComponent.getClass();
        if (z) {
            ToolsSeekBarState.Action action = ToolsSeekBarState.Action.DRAG;
            Intrinsics.checkNotNullParameter(action, "action");
            oneClickFilmProgressBarComponent.setState(new ALambdaS913S0100000_29(action, 912));
            oneClickFilmProgressBarComponent.setState(new ALambdaS37S0010000_29(true, 19));
            oneClickFilmProgressBarComponent.ik().mj(C1373030lj0.LIZIZ);
            return;
        }
        ToolsSeekBarState.Action action2 = ToolsSeekBarState.Action.RELEASE;
        Intrinsics.checkNotNullParameter(action2, "action");
        oneClickFilmProgressBarComponent.setState(new ALambdaS913S0100000_29(action2, 912));
        oneClickFilmProgressBarComponent.setState(new ALambdaS37S0010000_29(false, 19));
        oneClickFilmProgressBarComponent.ik().rW(C1373030lj0.LIZIZ);
    }
}
