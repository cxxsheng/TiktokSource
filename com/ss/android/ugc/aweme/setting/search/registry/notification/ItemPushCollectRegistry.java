package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;

/* loaded from: classes12.dex */
public final class ItemPushCollectRegistry extends AbstractC777402u1 {
    public static volatile ItemPushCollectRegistry LJ;
    public final String LIZIZ = "item_push_collect";
    public final String LIZJ = "收藏";
    public final String LIZLLL = "collect_push";

    public static ItemPushCollectRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushCollectRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushCollectRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZJ;
    }
}
