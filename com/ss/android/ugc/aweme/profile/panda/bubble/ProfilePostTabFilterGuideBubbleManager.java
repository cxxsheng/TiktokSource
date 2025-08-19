package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TZ;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePostTabFilterGuideBubbleManager {
    public static boolean LJ;
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public View LIZJ;
    public final Function0<Unit> LIZLLL;

    public final void LIZ() {
        DuxPopover duxPopover = this.LIZIZ;
        if (duxPopover != null && duxPopover.isShowing()) {
            DuxPopover duxPopover2 = this.LIZIZ;
            if (duxPopover2 != null) {
                duxPopover2.LJFF();
            }
            this.LIZIZ = null;
        }
    }

    public ProfilePostTabFilterGuideBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZLLL = new ALambdaS869S0100000_38(this, 577);
    }
}
