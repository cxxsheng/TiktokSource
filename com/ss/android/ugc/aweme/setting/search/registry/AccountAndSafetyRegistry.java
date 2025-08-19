package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BN;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AccountAndSafetyRegistry extends C03BN {
    public static volatile AccountAndSafetyRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static AccountAndSafetyRegistry LJI() {
        if (LJFF == null) {
            synchronized (AccountAndSafetyRegistry.class) {
                if (LJFF == null) {
                    LJFF = new AccountAndSafetyRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public AccountAndSafetyRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b1b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "account_and_safety";
        this.LIZLLL = title;
        this.LJ = "//setting/account_safety";
    }
}
