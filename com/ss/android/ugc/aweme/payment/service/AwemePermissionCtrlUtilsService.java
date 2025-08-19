package com.ss.android.ugc.aweme.payment.service;

import X.C1692800u2l;
import X.C1693080u3D;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService;
import com.ss.android.ugc.aweme.payment.experiment.ChargeVideoTypeDeleteOpenAB;
import com.ss.android.ugc.aweme.payment.experiment.FreeVideoChargeMixDeleteOpenAB;
import com.ss.android.ugc.aweme.payment.experiment.VipVideoDeleteOpenSettings;
import com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AwemePermissionCtrlUtilsService implements IAwemePermissionCtrlUtilsService {
    public static volatile AwemePermissionCtrlUtilsService LIZ;

    public static AwemePermissionCtrlUtilsService LIZ() {
        if (LIZ == null) {
            synchronized (AwemePermissionCtrlUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new AwemePermissionCtrlUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return AwemePermissionCtrlUtils.INSTANCE.forbidAwemeScreenRecord(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LIZJ(Aweme aweme) {
        AwemePermissionCtrlUtils.INSTANCE.getClass();
        return AwemePermissionCtrlUtils.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJ(Aweme aweme) {
        AwemePermissionCtrlUtils.INSTANCE.getClass();
        return AwemePermissionCtrlUtils.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJFF(Aweme aweme) {
        AwemePermissionCtrlUtils.INSTANCE.getClass();
        return AwemePermissionCtrlUtils.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJII(Aweme aweme) {
        AwemePermissionCtrlUtils.INSTANCE.getClass();
        if (aweme != null && C1692800u2l.LJII(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils r3 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.INSTANCE
            r2 = 0
            if (r5 == 0) goto L23
            r3.getClass()
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r5.getVideoControl()
            if (r0 == 0) goto L23
            java.lang.Boolean r1 = r0.allowDownload
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L23
            r3.getClass()
            boolean r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.LIZ(r5)
            if (r0 == 0) goto L23
        L21:
            r2 = 1
        L22:
            return r2
        L23:
            r3.getClass()
            boolean r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.LIZ(r5)
            if (r0 == 0) goto L22
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.AwemePermissionCtrlUtilsService.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils r2 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.INSTANCE
            r1 = 1
            if (r4 == 0) goto L1c
            r2.getClass()
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r4.getVideoControl()
            if (r0 == 0) goto L1c
            boolean r0 = r0.isAllowDuet
            if (r0 != 0) goto L1c
            r2.getClass()
            boolean r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.LIZ(r4)
            if (r0 == 0) goto L1c
        L1b:
            return r1
        L1c:
            r2.getClass()
            boolean r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.LIZ(r4)
            if (r0 != 0) goto L1b
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.AwemePermissionCtrlUtilsService.LJI(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJIIIIZZ(Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemePermissionCtrlUtils.INSTANCE.getClass();
        if (!C1693080u3D.LJIJ(aweme) || ((Boolean) VipVideoDeleteOpenSettings.LIZ.getValue()).booleanValue()) {
            if (AwemePermissionCtrlUtils.LIZIZ(aweme)) {
                return ((Boolean) FreeVideoChargeMixDeleteOpenAB.LIZ.getValue()).booleanValue();
            }
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if (!paymentStatusUtils.isAwemeChargeContent(aweme) && !paymentStatusUtils.isAwemeInLimitedFree(aweme)) {
                return true;
            }
            int[] iArr = (int[]) ChargeVideoTypeDeleteOpenAB.LIZIZ.getValue();
            if (iArr != null) {
                EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
                if (entertainmentProductStruct != null) {
                    i = entertainmentProductStruct.biz;
                } else {
                    i = -1;
                }
                return ArraysKt___ArraysKt.contains(iArr, i);
            }
        }
        return false;
    }
}
