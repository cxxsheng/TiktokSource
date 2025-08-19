package com.ss.android.ugc.aweme.zhima;

import java.util.HashMap;

/* loaded from: classes12.dex */
public final class BulletBusinessService {
    public final IBulletBusiness LIZ;
    public final HashMap<Class, Business> LIZIZ = new HashMap<>();

    /* loaded from: classes26.dex */
    public static class Business {
        public final IBulletBusiness LIZ;

        public Business(IBulletBusiness iBulletBusiness) {
            this.LIZ = iBulletBusiness;
        }
    }

    public BulletBusinessService(IBulletBusiness iBulletBusiness) {
        this.LIZ = iBulletBusiness;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LIZ(java.lang.Class<T> r8) {
        /*
            r7 = this;
            java.util.HashMap<java.lang.Class, com.ss.android.ugc.aweme.zhima.BulletBusinessService$Business> r0 = r7.LIZIZ
            boolean r0 = r0.containsKey(r8)
            if (r0 == 0) goto Lf
            java.util.HashMap<java.lang.Class, com.ss.android.ugc.aweme.zhima.BulletBusinessService$Business> r0 = r7.LIZIZ
            java.lang.Object r0 = r0.get(r8)
            return r0
        Lf:
            r6 = 0
            java.lang.Class<com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi> r1 = com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi.class
            r0 = 0
            java.lang.Object r1 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r1, r0)     // Catch: java.lang.Exception -> L31
            if (r1 == 0) goto L22
            com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi r1 = (com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi) r1     // Catch: java.lang.Exception -> L31
        L1b:
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r0 = r7.LIZ     // Catch: java.lang.Exception -> L31
            com.ss.android.ugc.aweme.zhima.BulletBusinessService$Business r5 = r1.LIZ(r8, r0)     // Catch: java.lang.Exception -> L31
            goto L27
        L22:
            com.ss.android.ugc.aweme.bullet.business.BulletBusinessServiceApiImpl r1 = com.ss.android.ugc.aweme.bullet.business.BulletBusinessServiceApiImpl.LIZIZ()     // Catch: java.lang.Exception -> L31
            goto L1b
        L27:
            if (r5 == 0) goto L41
            java.util.HashMap<java.lang.Class, com.ss.android.ugc.aweme.zhima.BulletBusinessService$Business> r0 = r7.LIZIZ     // Catch: java.lang.Exception -> L2f
            r0.put(r8, r5)     // Catch: java.lang.Exception -> L2f
            goto L41
        L2f:
            r4 = move-exception
            goto L33
        L31:
            r4 = move-exception
            r5 = r6
        L33:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.zhi.bul45"
            java.lang.String r0 = "g"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L41:
            if (r5 == 0) goto L44
            return r5
        L44:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.zhima.BulletBusinessService.LIZ(java.lang.Class):java.lang.Object");
    }
}
