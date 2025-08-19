package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;

/* loaded from: classes12.dex */
public final class ItemPushOther4Registry extends AbstractC768302sY {
    public static volatile ItemPushOther4Registry LJFF;
    public final String LIZLLL = "item_push_other_4";
    public final String LJ = "活动信息";

    public static ItemPushOther4Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther4Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther4Registry();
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
