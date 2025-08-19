package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777302u0;
import X.C768902se;

/* loaded from: classes12.dex */
public final class ItemPushNewVideoRegistry extends AbstractC777302u0 {
    public static volatile ItemPushNewVideoRegistry LJFF;
    public final String LIZIZ = "item_push_new_video";
    public final String LIZJ = "follow_new_video_push";
    public final String LIZLLL = "作品更新";
    public final String LJ = "aweme://push_setting_manager";

    public static ItemPushNewVideoRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushNewVideoRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushNewVideoRegistry();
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
