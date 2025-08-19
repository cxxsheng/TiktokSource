package com.ss.android.ugc.aweme.homepage.dialog.loccheck.handlers;

import X.C03VJ;
import X.C19512111Fk;
import X.C856410Xbw;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewProfileTabCheckFix;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BottomBarLocCheckHandler implements IPizzaLocCheckHandler {
    public static volatile BottomBarLocCheckHandler LIZ;

    public static BottomBarLocCheckHandler LIZJ() {
        if (LIZ == null) {
            synchronized (BottomBarLocCheckHandler.class) {
                if (LIZ == null) {
                    LIZ = new BottomBarLocCheckHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "bottom_bar";
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof IMainActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentActivity:");
            sb.append(currentActivity);
            sb.append(" not Main. id:bottom_bar");
            C856410Xbw.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        String strLIZIZ = C03VJ.LIZIZ(originLoc, "bottom_bar_");
        Lazy lazy = PopViewProfileTabCheckFix.LIZ;
        if ((((Boolean) PopViewProfileTabCheckFix.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(strLIZIZ, "homepage_profile") && C19512111Fk.LIZIZ.isProfileTabShowing()) || Intrinsics.areEqual(strCurrentShowTab, strLIZIZ)) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bottomTabId:");
        sb2.append(strCurrentShowTab);
        sb2.append(" not match target:");
        sb2.append(strLIZIZ);
        sb2.append(". id:bottom_bar");
        C856410Xbw.LIZJ(StringBuilderCache.release(sb2));
        return false;
    }
}
