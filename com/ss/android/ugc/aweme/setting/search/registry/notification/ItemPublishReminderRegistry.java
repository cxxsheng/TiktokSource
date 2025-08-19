package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777502u2;
import X.C03BS;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPublishReminderRegistry extends AbstractC777502u2 {
    public static volatile ItemPublishReminderRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemPublishReminderRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPublishReminderRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPublishReminderRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_shoot_push_switch", true);
    }

    public ItemPublishReminderRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d8c);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_publish_reminder";
        this.LIZJ = "shoot_push";
        this.LIZLLL = title;
    }
}
