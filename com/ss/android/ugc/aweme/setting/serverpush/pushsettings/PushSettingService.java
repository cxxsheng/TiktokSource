package com.ss.android.ugc.aweme.setting.serverpush.pushsettings;

import X.C0W6O;
import com.ss.android.ugc.aweme.setting.services.IPushSettingService;

/* loaded from: classes13.dex */
public final class PushSettingService implements IPushSettingService {
    public static volatile PushSettingService LIZ;

    public static PushSettingService LIZ() {
        if (LIZ == null) {
            synchronized (PushSettingService.class) {
                if (LIZ == null) {
                    LIZ = new PushSettingService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingService
    public final boolean isLivePushOpen() {
        C0W6O c0w6o = C0W6O.a;
        return C0W6O.b;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingService
    public final void updateLivePushOpen() {
        C0W6O c0w6o = C0W6O.a;
        if (!C0W6O.b) {
            C0W6O.c.sendRequest("live_push", 1);
        }
    }
}
