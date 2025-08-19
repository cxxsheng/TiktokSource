package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759402r7;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemSyncContactRightNowRegistry extends AbstractC759402r7 {
    public static volatile ItemSyncContactRightNowRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemSyncContactRightNowRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemSyncContactRightNowRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemSyncContactRightNowRegistry();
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

    public ItemSyncContactRightNowRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117de5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_sync_contact_right_now";
        this.LIZLLL = title;
    }
}
