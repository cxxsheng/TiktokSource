package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC20541015Jd;

/* loaded from: classes38.dex */
public final class ItemPushIMGroupRegistry extends AbstractC20541015Jd {
    public static volatile ItemPushIMGroupRegistry LJFF;
    public final String LIZJ = "item_push_group";
    public final String LIZLLL = "im_group_push";
    public final String LJ = "群聊";

    public static ItemPushIMGroupRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushIMGroupRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushIMGroupRegistry();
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
