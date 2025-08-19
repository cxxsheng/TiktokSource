package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes12.dex */
public final class TermsOfUseRegistry extends C03BL {
    public static volatile TermsOfUseRegistry LIZLLL;
    public final String LIZJ = "terms_of_use";

    public static TermsOfUseRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (TermsOfUseRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new TermsOfUseRegistry();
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
        if (AccountProxyService.userService().isBusinessAccount()) {
            return C03BS.LIZ(R.string.__res_0x7f117c5c);
        }
        return C03BS.LIZ(R.string.__res_0x7f11715e);
    }
}
