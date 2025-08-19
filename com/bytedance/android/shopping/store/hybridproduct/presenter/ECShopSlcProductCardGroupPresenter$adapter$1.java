package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C1886380z4z;
import X.C596990NMw;
import X.C602430NdG;
import X.C604960NhL;
import X.C605700NiX;
import X.C605710NiY;
import X.C612440NtP;
import X.InterfaceC605120Nhb;
import android.view.View;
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
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopSlcProductCardGroupPresenter$adapter$1 implements InterfaceC605120Nhb {
    public final /* synthetic */ ECShopSlcProductCardGroupPresenter LIZ;

    @Override // X.InterfaceC605120Nhb
    public final Function3<String, String, Long, Unit> LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final String LJI() {
        return this.LIZ.LLLII();
    }

    @Override // X.InterfaceC605120Nhb
    public final Function1<Integer, Unit> LIZIZ() {
        return new ALambdaS898S0100000_14(this.LIZ, 323);
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJFF() {
        return this.LIZ.LLLI().x;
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
    public final C602430NdG<C596990NMw> LJIIL() {
        return this.LIZ.LLLI().p;
    }

    @Override // X.InterfaceC605120Nhb
    public final Integer LJIILLIIL() {
        return this.LIZ.LLLI().o;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean isClickable() {
        return !this.LIZ.LLLI().f.isPreview();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZ() {
        return this.LIZ.LLLI().f.getStoreAccountParam().getSecUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZJ() {
        return this.LIZ.LLLI().f.getStoreAccountParam().getUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final LayoutTypes LJ() {
        LayoutTypes value = this.LIZ.LLLI().k.getValue();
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

    public ECShopSlcProductCardGroupPresenter$adapter$1(ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter) {
        this.LIZ = eCShopSlcProductCardGroupPresenter;
    }

    @Override // X.InterfaceC605120Nhb
    public final void LJII(View view) {
        this.LIZ.n = view;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILIIL(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        HashSet<String> hashSet = this.LIZ.LLLI().s;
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
        ShopImagePreloadConfig shopImagePreloadConfig = (ShopImagePreloadConfig) this.LIZ.o.getValue();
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
        ShopImagePreloadConfig shopImagePreloadConfig = (ShopImagePreloadConfig) this.LIZ.o.getValue();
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
        HashSet<String> hashSet = this.LIZ.LLLI().s;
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
