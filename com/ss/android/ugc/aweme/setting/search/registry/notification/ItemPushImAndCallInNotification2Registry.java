package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768502sa;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotification2Registry extends AbstractC768502sa {
    public static volatile ItemPushImAndCallInNotification2Registry LJFF;
    public final String LIZLLL = "item_push_im_and_call_in_notification_2";
    public final String LJ = "私信通知显示消息详情";

    public static ItemPushImAndCallInNotification2Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImAndCallInNotification2Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImAndCallInNotification2Registry();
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
