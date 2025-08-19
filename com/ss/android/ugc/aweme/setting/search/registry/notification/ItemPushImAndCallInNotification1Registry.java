package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768502sa;
import X.C776902tw;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotification1Registry extends AbstractC768502sa {
    public static volatile ItemPushImAndCallInNotification1Registry LJ;
    public final String LIZLLL = "item_push_im_and_call_in_notification_1";

    public static ItemPushImAndCallInNotification1Registry LJI() {
        if (LJ == null) {
            synchronized (ItemPushImAndCallInNotification1Registry.class) {
                if (LJ == null) {
                    LJ = new ItemPushImAndCallInNotification1Registry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        if (C776902tw.LIZ) {
            return "私信消息通知";
        }
        return "私信消息";
    }
}
