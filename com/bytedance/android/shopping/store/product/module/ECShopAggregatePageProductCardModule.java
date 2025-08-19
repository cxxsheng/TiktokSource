package com.bytedance.android.shopping.store.product.module;

import X.C605090NhY;
import X.C605160Nhf;
import X.C605600NiN;
import X.ViewOnClickListenerC605620NiP;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter;
import com.bytedance.android.ec.store.product.presenter.element.mainimage.ECProductCardMainImagePresenter;
import com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter;
import com.bytedance.android.ec.store.product.presenter.element.price.ECShopProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenter;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenterNew;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECAggregateDefaultCardGroupPresenter;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECFullDiscountProductCardGroupPresenter;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECLiveStoreProductCardGroupPresenter;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECShopClassificationProductCardGroupPresenter;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopAggregatePageProductCardModule extends ECProductCardModule {
    public final String b;
    public final int c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopAggregatePageProductCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        String str = this.b;
        if (Intrinsics.areEqual(str, AggregatePageTypes.CLASSIFICATION.getType())) {
            Fragment fragment = getUiManager().getFragment();
            if (fragment == null) {
                return null;
            }
            ECShopClassificationProductCardGroupPresenter eCShopClassificationProductCardGroupPresenter = new ECShopClassificationProductCardGroupPresenter(fragment, this.c);
            eCShopClassificationProductCardGroupPresenter.LLJJL(new C605600NiN(fragment));
            eCShopClassificationProductCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment));
            eCShopClassificationProductCardGroupPresenter.LLJJL(new C605090NhY(fragment));
            eCShopClassificationProductCardGroupPresenter.LLJJL(new ECShopProductCardPriceElementPresenterExp(fragment));
            eCShopClassificationProductCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenterNew(fragment));
            eCShopClassificationProductCardGroupPresenter.LLJJL(new C605160Nhf(fragment));
            return eCShopClassificationProductCardGroupPresenter;
        }
        if (Intrinsics.areEqual(str, AggregatePageTypes.LIVE_STORE.getType())) {
            final Fragment fragment2 = getUiManager().getFragment();
            if (fragment2 == null) {
                return null;
            }
            ECLiveStoreProductCardGroupPresenter eCLiveStoreProductCardGroupPresenter = new ECLiveStoreProductCardGroupPresenter(fragment2);
            eCLiveStoreProductCardGroupPresenter.LLJJL(new C605600NiN(fragment2));
            eCLiveStoreProductCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment2));
            eCLiveStoreProductCardGroupPresenter.LLJJL(new ECProductCardPriceInfoElementPresenter(fragment2) { // from class: X.0Niv

                /* renamed from: m, reason: collision with root package name */
                public final Lazy f1878m;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    LayoutTypes layoutType = LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                    super(fragment2, layoutType);
                    this.f1878m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(113));
                }

                @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
                public final void LLJLILLLLZIIL(PriceBuilder it, StoreV2ProductItemVO item) {
                    Drawable drawable;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Intrinsics.checkNotNullParameter(item, "item");
                    it.setPriceInFen(Long.valueOf(item.j));
                    it.setBasePriceTextSize(this.j);
                    it.setYuanSymbolMarginRight(this.k);
                    it.setYuanSymbolBold(false);
                    it.setSuffixText(item.h);
                    it.setSuffixTextBold(false);
                    it.setSuffixTextSizeRatio(0.64705884f);
                    it.setSuffixTextMarginLeft(this.l);
                    Integer num = item.i;
                    if (num != null && num.intValue() == 2) {
                        drawable = getQContext().context().getDrawable(R.drawable.__res_0x7f085a47);
                    } else {
                        drawable = null;
                    }
                    it.setYuanSymbolBold(true);
                    it.setPriceTypeface((Typeface) this.f1878m.getValue());
                    it.setSuffixAlignOffset(1.0f);
                    it.setSuffixTextIcon(drawable);
                }
            });
            eCLiveStoreProductCardGroupPresenter.LLJJL(new ViewOnClickListenerC605620NiP(fragment2));
            eCLiveStoreProductCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenter(fragment2));
            return eCLiveStoreProductCardGroupPresenter;
        }
        if (Intrinsics.areEqual(str, AggregatePageTypes.FULL_DISCOUNT.getType())) {
            final Fragment fragment3 = getUiManager().getFragment();
            if (fragment3 == null) {
                return null;
            }
            ECFullDiscountProductCardGroupPresenter eCFullDiscountProductCardGroupPresenter = new ECFullDiscountProductCardGroupPresenter(fragment3);
            eCFullDiscountProductCardGroupPresenter.LLJJL(new C605600NiN(fragment3));
            eCFullDiscountProductCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment3));
            eCFullDiscountProductCardGroupPresenter.LLJJL(new ECProductCardPriceInfoElementPresenter(fragment3) { // from class: X.0Niv

                /* renamed from: m, reason: collision with root package name */
                public final Lazy f1878m;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    LayoutTypes layoutType = LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                    Intrinsics.checkNotNullParameter(fragment3, "fragment");
                    Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                    super(fragment3, layoutType);
                    this.f1878m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(113));
                }

                @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
                public final void LLJLILLLLZIIL(PriceBuilder it, StoreV2ProductItemVO item) {
                    Drawable drawable;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Intrinsics.checkNotNullParameter(item, "item");
                    it.setPriceInFen(Long.valueOf(item.j));
                    it.setBasePriceTextSize(this.j);
                    it.setYuanSymbolMarginRight(this.k);
                    it.setYuanSymbolBold(false);
                    it.setSuffixText(item.h);
                    it.setSuffixTextBold(false);
                    it.setSuffixTextSizeRatio(0.64705884f);
                    it.setSuffixTextMarginLeft(this.l);
                    Integer num = item.i;
                    if (num != null && num.intValue() == 2) {
                        drawable = getQContext().context().getDrawable(R.drawable.__res_0x7f085a47);
                    } else {
                        drawable = null;
                    }
                    it.setYuanSymbolBold(true);
                    it.setPriceTypeface((Typeface) this.f1878m.getValue());
                    it.setSuffixAlignOffset(1.0f);
                    it.setSuffixTextIcon(drawable);
                }
            });
            eCFullDiscountProductCardGroupPresenter.LLJJL(new ViewOnClickListenerC605620NiP(fragment3));
            eCFullDiscountProductCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenter(fragment3));
            eCFullDiscountProductCardGroupPresenter.LLJJL(new ECProductCardAddCartElementPresenter(fragment3) { // from class: X.0Nhe
                @Override // com.bytedance.android.ec.store.product.presenter.element.addCart.ECProductCardAddCartElementPresenter
                public final boolean LLJLILLLLZIIL() {
                    C605550NiI c605550NiI;
                    String str2;
                    C605550NiI c605550NiI2;
                    StoreV2ProductItemVO storeV2ProductItemVO = this.f;
                    if (storeV2ProductItemVO != null) {
                        this.b.LIZLLL(storeV2ProductItemVO);
                    }
                    T t2 = this.f;
                    if (t2 != 0 && (c605550NiI = t2.y) != null && Intrinsics.areEqual(c605550NiI.LIZ, Boolean.TRUE)) {
                        T t3 = this.f;
                        if (t3 != 0 && (c605550NiI2 = t3.y) != null) {
                            str2 = c605550NiI2.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        ECToast.INSTANCE.showToast(getQContext().context(), str2, null);
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment3);
                    Intrinsics.checkNotNullParameter(fragment3, "fragment");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC605140Nhd
                public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
                    if (storeV2ProductItemVO != 0) {
                        this.f = storeV2ProductItemVO;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), this.g);
                    if (storeV2ProductItemVO != 0) {
                        this.f = storeV2ProductItemVO;
                        ImageView imageView = (ImageView) getQuery().find(R.id.y7d).view();
                        C605550NiI c605550NiI = storeV2ProductItemVO.y;
                        if (c605550NiI != null && Intrinsics.areEqual(c605550NiI.LIZ, Boolean.TRUE)) {
                            imageView.setBackgroundResource(R.drawable.__res_0x7f081af9);
                        } else {
                            imageView.setBackgroundResource(R.drawable.__res_0x7f081afa);
                        }
                        imageView.setVisibility(0);
                    }
                }
            });
            return eCFullDiscountProductCardGroupPresenter;
        }
        final Fragment fragment4 = getUiManager().getFragment();
        if (fragment4 == null) {
            return null;
        }
        ECAggregateDefaultCardGroupPresenter eCAggregateDefaultCardGroupPresenter = new ECAggregateDefaultCardGroupPresenter(fragment4);
        eCAggregateDefaultCardGroupPresenter.LLJJL(new C605600NiN(fragment4));
        eCAggregateDefaultCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment4));
        eCAggregateDefaultCardGroupPresenter.LLJJL(new ECProductCardPriceInfoElementPresenter(fragment4) { // from class: X.0Niv

            /* renamed from: m, reason: collision with root package name */
            public final Lazy f1878m;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                LayoutTypes layoutType = LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                Intrinsics.checkNotNullParameter(fragment4, "fragment");
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                super(fragment4, layoutType);
                this.f1878m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(113));
            }

            @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
            public final void LLJLILLLLZIIL(PriceBuilder it, StoreV2ProductItemVO item) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.checkNotNullParameter(item, "item");
                it.setPriceInFen(Long.valueOf(item.j));
                it.setBasePriceTextSize(this.j);
                it.setYuanSymbolMarginRight(this.k);
                it.setYuanSymbolBold(false);
                it.setSuffixText(item.h);
                it.setSuffixTextBold(false);
                it.setSuffixTextSizeRatio(0.64705884f);
                it.setSuffixTextMarginLeft(this.l);
                Integer num = item.i;
                if (num != null && num.intValue() == 2) {
                    drawable = getQContext().context().getDrawable(R.drawable.__res_0x7f085a47);
                } else {
                    drawable = null;
                }
                it.setYuanSymbolBold(true);
                it.setPriceTypeface((Typeface) this.f1878m.getValue());
                it.setSuffixAlignOffset(1.0f);
                it.setSuffixTextIcon(drawable);
            }
        });
        eCAggregateDefaultCardGroupPresenter.LLJJL(new ViewOnClickListenerC605620NiP(fragment4));
        eCAggregateDefaultCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenter(fragment4));
        return eCAggregateDefaultCardGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopAggregatePageProductCardModule(View itemView, String str, LayoutTypes layoutType, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.b = str;
        this.c = i;
    }
}
