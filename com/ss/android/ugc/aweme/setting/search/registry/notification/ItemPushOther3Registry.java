package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;

/* loaded from: classes12.dex */
public final class ItemPushOther3Registry extends AbstractC768302sY {
    public static volatile ItemPushOther3Registry LJFF;
    public final String LIZLLL = "item_push_other_3";
    public final String LJ = "团购客服消息";

    public static ItemPushOther3Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther3Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther3Registry();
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
