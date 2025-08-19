package com.ss.android.ugc.aweme.im.hometab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class NotificationHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile NotificationHomeTabConfigExtension LIZ;

    public static NotificationHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (NotificationHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new NotificationHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<NotificationHomeTab> LIZ() {
        return NotificationHomeTab.class;
    }
}
