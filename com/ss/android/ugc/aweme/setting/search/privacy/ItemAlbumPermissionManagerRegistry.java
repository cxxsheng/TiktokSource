package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760402rH;
import X.C03BS;
import X.C0HAM;
import X.C776802tv;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemAlbumPermissionManagerRegistry extends AbstractC760402rH {
    public static volatile ItemAlbumPermissionManagerRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemAlbumPermissionManagerRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemAlbumPermissionManagerRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemAlbumPermissionManagerRegistry();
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
        if (C0HAM.LIZLLL() && C776802tv.LIZ()) {
            return true;
        }
        return false;
    }

    public ItemAlbumPermissionManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b23);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_album_permission_manager";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=item_album_permission_manager";
    }
}
