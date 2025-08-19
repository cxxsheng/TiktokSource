package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TZ;
import X.C19348710g6;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class QuickToTopGuideBubbleManager {
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public View LIZJ;
    public final Keva LIZLLL;
    public C19348710g6 LJ;
    public final Function0<Unit> LJFF;

    public QuickToTopGuideBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZLLL = Keva.getRepo("keva_repo_profile_component");
        this.LJFF = new ALambdaS869S0100000_38(this, 579);
    }
}
