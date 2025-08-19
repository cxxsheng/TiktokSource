package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import com.bytedance.timon.clipboard.suite.ITMClipboardSuiteInitService;

/* loaded from: classes21.dex */
public final class TMClipboardSuiteConfigImpl implements ITMClipboardSuiteInitService {
    public static volatile TMClipboardSuiteConfigImpl LIZIZ;
    public volatile boolean LIZ;

    public static TMClipboardSuiteConfigImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TMClipboardSuiteConfigImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TMClipboardSuiteConfigImpl();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0 A[DONT_GENERATE] */
    @Override // com.bytedance.timon.clipboard.suite.ITMClipboardSuiteInitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r4 = this;
            android.app.Application r3 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            monitor-enter(r4)
            boolean r0 = r4.LIZ     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lb
            goto Lb2
        Lb:
            r2 = 1
            r4.LIZ = r2     // Catch: java.lang.Throwable -> Lb6
            boolean r0 = com.bytedance.timonkit.Timon.LIZ     // Catch: java.lang.Throwable -> Lb6
            r0 = 170(0xaa, float:2.38E-43)
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r1 = kotlin.jvm.internal.AFLambdaS297S0000000_1.get$arr$(r0)     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r1 = (kotlin.jvm.internal.AFLambdaS297S0000000_1) r1     // Catch: java.lang.Throwable -> Lb6
            boolean r0 = com.bytedance.timonbase.TMEnv.LIZIZ     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L8a
            java.lang.String r1 = "Timon"
            java.lang.String r0 = "registerBasicModeReferee too late, timon has initialed"
            X.C1243720iMR.LIZJ(r1, r0)     // Catch: java.lang.Throwable -> Lb6
        L23:
            r0 = 507(0x1fb, float:7.1E-43)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r1 = kotlin.jvm.internal.AFLambdaS325S0000000_27.get$arr$(r0)     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r1 = (kotlin.jvm.internal.AFLambdaS325S0000000_27) r1     // Catch: java.lang.Throwable -> Lb6
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIL     // Catch: java.lang.Throwable -> Lb6
            r0.getClass()     // Catch: java.lang.Throwable -> Lb6
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZJ = r1     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.internal.ALambdaS858S0100000_27 r1 = new kotlin.jvm.internal.ALambdaS858S0100000_27     // Catch: java.lang.Throwable -> Lb6
            r0 = 137(0x89, float:1.92E-43)
            r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> Lb6
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$4 r1 = new com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$4     // Catch: java.lang.Throwable -> Lb6
            r1.<init>()     // Catch: java.lang.Throwable -> Lb6
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$4 r1 = (com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$4) r1     // Catch: java.lang.Throwable -> Lb6
            boolean r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ()     // Catch: java.lang.Throwable -> Lb6
            if (r0 != 0) goto L48
            X.C1244740iO5.LJ = r1     // Catch: java.lang.Throwable -> Lb6
        L48:
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$5 r1 = new com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$5     // Catch: java.lang.Throwable -> Lb6
            r1.<init>()     // Catch: java.lang.Throwable -> Lb6
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$5 r1 = (com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$5) r1     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper.LIZ     // Catch: java.lang.Throwable -> Lb6
            if (r0 != 0) goto L55
            com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper.LIZ = r1     // Catch: java.lang.Throwable -> Lb6
        L55:
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$6 r1 = new com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$6     // Catch: java.lang.Throwable -> Lb6
            r1.<init>()     // Catch: java.lang.Throwable -> Lb6
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$6 r1 = (com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$6) r1     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper.LIZIZ     // Catch: java.lang.Throwable -> Lb6
            if (r0 != 0) goto L62
            com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper.LIZIZ = r1     // Catch: java.lang.Throwable -> Lb6
        L62:
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$7 r1 = new com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$7     // Catch: java.lang.Throwable -> Lb6
            r1.<init>()     // Catch: java.lang.Throwable -> Lb6
            com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$7 r1 = (com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl$makeSureInit$7) r1     // Catch: java.lang.Throwable -> Lb6
            boolean r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ()     // Catch: java.lang.Throwable -> Lb6
            if (r0 != 0) goto L71
            X.C1244740iO5.LIZLLL = r1     // Catch: java.lang.Throwable -> Lb6
        L71:
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "timon_clipboard_read_enable"
            int r0 = r1.getIntValue(r0, r2)     // Catch: java.lang.Throwable -> Lb6
            if (r0 == r2) goto L8d
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "timon_clipboard_write_enable"
            int r0 = r1.getIntValue(r0, r2)     // Catch: java.lang.Throwable -> Lb6
            if (r0 != r2) goto Lb0
            goto L8d
        L8a:
            com.bytedance.timonbase.scene.ScenesDetector.LJ = r1     // Catch: java.lang.Throwable -> Lb6
            goto L23
        L8d:
            if (r3 == 0) goto Lb0
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIIZ(r3)     // Catch: java.lang.Throwable -> Lb6
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enable     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lae
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enableStack     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lae
            r0 = 508(0x1fc, float:7.12E-43)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r0 = kotlin.jvm.internal.AFLambdaS325S0000000_27.get$arr$(r0)     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r0 = (kotlin.jvm.internal.AFLambdaS325S0000000_27) r0     // Catch: java.lang.Throwable -> Lb6
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIJJI = r0     // Catch: java.lang.Throwable -> Lb6
            r0 = 4
            kotlin.jvm.internal.AFLambdaS440S0000000_27 r0 = kotlin.jvm.internal.AFLambdaS440S0000000_27.get$arr$(r0)     // Catch: java.lang.Throwable -> Lb6
            kotlin.jvm.internal.AFLambdaS440S0000000_27 r0 = (kotlin.jvm.internal.AFLambdaS440S0000000_27) r0     // Catch: java.lang.Throwable -> Lb6
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIJ = r0     // Catch: java.lang.Throwable -> Lb6
            goto Lb0
        Lae:
            monitor-exit(r4)
            goto Lb3
        Lb0:
            monitor-exit(r4)
            goto Lb3
        Lb2:
            monitor-exit(r4)
        Lb3:
            boolean r0 = r4.LIZ
            return r0
        Lb6:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl.LIZ():boolean");
    }
}
