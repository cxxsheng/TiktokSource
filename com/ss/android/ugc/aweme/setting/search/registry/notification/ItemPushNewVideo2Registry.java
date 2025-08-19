package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768202sX;

/* loaded from: classes12.dex */
public final class ItemPushNewVideo2Registry extends AbstractC768202sX {
    public static volatile ItemPushNewVideo2Registry LJFF;
    public final String LIZLLL = "item_push_new_video_2";
    public final String LJ = "关注的人更新作品";

    public static ItemPushNewVideo2Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushNewVideo2Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushNewVideo2Registry();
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
