package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;

/* loaded from: classes12.dex */
public final class ItemPushFollowRegistry extends AbstractC777402u1 {
    public static volatile ItemPushFollowRegistry LJ;
    public final String LIZIZ = "item_push_follow";
    public final String LIZJ = "follow_push";
    public final String LIZLLL = "关注";

    public static ItemPushFollowRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushFollowRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushFollowRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }
}
