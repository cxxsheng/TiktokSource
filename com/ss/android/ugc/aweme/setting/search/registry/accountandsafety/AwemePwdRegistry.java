package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class AwemePwdRegistry extends AbstractC776102to {
    public static volatile AwemePwdRegistry LIZLLL;
    public final String LIZJ = "aweme_pwd";

    public static AwemePwdRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AwemePwdRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AwemePwdRegistry();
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
        return C808840VhP.LIZ("aweme_pwd");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if ((!AccountProxyService.userService().isLarkEnterpriseEmployee()) && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
