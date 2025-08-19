package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.AbstractC605140Nhd;
import X.C357840Dtj;
import X.C596990NMw;
import X.C597190NNq;
import X.C597200NNr;
import X.C601730Nc8;
import X.C602430NdG;
import X.C604940NhJ;
import X.C605180Nhh;
import X.C605550NiI;
import X.C613590NvG;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import X.InterfaceC605530NiG;
import X.InterfaceC605730Nia;
import X.InterfaceC613620NvJ;
import X.ViewOnLayoutChangeListenerC605330Nhw;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.TagType;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenter;
import com.bytedance.android.shopping.store.slicecard.ShopSliceKey;
import com.bytedance.android.shopping.store.slicecard.ShopSliceUniqueId;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ShopSlicedProductCardPresenter extends AbstractC605140Nhd<C597200NNr> {
    public final SlcTemplateViewInfo h;
    public final ECStoreViewModel i;
    public String j;
    public ViewOnLayoutChangeListenerC605330Nhw k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        SlcTemplateViewInfo slcTemplateViewInfo;
        View view;
        SlcTemplateContext templateContext;
        super.onUnBind();
        SlcTemplateViewInfo slcTemplateViewInfo2 = this.h;
        if (slcTemplateViewInfo2 != null && (templateContext = slcTemplateViewInfo2.getTemplateContext()) != null) {
            templateContext.unregisterTemplateService(this.j);
        }
        if (this.k != null && (slcTemplateViewInfo = this.h) != null && (view = slcTemplateViewInfo.getView()) != null) {
            view.removeOnLayoutChangeListener(this.k);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Nhw] */
    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        C605550NiI c605550NiI;
        View view;
        View view2;
        View viewFindViewBySliceKey;
        SlcTemplateContext templateContext;
        SlcRenderContext renderContext;
        SlcTemplateContext templateContext2;
        final C597200NNr c597200NNr = (C597200NNr) storeV2ProductItemVO;
        if (c597200NNr != null) {
            Map<String, ? extends Object> mapLIZ = C597190NNq.LIZ(c597200NNr, this.i.tl1().LIZ());
            SlcTemplateViewInfo slcTemplateViewInfo = this.h;
            if (slcTemplateViewInfo != null) {
                slcTemplateViewInfo.setActionHandler((C601730Nc8) this.l.getValue());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ShopSliceUniqueId.SHOP_PRODUCT_CARD.getId());
            sb.append("_{data.productId}_");
            sb.append(c597200NNr.x);
            this.j = StringBuilderCache.release(sb);
            SlcTemplateViewInfo slcTemplateViewInfo2 = this.h;
            if (slcTemplateViewInfo2 != null && (templateContext2 = slcTemplateViewInfo2.getTemplateContext()) != null) {
                templateContext2.registerTemplateService(this.j, new InterfaceC613620NvJ() { // from class: com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenter$onElementBind$1$1
                    @Override // X.InterfaceC613620NvJ
                    public final C613590NvG LIZ(ECTagListDTO tagListVO) {
                        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
                        return null;
                    }

                    @Override // X.InterfaceC613620NvJ
                    public final LifecycleOwner getLifecycleOwner() {
                        return null;
                    }

                    @Override // X.InterfaceC613620NvJ
                    public final void LIZLLL(ECTagListView eCTagListView) {
                        List<ECTagContainerDTO> listEmptyList;
                        if (eCTagListView == null || (listEmptyList = eCTagListView.getVisibleTagList()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<String> listLIZIZ = C605180Nhh.LIZIZ(listEmptyList);
                        List<Map<String, String>> listLIZ = C605180Nhh.LIZ(listEmptyList);
                        ShopSlicedProductCardPresenter shopSlicedProductCardPresenter = this.LIZ;
                        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        C597200NNr c597200NNr2 = (C597200NNr) shopSlicedProductCardPresenter.f;
                        if (c597200NNr2 != null) {
                            shopSlicedProductCardPresenter.b.LJII(c597200NNr2, mapEmptyMap, listLIZIZ, listLIZ);
                        }
                    }

                    @Override // X.InterfaceC613620NvJ
                    public final void LIZIZ(ECTagListView eCTagListView, ECTagListDTO tagListVO) {
                        ECTagContainerDTO eCTagContainerDTO;
                        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
                        List<ECTagContainerDTO> tagContainers = tagListVO.getTagContainers();
                        if (tagContainers != null && (eCTagContainerDTO = (ECTagContainerDTO) CollectionsKt___CollectionsKt.firstOrNull((List) tagContainers)) != null && eCTagContainerDTO.getType() == TagType.SERVICE_TAG.getType() && eCTagListView != null) {
                            eCTagListView.setTagShowEventName("product_tag_show");
                        }
                    }

                    @Override // X.InterfaceC613620NvJ
                    public final C613590NvG LIZJ(ECTagListDTO tagListVO, View view3) {
                        Integer numValueOf;
                        String str;
                        Integer numSingleFormWidth;
                        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
                        LayoutTypes layoutTypesLJ = this.LIZ.a.LJ();
                        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
                        if (layoutTypesLJ == layoutTypes && tagListVO.singleFormWidth() != null && (numSingleFormWidth = tagListVO.singleFormWidth()) != null) {
                            numValueOf = Integer.valueOf(C357840Dtj.LIZ(numSingleFormWidth));
                        } else {
                            numValueOf = null;
                        }
                        ShopSlicedProductCardPresenter shopSlicedProductCardPresenter = this.LIZ;
                        shopSlicedProductCardPresenter.getClass();
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("page_name", "store_page");
                        pairArr[1] = TuplesKt.to("ecom_group_type", "product");
                        pairArr[2] = TuplesKt.to("ecom_entrance_form", "products");
                        if (shopSlicedProductCardPresenter.a.LJ() == layoutTypes) {
                            str = "single_product";
                        } else {
                            str = "double_product";
                        }
                        pairArr[3] = TuplesKt.to("product_form", str);
                        return new C613590NvG(null, numValueOf, MapsKt__MapsKt.mutableMapOf(pairArr), new ALambdaS288S0300000_14(this.LIZ, c597200NNr, view3, 26), this.LIZ.a.LJIIJ(), null, 97);
                    }
                });
            }
            SlcTemplateViewInfo slcTemplateViewInfo3 = this.h;
            if (slcTemplateViewInfo3 != null) {
                slcTemplateViewInfo3.bindData(mapLIZ, this.j);
            }
            this.k = new View.OnLayoutChangeListener() { // from class: X.0Nhw
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    View view4;
                    ShopSlicedProductCardPresenter shopSlicedProductCardPresenter = this.a;
                    StoreV2ProductItemVO storeV2ProductItemVO2 = shopSlicedProductCardPresenter.f;
                    if (storeV2ProductItemVO2 != null) {
                        shopSlicedProductCardPresenter.b.LJ(storeV2ProductItemVO2);
                    }
                    SlcTemplateViewInfo slcTemplateViewInfo4 = this.a.h;
                    if (slcTemplateViewInfo4 != null && (view4 = slcTemplateViewInfo4.getView()) != null) {
                        view4.removeOnLayoutChangeListener(this.a.k);
                    }
                }
            };
            SlcTemplateViewInfo slcTemplateViewInfo4 = this.h;
            if (slcTemplateViewInfo4 != null && (view2 = slcTemplateViewInfo4.getView()) != null) {
                view2.addOnLayoutChangeListener(this.k);
                this.a.LIZLLL();
                InterfaceC605120Nhb interfaceC605120Nhb = this.a;
                SlcTemplateViewInfo slcTemplateViewInfo5 = this.h;
                if (slcTemplateViewInfo5 != null && (templateContext = slcTemplateViewInfo5.getTemplateContext()) != null && (renderContext = templateContext.getRenderContext()) != null) {
                    viewFindViewBySliceKey = renderContext.findViewBySliceKey(view2, ShopSliceKey.PRODUCT_COVER.getKey());
                } else {
                    viewFindViewBySliceKey = null;
                }
                interfaceC605120Nhb.LJII(viewFindViewBySliceKey);
            } else {
                this.a.LJII(null);
            }
            C604940NhJ c604940NhJ = this.e;
            if (c604940NhJ != null) {
                c604940NhJ.LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC605730Nia.class), new InterfaceC605730Nia() { // from class: X.0NiB
                    @Override // X.InterfaceC605730Nia
                    public final String LIZIZ() {
                        List<String> list;
                        T t2 = this.LIZ.f;
                        if (t2 != 0 && (list = t2.f) != null) {
                            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        }
                        return null;
                    }
                });
            }
            SlcTemplateViewInfo slcTemplateViewInfo6 = this.h;
            if (slcTemplateViewInfo6 != null && (view = slcTemplateViewInfo6.getView()) != null) {
                this.a.LJII(this.h.getTemplateContext().getRenderContext().findViewBySliceKey(view, ShopSliceKey.PRODUCT_COVER.getKey()));
            } else {
                this.a.LJII(null);
            }
            T t2 = this.f;
            if (t2 != 0 && (c605550NiI = t2.y) != null && Intrinsics.areEqual(c605550NiI.LIZLLL, Boolean.TRUE)) {
                InterfaceC605310Nhu interfaceC605310Nhu = this.b;
                StoreV2ProductItemVO storeV2ProductItemVO2 = this.f;
                Intrinsics.checkNotNull(storeV2ProductItemVO2);
                interfaceC605310Nhu.LIZJ(storeV2ProductItemVO2);
            }
            StoreV2ProductItemVO storeV2ProductItemVO3 = this.f;
            if (storeV2ProductItemVO3 != null && storeV2ProductItemVO3.u != null) {
                InterfaceC605310Nhu interfaceC605310Nhu2 = this.b;
                Intrinsics.checkNotNull(storeV2ProductItemVO3);
                interfaceC605310Nhu2.LJIIIZ(storeV2ProductItemVO3);
            }
            C604940NhJ c604940NhJ2 = this.e;
            if (c604940NhJ2 != null) {
                c604940NhJ2.LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC605530NiG.class), new InterfaceC605530NiG() { // from class: X.0Nhy
                    @Override // X.InterfaceC605530NiG
                    public final void LIZ(Map<String, ? extends Object> dataCtx) {
                        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                        ShopSlicedProductCardPresenter shopSlicedProductCardPresenter = this.LIZ;
                        SlcTemplateViewInfo slcTemplateViewInfo7 = shopSlicedProductCardPresenter.h;
                        if (slcTemplateViewInfo7 != null) {
                            slcTemplateViewInfo7.bindData(dataCtx, shopSlicedProductCardPresenter.j);
                        }
                    }
                });
            }
            C602430NdG<C596990NMw> c602430NdGLJIIL = this.a.LJIIL();
            if (c602430NdGLJIIL != null) {
                c602430NdGLJIIL.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 233), false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSlicedProductCardPresenter(Fragment fragment, SlcTemplateViewInfo slcTemplateViewInfo, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.h = slcTemplateViewInfo;
        this.i = storeViewModel;
        this.j = "";
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 460));
    }
}
