package com.ss.android.ugc.aweme.search.common.settings;

import X.C362901Mi;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ecom_search_fix_enter_from")
/* loaded from: classes.dex */
public final class EcSearchEnterFromSettings {

    @Group(isDefault = true, value = "默认空")
    public static final C362901Mi[] LIZ = new C362901Mi[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EcSearchEnterFromSettings$config$2) new Function0<C362901Mi[]>() { // from class: com.ss.android.ugc.aweme.search.common.settings.EcSearchEnterFromSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C362901Mi[] invoke() {
            return (C362901Mi[]) SettingsManager.getInstance().getValueSafely("ecom_search_fix_enter_from", C362901Mi[].class, EcSearchEnterFromSettings.LIZ);
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(java.lang.String r6) {
        /*
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.common.settings.EcSearchEnterFromSettings.LIZIZ     // Catch: java.lang.Exception -> L2f
            java.lang.Object r5 = r0.getValue()     // Catch: java.lang.Exception -> L2f
            X.01Mi[] r5 = (X.C362901Mi[]) r5     // Catch: java.lang.Exception -> L2f
            if (r5 == 0) goto L42
            int r4 = r5.length     // Catch: java.lang.Exception -> L2f
            r3 = 0
        L11:
            if (r3 >= r4) goto L42
            r2 = r5[r3]     // Catch: java.lang.Exception -> L2f
            java.lang.String[] r0 = r2.LIZIZ()     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L23
            boolean r1 = kotlin.collections.ArraysKt.contains(r0, r6)     // Catch: java.lang.Exception -> L2f
            r0 = 1
            if (r1 != r0) goto L23
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 == 0) goto L27
            goto L2a
        L27:
            int r3 = r3 + 1
            goto L11
        L2a:
            java.lang.String r0 = r2.LIZ()     // Catch: java.lang.Exception -> L2f
            return r0
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.com.set1.EcSearchEnterFromSettings"
            java.lang.String r0 = "getFixedEnterFrom"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "EcSearchEnterFromSettings"
            java.lang.String r0 = "getFixedEnterFrom error"
            com.ss.android.agilelogger.ALog.e(r1, r0, r4)
        L42:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.settings.EcSearchEnterFromSettings.LIZ(java.lang.String):java.lang.String");
    }
}
