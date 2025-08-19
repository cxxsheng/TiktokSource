package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;

/* loaded from: classes12.dex */
public final class ItemPushMentionRegistry extends AbstractC777402u1 {
    public static volatile ItemPushMentionRegistry LJ;
    public final String LIZIZ = "item_push_mention";
    public final String LIZJ = "mention_push";
    public final String LIZLLL = "提及";

    public static ItemPushMentionRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushMentionRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushMentionRegistry();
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
