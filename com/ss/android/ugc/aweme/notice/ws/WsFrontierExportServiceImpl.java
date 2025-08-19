package com.ss.android.ugc.aweme.notice.ws;

import X.AnonymousClass1587;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notice.api.ws.WsFrontierExportService;

/* loaded from: classes37.dex */
public final class WsFrontierExportServiceImpl implements WsFrontierExportService {
    public static volatile WsFrontierExportServiceImpl LIZ;

    public static WsFrontierExportServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (WsFrontierExportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WsFrontierExportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ws.WsFrontierExportService
    public final AnonymousClass1587 LIZ() {
        return new AnonymousClass1587();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ws.WsFrontierExportService
    public final boolean LIZIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("network_toast_off_on_video_call", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.sp.net42", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
