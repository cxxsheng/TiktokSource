package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760402rH;
import X.C03BS;
import X.C0HAM;
import X.C776802tv;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemCameraPermissionManagerRegistry extends AbstractC760402rH {
    public static volatile ItemCameraPermissionManagerRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemCameraPermissionManagerRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemCameraPermissionManagerRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemCameraPermissionManagerRegistry();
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
        if (C0HAM.LIZLLL() && C776802tv.LIZ()) {
            return true;
        }
        return false;
    }

    public ItemCameraPermissionManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b6b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_camera_permission_manager";
        this.LIZLLL = title;
    }
}
