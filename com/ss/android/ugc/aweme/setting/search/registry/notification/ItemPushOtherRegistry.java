package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777502u2;
import X.C768902se;

/* loaded from: classes12.dex */
public final class ItemPushOtherRegistry extends AbstractC777502u2 {
    public static volatile ItemPushOtherRegistry LJFF;
    public final String LIZIZ = "item_push_other";
    public final String LIZJ = "other_push";
    public final String LIZLLL = "其他类型";
    public final String LJ = "aweme://push_setting_manager";

    public static ItemPushOtherRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushOtherRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushOtherRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !C768902se.LIZ();
    }
}
