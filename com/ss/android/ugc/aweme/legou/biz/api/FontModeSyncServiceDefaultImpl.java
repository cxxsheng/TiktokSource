package com.ss.android.ugc.aweme.legou.biz.api;

import X.C2397761Imx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FontModeSyncServiceDefaultImpl implements IFontModeSyncService {
    public static volatile FontModeSyncServiceDefaultImpl LIZIZ;
    public final boolean LIZ;

    public static FontModeSyncServiceDefaultImpl LJI() {
        if (LIZIZ == null) {
            synchronized (FontModeSyncServiceDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FontModeSyncServiceDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    public final FontMode LIZIZ(FontMode localFontMode) {
        Intrinsics.checkNotNullParameter(localFontMode, "localFontMode");
        return localFontMode;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    public final boolean LIZLLL(FontMode localFontMode, boolean z) {
        Intrinsics.checkNotNullParameter(localFontMode, "localFontMode");
        return z;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    public final void LJ(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    public final void isEnable() {
    }

    public static IFontModeSyncService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFontModeSyncService.class, false);
        if (serviceFromMap != null) {
            return (IFontModeSyncService) serviceFromMap;
        }
        return LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public FontModeSyncServiceDefaultImpl() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    public final void LIZJ(boolean z) {
        int i;
        if (this.LIZ) {
            try {
                C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                c2397761Imx.setSettings("douyin_elder_mode", i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg8.biz.api.fon2", "ueldmod1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[PHI: r0
      0x001f: PHI (r0v5 int) = (r0v4 int), (r0v6 int) binds: [B:7:0x0019, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r6) {
        /*
            r5 = this;
            java.lang.String r0 = "fontMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L30
            X.1Imx r4 = X.C2397761Imx.LIZIZ     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = "douyin_large_character_size"
            int[] r1 = X.C951420akz.LIZ     // Catch: java.lang.Exception -> L24
            int r0 = r6.ordinal()     // Catch: java.lang.Exception -> L24
            r2 = r1[r0]     // Catch: java.lang.Exception -> L24
            r1 = 1
            if (r2 == r1) goto L20
            r0 = 2
            if (r2 == r0) goto L1f
            r0 = 3
            if (r2 == r0) goto L1f
            goto L20
        L1f:
            r1 = r0
        L20:
            r4.setSettings(r3, r1)     // Catch: java.lang.Exception -> L24
            return
        L24:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.leg8.biz.api.fon2"
            java.lang.String r0 = "ufonmod1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl.LIZ(com.ss.ugc.aweme.large_font_mode_api.enums.FontMode):void");
    }
}
