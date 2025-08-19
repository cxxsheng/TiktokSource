package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC20541015Jd;

/* loaded from: classes38.dex */
public final class ItemPushImPrivateRegistry extends AbstractC20541015Jd {
    public static volatile ItemPushImPrivateRegistry LJFF;
    public final String LIZJ = "item_push_private";
    public final String LIZLLL = "im_private_push";
    public final String LJ = "私聊";

    public static ItemPushImPrivateRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImPrivateRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImPrivateRegistry();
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
