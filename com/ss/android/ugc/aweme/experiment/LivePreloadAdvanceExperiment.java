package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_preload_advance_exp")
/* loaded from: classes.dex */
public final class LivePreloadAdvanceExperiment {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LivePreloadAdvanceExperiment$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.LivePreloadAdvanceExperiment$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                try {
                    Keva repo = Keva.getRepo("ab_repo_cold_boot");
                    AtomicBoolean atomicBoolean = LivePreloadAdvanceExperiment.LIZ;
                    z = repo.getBoolean("live_preload_advance_exp", false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LivePreloadAdvanceExperiment$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    AtomicBoolean atomicBoolean2 = LivePreloadAdvanceExperiment.LIZ;
                }
            } else {
                AtomicBoolean atomicBoolean3 = LivePreloadAdvanceExperiment.LIZ;
            }
            return Boolean.valueOf(z);
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:4:0x0010, B:5:0x0016, B:7:0x001e, B:9:0x0024, B:15:0x0043, B:16:0x0047, B:14:0x0036, B:13:0x002f), top: B:23:0x0010, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "c.s.a.u.aw.ex.LivePreloadAdvanceExperiment"
            java.lang.String r7 = "live_preload_advance_exp"
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            boolean r0 = com.ss.android.common.util.ToolUtils.isMainProcess(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "ab_repo_cold_boot"
            com.bytedance.keva.Keva r6 = com.bytedance.keva.Keva.getRepo(r0)     // Catch: java.lang.Throwable -> L4b
            X.02EM r0 = X.C02EM.LJ     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            com.google.gson.JsonObject r0 = r0.LIZJ()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            if (r0 == 0) goto L36
            com.google.gson.JsonObject r1 = r0.getAsJsonObject(r7)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            if (r1 == 0) goto L36
            java.lang.String r0 = "val"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            if (r0 == 0) goto L36
            goto L43
        L2e:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "gpre10expva"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r5)     // Catch: java.lang.Throwable -> L4b
        L36:
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Throwable -> L4b
            r2 = 0
            r1 = 1
            r0 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r3.getBooleanValue(r1, r7, r0, r2)     // Catch: java.lang.Throwable -> L4b
            goto L47
        L43:
            boolean r0 = r0.getAsBoolean()     // Catch: java.lang.Throwable -> L4b
        L47:
            r6.storeBoolean(r7, r0)     // Catch: java.lang.Throwable -> L4b
            return
        L4b:
            r2 = move-exception
            java.lang.String r1 = "u"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r5)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.experiment.LivePreloadAdvanceExperiment.LIZ():void");
    }
}
