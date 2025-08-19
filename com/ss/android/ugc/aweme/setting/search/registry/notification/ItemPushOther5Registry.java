package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushOther5Registry extends AbstractC768302sY {
    public static volatile ItemPushOther5Registry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushOther5Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther5Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther5Registry();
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

    public ItemPushOther5Registry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117edd);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_other_5";
        this.LJ = title;
    }
}
