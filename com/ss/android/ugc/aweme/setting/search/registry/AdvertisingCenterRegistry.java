package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C784930Ujw;
import X.C784940Ujx;
import X.C784950Ujy;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class AdvertisingCenterRegistry extends C03BL {
    public static volatile AdvertisingCenterRegistry LIZLLL;
    public final String LIZJ = "advertising_center";

    public static AdvertisingCenterRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AdvertisingCenterRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AdvertisingCenterRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C784940Ujx.LIZ.getClass();
        C784930Ujw c784930UjwLIZ = C784940Ujx.LIZ();
        String strLIZ = C784950Ujy.LIZ().LIZ();
        String title = getTitle();
        if (!c784930UjwLIZ.LIZIZ() && AccountProxyService.userService().isLogin() && !TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(title)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        String strLIZIZ;
        C784940Ujx.LIZ.getClass();
        C784930Ujw c784930UjwLIZ = C784940Ujx.LIZ();
        if (c784930UjwLIZ.LIZJ()) {
            strLIZIZ = c784930UjwLIZ.LIZ();
        } else {
            strLIZIZ = C784950Ujy.LIZ().LIZIZ();
        }
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }
}
