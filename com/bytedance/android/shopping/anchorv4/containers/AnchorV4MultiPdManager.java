package com.bytedance.android.shopping.anchorv4.containers;

import X.C333870CwA;
import X.InterfaceC333750Cvy;
import X.InterfaceC362880E4l;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListFrequencyController;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListDragHandle;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4MultiPdManager implements InterfaceC333750Cvy {
    public static final /* synthetic */ int LJ = 0;
    public final List<InterfaceC362880E4l> LIZ;
    public final ProductListManager LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LIZLLL;

    @Override // X.InterfaceC333750Cvy
    public final View LIZIZ() {
        return this.LIZIZ.e;
    }

    @Override // X.InterfaceC333750Cvy
    public final void LJ() {
        if (ECExperiments.LJJIFFI() == 2) {
            this.LIZIZ.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC333750Cvy
    public final int LJIIIZ() {
        return (int) (ProductListManager.z - this.LIZIZ.e.getTranslationX());
    }

    @Override // X.InterfaceC333750Cvy
    public final void onFirstFrameRendered() {
        ProductListManager productListManager = this.LIZIZ;
        productListManager.w = true;
        if (ECExperiments.LJJIFFI() == 1) {
            productListManager.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC333750Cvy
    public final void LIZ(boolean z) {
        this.LIZIZ.LJIIIIZZ(z);
    }

    @Override // X.InterfaceC333750Cvy
    public final void LIZJ(InterfaceC362880E4l pdItem) {
        Intrinsics.checkNotNullParameter(pdItem, "pdItem");
        this.LIZJ = true;
    }

    @Override // X.InterfaceC333750Cvy
    public final void LIZLLL(InterfaceC362880E4l pdItem) {
        Intrinsics.checkNotNullParameter(pdItem, "pdItem");
        if (this.LIZJ) {
            this.LIZJ = false;
            ProductListManager productListManager = this.LIZIZ;
            if (productListManager.o) {
                productListManager.LJII(false);
            }
        }
    }

    @Override // X.InterfaceC333750Cvy
    public final void LJIIIIZZ(C333870CwA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ.n).clear();
        ProductListManager productListManager = this.LIZIZ;
        productListManager.getClass();
        ((ArrayList) productListManager.n).add(listener);
    }

    @Override // X.InterfaceC333750Cvy
    public final void LJI(InterfaceC362880E4l pdItem) {
        Intrinsics.checkNotNullParameter(pdItem, "pdItem");
        Iterator<InterfaceC362880E4l> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().forbiddenDialogDrag();
        }
        ((ArrayList) this.LIZ).add(pdItem);
    }

    @Override // X.InterfaceC333750Cvy
    public final void LJFF(InterfaceC362880E4l pdItem) {
        Intrinsics.checkNotNullParameter(pdItem, "pdItem");
        FrameLayout productListContainer = pdItem.getProductListContainer();
        if (productListContainer != null) {
            productListContainer.setVisibility(0);
            productListContainer.setBackgroundColor(0);
            OneShotPreDrawListener.Companion.add(productListContainer, new ALambdaS128S0400000_7(productListContainer, productListContainer, this, pdItem, 5));
        }
        ProductListManager productListManager = this.LIZIZ;
        AnchorV4VM anchorV4VM = pdItem.getAnchorV4VM();
        productListManager.u = true;
        productListManager.LJI().LIZ = anchorV4VM;
        ProductListManager productListManager2 = this.LIZIZ;
        ProductListDragHandle productListDragHandle = pdItem.getProductListDragHandle();
        float transitFraction = pdItem.getTransitFraction();
        int peekHeight = pdItem.getPeekHeight();
        ProductListDragHandle productListDragHandle2 = productListManager2.f7051t;
        if (productListDragHandle2 != null) {
            productListDragHandle2.setCallback(null);
        }
        productListManager2.f7051t = productListDragHandle;
        if (productListDragHandle != null) {
            productListDragHandle.setCallback(productListManager2);
        }
        productListManager2.LJ(transitFraction, peekHeight);
        productListManager2.LJFF();
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(next, pdItem)) {
                break;
            }
            it.remove();
            arrayList.add(next);
        }
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().post(new Runnable() { // from class: X.0E4j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<T> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC362880E4l) it2.next()).closePdItem();
                }
            }
        });
    }

    @Override // X.InterfaceC333750Cvy
    public final void LJIIJ(InterfaceC362880E4l pdItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(pdItem, "pdItem");
        ((ArrayList) this.LIZ).remove(pdItem);
        if (((ArrayList) this.LIZ).size() == 0) {
            ProductListManager productListManager = this.LIZIZ;
            ProductListFrequencyController productListFrequencyController = (ProductListFrequencyController) productListManager.i.getValue();
            boolean z2 = productListManager.y;
            if (productListManager.q && !productListManager.p) {
                z = true;
            } else {
                z = false;
            }
            long j = productListFrequencyController.LIZIZ.getLong("pdp_show_strategy_flag", System.currentTimeMillis());
            long j2 = productListFrequencyController.LIZIZ.getLong("pdp_last_not_operate_time", 0L);
            SharedPreferences.Editor editorEdit = productListFrequencyController.LIZIZ.edit();
            if (ProductListFrequencyController.LIZ(j, System.currentTimeMillis()) != 0) {
                editorEdit.putLong("pdp_show_strategy_flag", System.currentTimeMillis());
                if (z2) {
                    editorEdit.putLong("sp_show_not_operate_time", 0L);
                    editorEdit.putLong("pdp_last_not_operate_time", 0L);
                    editorEdit.putBoolean("pdp_last_pack_up", z);
                } else {
                    editorEdit.putLong("sp_show_not_operate_time", 1L);
                    Intrinsics.checkNotNull(editorEdit);
                    productListFrequencyController.LIZIZ(j2, editorEdit);
                }
            } else {
                editorEdit.putLong("pdp_show_strategy_flag", System.currentTimeMillis());
                if (z2) {
                    editorEdit.putLong("sp_show_not_operate_time", 0L);
                    editorEdit.putLong("pdp_last_not_operate_time", 0L);
                    editorEdit.putBoolean("pdp_last_pack_up", z);
                } else {
                    editorEdit.putLong("sp_show_not_operate_time", productListFrequencyController.LIZIZ.getLong("sp_show_not_operate_time", 0L) + 1);
                    Intrinsics.checkNotNull(editorEdit);
                    productListFrequencyController.LIZIZ(j2, editorEdit);
                }
            }
            editorEdit.apply();
            productListManager.LJLLILLLL();
            ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
            if (iLiveCommerceService != null) {
                ILiveCommerceService.DefaultImpls.removeExplainChangeListener$default(iLiveCommerceService, productListManager, null, 2, null);
            }
            Function0<Unit> function0 = this.LIZLLL;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public AnchorV4MultiPdManager(Context context, AnchorV4Param anchorV4Param) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new ArrayList();
        this.LIZIZ = new ProductListManager(context, this, anchorV4Param);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    @Override // X.InterfaceC333750Cvy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(float r9, final int r10) {
        /*
            r8 = this;
            com.bytedance.android.shopping.anchorv4.productlist.ProductListManager r4 = r8.LIZIZ
            r4.getClass()
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r9, r0)
            r3 = 0
            float r2 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            r4.s = r2
            boolean r0 = r4.o
            r6 = 0
            if (r0 == 0) goto L81
            boolean r0 = r4.q
            if (r0 != 0) goto L81
            android.animation.ValueAnimator r0 = r4.r
            if (r0 == 0) goto L22
            r0.cancel()
        L22:
            int r0 = com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.z
            float r1 = (float) r0
            float r1 = r1 * r2
            r0 = 3
            r4.LIZLLL(r1, r0)
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r7 = 1
            if (r0 != 0) goto L81
            java.lang.String r1 = r4.l
            if (r1 == 0) goto Lc8
            X.0E4d r0 = r4.k
            java.util.List<com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem> r0 = r0.c
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem r0 = (com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem) r0
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.getPromotionId()
        L43:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc8
            r5 = 1
        L4a:
            java.lang.String r3 = r4.l
            if (r3 == 0) goto Lc3
            X.0E4d r0 = r4.k
            java.util.List<com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem> r1 = r0.c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            int r0 = r0 + (-2)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem r0 = (com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem) r0
            if (r0 == 0) goto L66
            java.lang.String r6 = r0.getPromotionId()
        L66:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r0 == 0) goto Lc3
            r0 = 1
        L6d:
            if (r5 != 0) goto L71
            if (r0 == 0) goto L81
        L71:
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r1 = r4.f
            X.0E4d r0 = r4.k
            java.util.List<com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem> r0 = r0.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            int r0 = r0 - r7
            r1.scrollToPosition(r0)
        L81:
            android.view.ViewGroup r0 = r4.e
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto Lb6
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lb6
            boolean r0 = androidx.core.view.ViewCompat.isLaidOut(r1)
            if (r0 == 0) goto Lba
            boolean r0 = r1.isLayoutRequested()
            if (r0 != 0) goto Lba
            int r0 = r1.getHeight()
            if (r0 <= 0) goto Lb6
            float r3 = (float) r10
            int r0 = r1.getHeight()
            int r0 = r0 - r10
            float r0 = (float) r0
            float r2 = r2 * r0
            float r3 = r3 + r2
            android.view.ViewGroup r2 = r4.e
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            int r0 = (int) r3
            r1.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        Lb6:
            r4.LJ(r9, r10)
            return
        Lba:
            X.0E4h r0 = new X.0E4h
            r0.<init>()
            r1.addOnLayoutChangeListener(r0)
            goto Lb6
        Lc3:
            r0 = 0
            goto L6d
        Lc5:
            r0 = r6
            goto L43
        Lc8:
            r5 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.AnchorV4MultiPdManager.LJII(float, int):void");
    }
}
