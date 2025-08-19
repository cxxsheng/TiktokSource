package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768202sX;

/* loaded from: classes12.dex */
public final class ItemPushNewVideo1Registry extends AbstractC768202sX {
    public static volatile ItemPushNewVideo1Registry LJFF;
    public final String LIZLLL = "item_push_new_video_1";
    public final String LJ = "推荐可能感兴趣的作品";

    public static ItemPushNewVideo1Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushNewVideo1Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushNewVideo1Registry();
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
