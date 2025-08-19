package com.bytedance.android.shopping.store.home.presenter;

import X.C598120NRf;
import X.C602430NdG;
import X.InterfaceC602060Ncf;
import X.InterfaceC602070Ncg;
import X.InterpolatorC616690O0q;
import X.RunnableC602470NdK;
import Y.AObjectS152S0100000_14;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.ec.store.view.ECShopLabelTextView;
import com.bytedance.android.shopping.store.home.entity.CartCtrlInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.entity.ShopCartStatus;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatCartEntryPresenterV2;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopFloatCartEntryPresenterV2 extends ECShopAbsFloatPresenter {
    public final Lazy g;
    public final long h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7227m;
    public final Lazy n;
    public RunnableC602470NdK o;
    public ECShopCartInfo p;
    public boolean q;
    public AnimationStatus r;
    public float s;

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602060Ncf U() {
        return new InterfaceC602060Ncf() { // from class: X.0NdJ
            @Override // X.InterfaceC602060Ncf
            public final void onHidden() {
            }

            @Override // X.InterfaceC602060Ncf
            public final void LIZ() {
                Map<String, String> logExtra;
                Integer shopCartStatus;
                CartCtrlInfo cartCtrlInfo;
                ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2 = this.LIZ;
                if (!eCShopFloatCartEntryPresenterV2.q) {
                    ECStoreViewModel eCStoreViewModelE0 = eCShopFloatCartEntryPresenterV2.e0();
                    ECShopCartInfo eCShopCartInfo = this.LIZ.p;
                    if (eCShopCartInfo != null) {
                        logExtra = eCShopCartInfo.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("page_name", "store_page");
                    pairArr[1] = TuplesKt.to("store_type", "shop");
                    pairArr[2] = TuplesKt.to("click_area", "icon");
                    pairArr[3] = TuplesKt.to("author_id", this.LIZ.e0().f.getStoreAccountParam().getUserId());
                    pairArr[4] = TuplesKt.to("shop_id", this.LIZ.e0().f.getShopId());
                    pairArr[5] = TuplesKt.to("sec_shop_id", this.LIZ.e0().f.getSecShopId());
                    C602500NdN c602500NdN = ShopCartStatus.Companion;
                    ECShopCartInfo eCShopCartInfo2 = this.LIZ.p;
                    if (eCShopCartInfo2 != null && (cartCtrlInfo = eCShopCartInfo2.getCartCtrlInfo()) != null) {
                        shopCartStatus = cartCtrlInfo.getShopCartStatus();
                    } else {
                        shopCartStatus = null;
                    }
                    c602500NdN.getClass();
                    pairArr[6] = TuplesKt.to("cart_status", C602500NdN.LIZ(shopCartStatus));
                    eCStoreViewModelE0.doEventAction("show_cart_entrance", logExtra, pairArr);
                }
                ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV22 = this.LIZ;
                eCShopFloatCartEntryPresenterV22.q = true;
                RunnableC602470NdK runnableC602470NdK = eCShopFloatCartEntryPresenterV22.o;
                if (runnableC602470NdK != null) {
                    runnableC602470NdK.run();
                }
                this.LIZ.o = null;
            }

            @Override // X.InterfaceC602060Ncf
            public final void onClick() {
                Integer shopCartStatus;
                CartCtrlInfo cartCtrlInfo;
                ECStoreViewModel eCStoreViewModelE0 = this.LIZ.e0();
                Pair<String, String>[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("page_name", "store_page");
                pairArr[1] = TuplesKt.to("store_type", "shop");
                pairArr[2] = TuplesKt.to("click_area", "icon");
                pairArr[3] = TuplesKt.to("author_id", this.LIZ.e0().f.getStoreAccountParam().getUserId());
                pairArr[4] = TuplesKt.to("shop_id", this.LIZ.e0().f.getShopId());
                pairArr[5] = TuplesKt.to("sec_shop_id", this.LIZ.e0().f.getSecShopId());
                C602500NdN c602500NdN = ShopCartStatus.Companion;
                ECShopCartInfo eCShopCartInfo = this.LIZ.p;
                if (eCShopCartInfo != null && (cartCtrlInfo = eCShopCartInfo.getCartCtrlInfo()) != null) {
                    shopCartStatus = cartCtrlInfo.getShopCartStatus();
                } else {
                    shopCartStatus = null;
                }
                c602500NdN.getClass();
                pairArr[6] = TuplesKt.to("cart_status", C602500NdN.LIZ(shopCartStatus));
                eCStoreViewModelE0.doEventAction("click_cart_entrance", pairArr);
            }
        };
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602070Ncg V() {
        return new InterfaceC602070Ncg() { // from class: X.0Nbi
            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Pair<Integer, Integer>> LIZ() {
                return this.LIZ.e0().n4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Integer> LIZIZ() {
                return this.LIZ.e0().p4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Float> LIZLLL() {
                return this.LIZ.e0().C1;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<StoreCartEntryConfig> LJ() {
                return this.LIZ.e0().x;
            }

            @Override // X.InterfaceC602070Ncg
            public final void LIZJ(LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount) {
                this.LIZ.e0().w4.setValue(new WeakReference<>(lottieAnimationViewWithPlayCount));
            }

            @Override // X.InterfaceC602070Ncg
            public final void LJFF(View view) {
                this.LIZ.e0().v4.setValue(new WeakReference<>(view));
            }
        };
    }

    public final ECShopLabelTextView c0() {
        return (ECShopLabelTextView) this.k.getValue();
    }

    public final View d0() {
        return (View) this.n.getValue();
    }

    public final ECStoreViewModel e0() {
        return (ECStoreViewModel) this.g.getValue();
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final boolean T() {
        C598120NRf c598120NRf = e0().W;
        if (c598120NRf == null) {
            return false;
        }
        if ((!c598120NRf.LJIIIIZZ() && !c598120NRf.LJI()) || c598120NRf.LIZLLL == TabEnum.MOMENTS_TAB.getType()) {
            return false;
        }
        return true;
    }

    public final void b0() {
        c0().setVisibility(0);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c0(), PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC616690O0q(2.366f));
        objectAnimatorOfPropertyValuesHolder.setDuration(343L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final void Z(int i) {
        if (i == 0) {
            W().LJFF(getView());
            W().LIZJ((LottieAnimationViewWithPlayCount) this.j.getValue());
        } else {
            W().LJFF(null);
            W().LIZJ(null);
        }
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C602430NdG<StoreCartEntryConfig> c602430NdGLJ = W().LJ();
        if (c602430NdGLJ != null) {
            c602430NdGLJ.LIZIZ(X(), new AObjectS152S0100000_14(this, 47), false);
        }
        e0().v.LIZIZ(X(), new AObjectS152S0100000_14(this, 48), false);
        Y();
    }

    public ECShopFloatCartEntryPresenterV2(Fragment fragment) {
        super(fragment);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(fragment, this, 88));
        this.h = 200L;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 388));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 386));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 387));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 391));
        this.f7227m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 389));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 390));
        this.r = AnimationStatus.DEFAULT;
        this.s = DimensUtilKt.getDpFloat(20);
    }
}
