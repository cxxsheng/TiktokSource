package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC20541015Jd;

/* loaded from: classes38.dex */
public final class ItemPushImWaiterRegistry extends AbstractC20541015Jd {
    public static volatile ItemPushImWaiterRegistry LJFF;
    public final String LIZJ = "item_push_waiter";
    public final String LIZLLL = "im_kefu_push";
    public final String LJ = "客服消息";

    public static ItemPushImWaiterRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImWaiterRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImWaiterRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }
}
