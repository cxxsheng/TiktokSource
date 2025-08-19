package com.ss.android.ugc.aweme.notification;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.notification.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.notification.service.IPushSettingsService;

/* loaded from: classes2.dex */
public final class PushSettingsImpl implements IPushSettingsService {
    public static volatile PushSettingsImpl LIZ;

    public static PushSettingsImpl LIZ() {
        if (LIZ == null) {
            synchronized (PushSettingsImpl.class) {
                if (LIZ == null) {
                    LIZ = new PushSettingsImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notification.service.IPushSettingsService
    public final BaseResponse setPushSettingItem(String str, int i) {
        return PushSettingsApiManager.LIZ(str, i);
    }
}
