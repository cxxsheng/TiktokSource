package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;

/* loaded from: classes12.dex */
public final class ItemPushDigRegistry extends AbstractC777402u1 {
    public static volatile ItemPushDigRegistry LJ;
    public final String LIZIZ = "item_push_dig";
    public final String LIZJ = "点赞";
    public final String LIZLLL = "digg_push";

    public static ItemPushDigRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushDigRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushDigRegistry();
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
