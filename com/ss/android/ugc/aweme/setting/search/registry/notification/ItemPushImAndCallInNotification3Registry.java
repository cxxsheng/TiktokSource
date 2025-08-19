package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768502sa;
import X.C776902tw;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushOrVibrateExperiment;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallInNotification3Registry extends AbstractC768502sa {
    public static volatile ItemPushImAndCallInNotification3Registry LJFF;
    public final String LIZLLL = "item_push_im_and_call_in_notification_3";
    public final String LJ = "私信消息震动提示";

    public static ItemPushImAndCallInNotification3Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushImAndCallInNotification3Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushImAndCallInNotification3Registry();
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
        if (C776902tw.LIZ && ((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }
}
