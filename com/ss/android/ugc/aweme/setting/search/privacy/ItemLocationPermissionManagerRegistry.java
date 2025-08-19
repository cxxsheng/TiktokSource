package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760402rH;
import X.C03BS;
import X.C0HAM;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemLocationPermissionManagerRegistry extends AbstractC760402rH {
    public static volatile ItemLocationPermissionManagerRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemLocationPermissionManagerRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemLocationPermissionManagerRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemLocationPermissionManagerRegistry();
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

    @Override // X.AbstractC760402rH, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C0HAM.LIZLLL();
    }

    public ItemLocationPermissionManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e80);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_location_permission_manager";
        this.LIZLLL = title;
    }
}
