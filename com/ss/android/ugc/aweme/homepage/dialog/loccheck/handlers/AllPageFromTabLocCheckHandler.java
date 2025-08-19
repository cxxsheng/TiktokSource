package com.ss.android.ugc.aweme.homepage.dialog.loccheck.handlers;

import X.C03VJ;
import X.C1BTA;
import X.C856410Xbw;
import android.content.ComponentCallbacks2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AllPageFromTabLocCheckHandler implements IPizzaLocCheckHandler {
    public static volatile AllPageFromTabLocCheckHandler LIZ;

    public static AllPageFromTabLocCheckHandler LIZJ() {
        if (LIZ == null) {
            synchronized (AllPageFromTabLocCheckHandler.class) {
                if (LIZ == null) {
                    LIZ = new AllPageFromTabLocCheckHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "all_page_from_tab";
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        String strCurrentShowTab;
        IMainActivity iMainActivity;
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        String strLIZIZ = C03VJ.LIZIZ(originLoc, "all_page_from_");
        if (strLIZIZ == null) {
            return false;
        }
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(strLIZIZ);
        String strCurrentShowTab2 = null;
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
            }
            if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bottomTabId:");
                sb.append(strCurrentShowTab2);
                sb.append(" not Main. id:all_page_from_tab originLoc:");
                sb.append(originLoc);
                C856410Xbw.LIZJ(StringBuilderCache.release(sb));
                return false;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
                strCurrentShowTab = "";
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, strLIZIZ)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentTopTabId:");
                sb2.append(strCurrentShowTab);
                sb2.append(" not match, id:all_page_from_tab");
                C856410Xbw.LIZJ(StringBuilderCache.release(sb2));
                return false;
            }
            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof IMainActivity) || (iMainActivity = (IMainActivity) currentActivity) == null || C03VJ.LIZ(iMainActivity)) {
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not in feed. originLoc:");
            sb3.append(originLoc);
            sb3.append(", id:all_page_from_tab");
            C856410Xbw.LIZJ(StringBuilderCache.release(sb3));
            return false;
        }
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null) {
                strCurrentShowTab2 = bottomTabAbility2.currentShowTab();
            }
            if (Intrinsics.areEqual(strLIZIZ, strCurrentShowTab2)) {
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkLoc = false, currentTabId:");
            sb4.append(strCurrentShowTab2);
            sb4.append(" not match targetTabId:");
            sb4.append(strLIZIZ);
            sb4.append(",id:all_page_from_tab");
            C856410Xbw.LIZJ(StringBuilderCache.release(sb4));
            return false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("checkLoc = false, getTabContainerType(");
        sb5.append(strLIZIZ);
        sb5.append(") failed, id:all_page_from_tab");
        C856410Xbw.LIZJ(StringBuilderCache.release(sb5));
        return false;
    }
}
