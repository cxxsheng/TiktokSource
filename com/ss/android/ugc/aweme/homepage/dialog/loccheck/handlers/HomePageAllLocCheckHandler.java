package com.ss.android.ugc.aweme.homepage.dialog.loccheck.handlers;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomePageAllLocCheckHandler implements IPizzaLocCheckHandler {
    public static volatile HomePageAllLocCheckHandler LIZ;

    public static HomePageAllLocCheckHandler LIZJ() {
        if (LIZ == null) {
            synchronized (HomePageAllLocCheckHandler.class) {
                if (LIZ == null) {
                    LIZ = new HomePageAllLocCheckHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "homepage_all";
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        if (!(AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity)) {
            return false;
        }
        return true;
    }
}
