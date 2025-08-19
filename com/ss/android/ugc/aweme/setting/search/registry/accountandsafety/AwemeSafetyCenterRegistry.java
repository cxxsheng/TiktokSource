package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import X.C808940VhZ;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class AwemeSafetyCenterRegistry extends AbstractC776102to {
    public static volatile AwemeSafetyCenterRegistry LIZLLL;
    public final String LIZJ = "aweme_safety_center";

    public static AwemeSafetyCenterRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AwemeSafetyCenterRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AwemeSafetyCenterRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C808840VhP.LIZ("aweme_safety_center");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C808940VhZ.LIZ()) {
            return !AccountProxyService.userService().isLarkEnterpriseEmployee();
        }
        if (C808840VhP.LIZIZ("aweme_safety_center") == SateAccountItemVisibleType.VISIBLE_BY_SETTING) {
            return true;
        }
        return false;
    }
}
