package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.AbstractC605080NhX;
import X.C0NVU;
import X.C0NY9;
import X.C2062907vs;
import X.C337620D5h;
import X.C599500NWn;
import X.C604700Ngv;
import X.C604840Nh9;
import X.C604860NhB;
import X.C605040NhT;
import X.C605430Ni6;
import X.C605560NiJ;
import X.InterfaceC604800Nh5;
import X.InterfaceC605120Nhb;
import X.InterfaceC605270Nhq;
import X.InterfaceC605310Nhu;
import X.InterfaceC605340Nhx;
import X.InterfaceC605490NiC;
import X.InterfaceC605570NiK;
import X.InterfaceC605730Nia;
import X.InterfaceC605890Niq;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.preload.ShopImagePreloadConfig;
import com.bytedance.android.ec.store.product.OneFrameAsyncTask;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.dto.MarketingDataDTO;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.actionhandler.AddProductActionHandler;
import com.bytedance.android.shopping.store.hybridproduct.actionhandler.ProductSubscribeActionHandler;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECShopSlcProductCardGroupPresenter extends AbstractC605080NhX {
    public static final Lazy<ShopImagePreloadConfig> v = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(411));
    public final ECStoreViewModel j;
    public final Map<String, Object> k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<Map<String, String>> f7263m;
    public View n;
    public final Lazy o;
    public final Lazy p;
    public final Map<String, Object> q;
    public final ECShopSlcProductCardGroupPresenter$adapter$1 r;
    public final C604840Nh9 s;

    /* renamed from: t, reason: collision with root package name */
    public final StoreEventReporter f7264t;
    public final ECShopSlcProductCardGroupPresenter$actionHandler$1 u;

    public final class StoreEventReporter implements InterfaceC605270Nhq {
        public final Lazy LIZ;
        public final Set<EventTags> LIZIZ;

        @Override // X.InterfaceC605270Nhq
        public final Set<EventTags> LIZ() {
            return this.LIZIZ;
        }

        public StoreEventReporter() {
            Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(412));
            this.LIZ = lazy;
            this.LIZIZ = (Set) lazy.getValue();
        }

        @Override // X.InterfaceC605270Nhq
        public final void LIZIZ(StoreV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
            Map<String, ? extends Object> mapPlus;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            if (ECShopSlcProductCardGroupPresenter.this.LLLI().f.isPreview() || ECShopSlcProductCardGroupPresenter.this.LLLI().l.contains(item.a)) {
                return;
            }
            ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter = ECShopSlcProductCardGroupPresenter.this;
            eCShopSlcProductCardGroupPresenter.getClass();
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopSlcProductCardGroupPresenter.LLLI().f.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                C0NY9 c0ny9 = new C0NY9();
                c0ny9.LIZ = item.o;
                c0ny9.LIZIZ = item.w;
                c599500NWnLIZ.LJIL(c0ny9);
            }
            Map<String, String> mapLLLFF = ECShopSlcProductCardGroupPresenter.this.LLLFF("show_product", item);
            if (mapLLLFF == null || (mapPlus = MapsKt__MapsKt.plus(mapLLLFF, eventParams)) == null) {
                mapPlus = eventParams;
            }
            ECShopSlcProductCardGroupPresenter.this.q.putAll(eventParams);
            C604700Ngv.LIZLLL(ECShopSlcProductCardGroupPresenter.this.getView(), ECShopSlcProductCardGroupPresenter.this.LLL(item), item, mapPlus, ECShopSlcProductCardGroupPresenter.this.LLLI());
            ECShopSlcProductCardGroupPresenter.this.LLLI().l.add(item.a);
        }
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC604800Nh5 LLJL() {
        return this.u;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.s;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.r;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605270Nhq LLJLLL() {
        return this.f7264t;
    }

    @Override // X.AbstractC605080NhX, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public final ECShopHybridProductViewModel LLLI() {
        return (ECShopHybridProductViewModel) this.p.getValue();
    }

    public final void LLJZ() {
        LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount;
        String strLIZIZ;
        WeakReference<LottieAnimationViewWithPlayCount> weakReference = LLLI().u;
        if (weakReference != null && (lottieAnimationViewWithPlayCount = weakReference.get()) != null) {
            InterfaceC605890Niq interfaceC605890Niq = this.i.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC605730Nia.class));
            if (!(interfaceC605890Niq instanceof InterfaceC605730Nia)) {
                interfaceC605890Niq = null;
            }
            InterfaceC605730Nia interfaceC605730Nia = (InterfaceC605730Nia) interfaceC605890Niq;
            if (interfaceC605730Nia != null && (strLIZIZ = interfaceC605730Nia.LIZIZ()) != null) {
                View view = this.n;
                int i = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZ(getQContext().context(), strLIZIZ, view, lottieAnimationViewWithPlayCount);
            }
        }
    }

    public final String LLLII() {
        String str;
        String str2;
        String entranceLocation;
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[9];
        String storeSourcePage = LLLI().f.getStoreSourcePage();
        String str3 = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = LLLI().f.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = LLLI().f.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("enter_from", LLLI().f.getEnterFrom());
        String tempId = LLLI().f.getTempId();
        if (tempId == null) {
            tempId = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
        String materialId = LLLI().f.getProductBasicRequestParam().getMaterialId();
        if (materialId != null) {
            str3 = materialId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("customer_id", str3);
        LayoutTypes value = LLLI().k.getValue();
        if (value != null && C605040NhT.LIZ[value.ordinal()] == 1) {
            str = "single_product";
        } else {
            str = "double_product";
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_form", str);
        if (LLLI().bl1()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("is_discount_selected", str2);
        if (Intrinsics.areEqual(LLLI().f.getShareContent(), "shop")) {
            entranceLocation = "share_alert";
        } else {
            entranceLocation = LLLI().f.getEntranceLocation();
        }
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String LLL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.r.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            str = "a1.b6269.c2429.d00357";
        } else {
            str = "a1.b6269.c2429.d3147";
        }
        sb.append(str);
        sb.append("_i");
        sb.append(storeV2ProductItemVO.x + 1);
        return StringBuilderCache.release(sb);
    }

    public final String LLLFFI(StoreV2ProductItemVO storeV2ProductItemVO) {
        List<C605560NiJ> listLIZIZ;
        C2062907vs c2062907vs = storeV2ProductItemVO.K;
        if (c2062907vs != null && (listLIZIZ = c2062907vs.LIZIZ()) != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(listLIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(168), 30, null);
        }
        return null;
    }

    public final String LLLFZ(StoreV2ProductItemVO storeV2ProductItemVO) {
        String transMeta;
        MarketingDataDTO marketingDataDTO = storeV2ProductItemVO.E;
        if (marketingDataDTO != null) {
            transMeta = marketingDataDTO.getTransMeta();
        } else {
            transMeta = null;
        }
        if (C337620D5h.LIZJ(transMeta)) {
            return "return_coin";
        }
        LLLI().getClass();
        LLLI().getClass();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "live_product";
        }
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "living_product";
        }
        return "101";
    }

    public final void LLJZIJLIL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        String str2;
        String entranceLocation;
        String str3 = LLLI().f7258t;
        if (!(!StringsKt__StringsKt.isBlank(str3)) || str3 == null) {
            if (Intrinsics.areEqual(LLLI().f.getPageName(), "classification_secondary_page")) {
                str3 = "classification";
            } else if (LLLI().f.getProductBasicRequestParam().isCustom()) {
                str3 = "featured";
            } else {
                str3 = "products";
            }
        }
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[10];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_type", "shop");
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", str3);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", "101");
        LayoutTypes value = LLLI().k.getValue();
        if (value != null && C605040NhT.LIZ[value.ordinal()] == 1) {
            str = "single_product";
        } else {
            str = "double_product";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("product_form", str);
        if (LLLI().bl1()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("is_discount_selected", str2);
        if (Intrinsics.areEqual(LLLI().f.getShareContent(), "shop")) {
            entranceLocation = "share_alert";
        } else {
            entranceLocation = LLLI().f.getEntranceLocation();
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
        String storeSourcePage = LLLI().f.getStoreSourcePage();
        String str4 = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = LLLI().f.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = LLLI().f.getStoreGroupType();
        if (storeGroupType != null) {
            str4 = storeGroupType;
        }
        jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", str4);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LLLI().doEventAction("click_add_to_cart", C604860NhB.LIZLLL(storeV2ProductItemVO), TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), TuplesKt.to("bst_group_type", "product"));
        LLLI().doEventAction("add_to_cart_click", LLLFF("click_product", storeV2ProductItemVO), new Pair[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Nh9] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter$actionHandler$1] */
    public ECShopSlcProductCardGroupPresenter(final Fragment fragment, ECStoreViewModel eCStoreViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = eCStoreViewModel;
        this.k = new LinkedHashMap();
        this.l = new LinkedHashSet();
        this.f7263m = new LinkedHashSet();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(413));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 459));
        this.q = new LinkedHashMap();
        this.r = new ECShopSlcProductCardGroupPresenter$adapter$1(this);
        this.s = new InterfaceC605310Nhu() { // from class: X.0Nh9
            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LLJZIJLIL(item);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LLLI().doEventAction("add_to_cart_show", this.LLLFF("show_product", item), new Pair[0]);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(final StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                final ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter = this;
                if (eCShopSlcProductCardGroupPresenter.f7264t instanceof ECShopSlcProductCardGroupPresenter.StoreEventReporter) {
                    OneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0NhI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter2 = eCShopSlcProductCardGroupPresenter;
                            Map<String, Object> map = eCShopSlcProductCardGroupPresenter2.k;
                            map.put("tag_code_list", eCShopSlcProductCardGroupPresenter2.l);
                            map.put("highlight_tag_code", ECHybridGsonUtilKt.toJSONString(eCShopSlcProductCardGroupPresenter2.f7263m));
                            eCShopSlcProductCardGroupPresenter.f7264t.LIZIZ(item, CollectionsKt__CollectionsKt.emptyList(), eCShopSlcProductCardGroupPresenter.k);
                        }
                    });
                    return;
                }
                Map<String, Object> map = eCShopSlcProductCardGroupPresenter.k;
                map.put("tag_code_list", eCShopSlcProductCardGroupPresenter.l);
                map.put("highlight_tag_code", ECHybridGsonUtilKt.toJSONString(eCShopSlcProductCardGroupPresenter.f7263m));
                this.f7264t.LIZIZ(item, CollectionsKt__CollectionsKt.emptyList(), this.k);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJFF(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LLLI().doEventAction("add_cart_toast_show", C604860NhB.LIZLLL(item), TuplesKt.to("page_name", "store_page"), TuplesKt.to("ecom_group_type", "product_card"), TuplesKt.to("bst_group_type", "product"));
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLLI = this.LLLI();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("module_name", "101");
                String str = item.a;
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("element_id", str);
                eCShopHybridProductViewModelLLLI.doEventAction("show_ecom_element", MapsKt__MapsKt.mutableMapOf(pairArr), new Pair[0]);
            }

            /* JADX WARN: Removed duplicated region for block: B:197:0x0584  */
            @Override // X.InterfaceC605310Nhu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO r46) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1468
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C604840Nh9.LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO):void");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJI(StoreV2ProductItemVO item, int i) {
                int i2;
                String str;
                String strLIZIZ;
                List<C605560NiJ> listLIZIZ;
                C605560NiJ c605560NiJ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LLLI().s.add(item.a);
                EventBusWrapper.post(new C0NJP());
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLLI = this.LLLI();
                Pair<String, String>[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("product_id", item.a);
                LayoutTypes value = this.LLLI().k.getValue();
                if (value == null) {
                    i2 = -1;
                } else {
                    i2 = C605050NhU.LIZ[value.ordinal()];
                }
                if (i2 == 1) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                pairArr[1] = TuplesKt.to("product_form", str);
                pairArr[2] = TuplesKt.to("page_name", "store_page");
                C2062907vs c2062907vs = item.K;
                if (c2062907vs == null || (listLIZIZ = c2062907vs.LIZIZ()) == null || (c605560NiJ = (C605560NiJ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i)) == null || (strLIZIZ = c605560NiJ.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                pairArr[3] = TuplesKt.to("sku_id", strLIZIZ);
                eCShopHybridProductViewModelLLLI.doEventAction("click_transparent_sku", pairArr);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJII(C597200NNr item, Map eventParams, List tagCodeList, List highlightTagCode) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(tagCodeList, "tagCodeList");
                Intrinsics.checkNotNullParameter(highlightTagCode, "highlightTagCode");
                this.l.addAll(tagCodeList);
                this.f7263m.addAll(highlightTagCode);
            }
        };
        this.f7264t = new StoreEventReporter();
        this.u = new InterfaceC604800Nh5(fragment, this) { // from class: com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter$actionHandler$1
            public final Map<SliceActionType, InterfaceC604800Nh5> LIZ;

            {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(SliceActionType.PRODUCT_ADD_CART, new AddProductActionHandler(new InterfaceC605490NiC() { // from class: com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter$actionHandler$1$actionHandlerMap$1$1
                    @Override // X.InterfaceC605490NiC
                    public final String LJI() {
                        return this.LLLII();
                    }

                    @Override // X.InterfaceC605490NiC
                    public final Function1<Integer, Unit> LIZIZ() {
                        return new ALambdaS898S0100000_14(this, 322);
                    }

                    @Override // X.InterfaceC605490NiC
                    public final Function3<String, String, Long, Unit> LIZLLL() {
                        return new ALambdaS1001S0100000_14(this, 10);
                    }

                    @Override // X.InterfaceC605490NiC
                    public final boolean isClickable() {
                        return !this.LLLI().f.isPreview();
                    }

                    @Override // X.InterfaceC605490NiC
                    public final String LIZ() {
                        return this.LLLI().f.getStoreAccountParam().getSecUserId();
                    }

                    @Override // X.InterfaceC605490NiC
                    public final String LIZJ() {
                        return this.LLLI().f.getStoreAccountParam().getUserId();
                    }
                }, new InterfaceC605570NiK<StoreV2ProductItemVO>() { // from class: X.0Ni7
                    @Override // X.InterfaceC605570NiK
                    public final void LIZ(InterfaceC597130NNk interfaceC597130NNk) {
                        StoreV2ProductItemVO item = (StoreV2ProductItemVO) interfaceC597130NNk;
                        Intrinsics.checkNotNullParameter(item, "item");
                        this.LLJZIJLIL(item);
                    }
                }, fragment));
                linkedHashMap.put(SliceActionType.PRODUCT_SUBSCRIBE, new ProductSubscribeActionHandler(new InterfaceC605340Nhx() { // from class: X.0Nh6
                    @Override // X.InterfaceC605340Nhx
                    public final String LIZLLL() {
                        return this.LLLI().f.getSecShopId();
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final boolean isClickable() {
                        return !this.LLLI().f.isPreview();
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final Map<String, Object> LIZ() {
                        C0NOD c0nodTl1;
                        ECStoreViewModel eCStoreViewModel2 = this.j;
                        if (eCStoreViewModel2 != null && (c0nodTl1 = eCStoreViewModel2.tl1()) != null) {
                            return c0nodTl1.LIZ();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final String getPassThroughApi() {
                        return (String) this.LLLI().f.getPassThroughParam("pass_through_api");
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final String getShopId() {
                        String shopId = this.LLLI().f.getShopId();
                        if (shopId == null) {
                            return "";
                        }
                        return shopId;
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final void LIZIZ(Map map) {
                        this.LLLI().doEventAction("click_ecom_element", map, new Pair[0]);
                    }

                    @Override // X.InterfaceC605340Nhx
                    public final void LIZJ(Map<String, ? extends Object> dataCtx) {
                        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                        InterfaceC605890Niq interfaceC605890Niq = this.i.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC605530NiG.class));
                        if (!(interfaceC605890Niq instanceof InterfaceC605530NiG)) {
                            interfaceC605890Niq = null;
                        }
                        InterfaceC605530NiG interfaceC605530NiG = (InterfaceC605530NiG) interfaceC605890Niq;
                        if (interfaceC605530NiG != null) {
                            interfaceC605530NiG.LIZ(dataCtx);
                        }
                    }
                }, fragment));
                this.LIZ = linkedHashMap;
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZLLL(SliceActionType sliceActionType, ShopSlcProductItemV2 shopSlcProductItemV2, View view, Map<String, ? extends Object> map) {
                C605430Ni6.LIZIZ(sliceActionType, shopSlcProductItemV2, view);
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZIZ(SliceActionType actionType, StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
                InterfaceC604800Nh5 interfaceC604800Nh5 = (InterfaceC604800Nh5) ((LinkedHashMap) this.LIZ).get(actionType);
                if (interfaceC604800Nh5 != null) {
                    interfaceC604800Nh5.LIZJ(item, target, map);
                }
            }
        };
    }

    public final Map<String, String> LLLFF(String str, StoreV2ProductItemVO storeV2ProductItemVO) {
        String strRelease;
        String str2;
        Pair pair;
        Pair pair2;
        String string;
        String strRelease2;
        String str3;
        Pair pair3;
        Pair pair4;
        String string2;
        String str4 = LLLI().f7258t;
        String str5 = "double_product";
        String str6 = "0";
        if (Intrinsics.areEqual(str, "click_product")) {
            Map<String, String> mapLIZLLL = C604860NhB.LIZLLL(storeV2ProductItemVO);
            ECStoreParam eCStoreParam = ((ECShopHybridProductViewModel) getQContext().vmOfFragment(ECShopHybridProductViewModel.class)).f;
            Pair[] pairArr = new Pair[26];
            if (!Intrinsics.areEqual(LLLI().f.getPageName(), "classification_secondary_page")) {
                strRelease2 = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('_');
                sb.append(storeV2ProductItemVO.w);
                strRelease2 = StringBuilderCache.release(sb);
            }
            pairArr[0] = TuplesKt.to("tab_label", strRelease2);
            pairArr[1] = TuplesKt.to("category_id", null);
            pairArr[2] = TuplesKt.to("tab_type", null);
            pairArr[3] = TuplesKt.to("page_version", null);
            pairArr[4] = TuplesKt.to("ecom_entrance_form", str4);
            pairArr[5] = TuplesKt.to("brand_verified", "0");
            pairArr[6] = TuplesKt.to("search_params", LLLI().f.getSearchParams());
            pairArr[7] = TuplesKt.to("pre_product_id", eCStoreParam.getPreProductId());
            pairArr[8] = TuplesKt.to("pre_room_id", eCStoreParam.getPreRoomId());
            pairArr[9] = TuplesKt.to("pre_group_id", eCStoreParam.getPreGroupId());
            pairArr[10] = TuplesKt.to("content_source", "shop");
            LayoutTypes value = LLLI().k.getValue();
            if (value != null && C605040NhT.LIZ[value.ordinal()] == 1) {
                str5 = "single_product";
            }
            pairArr[11] = TuplesKt.to("product_form", str5);
            pairArr[12] = TuplesKt.to("sku_ids", LLLFFI(storeV2ProductItemVO));
            if (C337620D5h.LIZJ(storeV2ProductItemVO.e)) {
                str3 = "102";
            } else {
                str3 = "101";
            }
            pairArr[13] = TuplesKt.to("title_type", str3);
            pairArr[14] = TuplesKt.to("pay_price", String.valueOf(storeV2ProductItemVO.j));
            pairArr[15] = TuplesKt.to("tab_name", str4);
            pairArr[16] = TuplesKt.to("tab_name_second", LLLFZ(storeV2ProductItemVO));
            if (LLLI().bl1()) {
                str6 = ProfileManager.VERSION;
            }
            pairArr[17] = TuplesKt.to("is_discount_selected", str6);
            if (LLLI().f.isEcShare()) {
                pair3 = TuplesKt.to("share_content", LLLI().f.getShareContent());
            } else {
                pair3 = TuplesKt.to("", "");
            }
            pairArr[18] = pair3;
            if (LLLI().f.isEcShare()) {
                pair4 = TuplesKt.to("share_object", LLLI().f.getShareObject());
            } else {
                pair4 = TuplesKt.to("", "");
            }
            pairArr[19] = pair4;
            pairArr[20] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            pairArr[21] = TuplesKt.to("bst_group_type", "product");
            pairArr[22] = TuplesKt.to("product_view_num", String.valueOf(LLLI().E.getValue()));
            pairArr[23] = TuplesKt.to("product_total_num", String.valueOf(LLLI().F.getValue()));
            pairArr[24] = TuplesKt.to("product_click_index", String.valueOf(storeV2ProductItemVO.x));
            pairArr[25] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL.putAll(MapsKt__MapsKt.mapOf(pairArr));
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strLLL = LLL(storeV2ProductItemVO);
            PageFinder pageFinderVia = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strLLL, pageFinderVia).entrySet()) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                if (value2 != null) {
                    string2 = value2.toString();
                } else {
                    string2 = null;
                }
                mapLIZLLL.put(key, string2);
            }
            return mapLIZLLL;
        }
        if (Intrinsics.areEqual(str, "show_product")) {
            Map<String, String> mapLIZLLL2 = C604860NhB.LIZLLL(storeV2ProductItemVO);
            Pair[] pairArr2 = new Pair[23];
            if (!Intrinsics.areEqual(LLLI().f.getPageName(), "classification_secondary_page")) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append(storeV2ProductItemVO.w);
                strRelease = StringBuilderCache.release(sb2);
            }
            pairArr2[0] = TuplesKt.to("tab_label", strRelease);
            pairArr2[1] = TuplesKt.to("category_id", null);
            pairArr2[2] = TuplesKt.to("tab_type", null);
            pairArr2[3] = TuplesKt.to("page_version", null);
            pairArr2[4] = TuplesKt.to("ecom_entrance_form", str4);
            pairArr2[5] = TuplesKt.to("pre_product_id", LLLI().f.getPreProductId());
            pairArr2[6] = TuplesKt.to("pre_room_id", LLLI().f.getPreRoomId());
            pairArr2[7] = TuplesKt.to("pre_group_id", LLLI().f.getPreGroupId());
            pairArr2[8] = TuplesKt.to("brand_verified", "0");
            pairArr2[9] = TuplesKt.to("search_params", LLLI().f.getSearchParams());
            pairArr2[10] = TuplesKt.to("content_source", "shop");
            LayoutTypes value3 = LLLI().k.getValue();
            if (value3 != null && C605040NhT.LIZ[value3.ordinal()] == 1) {
                str5 = "single_product";
            }
            pairArr2[11] = TuplesKt.to("product_form", str5);
            pairArr2[12] = TuplesKt.to("sku_ids", LLLFFI(storeV2ProductItemVO));
            pairArr2[13] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            if (C337620D5h.LIZJ(storeV2ProductItemVO.e)) {
                str2 = "102";
            } else {
                str2 = "101";
            }
            pairArr2[14] = TuplesKt.to("title_type", str2);
            pairArr2[15] = TuplesKt.to("pay_price", String.valueOf(storeV2ProductItemVO.j));
            pairArr2[16] = TuplesKt.to("tab_name", str4);
            pairArr2[17] = TuplesKt.to("tab_name_second", LLLFZ(storeV2ProductItemVO));
            if (LLLI().bl1()) {
                str6 = ProfileManager.VERSION;
            }
            pairArr2[18] = TuplesKt.to("is_discount_selected", str6);
            if (LLLI().f.isEcShare()) {
                pair = TuplesKt.to("share_content", LLLI().f.getShareContent());
            } else {
                pair = TuplesKt.to("", "");
            }
            pairArr2[19] = pair;
            if (LLLI().f.isEcShare()) {
                pair2 = TuplesKt.to("share_object", LLLI().f.getShareObject());
            } else {
                pair2 = TuplesKt.to("", "");
            }
            pairArr2[20] = pair2;
            pairArr2[21] = TuplesKt.to("bst_group_type", "product");
            pairArr2[22] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL2.putAll(MapsKt__MapsKt.mapOf(pairArr2));
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            String strLLL2 = LLL(storeV2ProductItemVO);
            PageFinder pageFinderVia2 = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            for (Map.Entry<String, Object> entry2 : btmSDK2.createReportParams(strLLL2, pageFinderVia2).entrySet()) {
                String key2 = entry2.getKey();
                Object value4 = entry2.getValue();
                if (value4 != null) {
                    string = value4.toString();
                } else {
                    string = null;
                }
                mapLIZLLL2.put(key2, string);
            }
            return mapLIZLLL2;
        }
        return null;
    }
}
