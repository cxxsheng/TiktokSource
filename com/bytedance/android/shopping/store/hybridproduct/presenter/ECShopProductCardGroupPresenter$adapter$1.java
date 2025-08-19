package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C1886380z4z;
import X.C596990NMw;
import X.C602430NdG;
import X.C604960NhL;
import X.C605010NhQ;
import X.C605700NiX;
import X.C605710NiY;
import X.C612440NtP;
import X.InterfaceC605120Nhb;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.preload.ShopImagePreloadConfig;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopProductCardGroupPresenter$adapter$1 implements InterfaceC605120Nhb {
    public final /* synthetic */ ECShopProductCardGroupPresenter LIZ;

    @Override // X.InterfaceC605120Nhb
    public final Function3<String, String, Long, Unit> LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final void LJII(View view) {
    }

    @Override // X.InterfaceC605120Nhb
    public final C602430NdG<C596990NMw> LJIIL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final Function1<Integer, Unit> LIZIZ() {
        return new ALambdaS487S0200000_14(this.LIZ, this, 72);
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJFF() {
        return this.LIZ.LLLFFI().x;
    }

    @Override // X.InterfaceC605120Nhb
    public final C605710NiY<ECVideoPlayer> LJIIIIZZ() {
        ECStoreViewModel eCStoreViewModel = this.LIZ.j;
        if (eCStoreViewModel != null) {
            return eCStoreViewModel.T4;
        }
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJIIJ() {
        ECStoreViewModel eCStoreViewModel = this.LIZ.j;
        if (eCStoreViewModel != null) {
            return eCStoreViewModel.b1;
        }
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final Integer LJIILLIIL() {
        return this.LIZ.LLLFFI().o;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean isClickable() {
        return !this.LIZ.LLLFFI().f.isPreview();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZ() {
        return this.LIZ.LLLFFI().f.getStoreAccountParam().getSecUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZJ() {
        return this.LIZ.LLLFFI().f.getStoreAccountParam().getUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final LayoutTypes LJ() {
        LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
        if (value == null) {
            return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        }
        return value;
    }

    @Override // X.InterfaceC605120Nhb
    public final long LJIIIZ() {
        ECStoreParam eCStoreParam;
        ECStoreViewModel eCStoreViewModel = this.LIZ.j;
        if (eCStoreViewModel != null && (eCStoreParam = eCStoreViewModel.f) != null) {
            return eCStoreParam.getLifecycleMonitorId();
        }
        return -1L;
    }

    @Override // X.InterfaceC605120Nhb
    public final String LJI() {
        String str;
        String str2;
        String entranceLocation;
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[9];
        String storeSourcePage = this.LIZ.LLLFFI().f.getStoreSourcePage();
        String str3 = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = this.LIZ.LLLFFI().f.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = this.LIZ.LLLFFI().f.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("enter_from", this.LIZ.LLLFFI().f.getEnterFrom());
        String tempId = this.LIZ.LLLFFI().f.getTempId();
        if (tempId == null) {
            tempId = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
        String materialId = this.LIZ.LLLFFI().f.getProductBasicRequestParam().getMaterialId();
        if (materialId != null) {
            str3 = materialId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("customer_id", str3);
        LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
        if (value != null && C605010NhQ.LIZ[value.ordinal()] == 1) {
            str = "single_product";
        } else {
            str = "double_product";
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_form", str);
        if (this.LIZ.LLLFFI().bl1()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("is_discount_selected", str2);
        if (Intrinsics.areEqual(this.LIZ.LLLFFI().f.getShareContent(), "shop")) {
            entranceLocation = "share_alert";
        } else {
            entranceLocation = this.LIZ.LLLFFI().f.getEntranceLocation();
        }
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
    }

    public ECShopProductCardGroupPresenter$adapter$1(ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter) {
        this.LIZ = eCShopProductCardGroupPresenter;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILIIL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        HashSet<String> hashSet = this.LIZ.LLLFFI().s;
        if (storeV2ProductItemVO != null) {
            str = storeV2ProductItemVO.a;
        } else {
            str = null;
        }
        if (CollectionsKt___CollectionsKt.contains(hashSet, str)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIIJJI(Integer num) {
        int iIntValue;
        Integer firstScreenCount;
        ShopImagePreloadConfig shopImagePreloadConfig = (ShopImagePreloadConfig) this.LIZ.k.getValue();
        if (shopImagePreloadConfig != null && (firstScreenCount = shopImagePreloadConfig.getFirstScreenCount()) != null) {
            iIntValue = firstScreenCount.intValue();
        } else {
            iIntValue = -1;
        }
        if (num != null && iIntValue >= 0) {
            if (num.intValue() <= iIntValue) {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LIZLLL("ec_shop_home_product_card_sku_first");
            }
            C1886380z4z.LJII.getClass();
            return C612440NtP.LIZLLL("ec_shop_home_product_card_sku_more");
        }
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home_product_card_sku");
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIILJJIL(Integer num) {
        int iIntValue;
        Integer firstScreenCount;
        ShopImagePreloadConfig shopImagePreloadConfig = (ShopImagePreloadConfig) this.LIZ.k.getValue();
        if (shopImagePreloadConfig != null && (firstScreenCount = shopImagePreloadConfig.getFirstScreenCount()) != null) {
            iIntValue = firstScreenCount.intValue();
        } else {
            iIntValue = -1;
        }
        if (num != null && iIntValue >= 0) {
            if (num.intValue() <= iIntValue) {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LIZLLL("ec_shop_home_product_card_first");
            }
            C1886380z4z.LJII.getClass();
            return C612440NtP.LIZLLL("ec_shop_home_product_card_more");
        }
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home_product_card");
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        ECStoreViewModel eCStoreViewModel;
        boolean z;
        Float value;
        IAdapterService iAdapterService;
        C604960NhL c604960NhL;
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        C602430NdG<Float> c602430NdG;
        HashSet<String> hashSet = this.LIZ.LLLFFI().s;
        Boolean boolValueOf = null;
        if (storeV2ProductItemVO != null) {
            str = storeV2ProductItemVO.a;
        } else {
            str = null;
        }
        if (CollectionsKt___CollectionsKt.contains(hashSet, str)) {
            return false;
        }
        ECStoreViewModel eCStoreViewModel2 = this.LIZ.j;
        if ((eCStoreViewModel2 != null && eCStoreViewModel2.bl1()) || ((eCStoreViewModel = this.LIZ.j) != null && eCStoreViewModel.al1())) {
            z = true;
        } else {
            z = false;
        }
        ECStoreViewModel eCStoreViewModel3 = this.LIZ.j;
        if (eCStoreViewModel3 != null && (c602430NdG = eCStoreViewModel3.C1) != null) {
            value = c602430NdG.getValue();
        } else {
            value = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(value, 1.0f);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canScrollImage:是否有头部直播或者视频:");
        sb.append(z);
        sb.append(",是否吸顶:");
        sb.append(zAreEqual);
        sb.append(",对应状态: ");
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService2 = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService2 != null && (liveWindowService2 = iAdapterService2.getLiveWindowService()) != null) {
            boolValueOf = Boolean.valueOf(liveWindowService2.isFloatWindowShowing());
        }
        sb.append(boolValueOf);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if ((z && !zAreEqual) || ((iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing())) {
            return false;
        }
        if (storeV2ProductItemVO != null && (c604960NhL = storeV2ProductItemVO.f5328t) != null && c604960NhL.LIZLLL()) {
            return false;
        }
        return true;
    }
}
