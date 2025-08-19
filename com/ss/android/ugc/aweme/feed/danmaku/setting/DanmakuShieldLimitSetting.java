package com.ss.android.ugc.aweme.feed.danmaku.setting;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("danmaku_max_shield_word")
/* loaded from: classes.dex */
public final class DanmakuShieldLimitSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DanmakuShieldLimitSetting$shieldLimitSize$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuShieldLimitSetting$shieldLimitSize$2
        /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r6 = this;
                com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                r5 = 30
                java.lang.String r0 = "danmaku_max_shield_word"
                int r0 = r1.getIntValue(r0, r5)     // Catch: java.lang.Throwable -> L14
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L14
                kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L14
                goto L27
            L14:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.f.dan.set.DanmakuShieldLimitSetting$shieldLimitSize$2"
                java.lang.String r0 = "inv1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r2)
            L27:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
                r1 = 0
                if (r0 == 0) goto L2f
                r2 = r1
            L2f:
                java.lang.Integer r2 = (java.lang.Integer) r2
                if (r2 == 0) goto L4a
                int r0 = r2.intValue()
                if (r0 <= 0) goto L48
                r0 = 1
            L3a:
                if (r0 == 0) goto L3d
                r1 = r2
            L3d:
                if (r1 == 0) goto L4a
                int r5 = r1.intValue()
            L43:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                return r0
            L48:
                r0 = 0
                goto L3a
            L4a:
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuShieldLimitSetting.LIZ
                goto L43
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuShieldLimitSetting$shieldLimitSize$2.invoke():java.lang.Object");
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
