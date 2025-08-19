package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC761202rP;
import X.C03BS;
import X.C16KL;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;

/* loaded from: classes12.dex */
public final class ItemExifPermissionRegistry extends AbstractC761202rP {
    public static volatile ItemExifPermissionRegistry LIZLLL;
    public final String LIZJ = "item_exif_permission";

    public static ItemExifPermissionRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (ItemExifPermissionRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ItemExifPermissionRegistry();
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
        String strLJIIIIZZ;
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ == null || (strLJIIIIZZ = poiSettingLIZ.LJIIIIZZ()) == null) {
            return C03BS.LIZ(R.string.__res_0x7f112c63);
        }
        return strLJIIIIZZ;
    }
}
