package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1849670y7m;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_share_panel_strengthen_create_group")
/* loaded from: classes31.dex */
public final class SharePanelSocialNetworkCreateGroup {
    public static final SharePanelSocialNetworkCreateGroup LIZ = new SharePanelSocialNetworkCreateGroup();

    @Group(isDefault = true, value = "线上默认")
    public static final C1849670y7m LIZIZ = new C1849670y7m(0, 2, 5, 30, 7);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(756));

    public static C1849670y7m LIZIZ() {
        return (C1849670y7m) LIZJ.getValue();
    }

    public static boolean LIZ() {
        if (LIZIZ().LJ() > 0 && PlatformAbility.LIZIZ.getCompliance().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }
}
