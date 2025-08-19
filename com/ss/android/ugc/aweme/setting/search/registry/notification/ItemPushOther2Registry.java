package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768302sY;

/* loaded from: classes12.dex */
public final class ItemPushOther2Registry extends AbstractC768302sY {
    public static volatile ItemPushOther2Registry LJFF;
    public final String LIZLLL = "item_push_other_2";
    public final String LJ = "电商客服消息";

    public static ItemPushOther2Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOther2Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOther2Registry();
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
