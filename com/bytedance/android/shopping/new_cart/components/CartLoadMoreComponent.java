package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C347240Dcd;
import X.C357840Dtj;
import X.C359020Dvd;
import X.C359900Dx3;
import X.C360400Dxr;
import X.C360930Dyi;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.android.shopping.new_cart.widgets.LoadMoreFooterView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartLoadMoreComponent extends AbstractC360950Dyk {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C360930Dyi LIZIZ;
    public boolean LIZJ;
    public final CartViewModel LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public boolean LJIIIZ;

    public final CartBodyComponent LJIIL() {
        return (CartBodyComponent) this.LJIIIIZZ.getValue();
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        this.LIZLLL.d.observe(LJ(), new C359020Dvd(new ALambdaS891S0100000_7(this, 413)));
        this.LIZLLL.f.observe(LJ(), new C359020Dvd(new ALambdaS891S0100000_7(this, 414)));
    }

    public final void LJIILL() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        CartGULView gul;
        LoadMoreFooterView loadMoreFooterViewLJIILIIL;
        ViewGroup.LayoutParams layoutParams;
        this.LJIIIZ = false;
        CartBodyComponent cartBodyComponentLJIIL = LJIIL();
        if (cartBodyComponentLJIIL != null && (loadMoreFooterViewLJIILIIL = cartBodyComponentLJIIL.LJIILIIL()) != null && (layoutParams = loadMoreFooterViewLJIILIIL.getLayoutParams()) != null) {
            layoutParams.height = 0;
        }
        CartBodyComponent cartBodyComponentLJIIL2 = LJIIL();
        if (cartBodyComponentLJIIL2 != null && (cartLinkedScrollViewV2 = cartBodyComponentLJIIL2.LIZJ) != null && (gul = cartLinkedScrollViewV2.getGul()) != null) {
            gul.LIZJ();
        }
        CartBodyComponent cartBodyComponentLJIIL3 = LJIIL();
        if (cartBodyComponentLJIIL3 != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponentLJIIL3.LJIILJJIL()) != null) {
            cartLinkedScrollViewV2LJIILJJIL.requestLayout();
        }
    }

    public final void LJIILJJIL() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        CartGULView gul;
        LoadMoreFooterView loadMoreFooterViewLJIILIIL;
        ViewGroup.LayoutParams layoutParams;
        this.LJIIIZ = true;
        CartBodyComponent cartBodyComponentLJIIL = LJIIL();
        if (cartBodyComponentLJIIL != null && (loadMoreFooterViewLJIILIIL = cartBodyComponentLJIIL.LJIILIIL()) != null && (layoutParams = loadMoreFooterViewLJIILIIL.getLayoutParams()) != null) {
            layoutParams.height = C357840Dtj.LIZIZ(70);
        }
        CartBodyComponent cartBodyComponentLJIIL2 = LJIIL();
        if (cartBodyComponentLJIIL2 != null && (cartLinkedScrollViewV2 = cartBodyComponentLJIIL2.LIZJ) != null && (gul = cartLinkedScrollViewV2.getGul()) != null) {
            gul.LIZLLL();
        }
        CartBodyComponent cartBodyComponentLJIIL3 = LJIIL();
        if (cartBodyComponentLJIIL3 != null && (cartLinkedScrollViewV2LJIILJJIL = cartBodyComponentLJIIL3.LJIILJJIL()) != null) {
            cartLinkedScrollViewV2LJIILJJIL.requestLayout();
        }
    }

    public final void LJIILLIIL(boolean z) {
        if (z && !this.LJII) {
            this.LIZLLL.Zk1("cart_load_more_event", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_type", "show_load_more_footer")));
        }
        this.LJII = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLoadMoreComponent(C360930Dyi objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = true;
        this.LIZLLL = this.LIZ.LIZ;
        this.LJFF = true;
        this.LJI = ECSettingKeys.INSTANCE.getCART_LIST_AUTO_LOAD_MORE();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 619));
        this.LJIIIZ = true;
        new Rect();
    }

    public final void LJIILIIL(CartLinkedScrollViewV2 linkedScrollView, boolean z, LoadMoreFooterView footerView) {
        int itemCount;
        RecyclerView.LayoutManager layoutManager;
        int iFindLastCompletelyVisibleItemPosition;
        int iLIZIZ;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        if (footerView.getGlobalVisibleRect(new Rect())) {
            LJIILLIIL(true);
        }
        if (this.LJ || !Intrinsics.areEqual(C359900Dx3.LIZ(this.LIZIZ.LIZIZ.LIZ.invoke(), Boolean.FALSE), Boolean.TRUE)) {
            return;
        }
        RecyclerView cartRev = linkedScrollView.getCartRev();
        if (cartRev != null && (adapter = cartRev.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        RecyclerView cartRev2 = linkedScrollView.getCartRev();
        if (cartRev2 != null) {
            layoutManager = cartRev2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        } else {
            iFindLastCompletelyVisibleItemPosition = 0;
        }
        C347240Dcd c347240DcdLJIIJJI = ECSettingKeys.getEC_CART_CONFIG().LJIIJJI();
        if (c347240DcdLJIIJJI != null) {
            iLIZIZ = c347240DcdLJIIJJI.LIZIZ();
        } else {
            iLIZIZ = 4;
        }
        if ((this.LJFF && iFindLastCompletelyVisibleItemPosition + iLIZIZ >= itemCount) || (z && !linkedScrollView.canScrollVertically(1))) {
            this.LIZLLL.Zk1("pull_load_more", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", Integer.valueOf((!linkedScrollView.canScrollVertically(1) ? 1 : 0) ^ 1))));
            RecyclerView cartRev3 = linkedScrollView.getCartRev();
            if (cartRev3 != null && cartRev3.getContext() != null) {
                this.LIZLLL.Zk1("cart_load_more_event", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_type", "do_load_more")));
                this.LIZLLL.bl1("load_more", null, false);
            }
        }
    }
}
