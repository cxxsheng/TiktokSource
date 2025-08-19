package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TZ;
import android.view.View;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class GuideBubbleManager {
    public final C10TZ LIZ;
    public BubblePopupWindow LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Lazy LIZLLL;

    public final View LIZ() {
        return this.LIZ.LJIIJ();
    }

    public GuideBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZJ = new ALambdaS869S0100000_38(this, 573);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 572));
    }
}
