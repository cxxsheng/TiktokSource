package com.ss.android.ugc.aweme.tools.infini.beauty.mob;

import X.C1391640mD1;
import X.InterfaceC1391570mCu;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS0S1420000_16;
import kotlin.jvm.internal.ALambdaS0S2112100_9;
import kotlin.jvm.internal.ALambdaS0S4111100_9;
import kotlin.jvm.internal.ALambdaS12S1100100_9;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS2S0302000_16;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS4S2100100_9;
import kotlin.jvm.internal.ALambdaS5S2500000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S1500000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RefactorEditBeautyMobImpl implements InterfaceC1391570mCu {
    public final CreationData LIZ;

    @Override // X.InterfaceC1391570mCu
    public final void LIZ() {
        CreativeMonitorExperiment.LJII("show_beautify_panel", new ALambdaS893S0100000_9(this, 780));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJFF() {
        CreativeMonitorExperiment.LJII("show_beautify_entrance", new ALambdaS893S0100000_9(this, 779));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIIZILJ() {
        CreativeMonitorExperiment.LJII("beautify_noface_toast_show", new ALambdaS893S0100000_9(this, 781));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIL() {
        CreativeMonitorExperiment.LJII("click_beautify_entrance", new ALambdaS893S0100000_9(this, 778));
    }

    public RefactorEditBeautyMobImpl(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
    }

    @Override // X.InterfaceC1391570mCu
    public final void LIZIZ(C1391640mD1 c1391640mD1) {
        CreativeMonitorExperiment.LJII("beautify_style_show", new ALambdaS489S0200000_16(c1391640mD1, this, 341));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LIZJ(C1391640mD1 c1391640mD1) {
        CreativeMonitorExperiment.LJII("beautify_style_cancel_click", new ALambdaS489S0200000_16(c1391640mD1, this, 337));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LIZLLL(C1391640mD1 c1391640mD1) {
        CreativeMonitorExperiment.LJII("click_beautify_tab", new ALambdaS489S0200000_16(c1391640mD1, this, 338));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJII(int i) {
        CreativeMonitorExperiment.LJII("beautify_face_age_statistics", new ALambdaS31S0001000_16(i, 21));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIIL(long j) {
        CreativeMonitorExperiment.LJII("beautify_loading_finish", new ALambdaS38S0100100_9(this, j, 10));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIJ(C1391640mD1 c1391640mD1) {
        CreativeMonitorExperiment.LJII("beautify_style_cancel_toast_show", new ALambdaS489S0200000_16(c1391640mD1, this, 340));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIILLIIL(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12) {
        CreativeMonitorExperiment.LJII("click_beautify_sub_tab", new ALambdaS239S0300000_16(c1391640mD1, c1391640mD12, this, 284));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJ(long j, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_face_detect", new ALambdaS12S1100100_9(this, eventType, j, 5));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIIJ(C1391640mD1 c1391640mD1, String btnType) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        CreativeMonitorExperiment.LJII("beautify_style_cancel_toast_click", new ALambdaS98S1200000_16(c1391640mD1, btnType, this, 28));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIILIIL(String toastType, List appliedBeautyItems) {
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
        CreativeMonitorExperiment.LJII("beautify_cancel_toast_show", new ALambdaS8S1500000_16(toastType, (String) arrayList, (List<String>) arrayList2, (List<String>) arrayList3, (List<String>) arrayList4, (List<String>) this, (RefactorEditBeautyMobImpl) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    @Override // X.InterfaceC1391570mCu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(X.C698360RKt r6, X.C1391640mD1 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "beautyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "beautyItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.LJIIIZ()
            if (r0 != 0) goto L67
            boolean r0 = r7.LJIILIIL()
            if (r0 != 0) goto L67
            java.util.List<X.0mD5> r0 = r6.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L76
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L76
            java.util.Iterator r2 = r0.iterator()
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L29
        L3c:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L76
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L76
            java.util.Iterator r3 = r0.iterator()
        L48:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L48
            r4 = r2
        L64:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L67:
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 339(0x153, float:4.75E-43)
            r1.<init>(r7, r5, r0)
            java.lang.String r0 = "beautify_style_click"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        L74:
            r1 = r4
            goto L3c
        L76:
            r7 = r4
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl.LJIJI(X.0RKt, X.0mD1):void");
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIJJLI(long j, String eventType, String interactionType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_render_effect", new ALambdaS4S2100100_9(this, eventType, interactionType, j, 0));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJI(String toastType, String btnType, List appliedBeautyItems) {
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
        CreativeMonitorExperiment.LJII("beautify_cancel_toast_click", new ALambdaS5S2500000_16(toastType, btnType, (String) arrayList, (List<String>) arrayList2, (List<String>) arrayList3, (List<String>) arrayList4, (List<String>) this, (RefactorEditBeautyMobImpl) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    @Override // X.InterfaceC1391570mCu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C698360RKt r6, X.C1391640mD1 r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "beautyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "beautyItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "toastType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r7.LJIIIZ()
            if (r0 != 0) goto L66
            java.util.List<X.0mD5> r0 = r6.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L75
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L75
            java.util.Iterator r2 = r0.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L28
        L3b:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L75
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L75
            java.util.Iterator r3 = r0.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            r4 = r2
        L63:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L66:
            kotlin.jvm.internal.ALambdaS98S1200000_16 r1 = new kotlin.jvm.internal.ALambdaS98S1200000_16
            r0 = 29
            r1.<init>(r8, r7, r5, r0)
            java.lang.String r0 = "beautify_style_confirm_toast_show"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        L73:
            r1 = r4
            goto L3b
        L75:
            r7 = r4
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl.LJIILL(X.0RKt, X.0mD1, java.lang.String):void");
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIILJJIL(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, int i, int i2) {
        CreativeMonitorExperiment.LJII("adjust_beautify_param", new ALambdaS2S0302000_16(c1391640mD1, c1391640mD12, i, i2, this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    @Override // X.InterfaceC1391570mCu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C698360RKt r9, X.C1391640mD1 r10, java.lang.String r11, java.lang.String r12) {
        /*
            r8 = this;
            r7 = r10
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
            if (r0 != 0) goto L6e
            java.util.List<X.0mD5> r0 = r9.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0mD5 r0 = (X.C1391680mD5) r0
            r4 = 0
            if (r0 == 0) goto L7c
            java.util.List<X.0mD1> r0 = r0.LIZJ
            if (r0 == 0) goto L7c
            java.util.Iterator r2 = r0.iterator()
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L30
        L43:
            X.0mD1 r1 = (X.C1391640mD1) r1
            if (r1 == 0) goto L7c
            java.util.List<X.0mD1> r0 = r1.LIZJ
            if (r0 == 0) goto L7c
            java.util.Iterator r3 = r0.iterator()
        L4f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = r7.LJIIIIZZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4f
            r4 = r2
        L6b:
            r7 = r4
            X.0mD1 r7 = (X.C1391640mD1) r7
        L6e:
            kotlin.jvm.internal.ALambdaS19S2200000_16 r4 = new kotlin.jvm.internal.ALambdaS19S2200000_16
            r9 = 4
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r0 = "beautify_style_confirm_toast_click"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r4)
            return
        L7a:
            r1 = r4
            goto L43
        L7c:
            r7 = r4
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl.LJIIIIZZ(X.0RKt, X.0mD1, java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIJJ(String exitType, boolean z, boolean z2, List appliedBeautyItems) {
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
        CreativeMonitorExperiment.LJII("exit_beautify_panel", new ALambdaS0S1420000_16(exitType, z, z2, arrayList, arrayList2, arrayList3, arrayList4, 1));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIIJJI(int i, long j, boolean z, int i2, String eventType, String errorMsg) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_fetch_data", new ALambdaS0S2112100_9(this, eventType, i, z, j, i2, errorMsg, 1));
    }

    @Override // X.InterfaceC1391570mCu
    public final void LJIIIZ(String eventType, int i, String itemId, long j, boolean z, String itemName, String errorMsg) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("edit_beauty_performance_download_resource", new ALambdaS0S4111100_9(this, eventType, itemId, itemName, z, j, i, errorMsg, 1));
    }
}
