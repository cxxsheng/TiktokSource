package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C098S;
import X.C10TZ;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MentionTabRawGuideBubbleManager {
    public static boolean LIZLLL;
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public final Function0<Unit> LIZJ;

    public final void LIZ() {
        Boolean boolValueOf;
        DuxPopover duxPopover;
        DuxPopover duxPopover2 = this.LIZIZ;
        if (duxPopover2 != null) {
            boolValueOf = Boolean.valueOf(duxPopover2.isShowing());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (duxPopover = this.LIZIZ) != null) {
            duxPopover.LJFF();
        }
        this.LIZIZ = null;
    }

    public MentionTabRawGuideBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZJ = new ALambdaS869S0100000_38(this, 576);
    }
}
