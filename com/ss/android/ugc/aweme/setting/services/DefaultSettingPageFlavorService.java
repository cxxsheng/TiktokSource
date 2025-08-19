package com.ss.android.ugc.aweme.setting.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class DefaultSettingPageFlavorService implements ISettingPageFlavorService {
    public static volatile DefaultSettingPageFlavorService LIZ;

    public static DefaultSettingPageFlavorService LJIIJJI() {
        if (LIZ == null) {
            synchronized (DefaultSettingPageFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultSettingPageFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final int LIZ() {
        return R.layout.__res_0x7f0d3281;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LIZIZ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LIZLLL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LJ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LJI() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LJII() {
        return "应用权限";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final String LJIIIZ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingPageFlavorService
    public final boolean isCurrentAppCallOnAdapted() {
        return false;
    }

    public static ISettingPageFlavorService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingPageFlavorService.class, false);
        if (serviceFromMap != null) {
            return (ISettingPageFlavorService) serviceFromMap;
        }
        return LJIIJJI();
    }
}
