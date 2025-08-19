package com.ss.android.ugc.aweme.sidebar.component.wallet;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarWalletViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(625));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(626));

    public final String getEnterFrom() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_profile")) {
            return "navigation_panel";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
            return "homepage_notification";
        }
        return "homepage_navigation_panel";
    }
}
