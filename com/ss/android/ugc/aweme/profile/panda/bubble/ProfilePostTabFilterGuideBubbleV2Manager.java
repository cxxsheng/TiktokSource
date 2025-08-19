package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TE;
import X.C10TZ;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePostTabFilterGuideBubbleV2Manager {
    public static boolean LJFF;
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public View LIZJ;
    public final ArrayList<C10TE> LIZLLL;
    public final Function0<Unit> LJ;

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

    public ProfilePostTabFilterGuideBubbleV2Manager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ALambdaS869S0100000_38(this, 578);
    }
}
