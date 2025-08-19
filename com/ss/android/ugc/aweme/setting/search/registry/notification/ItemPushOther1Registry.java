package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;

/* loaded from: classes12.dex */
public final class ItemPushOther1Registry extends AbstractC768302sY {
    public static volatile ItemPushOther1Registry LJFF;
    public final String LIZLLL = "item_push_other_1";
    public final String LJ = "交易与物流通知";

    public static ItemPushOther1Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther1Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther1Registry();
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
}
