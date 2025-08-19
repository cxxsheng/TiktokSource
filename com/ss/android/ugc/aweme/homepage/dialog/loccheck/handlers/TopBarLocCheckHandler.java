package com.ss.android.ugc.aweme.homepage.dialog.loccheck.handlers;

import X.C03VJ;
import X.C856410Xbw;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TopBarLocCheckHandler implements IPizzaLocCheckHandler {
    public static volatile TopBarLocCheckHandler LIZ;

    public static TopBarLocCheckHandler LIZJ() {
        if (LIZ == null) {
            synchronized (TopBarLocCheckHandler.class) {
                if (LIZ == null) {
                    LIZ = new TopBarLocCheckHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "top_bar";
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        Object currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof IMainActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentActivity:");
            sb.append(currentActivity);
            sb.append(" not Main. id:top_bar originLoc:");
            sb.append(originLoc);
            C856410Xbw.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bottomTabId:");
            sb2.append(strCurrentShowTab);
            sb2.append(" not Main. id:top_bar originLoc:");
            sb2.append(originLoc);
            C856410Xbw.LIZJ(StringBuilderCache.release(sb2));
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab2 = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab2 = "";
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, C03VJ.LIZIZ(originLoc, "top_bar_"))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("currentTopTabId:");
            sb3.append(strCurrentShowTab2);
            sb3.append(" not match.");
            C856410Xbw.LIZJ(StringBuilderCache.release(sb3));
            return false;
        }
        if (C03VJ.LIZ((IMainActivity) currentActivity)) {
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not in feed. originLoc:");
        sb4.append(originLoc);
        C856410Xbw.LIZJ(StringBuilderCache.release(sb4));
        return false;
    }
}
