package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768502sa;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotification4Registry extends AbstractC768502sa {
    public static volatile ItemPushImAndCallInNotification4Registry LJFF;
    public final String LIZLLL = "item_push_im_and_call_in_notification_4";
    public final String LJ = "通话通知";

    public static ItemPushImAndCallInNotification4Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImAndCallInNotification4Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImAndCallInNotification4Registry();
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
