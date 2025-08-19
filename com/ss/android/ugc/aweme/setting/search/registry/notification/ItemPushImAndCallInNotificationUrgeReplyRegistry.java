package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768502sa;
import X.C776902tw;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImSettingMessageAndCallOpt;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotificationUrgeReplyRegistry extends AbstractC768502sa {
    public static volatile ItemPushImAndCallInNotificationUrgeReplyRegistry LJFF;
    public final String LIZLLL = "item_push_im_and_call_in_notification_urge_reply";
    public final String LJ = "催回复通知";

    public static ItemPushImAndCallInNotificationUrgeReplyRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImAndCallInNotificationUrgeReplyRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImAndCallInNotificationUrgeReplyRegistry();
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

    @Override // X.AbstractC768502sa, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!((Boolean) ImSettingMessageAndCallOpt.LIZ.getValue()).booleanValue() || !C776902tw.LIZ) {
            return false;
        }
        int iLJJIJL = NotificationManager.LIZ().LJJIJL();
        if ((iLJJIJL != 0 && iLJJIJL != 1) || !super.LIZIZ()) {
            return false;
        }
        return true;
    }
}
