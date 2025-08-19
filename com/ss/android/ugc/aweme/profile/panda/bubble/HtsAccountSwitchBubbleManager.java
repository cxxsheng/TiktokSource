package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TZ;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class HtsAccountSwitchBubbleManager {
    public final C10TZ LIZ;
    public final Lazy LIZIZ;
    public DuxPopover LIZJ;
    public View LIZLLL;
    public final Function0<Unit> LJ;

    public HtsAccountSwitchBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(566));
        this.LJ = new ALambdaS869S0100000_38(this, 574);
    }
}
