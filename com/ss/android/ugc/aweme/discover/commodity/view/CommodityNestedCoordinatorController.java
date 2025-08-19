package com.ss.android.ugc.aweme.discover.commodity.view;

import X.AbstractC1217050hfQ;
import X.C1174280gYR;
import X.C1175040gZf;
import X.C895310Yxa;
import X.InterfaceC1174800gZH;
import X.InterfaceC1182210glE;
import X.InterfaceC1212070hXO;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class CommodityNestedCoordinatorController extends AbstractC1217050hfQ {
    public Function3<? super View, ? super Float, ? super Float, Boolean> LIZIZ;
    public Function3<? super View, ? super Float, ? super Float, Boolean> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public InterfaceC1182210glE LJFF;
    public ICommodityTabScrollListener LJI;
    public InterfaceC1174800gZH LJII;
    public InterfaceC1212070hXO LJIIIIZZ;
    public Function0<Boolean> LJIIIZ = AFLambdaS324S0000000_26.get$arr$(168);
    public Boolean LJIIJ;
    public Boolean LJIIJJI;

    @Override // X.AbstractC1217050hfQ
    public final void LIZJ() {
        this.LJ = true;
    }

    public final boolean LJIILIIL() {
        InterfaceC1212070hXO interfaceC1212070hXO = this.LJIIIIZZ;
        if (interfaceC1212070hXO == null || !interfaceC1212070hXO.ng()) {
            return false;
        }
        return true;
    }

    public CommodityNestedCoordinatorController() {
        Boolean bool = Boolean.FALSE;
        this.LJIIJ = bool;
        this.LJIIJJI = bool;
    }

    public final boolean LJIIJJI() {
        if (!Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE) || !C1174280gYR.LIZ()) {
            return false;
        }
        InterfaceC1212070hXO interfaceC1212070hXO = this.LJIIIIZZ;
        if (interfaceC1212070hXO != null && interfaceC1212070hXO.ap() > 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            this.LJ = false;
        }
        return LIZIZ().LIZ(ev);
    }

    public final boolean LJIILJJIL(int i) {
        InterfaceC1212070hXO interfaceC1212070hXO;
        ICommodityTabScrollListener iCommodityTabScrollListener;
        if (!Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE) || i >= 0 || (interfaceC1212070hXO = this.LJIIIIZZ) == null || !interfaceC1212070hXO.sK() || (iCommodityTabScrollListener = this.LJI) == null || !iCommodityTabScrollListener.LJFF()) {
            return false;
        }
        return true;
    }

    public static int LJIIJ(View view) {
        View view2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        if (view != null && (view instanceof RecyclerView)) {
            int i = 0;
            int iHeight = 0;
            do {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(i);
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && (boolValueOf2 = Boolean.valueOf(ecommerceServiceLIZIZ.LJL(viewHolderFindViewHolderForAdapterPosition))) != null && boolValueOf2.booleanValue()) {
                    return iHeight;
                }
                Rect rect = new Rect();
                if (viewHolderFindViewHolderForAdapterPosition != null && (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (boolValueOf = Boolean.valueOf(view2.getLocalVisibleRect(rect))) != null && boolValueOf.booleanValue()) {
                    iHeight += rect.height();
                }
                i++;
            } while (i < 3);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(android.view.View r8) {
        /*
            r7 = this;
            int r6 = LJIIJ(r8)
            r5 = 1
            if (r8 == 0) goto L6b
            boolean r0 = r8 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L6b
            X.0gZH r0 = r7.LJII
            if (r0 == 0) goto L6b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0gZf r0 = (X.C1175040gZf) r0
            android.view.ViewGroup r1 = r0.LJ
            java.lang.String r0 = "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.viewpager.widget.ViewPager r1 = (androidx.viewpager.widget.ViewPager) r1
            int r0 = r1.getCurrentItem()
            r4 = 0
            if (r0 != 0) goto L6b
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r8.getLayoutManager()
            boolean r1 = r2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            r0 = 0
            if (r1 == 0) goto L69
            androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r2
            int[] r1 = r2.findFirstVisibleItemPositions(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L69
            r3 = r1[r4]
        L3a:
            r2 = 0
        L3b:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r8.findViewHolderForAdapterPosition(r2)
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L63
            boolean r0 = r0.LJL(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L63
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L63
            if (r2 < 0) goto L6b
            if (r3 < 0) goto L6b
            if (r6 == 0) goto L6b
            if (r2 == r3) goto L6b
            return r4
        L63:
            int r2 = r2 + 1
            r0 = 3
            if (r2 >= r0) goto L6b
            goto L3b
        L69:
            r3 = -1
            goto L3a
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController.LJIIL(android.view.View):boolean");
    }

    @Override // X.AbstractC1217050hfQ
    public final void LJIIIIZZ(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        LIZIZ().LJI(i, target);
        LIZIZ().stopNestedScroll(i);
    }

    public final void LJIIIZ(View view, boolean z) {
        float fLIZIZ;
        float fLIZLLL;
        float fLIZ;
        float f;
        String currentTab;
        float f2;
        ICommodityTabScrollListener iCommodityTabScrollListener = this.LJI;
        if (iCommodityTabScrollListener != null) {
            fLIZIZ = iCommodityTabScrollListener.LIZIZ();
        } else {
            fLIZIZ = 0.0f;
        }
        ICommodityTabScrollListener iCommodityTabScrollListener2 = this.LJI;
        if (iCommodityTabScrollListener2 != null) {
            fLIZLLL = iCommodityTabScrollListener2.LIZLLL();
        } else {
            fLIZLLL = 0.0f;
        }
        InterfaceC1174800gZH interfaceC1174800gZH = this.LJII;
        if (interfaceC1174800gZH != null) {
            fLIZ = ((C1175040gZf) interfaceC1174800gZH).LIZ();
        } else {
            fLIZ = 0.0f;
        }
        InterfaceC1174800gZH interfaceC1174800gZH2 = this.LJII;
        if (interfaceC1174800gZH2 != null) {
            f = ((C1175040gZf) interfaceC1174800gZH2).LJI;
        } else {
            f = 0.0f;
        }
        float fLJIIJ = LJIIJ(view);
        InterfaceC1212070hXO interfaceC1212070hXO = this.LJIIIIZZ;
        if (interfaceC1212070hXO == null || (currentTab = interfaceC1212070hXO.getCurrentTab()) == null) {
            currentTab = "";
        }
        if (z && fLIZIZ > 0.0f) {
            return;
        }
        if (fLJIIJ > 0.0f && Intrinsics.areEqual(currentTab, "ecom_on_sale")) {
            f2 = ((fLIZIZ - fLIZLLL) + fLJIIJ) / (fLJIIJ + fLIZIZ);
        } else if (fLIZIZ > 0.0f) {
            f2 = (fLIZIZ - fLIZLLL) / fLIZIZ;
        } else if (fLIZ > 0.0f) {
            f2 = (fLIZ - f) / fLIZ;
        } else {
            f2 = 1.0f;
        }
        InterfaceC1182210glE interfaceC1182210glE = this.LJFF;
        if (interfaceC1182210glE != null) {
            interfaceC1182210glE.gb(f2, currentTab);
        }
    }

    public final boolean LJIILL(int i, View view) {
        InterfaceC1212070hXO interfaceC1212070hXO;
        Function0<Boolean> function0;
        ICommodityTabScrollListener iCommodityTabScrollListener;
        InterfaceC1212070hXO interfaceC1212070hXO2;
        Function0<Boolean> function02;
        ICommodityTabScrollListener iCommodityTabScrollListener2;
        if (!Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE)) {
            return false;
        }
        if (C1174280gYR.LIZ()) {
            if (i <= 0 || (interfaceC1212070hXO2 = this.LJIIIIZZ) == null || !interfaceC1212070hXO2.sK() || (function02 = this.LJIIIZ) == null || !function02.invoke().booleanValue() || !LJIILIIL() || (iCommodityTabScrollListener2 = this.LJI) == null || !iCommodityTabScrollListener2.LJ() || !LJIIL(view) || !LJIIJJI()) {
                return false;
            }
            return true;
        }
        if (i <= 0 || (interfaceC1212070hXO = this.LJIIIIZZ) == null || !interfaceC1212070hXO.sK() || (function0 = this.LJIIIZ) == null || !function0.invoke().booleanValue() || !LJIILIIL() || (iCommodityTabScrollListener = this.LJI) == null || !iCommodityTabScrollListener.LJ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LJ(View target, float f, float f2) {
        Function3<? super View, ? super Float, ? super Float, Boolean> function3;
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zLIZJ = LIZIZ().LIZJ(f, f2, target);
        Boolean bool = this.LJIIJ;
        Boolean bool2 = Boolean.TRUE;
        if (((Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(this.LJIIJJI, bool2) && this.LIZIZ == null) || (((function3 = this.LIZIZ) != null && function3.invoke(target, Float.valueOf(f), Float.valueOf(f2)).booleanValue()) || !LIZIZ().dispatchNestedPreFling(f, f2))) && !zLIZJ) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1217050hfQ
    public boolean LJII(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 == 0) {
            LIZIZ().stopNestedScroll(1);
            ViewCompat.stopNestedScroll(child, 1);
        }
        boolean zLJFF = LIZIZ().LJFF(child, target, i, i2);
        if (LIZIZ().startNestedScroll(i, i2) || zLJFF) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LIZLLL(View target, float f, float f2, boolean z) {
        Function3<? super View, ? super Float, ? super Float, Boolean> function3;
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zLIZIZ = LIZIZ().LIZIZ(target, f, f2, z);
        Boolean bool = this.LJIIJ;
        Boolean bool2 = Boolean.TRUE;
        if (((Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(this.LJIIJJI, bool2) && this.LIZIZ == null) || (((function3 = this.LIZIZ) != null && function3.invoke(target, Float.valueOf(f), Float.valueOf(f2)).booleanValue()) || !LIZIZ().dispatchNestedFling(f, f2, z))) && !zLIZIZ) {
            return false;
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // X.AbstractC1217050hfQ
    public final void LJFF(android.view.View r22, int r23, int r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController.LJFF(android.view.View, int, int, int[], int):void");
    }

    @Override // X.AbstractC1217050hfQ
    public final void LJI(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int i6 = iArr[0];
        int i7 = iArr[1];
        LIZIZ().LJ(target, i, i2, i3, i4, i5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        iArr[0] = iArr[0] - i6;
        iArr[1] = iArr[1] - i7;
        LIZIZ().dispatchNestedScroll(i, i2, i3 + iArr[0], i4 + iArr[1], null, i5);
    }
}
