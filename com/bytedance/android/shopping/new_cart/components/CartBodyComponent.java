package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C358620Duz;
import X.C360400Dxr;
import X.C360930Dyi;
import X.InterfaceC360590DyA;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.eventcenter.event.ScrollMode;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.android.shopping.new_cart.widgets.CartRefreshHeadView;
import com.bytedance.android.shopping.new_cart.widgets.LoadMoreFooterView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartSwipeNestRefreshLayoutV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class CartBodyComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public final CartLinkedScrollViewV2 LIZJ;
    public final List<InterfaceC360590DyA> LIZLLL;
    public final CartSwipeNestRefreshLayoutV2 LJ;

    public final CartLinkedScrollViewV2 LJIILJJIL() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        Intrinsics.checkNotNull(cartLinkedScrollViewV2, "null cannot be cast to non-null type com.bytedance.android.shopping.new_cart.widgets.ICartLinkedScrollViewBase");
        return cartLinkedScrollViewV2;
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.setCartObjectContainer(this.LIZIZ);
        }
    }

    public final LoadMoreFooterView LJIILIIL() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null) {
            return cartLinkedScrollViewV2.getLoadingFooter();
        }
        return null;
    }

    public final RecyclerView LJIILL() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null) {
            return cartLinkedScrollViewV2.getYataBody();
        }
        return null;
    }

    @Override // X.AbstractC360950Dyk
    public final void LJII() {
        CartGULView gul;
        IECLiveHybridComponent iECLiveHybridComponent;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null && (gul = cartLinkedScrollViewV2.getGul()) != null && (iECLiveHybridComponent = gul.h) != null) {
            iECLiveHybridComponent.release();
        }
    }

    @Override // X.AbstractC360950Dyk
    public final void LJIIIIZZ() {
        if (ECSettingKeys.INSTANCE.getYATA_CART_GUL_EXPOSURE()) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LIZJ(this.LIZ.LIZ, "onPause", new Runnable() { // from class: X.0Dy2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    CartGULView gul;
                    CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.a.LIZJ;
                    if (cartLinkedScrollViewV2 != null && (gul = cartLinkedScrollViewV2.getGul()) != null) {
                        gul.LIZIZ(false);
                    }
                }
            }, null);
        }
    }

    @Override // X.AbstractC360950Dyk
    public final void LJIIIZ() throws JSONException {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        CartGULView gul;
        if (ECSettingKeys.INSTANCE.getYATA_CART_GUL_EXPOSURE() && (cartLinkedScrollViewV2 = this.LIZJ) != null && (gul = cartLinkedScrollViewV2.getGul()) != null) {
            gul.LIZIZ(true);
        }
    }

    public final void LJIIL() {
        CartSwipeNestRefreshLayoutV2 cartSwipeNestRefreshLayoutV2 = this.LJ;
        if (cartSwipeNestRefreshLayoutV2 != null) {
            cartSwipeNestRefreshLayoutV2.f = false;
            CartLinkedScrollViewV2 cartLinkedScrollViewV2 = cartSwipeNestRefreshLayoutV2.e;
            if (cartLinkedScrollViewV2 != null && ((int) cartLinkedScrollViewV2.getTranslationY()) > 0) {
                cartSwipeNestRefreshLayoutV2.LJFF(false);
            }
        }
    }

    public final void LJIIZILJ() {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.p.stopScroll();
            RecyclerView gULRecyclerView = cartLinkedScrollViewV2.q.getGULRecyclerView();
            if (gULRecyclerView != null) {
                gULRecyclerView.stopScroll();
            }
            cartLinkedScrollViewV2.scrollTo(0, 0);
            RecyclerView gULRecyclerView2 = cartLinkedScrollViewV2.q.getGULRecyclerView();
            if (gULRecyclerView2 != null) {
                gULRecyclerView2.scrollToPosition(0);
            }
            cartLinkedScrollViewV2.p.scrollToPosition(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartBodyComponent(C360930Dyi objectContainer) {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        View view;
        Fragment fragment;
        View view2;
        CartSwipeNestRefreshLayoutV2 cartSwipeNestRefreshLayoutV2;
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        NewCartActivity newCartActivity = this.LIZ.LJFF;
        CartSwipeNestRefreshLayoutV2 cartSwipeNestRefreshLayoutV22 = null;
        if (newCartActivity == null || (cartLinkedScrollViewV2 = (CartLinkedScrollViewV2) newCartActivity.findViewById(R.id.oxg)) == null) {
            Fragment fragment2 = this.LIZ.LIZJ;
            if (fragment2 != null && (view = fragment2.getView()) != null) {
                cartLinkedScrollViewV2 = (CartLinkedScrollViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oxg);
            } else {
                cartLinkedScrollViewV2 = null;
            }
        }
        this.LIZJ = cartLinkedScrollViewV2;
        this.LIZLLL = new ArrayList();
        NewCartActivity newCartActivity2 = this.LIZ.LJFF;
        if ((newCartActivity2 != null && (cartSwipeNestRefreshLayoutV2 = (CartSwipeNestRefreshLayoutV2) newCartActivity2.findViewById(R.id.c6w)) != null) || ((fragment = this.LIZ.LIZJ) != null && (view2 = fragment.getView()) != null && (cartSwipeNestRefreshLayoutV2 = (CartSwipeNestRefreshLayoutV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c6w)) != null)) {
            cartSwipeNestRefreshLayoutV2.setHeaderView((CartRefreshHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cartSwipeNestRefreshLayoutV2, R.id.u73));
            cartSwipeNestRefreshLayoutV2.setBodyView(cartLinkedScrollViewV2);
            cartSwipeNestRefreshLayoutV2.setOnRefreshListener(new ALambdaS838S0100000_7(this, 615));
            cartSwipeNestRefreshLayoutV22 = cartSwipeNestRefreshLayoutV2;
        }
        this.LJ = cartSwipeNestRefreshLayoutV22;
    }

    public final void LJIILLIIL(int i, ScrollMode scrollMode) {
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(scrollMode, "scrollMode");
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.LIZJ;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.LIZIZ();
            int i2 = C358620Duz.LIZ[scrollMode.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        cartLinkedScrollViewV2.p.scrollToPosition(i);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                RecyclerView.LayoutManager layoutManager = cartLinkedScrollViewV2.p.getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager2 = (LinearLayoutManager) layoutManager) == null) {
                    return;
                }
                linearLayoutManager2.scrollToPositionWithOffset(i, 300);
                return;
            }
            RecyclerView.LayoutManager layoutManager2 = cartLinkedScrollViewV2.p.getLayoutManager();
            if (!(layoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager2) == null) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(i, 10);
        }
    }
}
