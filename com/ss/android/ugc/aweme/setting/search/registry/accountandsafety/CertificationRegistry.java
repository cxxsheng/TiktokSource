package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class CertificationRegistry extends AbstractC776102to {
    public static volatile CertificationRegistry LIZLLL;
    public final String LIZJ = "certification";

    public static CertificationRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (CertificationRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CertificationRegistry();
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
        return C808840VhP.LIZ("certification");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!AccountProxyService.userService().isLarkEnterpriseEmployee() && !AppContextManager.INSTANCE.isDouyinOS() && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
