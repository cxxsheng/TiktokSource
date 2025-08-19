package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushOther6Registry extends AbstractC768302sY {
    public static volatile ItemPushOther6Registry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushOther6Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther6Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther6Registry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemPushOther6Registry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117edb);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_other_6";
        this.LJ = title;
    }
}
