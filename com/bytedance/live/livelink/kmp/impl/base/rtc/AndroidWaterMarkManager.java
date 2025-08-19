package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P3F;
import X.C0P9S;
import X.InterfaceC642470P1u;
import X.InterfaceC642630P2k;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AndroidWaterMarkManager implements InterfaceC642630P2k {
    public final InterfaceC642470P1u LIZ;
    public HashMap<String, RTCWaterMarkRegion> LIZIZ;

    @Override // X.InterfaceC642630P2k
    public final HashMap<String, RTCWaterMarkRegion> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC642630P2k
    public final void release() {
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC642630P2k
    public final void LJJLIIIJLJLI() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "removeAllWaterMarks", new ALambdaS846S0100000_15(this, 515));
        }
    }

    @Override // X.InterfaceC642630P2k
    public final void LJJLIIIJLLLLLLLZ() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "composeCurrentWaterMarks", new ALambdaS846S0100000_15(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        }
    }

    public AndroidWaterMarkManager(InterfaceC642470P1u service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new HashMap<>();
    }

    @Override // X.InterfaceC642630P2k
    public final int LJJLIIIJL(String str) {
        if (str != null && str.length() != 0) {
            C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
            if (c0p3fLJIJI != null) {
                ALambdaS191S1100000_15 aLambdaS191S1100000_15 = new ALambdaS191S1100000_15(this, str, 9);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeWaterMarkWithId ");
                sb.append(str);
                c0p3fLJIJI.LIZIZ(0L, StringBuilderCache.release(sb), aLambdaS191S1100000_15);
            }
            return 0;
        }
        C0P9S.LIZIZ("AndroidWaterMarkManager", "removeWaterMarkWithId region param error, waterMarkId invalid");
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (((android.graphics.Bitmap) r1).getConfig() == android.graphics.Bitmap.Config.ARGB_8888) goto L38;
     */
    @Override // X.InterfaceC642630P2k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(java.lang.String r11, com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion r12) {
        /*
            r10 = this;
            java.lang.String r0 = "waterMarkId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r0 = r11.length()
            r9 = 0
            if (r0 != 0) goto L1d
            r0 = 1
        L12:
            r8 = -1
            java.lang.String r3 = "AndroidWaterMarkManager"
            if (r0 == 0) goto L1f
            java.lang.String r0 = "addWaterMarkWithId waterMarkId param error, waterMarkId is null or empty"
            X.C0P9S.LIZLLL(r3, r0)
            return r8
        L1d:
            r0 = 0
            goto L12
        L1f:
            float r0 = r12.LIZ
            double r1 = (double) r0
            r6 = 0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L99
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L99
            float r0 = r12.LIZIZ
            double r1 = (double) r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L99
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L99
            float r0 = r12.LIZJ
            double r1 = (double) r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L99
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L99
            float r0 = r12.LIZLLL
            double r1 = (double) r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L99
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L99
            float r0 = r12.LJFF
            double r1 = (double) r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto L99
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L99
            int r1 = r12.LJ
            if (r1 < 0) goto L99
            r0 = 100
            if (r1 > r0) goto L99
            java.lang.Object r1 = r12.LJII
            if (r1 == 0) goto L75
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.Bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            android.graphics.Bitmap$Config r1 = r1.getConfig()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            if (r1 != r0) goto L99
        L75:
            X.0P1u r0 = r10.LIZ
            X.0P3F r4 = r0.LJIJI()
            if (r4 == 0) goto L98
            kotlin.jvm.internal.ALambdaS144S1200000_15 r3 = new kotlin.jvm.internal.ALambdaS144S1200000_15
            r0 = 4
            r3.<init>(r10, r11, r12, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addWaterMarkWithId "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r4.LIZIZ(r0, r2, r3)
        L98:
            return r9
        L99:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addWaterMarkWithId region param error, region: "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0P9S.LIZLLL(r3, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidWaterMarkManager.LIZ(java.lang.String, com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion):int");
    }
}
