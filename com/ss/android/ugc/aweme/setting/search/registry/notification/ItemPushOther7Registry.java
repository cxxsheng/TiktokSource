package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;
import X.C03BS;
import X.C768102sW;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.HotspotSettingsPositionAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushOther7Registry extends AbstractC768302sY {
    public static volatile ItemPushOther7Registry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushOther7Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther7Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther7Registry();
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

    public ItemPushOther7Registry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cd5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_other_7";
        this.LJ = title;
    }

    @Override // X.AbstractC768302sY, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        if (((Boolean) HotspotSettingsPositionAB.LIZ.getValue()).booleanValue() && C768102sW.LIZIZ()) {
            return true;
        }
        return false;
    }
}
