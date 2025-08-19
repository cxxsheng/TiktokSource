package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768202sX;

/* loaded from: classes12.dex */
public final class ItemPushNewVideo3Registry extends AbstractC768202sX {
    public static volatile ItemPushNewVideo3Registry LJFF;
    public final String LIZLLL = "item_push_new_video_3";
    public final String LJ = "朋友更新作品";

    public static ItemPushNewVideo3Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushNewVideo3Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushNewVideo3Registry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }
}
