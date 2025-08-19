package com.ss.android.ugc.aweme.main.screenburn;

import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ScreenInBurnManageServiceImpl implements ScreenInBurnManageService {
    public static volatile ScreenInBurnManageServiceImpl LIZIZ;
    public WeakReference<View> LIZ;

    public static ScreenInBurnManageServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (ScreenInBurnManageServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ScreenInBurnManageServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ScreenInBurnManageService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ScreenInBurnManageService.class, false);
        if (serviceFromMap != null) {
            return (ScreenInBurnManageService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.service.ScreenInBurnManageService
    public final void LIZ(View layout, ScreenInBurnManageService.ShiftLayoutType type) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(type, "type");
        ScreenInBurnV3Manager.LJFF(type, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    @Override // com.ss.android.ugc.aweme.service.ScreenInBurnManageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final android.view.View r7, final com.ss.android.ugc.aweme.service.ScreenInBurnManageService.ShiftLayoutType r8) {
        /*
            r6 = this;
            java.lang.String r0 = "layout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.service.ScreenInBurnManageService$ShiftLayoutType r4 = com.ss.android.ugc.aweme.service.ScreenInBurnManageService.ShiftLayoutType.ACTION
            java.lang.String r1 = "ScreenInBurnManageServiceImpl_bindShiftLayout"
            if (r8 != r4) goto L2d
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r6.LIZ = r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r5 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r5.<init>(r0)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r5, r1)
            X.08zh r0 = new X.08zh
            r0.<init>()
            r2 = 10000(0x2710, double:4.9407E-320)
            r5.postDelayed(r0, r2)
        L2d:
            int[] r2 = X.C1FKD.LIZ
            int r0 = r8.ordinal()
            r3 = r2[r0]
            r2 = 0
            r0 = 1
            if (r3 == r0) goto L75
            r0 = 2
            if (r3 == r0) goto L60
            r0 = 3
            if (r3 != r0) goto La1
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getDeviceAllowed()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getCanShiftBottom()
            if (r0 == 0) goto L54
        L53:
            r2 = 1
        L54:
            if (r8 != r4) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.main.screenburn.v5.ScreenInBurnStrategyV5.LIZ
            X.1BXN r0 = X.C1BXN.LIZIZ
            r0.Z7(r7)
        L5d:
            if (r2 != 0) goto L8a
            return
        L60:
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getDeviceAllowed()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getCanShiftAction()
            if (r0 == 0) goto L54
            goto L53
        L75:
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getDeviceAllowed()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config r0 = X.C1BWJ.LIZ()
            boolean r0 = r0.getCanShiftTop()
            if (r0 == 0) goto L54
            goto L53
        L8a:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r3.<init>(r0)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r1)
            X.1FKI r2 = new X.1FKI
            r2.<init>()
            r0 = 5000(0x1388, double:2.4703E-320)
            r3.postDelayed(r2, r0)
            return
        La1:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManageServiceImpl.LIZIZ(android.view.View, com.ss.android.ugc.aweme.service.ScreenInBurnManageService$ShiftLayoutType):void");
    }
}
