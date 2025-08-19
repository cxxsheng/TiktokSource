package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768402sZ;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingPushNotificationsReceiveWhoRegistry extends AbstractC768402sZ {
    public static volatile SettingPushNotificationsReceiveWhoRegistry LJFF;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SettingPushNotificationsReceiveWhoRegistry LJI() {
        if (LJFF == null) {
            synchronized (SettingPushNotificationsReceiveWhoRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SettingPushNotificationsReceiveWhoRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZJ;
    }

    public SettingPushNotificationsReceiveWhoRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117edf);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "setting_push_notifications_receive_who";
        this.LIZJ = title;
        this.LIZLLL = "";
        this.LJ = "";
    }
}
