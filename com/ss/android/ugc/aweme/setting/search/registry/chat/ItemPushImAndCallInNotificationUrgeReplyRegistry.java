package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC761302rQ;
import X.C776902tw;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImSettingMessageAndCallOpt;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotificationUrgeReplyRegistry extends AbstractC761302rQ {
    public static volatile ItemPushImAndCallInNotificationUrgeReplyRegistry LJFF;
    public final String LIZLLL = "ITEM_PUSH_IM_AND_CALL_IN_CHAT_URGE_REPLY";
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

    @Override // X.AbstractC761302rQ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!((Boolean) ImSettingMessageAndCallOpt.LIZ.getValue()).booleanValue() || !C776902tw.LIZ) {
            return false;
        }
        int iLJJIJL = NotificationManager.LIZ().LJJIJL();
        if (iLJJIJL != 0 && iLJJIJL != 1) {
            return false;
        }
        return true;
    }
}
