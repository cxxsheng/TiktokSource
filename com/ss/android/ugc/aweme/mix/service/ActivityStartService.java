package com.ss.android.ugc.aweme.mix.service;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;

/* loaded from: classes28.dex */
public final class ActivityStartService implements IMixActivityStartService {
    public static volatile ActivityStartService LIZ;

    public static ActivityStartService LIZIZ() {
        if (LIZ == null) {
            synchronized (ActivityStartService.class) {
                if (LIZ == null) {
                    LIZ = new ActivityStartService();
                }
            }
        }
        return LIZ;
    }

    public static void LIZJ(String str) {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.se.act76", "pacusp", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ActivityStartService", "parse error customparams");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    @Override // com.ss.android.ugc.aweme.mix.service.IMixActivityStartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r20, android.net.Uri r21, java.util.Map<java.lang.String, java.lang.String> r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.service.ActivityStartService.LIZ(android.content.Context, android.net.Uri, java.util.Map):void");
    }
}
