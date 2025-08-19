package com.ss.android.ugc.aweme.payment.util;

import X.C1692470u2E;
import X.C1693080u3D;
import X.C1694940u6D;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public final class AwemePermissionCtrlUtils {
    public static final AwemePermissionCtrlUtils INSTANCE = new AwemePermissionCtrlUtils();

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || C1693080u3D.LIZLLL(aweme)) {
            return false;
        }
        if (!C1694940u6D.LIZJ(aweme.getMixInfo()) && !C1694940u6D.LIZLLL(aweme.seriesInfo)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Aweme aweme) {
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.isAwemeChargeContent(aweme) || paymentStatusUtils.isAwemeInLimitedFree(aweme) || C1692470u2E.LJ(aweme) || C1693080u3D.LJIILL(aweme) || C1693080u3D.LJIILJJIL(aweme) || C1693080u3D.LJIILIIL(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0066, code lost:
    
        if (r7 >= r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean forbidAwemeScreenRecord(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.payment.util.RecordScreenTestSetting.LIZ()
            r6 = 1
            r9 = 0
            if (r0 != 0) goto L35
            if (r11 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r11.getVideoControl()
            if (r0 == 0) goto L1a
            boolean r0 = r0.allowRecord
            if (r0 != 0) goto L1a
        L14:
            X.0u69 r0 = new java.lang.Runnable() { // from class: X.0u69
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        X.0u69 r0 = new X.0u69
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0u69) X.0u69.a X.0u69
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1694900u69.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1694900u69.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1694900u69.run():void");
                }
            }
            com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt.LIZIZ(r0)
        L19:
            return r9
        L1a:
            boolean r0 = LIZ(r11)
            if (r0 != 0) goto L14
            if (r11 == 0) goto L19
            boolean r0 = r11.isCopyRightLongVideo()
            if (r0 != r6) goto L19
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r11.lvideoBrief
            if (r0 == 0) goto L19
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L19
            boolean r0 = r0.disableRecordScreen
            if (r0 != r6) goto L19
            goto L14
        L35:
            boolean r0 = LIZ(r11)
            if (r0 == 0) goto L6c
            if (r11 == 0) goto L81
            com.ss.android.ugc.aweme.feed.model.VideoControl r2 = r11.getVideoControl()
            if (r2 == 0) goto L6c
            boolean r0 = r2.allowRecord
            if (r0 != 0) goto L48
            return r6
        L48:
            boolean r0 = r2.allowRecord
            if (r0 != r6) goto L6c
            long r7 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r7 = r7 / r0
            com.ss.ugc.aweme.AllowRecordTimeScope r5 = r2.allowRecordTimeScope
            r3 = 0
            if (r5 == 0) goto L69
            long r1 = r5.startTime
        L5c:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L68
            if (r5 == 0) goto L64
            long r3 = r5.endTime
        L64:
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 < 0) goto L6c
        L68:
            return r6
        L69:
            r1 = 0
            goto L5c
        L6c:
            if (r11 == 0) goto L81
            boolean r0 = r11.isCopyRightLongVideo()
            if (r0 != r6) goto L81
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r11.lvideoBrief
            if (r0 == 0) goto L81
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L81
            boolean r0 = r0.disableRecordScreen
            if (r0 != r6) goto L81
            return r6
        L81:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.forbidAwemeScreenRecord(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
