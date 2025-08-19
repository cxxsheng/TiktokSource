package com.ss.android.ugc.aweme.dsp;

import X.C2191491Aj2;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes42.dex */
public final class DspPlaylistRoute implements IRouteAction {
    public static final C2191491Aj2 Companion = new Object() { // from class: X.1Aj2
    };

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[PHI: r8
      0x0020: PHI (r8v5 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:11:0x001e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r8
      0x0028: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:11:0x001e, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[PHI: r7 r8
      0x002c: PHI (r7v0 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:15:0x002a, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r8v1 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:15:0x002a, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034 A[PHI: r7 r8
      0x0034: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:17:0x0032, B:15:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:17:0x0032, B:15:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0 A[PHI: r4
      0x00a0: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:22:0x0045, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r10, java.lang.String r11, android.os.Bundle r12) {
        /*
            r9 = this;
            if (r10 != 0) goto Ld
            java.lang.String r0 = "DspPlaylistRoute : context is null "
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            return r0
        Ld:
            if (r11 == 0) goto L12
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJJJJL(r11)
        L12:
            if (r12 == 0) goto L1c
            java.lang.String r0 = "enter_from"
            java.lang.String r8 = r12.getString(r0)
            if (r8 != 0) goto L20
        L1c:
            java.lang.String r8 = "extra route uri unknown enter_from"
            if (r12 == 0) goto L28
        L20:
            java.lang.String r0 = "enter_method"
            java.lang.String r7 = r12.getString(r0)
            if (r7 != 0) goto L2c
        L28:
            java.lang.String r7 = "extra route uri unknown enter_method"
            if (r12 == 0) goto L34
        L2c:
            java.lang.String r0 = "previous_page"
            java.lang.String r1 = r12.getString(r0)
            if (r1 != 0) goto L36
        L34:
            java.lang.String r1 = "extra route uri unknown previous_page"
        L36:
            r6 = 0
            if (r12 == 0) goto La7
            java.lang.String r0 = "sec_id"
            java.lang.String r5 = r12.getString(r0)
            java.lang.String r0 = "playlistId"
            java.lang.String r4 = r12.getString(r0)
            if (r4 != 0) goto La0
            java.lang.String r0 = "intent_key_playlist_id"
            java.lang.String r4 = r12.getString(r0)
            if (r4 == 0) goto La7
            if (r12 != 0) goto La0
            r3 = 2
        L52:
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZ = r1
            com.ss.android.ugc.aweme.external.DspParam r2 = new com.ss.android.ugc.aweme.external.DspParam
            r2.<init>()
            com.ss.android.ugc.aweme.external.MobParam r0 = new com.ss.android.ugc.aweme.external.MobParam
            r0.<init>()
            r0.setEnterFrom(r8)
            r0.setEnterMethod(r7)
            r0.setPreviousPage(r1)
            r2.setMobParam(r0)
            com.ss.android.ugc.aweme.external.RequestParam r1 = new com.ss.android.ugc.aweme.external.RequestParam
            r1.<init>()
            if (r5 != 0) goto L7e
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r5 = r0.getCurSecUserId()
            java.lang.String r0 = "getCurSecUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
        L7e:
            r1.setSecUserId(r5)
            r2.setRequestParam(r1)
            if (r12 == 0) goto L8c
            java.lang.String r0 = "mini_luna"
            java.lang.String r6 = r12.getString(r0)
        L8c:
            java.lang.String r0 = "1"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            com.ss.android.ugc.aweme.dsp.entrance.DspPageShowHelper r0 = com.ss.android.ugc.aweme.dsp.entrance.DspPageShowHelper.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.entrance.DspPageShowHelper.LIZLLL(r10, r4, r3, r2, r1)
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            return r0
        La0:
            java.lang.String r0 = "playlistCategory"
            int r3 = r12.getInt(r0)
            goto L52
        La7:
            java.lang.String r0 = "DspPlaylistRoute : playlistId is null "
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.DspPlaylistRoute.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
