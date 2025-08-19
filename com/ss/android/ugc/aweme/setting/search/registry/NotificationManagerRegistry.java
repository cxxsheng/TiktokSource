package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NotificationManagerRegistry extends C03BO {
    public static volatile NotificationManagerRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static NotificationManagerRegistry LJI() {
        if (LJFF == null) {
            synchronized (NotificationManagerRegistry.class) {
                if (LJFF == null) {
                    LJFF = new NotificationManagerRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public NotificationManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d8e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "notification_manager";
        this.LIZLLL = title;
        this.LJ = "aweme://push_setting_manager";
    }
}
