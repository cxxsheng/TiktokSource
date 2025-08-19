package com.ss.android.ugc.aweme.service;

import X.C11JC;
import X.C11JD;
import X.C1BQ5;
import X.C1BW2;
import X.C1BW3;
import X.C2208701BPt;
import X.C968740bCv;
import X.InterfaceC1233950i6g;
import android.content.Context;
import android.view.View;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IHomepageOptimizeService;
import com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeBottomTabNitaView;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeTopTabNitaView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomepageOptimizeServiceImpl implements IHomepageOptimizeService {
    public static volatile HomepageOptimizeServiceImpl LIZ;

    public static HomepageOptimizeServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (HomepageOptimizeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageOptimizeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LIZ() {
        return new C1BW2();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LIZIZ() {
        return new HomeBottomTabNitaView();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LJI() {
        return new C1BW3();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LJIIJ() {
        return new HomeTopTabNitaView();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final NitaSchdulerType LIZLLL() {
        C1BQ5.LIZIZ.getClass();
        return C1BQ5.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final Integer LJFF() {
        AbsHomePageStrategy absHomePageStrategy;
        InterfaceC1233950i6g interfaceC1233950i6gLIZIZ = C11JD.LIZIZ("cache_feed_drawable");
        if (!(interfaceC1233950i6gLIZIZ instanceof C11JC) || (absHomePageStrategy = (AbsHomePageStrategy) interfaceC1233950i6gLIZIZ) == null) {
            return null;
        }
        return (Integer) absHomePageStrategy.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000e A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r5 = this;
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r0 = r0.LIZJ()
            java.util.Iterator r4 = r0.iterator()
        Le:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            X.1BNJ r0 = r0.LJIIL(r1)
            r3 = 0
            if (r0 == 0) goto L49
            java.lang.String r1 = r0.LIZLLL()
            if (r1 != 0) goto L38
            java.lang.String r1 = r0.LJFF()
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            if (r1 != 0) goto L38
            java.lang.String r1 = ""
        L38:
            int r0 = r1.length()
            if (r0 <= 0) goto Le
            com.bytedance.nita.Nita r2 = com.bytedance.nita.Nita.INSTANCE
            java.lang.String r1 = X.C1BQ2.LIZ(r1)
            r0 = 1
            r2.preCreateView(r1, r0, r3)
            goto Le
        L49:
            r1 = r3
            goto L31
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.HomepageOptimizeServiceImpl.LJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000e A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r4 = this;
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r0 = r0.LIZJ()
            java.util.Iterator r3 = r0.iterator()
        Le:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            X.1BNJ r0 = r0.LJIIL(r1)
            if (r0 == 0) goto L48
            java.lang.String r2 = r0.LIZLLL()
            if (r2 != 0) goto L37
            java.lang.String r2 = r0.LJFF()
        L30:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            if (r2 != 0) goto L37
            java.lang.String r2 = ""
        L37:
            int r0 = r2.length()
            if (r0 <= 0) goto Le
            com.bytedance.nita.Nita r1 = com.bytedance.nita.Nita.INSTANCE
            X.1BQ0 r0 = new X.1BQ0
            r0.<init>(r2)
            r1.addNitaView(r0)
            goto Le
        L48:
            r2 = 0
            goto L30
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.HomepageOptimizeServiceImpl.LJIIIIZZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9 A[EDGE_INSN: B:63:0x00e9->B:47:0x00e9 BREAK  A[LOOP:0: B:12:0x003b->B:70:0x003b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x003b A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void preload() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.HomepageOptimizeServiceImpl.preload():void");
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final String LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return C968740bCv.LIZ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final View LJIIJJI(Context context, String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        String strLIZLLL = C2208701BPt.LIZLLL(channelName);
        if (strLIZLLL == null) {
            return null;
        }
        return LJIIIZ(R.layout.__res_0x7f0d0877, context, strLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final View LJII(Context context, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "homepage_ecom_merge")) {
            LJIIIZ(R.layout.__res_0x7f0d0877, context, "homepage_shopping_lite");
        }
        String strLIZIZ = C2208701BPt.LIZIZ(eventType);
        if (strLIZIZ == null) {
            return null;
        }
        return LJIIIZ(R.layout.__res_0x7f0d0877, context, strLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIZ(int r7, android.content.Context r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 0
            r3 = 1
            if (r8 == 0) goto L42
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto L42
            java.util.Set<java.lang.String> r2 = X.C968740bCv.LIZ
            if (r2 == 0) goto L25
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L25
            r0 = 0
        L18:
            if (r0 != 0) goto L42
            java.lang.String r1 = X.C968740bCv.LIZ(r9)
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto L42
            goto L27
        L25:
            r0 = 1
            goto L18
        L27:
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Exception -> L36
            com.bytedance.nita.api.INitaView r0 = r0.getNitaView(r1)     // Catch: java.lang.Exception -> L36
            com.bytedance.nita.api.AbsGlobalNitaView r0 = (com.bytedance.nita.api.AbsGlobalNitaView) r0     // Catch: java.lang.Exception -> L36
            android.app.Activity r8 = (android.app.Activity) r8     // Catch: java.lang.Exception -> L36
            android.view.View r0 = r0.getReuseViewWithActvity(r7, r8, r3)     // Catch: java.lang.Exception -> L36
            goto L43
        L36:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ho.smo3.pre1.nit.hom30"
            java.lang.String r2 = "doghom1tablay"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L42:
            r0 = 0
        L43:
            if (r0 == 0) goto L46
            r5 = 1
        L46:
            com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadMobHelper.mobGetCache(r9, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.HomepageOptimizeServiceImpl.LJIIIZ(int, android.content.Context, java.lang.String):android.view.View");
    }
}
