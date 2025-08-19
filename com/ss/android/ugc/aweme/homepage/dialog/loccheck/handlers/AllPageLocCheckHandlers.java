package com.ss.android.ugc.aweme.homepage.dialog.loccheck.handlers;

import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AllPageLocCheckHandlers implements IPizzaLocCheckHandler {
    public static volatile AllPageLocCheckHandlers LIZ;

    public static AllPageLocCheckHandlers LIZJ() {
        if (LIZ == null) {
            synchronized (AllPageLocCheckHandlers.class) {
                if (LIZ == null) {
                    LIZ = new AllPageLocCheckHandlers();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "all";
    }
}
