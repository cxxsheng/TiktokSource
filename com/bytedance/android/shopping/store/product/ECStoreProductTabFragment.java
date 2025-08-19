package com.bytedance.android.shopping.store.product;

import X.C0CVO;
import X.C0NNL;
import X.C0NO8;
import X.C0NOA;
import X.C0NOK;
import X.C0NR2;
import X.C0NR6;
import X.C0NR7;
import X.C0NU4;
import X.C0NVU;
import X.C0NYP;
import X.C337620D5h;
import X.C590940Mzp;
import X.C598010NQu;
import X.C598020NQv;
import X.C599500NWn;
import X.C602430NdG;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductModule;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductReqParams;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStoreProductTabFragment extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int r = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7274m;
    public boolean n;
    public StoreV2ProductListResponseVO o;
    public String q;
    public final Lazy k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECShopHybridProductViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 493), (Function0<Unit>) 494), new ALambdaS845S0100000_14(this, 492));
    public final QUIManager l = new QUIManager();
    public final C0NOA p = new C0NOA();

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/product/ECStoreProductTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreProductTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
        this.l.bind(ECShopHybridProductModule.class, null);
    }

    public final ECShopHybridProductViewModel EV() {
        return (ECShopHybridProductViewModel) this.k.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        this.n = true;
        FV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.l.unbind(ECShopHybridProductModule.class);
        String str = this.q;
        if (str != null) {
            C0NNL.LIZJ(str);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.n = false;
        Map<String, Integer> map = CV().b2;
        EV().getClass();
        map.put("products", 0);
    }

    public final void FV() throws JSONException {
        boolean z;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectJsonObj;
        String productTabPassThroughApi = CV().f.getProductTabPassThroughApi();
        if (productTabPassThroughApi != null && productTabPassThroughApi.length() > 0 && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(productTabPassThroughApi)) != null) {
            long jOptLong = jSONObjectOrNull.optLong("sort_type", -1L);
            int iOptInt = jSONObjectOrNull.optInt("pick_type", -1);
            String strOptString = jSONObjectOrNull.optString("select_params");
            String strOptString2 = jSONObjectOrNull.optString("filter_event_params");
            String strOptString3 = jSONObjectOrNull.optString("custom_ids");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = jSONObjectOrNull.optString("custom_id_type");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            if (jOptLong > -1) {
                EV().hl1(0, Long.valueOf(jOptLong));
            }
            if (iOptInt > -1) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelEV = EV();
                if (C337620D5h.LIZJ(eCShopHybridProductViewModelEV.g.getFilterParams())) {
                    jSONObjectJsonObj = JsonUtilKt.toJsonObject(eCShopHybridProductViewModelEV.g.getFilterParams());
                } else {
                    jSONObjectJsonObj = JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]);
                }
                jSONObjectJsonObj.put("pick_type", iOptInt);
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopHybridProductViewModelEV.f.getLifecycleMonitorId()));
                if (c599500NWnLIZ != null) {
                    c599500NWnLIZ.LJIIL(eCShopHybridProductViewModelEV.H, jSONObjectJsonObj, eCShopHybridProductViewModelEV.g.getFilterEventParams());
                }
                eCShopHybridProductViewModelEV.g.setFilterRequest(true);
                ECShopHybridProductReqParams eCShopHybridProductReqParams = eCShopHybridProductViewModelEV.g;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                eCShopHybridProductReqParams.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                eCShopHybridProductViewModelEV.g.setPaginationParams(null);
                eCShopHybridProductViewModelEV.L.setValue(Boolean.TRUE);
                eCShopHybridProductViewModelEV.Zk1();
            }
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                EV().fl1(strOptString, strOptString2);
            }
            if (StringUtilKt.isNotNullOrEmpty(strOptString4) && StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelEV2 = EV();
                eCShopHybridProductViewModelEV2.getClass();
                JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]);
                jSONObjectJsonObj2.put("custom_id_type", strOptString4);
                jSONObjectJsonObj2.put("custom_ids", strOptString3);
                eCShopHybridProductViewModelEV2.ml1(true, false);
                eCShopHybridProductViewModelEV2.N = true;
                eCShopHybridProductViewModelEV2.j.setValue(Boolean.FALSE);
                eCShopHybridProductViewModelEV2.A.setValue(null);
                eCShopHybridProductViewModelEV2.g.setPaginationParams(null);
                ECShopHybridProductReqParams eCShopHybridProductReqParams2 = eCShopHybridProductViewModelEV2.g;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                eCShopHybridProductReqParams2.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                eCShopHybridProductViewModelEV2.L.setValue(Boolean.TRUE);
                eCShopHybridProductViewModelEV2.Zk1();
            }
        }
        CV().f.setProductTabPassThroughApi(null);
        if (StringUtilKt.isNotNullOrEmpty(CV().H0)) {
            C602430NdG<Boolean> c602430NdG = CV().B;
            Boolean bool = Boolean.FALSE;
            c602430NdG.LIZ(bool);
            ECShopHybridProductViewModel eCShopHybridProductViewModelEV3 = EV();
            String str = CV().H0;
            boolean zAreEqual = Intrinsics.areEqual(CV().L0, "shop_coupon_panel");
            eCShopHybridProductViewModelEV3.getClass();
            JSONObject jSONObjectJsonObj3 = JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]);
            if (C337620D5h.LIZJ(str)) {
                jSONObjectJsonObj3.putOpt("select_params", str);
            }
            if (eCShopHybridProductViewModelEV3.f7257m) {
                z = true;
                jSONObjectJsonObj3.putOpt("show_select_panel_button", 1);
            } else {
                z = true;
            }
            eCShopHybridProductViewModelEV3.ml1(!zAreEqual, zAreEqual);
            eCShopHybridProductViewModelEV3.N = z;
            eCShopHybridProductViewModelEV3.j.setValue(bool);
            eCShopHybridProductViewModelEV3.A.setValue(null);
            eCShopHybridProductViewModelEV3.g.setPaginationParams(null);
            ECShopHybridProductReqParams eCShopHybridProductReqParams3 = eCShopHybridProductViewModelEV3.g;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
            eCShopHybridProductReqParams3.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
            eCShopHybridProductViewModelEV3.L.setValue(Boolean.TRUE);
            eCShopHybridProductViewModelEV3.Zk1();
            CV().H0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("auto_bind_module", true)) {
            return;
        }
        bindModule();
    }

    @Subscribe
    public final void handleFreshEvent(C0CVO event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopRefreshProductEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event_id:");
        sb.append(event.LIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Integer num = event.LIZ;
        if (num != null && num.intValue() == 3) {
            FV();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        super.setUserVisibleHint(z);
        if (z && this.n) {
            if (EV().C) {
                FV();
                return;
            }
            ((ArrayList) EV().D).add(new Runnable() { // from class: X.0NQw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.FV();
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        String string;
        String string2;
        StoreTabConfig storeTabConfigLIZ;
        Integer layoutType;
        Integer forceProductLayout;
        String str;
        super.onCreate(bundle);
        if (getContext() == null) {
            ECExceptionMonitor.ensureNotReachHere("context is null when ECStoreProductTabFragment onCreate");
            return;
        }
        ECStoreParam eCStoreParam = CV().f;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getBoolean("show_sort_bar", true);
        }
        Bundle arguments2 = getArguments();
        String strLJ = null;
        if (arguments2 != null) {
            string = arguments2.getString("ecom_entrance_form");
        } else {
            string = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(string)) {
            string = null;
        }
        if (string != null) {
            ECShopHybridProductViewModel eCShopHybridProductViewModelEV = EV();
            eCShopHybridProductViewModelEV.getClass();
            eCShopHybridProductViewModelEV.f7258t = string;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("store_tab_config_key");
        } else {
            string2 = null;
        }
        this.q = string2;
        if (string2 != null) {
            storeTabConfigLIZ = C0NNL.LIZ(string2);
        } else {
            storeTabConfigLIZ = null;
        }
        CV().h.LIZLLL = storeTabConfigLIZ;
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJIFFI(storeTabConfigLIZ);
        }
        if (this.p != null) {
            C0NOK c0nok = CV().h;
            StoreV2ProductListResponseVO storeV2ProductListResponseVO = this.o;
            if (storeV2ProductListResponseVO != null) {
                layoutType = storeV2ProductListResponseVO.getLayoutType();
            } else {
                layoutType = null;
            }
            StoreV2ProductListResponseVO storeV2ProductListResponseVO2 = this.o;
            if (storeV2ProductListResponseVO2 != null) {
                forceProductLayout = storeV2ProductListResponseVO2.getForceProductLayout();
            } else {
                forceProductLayout = null;
            }
            LayoutTypes layoutTypesLIZJ = C0NU4.LIZJ(layoutType, forceProductLayout);
            c0nok.getClass();
            Intrinsics.checkNotNullParameter(layoutTypesLIZJ, "<set-?>");
            c0nok.LJFF = layoutTypesLIZJ;
            ECShopHybridProductViewModel eCShopHybridProductViewModelEV2 = EV();
            StoreV2ProductListResponseVO storeV2ProductListResponseVO3 = this.o;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                strLJ = C0NYP.LJ(activity);
            }
            if (Intrinsics.areEqual(CV().n.getValue(), Boolean.TRUE)) {
                str = Constants.PHONE_BRAND;
            } else {
                str = "0";
            }
            eCShopHybridProductViewModelEV2.cl1(eCStoreParam, storeV2ProductListResponseVO3, storeTabConfigLIZ, strLJ, str, getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.f7274m) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d342d, viewGroup, false, 4, null);
            Intrinsics.checkNotNull(view$default, "null cannot be cast to non-null type android.view.ViewGroup");
            QUIManager qUIManager = this.l;
            ECShopHybridProductModule eCShopHybridProductModule = new ECShopHybridProductModule(CV(), (ViewGroup) view$default, this);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C0NO8.LIZ(qUIManager, eCShopHybridProductModule, contextRequireContext2, this);
            this.f7274m = true;
        }
        return this.l.rootView();
    }

    public final void GV(List list, List list2, List list3, boolean z, Integer num, String str, Long l, Integer num2, String str2, Integer num3, C598020NQv c598020NQv, Integer num4, List list4, Map map, ECHybridListDTO eCHybridListDTO, ECHybridListVO eCHybridListVO, String str3) {
        boolean z2;
        int iIntValue;
        List<ECHybridListSectionDTO> sections;
        C598010NQu c598010NQu;
        StoreV2ProductListResponseVO storeV2ProductListResponseVO;
        StoreV2ProductListResponseVO storeV2ProductListResponseVO2;
        ECHybridListItemDTO eCHybridListItemDTO;
        int iIntValue2;
        List<ECHybridListSectionDTO> sections2;
        Map<String, String> extra;
        String str4;
        List listSplit$default;
        List list5;
        if (eCHybridListDTO != null && (extra = eCHybridListDTO.getExtra()) != null && (str4 = extra.get("reserved_sections")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (list5 = CollectionsKt___CollectionsKt.toList(listSplit$default)) != null) {
            ((ArrayList) C590940Mzp.LIZ).addAll(list5);
        }
        if (eCHybridListDTO != null && (sections2 = eCHybridListDTO.getSections()) != null && (!sections2.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        long jLongValue = 0;
        if (!z2 && str3 == null) {
            if (list2 != null && !list2.isEmpty()) {
                StoreV2ProductListResponseVO storeV2ProductListResponseVO3 = new StoreV2ProductListResponseVO();
                storeV2ProductListResponseVO3.setGoodTypes(list);
                storeV2ProductListResponseVO3.setSortTypes(list2);
                if (list3 != null) {
                    storeV2ProductListResponseVO3.setProducts(list3);
                }
                storeV2ProductListResponseVO3.setHasMore(z);
                if (l != null) {
                    jLongValue = l.longValue();
                }
                storeV2ProductListResponseVO3.setCursor(jLongValue);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                storeV2ProductListResponseVO3.setRecommendModuleType(iIntValue2);
                storeV2ProductListResponseVO3.setBottomModuleParams(str2);
                storeV2ProductListResponseVO3.setLayoutType(num3);
                storeV2ProductListResponseVO3.setDiscountFilterButtons(c598020NQv);
                storeV2ProductListResponseVO3.setForceProductLayout(num4);
                storeV2ProductListResponseVO3.setStyleType(num);
                storeV2ProductListResponseVO3.setPickTypes(list4);
                storeV2ProductListResponseVO3.setBizExtra(map);
                this.o = storeV2ProductListResponseVO3;
            }
        } else {
            StoreV2ProductListResponseVO storeV2ProductListResponseVO4 = new StoreV2ProductListResponseVO();
            storeV2ProductListResponseVO4.setGoodTypes(list);
            storeV2ProductListResponseVO4.setSortTypes(list2);
            if (list3 != null) {
                storeV2ProductListResponseVO4.setProducts(list3);
            }
            storeV2ProductListResponseVO4.setHasMore(z);
            if (l != null) {
                jLongValue = l.longValue();
            }
            storeV2ProductListResponseVO4.setCursor(jLongValue);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            storeV2ProductListResponseVO4.setRecommendModuleType(iIntValue);
            storeV2ProductListResponseVO4.setBottomModuleParams(str2);
            storeV2ProductListResponseVO4.setLayoutType(num3);
            storeV2ProductListResponseVO4.setDiscountFilterButtons(c598020NQv);
            storeV2ProductListResponseVO4.setForceProductLayout(num4);
            storeV2ProductListResponseVO4.setStyleType(num);
            storeV2ProductListResponseVO4.setPickTypes(list4);
            storeV2ProductListResponseVO4.setBizExtra(map);
            storeV2ProductListResponseVO4.setHybridList(eCHybridListDTO);
            storeV2ProductListResponseVO4.setHybridListVO(eCHybridListVO);
            storeV2ProductListResponseVO4.setPaginationParams(str3);
            this.o = storeV2ProductListResponseVO4;
            if (eCHybridListDTO != null && (sections = eCHybridListDTO.getSections()) != null) {
                for (ECHybridListSectionDTO eCHybridListSectionDTO : sections) {
                    if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "__FILTER_SECTION__")) {
                        ArrayList<ECHybridListItemDTO> items = eCHybridListSectionDTO.getItems();
                        Object itemData = null;
                        if (items != null && (eCHybridListItemDTO = (ECHybridListItemDTO) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
                            itemData = eCHybridListItemDTO.getItemData();
                        }
                        if ((itemData instanceof C598010NQu) && (c598010NQu = (C598010NQu) itemData) != null) {
                            List<C0NR2> listLIZ = c598010NQu.LIZ();
                            if (listLIZ != null && (storeV2ProductListResponseVO2 = this.o) != null) {
                                C598020NQv c598020NQv2 = new C598020NQv();
                                c598020NQv2.a = listLIZ;
                                storeV2ProductListResponseVO2.setDiscountFilterButtons(c598020NQv2);
                            }
                            List<C0NR7> listLIZLLL = c598010NQu.LIZLLL();
                            if (listLIZLLL != null && (storeV2ProductListResponseVO = this.o) != null) {
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                                Iterator<T> it = listLIZLLL.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(C0NR6.LIZ((C0NR7) it.next()));
                                }
                                storeV2ProductListResponseVO.setSortTypes(arrayList);
                            }
                        }
                    }
                }
            }
        }
        EventBusWrapper.register(this);
    }
}
