package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760402rH;
import X.C03BS;
import X.C0HAM;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemContactPermissionManagerRegistry extends AbstractC760402rH {
    public static volatile ItemContactPermissionManagerRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemContactPermissionManagerRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemContactPermissionManagerRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemContactPermissionManagerRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760402rH, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC760402rH, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C0HAM.LIZLLL();
    }

    public ItemContactPermissionManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e7e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_contact_permission_manager";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=item_contact_permission_manager";
    }
}
