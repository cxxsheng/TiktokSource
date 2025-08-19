package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC20541015Jd;

/* loaded from: classes38.dex */
public final class ItemPushImVoipRegistry extends AbstractC20541015Jd {
    public static volatile ItemPushImVoipRegistry LJFF;
    public final String LIZJ = "item_push_voip";
    public final String LIZLLL = "im_voip_push";
    public final String LJ = "通话";

    public static ItemPushImVoipRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImVoipRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImVoipRegistry();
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
