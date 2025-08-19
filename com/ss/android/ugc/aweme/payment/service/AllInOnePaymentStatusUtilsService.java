package com.ss.android.ugc.aweme.payment.service;

import X.C1692510u2I;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService;

/* loaded from: classes28.dex */
public final class AllInOnePaymentStatusUtilsService implements IAllInOnePaymentStatusUtilsService {
    public static volatile AllInOnePaymentStatusUtilsService LIZ;

    public static AllInOnePaymentStatusUtilsService LIZ() {
        if (LIZ == null) {
            synchronized (AllInOnePaymentStatusUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new AllInOnePaymentStatusUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LIZLLL(Aweme aweme) {
        return C1692510u2I.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJFF(Aweme aweme) {
        return C1692510u2I.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJII(Aweme aweme) {
        return C1692510u2I.LIZIZ(aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            r2 = 0
            r1 = 1
            if (r4 == 0) goto L30
            boolean r0 = X.C1693090u3E.LJIIIIZZ(r4)
            if (r0 != r1) goto L14
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r0 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            boolean r0 = r0.hasAwemePaid(r4)
            if (r0 == 0) goto L2e
            if (r4 == 0) goto L30
        L14:
            boolean r0 = X.C1693080u3D.LIZJ(r4)
            if (r0 != r1) goto L22
            boolean r0 = X.C1693090u3E.LJFF(r4)
            if (r0 == 0) goto L2e
            if (r4 == 0) goto L30
        L22:
            boolean r0 = X.C1693080u3D.LJIIJ(r4)
            if (r0 != r1) goto L30
            boolean r0 = X.C1692470u2E.LIZIZ(r4)
            if (r0 != 0) goto L30
        L2e:
            r2 = 1
        L2f:
            return r2
        L30:
            boolean r0 = X.C1693080u3D.LJIILL(r4)
            if (r0 == 0) goto L3d
            boolean r0 = X.C1693090u3E.LJJ(r4)
            if (r0 != 0) goto L3d
            goto L2e
        L3d:
            boolean r0 = X.C1693080u3D.LJIILJJIL(r4)
            if (r0 == 0) goto L4a
            boolean r0 = X.C1693090u3E.LJIJJLI(r4)
            if (r0 != 0) goto L4a
            goto L2e
        L4a:
            boolean r0 = X.C1693080u3D.LJIILIIL(r4)
            if (r0 == 0) goto L2f
            boolean r0 = X.C1693090u3E.LJIJI(r4)
            if (r0 != 0) goto L2f
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.AllInOnePaymentStatusUtilsService.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.Integer r11) {
        /*
            r9 = this;
            r8 = 0
            if (r10 == 0) goto L54
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r0 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            boolean r0 = r0.LIZLLL(r10, r11)
            if (r0 != 0) goto L53
            boolean r0 = X.C1692470u2E.LIZLLL(r10, r11)
            if (r0 != 0) goto L53
            r6 = 0
            if (r11 == 0) goto L55
            r11.intValue()
            boolean r0 = X.C1693080u3D.LJIILL(r10)
            if (r0 == 0) goto L55
            boolean r0 = X.C1693090u3E.LJIL(r10)
            if (r0 == 0) goto L55
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693080u3D.LJIJI(r10)
            if (r0 == 0) goto L55
            long r4 = r0.startTime
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693080u3D.LJIJI(r10)
            if (r0 == 0) goto L55
            long r2 = r0.endTime
            int r0 = r11.intValue()
            if (r0 < 0) goto L55
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 < 0) goto L55
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L55
            kotlin.ranges.LongRange r1 = new kotlin.ranges.LongRange
            r1.<init>(r4, r2)
            int r0 = r11.intValue()
            boolean r0 = kotlin.ranges.RangesKt.longRangeContains(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
        L53:
            r8 = 1
        L54:
            return r8
        L55:
            boolean r0 = X.C1692480u2F.LIZ(r10, r11)
            if (r0 != 0) goto L53
            boolean r0 = X.C1693080u3D.LJIILIIL(r10)
            if (r0 == 0) goto L54
            boolean r0 = X.C1693090u3E.LJIJ(r10)
            if (r0 == 0) goto L54
            if (r11 == 0) goto L54
            r11.intValue()
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693080u3D.LJIJI(r10)
            if (r0 == 0) goto L54
            long r2 = r0.startTime
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693080u3D.LJIJI(r10)
            if (r0 == 0) goto L54
            long r4 = r0.endTime
            int r0 = r11.intValue()
            if (r0 < 0) goto L54
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L54
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 < 0) goto L54
            kotlin.ranges.LongRange r1 = new kotlin.ranges.LongRange
            r1.<init>(r2, r4)
            int r0 = r11.intValue()
            kotlin.ranges.RangesKt.longRangeContains(r1, r0)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.AllInOnePaymentStatusUtilsService.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer):boolean");
    }
}
