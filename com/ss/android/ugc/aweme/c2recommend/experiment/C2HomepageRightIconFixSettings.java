package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

@ABKey("c2_homepage_right_icon_fix_settings")
/* loaded from: classes4.dex */
public final class C2HomepageRightIconFixSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(389));

    public static boolean LIZ() {
        String strCurrentShowTab;
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            return Intrinsics.areEqual(strCurrentShowTab, "homepage_home");
        }
        return true;
    }
}
