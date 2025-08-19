package com.ss.android.ugc.aweme.tools.infini.beauty.mob;

import X.C0T61;
import X.C1391640mD1;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS0S1420000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS2S0302000_16;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS5S2500000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S1500000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniBeautyMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIJ(int i) {
        CreativeMonitorExperiment.LJII("beautify_face_age_statistics", new ALambdaS31S0001000_16(i, 20));
    }

    public static void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_beautify_entrance", new ALambdaS893S0100000_9(creationData, 774));
    }

    public static void LJIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("show_beautify_entrance", new ALambdaS893S0100000_9(creationData, 775));
    }

    public static void LJIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("show_beautify_panel", new ALambdaS893S0100000_9(creationData, 776));
    }

    public static void LJIILL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("beautify_noface_toast_show", new ALambdaS893S0100000_9(creationData, 777));
    }

    public static void LIZIZ(C1391640mD1 c1391640mD1, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("beautify_style_cancel_click", new ALambdaS489S0200000_16(c1391640mD1, creationData, 332));
    }

    public static void LJI(CreationData creationData, long j) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("beautify_loading_finish", new ALambdaS38S0100100_9(creationData, j, 9));
    }

    public static void LJIIIIZZ(C1391640mD1 c1391640mD1, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_beautify_tab", new ALambdaS489S0200000_16(c1391640mD1, creationData, 333));
    }

    public static void LJIILJJIL(C1391640mD1 c1391640mD1, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("beautify_style_cancel_toast_show", new ALambdaS489S0200000_16(c1391640mD1, creationData, 335));
    }

    public static void LJIILLIIL(C1391640mD1 c1391640mD1, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("beautify_style_show", new ALambdaS489S0200000_16(c1391640mD1, creationData, 336));
    }

    public static void LJ(C1391640mD1 c1391640mD1, String btnType, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        CreativeMonitorExperiment.LJII("beautify_style_cancel_toast_click", new ALambdaS98S1200000_16(c1391640mD1, btnType, creationData, 26));
    }

    public static void LJIIIZ(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJFF("click_beautify_sub_tab", C0T61.LIZJ(creationData), new ALambdaS239S0300000_16(c1391640mD1, c1391640mD12, creationData, 283));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5, X.C698360RKt r6, X.C1391640mD1 r7) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "beautyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "beautyItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.LJIIIZ()
            if (r0 != 0) goto L6c
            boolean r0 = r7.LJIILIIL()
            if (r0 != 0) goto L6c
            java.util.List<X.0mD5> r0 = r6.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L7b
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L7b
            java.util.Iterator r2 = r0.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L2e
        L41:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L7b
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L7b
            java.util.Iterator r3 = r0.iterator()
        L4d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            r4 = r2
        L69:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L6c:
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 334(0x14e, float:4.68E-43)
            r1.<init>(r7, r5, r0)
            java.lang.String r0 = "beautify_style_click"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        L79:
            r1 = r4
            goto L41
        L7b:
            r7 = r4
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper.LJIIJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0RKt, X.0mD1):void");
    }

    public static void LJIILIIL(CreationData creationData, List appliedBeautyItems, String toastType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(appliedBeautyItems, "appliedBeautyItems");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = appliedBeautyItems.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIIZ()) {
                arrayList3.add(c1391640mD1.LIZ.getName());
                arrayList4.add(c1391640mD1.LJI());
            } else {
                arrayList.add(c1391640mD1.LIZ.getName());
                arrayList2.add(c1391640mD1.LJI());
            }
        }
        CreativeMonitorExperiment.LJII("beautify_cancel_toast_show", new ALambdaS8S1500000_16(toastType, (String) arrayList, (List<String>) arrayList2, (List<String>) arrayList3, (List<String>) arrayList4, (List<String>) creationData, (CreationData) 1));
    }

    public static void LIZLLL(CreationData creationData, List appliedBeautyItems, String toastType, String btnType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(appliedBeautyItems, "appliedBeautyItems");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = appliedBeautyItems.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIIZ()) {
                arrayList3.add(c1391640mD1.LIZ.getName());
                arrayList4.add(c1391640mD1.LJI());
            } else {
                arrayList.add(c1391640mD1.LIZ.getName());
                arrayList2.add(c1391640mD1.LJI());
            }
        }
        CreativeMonitorExperiment.LJII("beautify_cancel_toast_click", new ALambdaS5S2500000_16(toastType, btnType, (String) arrayList, (List<String>) arrayList2, (List<String>) arrayList3, (List<String>) arrayList4, (List<String>) creationData, (CreationData) 1));
    }

    public static void LJII(String exitType, boolean z, boolean z2, List appliedBeautyItems) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        Intrinsics.checkNotNullParameter(appliedBeautyItems, "appliedBeautyItems");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = appliedBeautyItems.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIIZ()) {
                arrayList3.add(c1391640mD1.LIZ.getName());
                arrayList4.add(c1391640mD1.LJI());
            } else {
                arrayList.add(c1391640mD1.LIZ.getName());
                arrayList2.add(c1391640mD1.LJI());
            }
        }
        CreativeMonitorExperiment.LJII("exit_beautify_panel", new ALambdaS0S1420000_16(exitType, z, z2, arrayList, arrayList2, arrayList3, arrayList4, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5, X.C698360RKt r6, X.C1391640mD1 r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "beautyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "beautyItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "toastType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r7.LJIIIZ()
            if (r0 != 0) goto L6b
            java.util.List<X.0mD5> r0 = r6.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L7a
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L7a
            java.util.Iterator r2 = r0.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L2d
        L40:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L7a
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L7a
            java.util.Iterator r3 = r0.iterator()
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
            r4 = r2
        L68:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L6b:
            kotlin.jvm.internal.ALambdaS98S1200000_16 r1 = new kotlin.jvm.internal.ALambdaS98S1200000_16
            r0 = 27
            r1.<init>(r8, r7, r5, r0)
            java.lang.String r0 = "beautify_style_confirm_toast_show"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        L78:
            r1 = r4
            goto L40
        L7a:
            r7 = r4
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper.LJIIZILJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0RKt, X.0mD1, java.lang.String):void");
    }

    public static void LIZ(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, int i, int i2, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("adjust_beautify_param", new ALambdaS2S0302000_16(c1391640mD1, c1391640mD12, i, i2, creationData, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8, X.C698360RKt r9, X.C1391640mD1 r10, java.lang.String r11, java.lang.String r12) {
        /*
            r7 = r10
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "beautyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "beautyItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "toastType"
            r5 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "btnType"
            r6 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r7.LJIIIZ()
            if (r0 != 0) goto L73
            java.util.List<X.0mD5> r0 = r9.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L81
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L81
            java.util.Iterator r2 = r0.iterator()
        L35:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L35
        L48:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L81
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L81
            java.util.Iterator r3 = r0.iterator()
        L54:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L54
            r4 = r2
        L70:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L73:
            kotlin.jvm.internal.ALambdaS19S2200000_16 r4 = new kotlin.jvm.internal.ALambdaS19S2200000_16
            r9 = 3
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r0 = "beautify_style_confirm_toast_click"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r4)
            return
        L7f:
            r1 = r4
            goto L48
        L81:
            r7 = r4
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper.LJFF(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0RKt, X.0mD1, java.lang.String, java.lang.String):void");
    }
}
