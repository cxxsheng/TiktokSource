package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AddAccountRegistry extends C03BL {
    public static volatile AddAccountRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static AddAccountRegistry LJI() {
        if (LJ == null) {
            synchronized (AddAccountRegistry.class) {
                if (LJ == null) {
                    LJ = new AddAccountRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public AddAccountRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f1101b8);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "add_account";
        this.LIZLLL = title;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        AccountProxyService.loginService().LJIILIIL();
        if (AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }
}
