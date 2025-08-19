package com.ss.android.ugc.aweme.im.widget;

import X.C1722340uoP;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContentViewContainer {
    public static final /* synthetic */ int LJFF = 0;
    public final View LIZ;
    public ACListenerS16S0200000_2 LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 598));
    public boolean LIZLLL;
    public View.OnTouchListener LJ;

    public final void LIZIZ(int i) {
        this.LIZ.setBackgroundResource(i);
    }

    public final void LIZJ(boolean z) {
        this.LIZ.setEnabled(z);
    }

    public final void LIZ(C1722340uoP drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ.setBackground(drawable);
    }

    public ContentViewContainer(View view) {
        this.LIZ = view;
    }

    public final void LIZLLL(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            CrashlyticsWrapper.log(5, "ContentViewContainer", "ContentViewContainer setOnClick null? why?");
        }
        this.LIZIZ = new ACListenerS16S0200000_2(this, onClickListener, 725);
    }
}
