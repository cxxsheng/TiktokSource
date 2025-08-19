package com.bytedance.android.shopping.mall.feed.opt;

import X.C585850Mrc;
import X.C587160Mtj;
import com.bytedance.android.ec.hybrid.data.INetworkExtraApplier;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAddressService;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SaasHomepagePrefetch implements INetworkExtraApplier {
    public final C587160Mtj LIZ;
    public final Lazy LIZIZ;
    public final Object LIZJ;
    public volatile Pair<String, HomePageDTO> LIZLLL;
    public volatile boolean LJ;
    public Function2<? super String, ? super HomePageDTO, Unit> LJFF;
    public Function0<Unit> LJI;

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZ(List list) {
        return INetworkExtraApplier.CC.$default$getStorageData(this, list);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZIZ(String str, String str2) {
        return INetworkExtraApplier.CC.$default$getDynamicParamsFromNative(this, str, str2);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZJ(String str, String str2, Map map) {
        return INetworkExtraApplier.CC.$default$getExtraParams(this, str, str2, map);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZLLL(String str, Map map) {
        return INetworkExtraApplier.CC.$default$getDynamicParams(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ void LJ(String str, Map map) {
        INetworkExtraApplier.CC.$default$dealParamsWithApiKey(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map getExtraHeader(String str) {
        return INetworkExtraApplier.CC.$default$getExtraHeader(this, str);
    }

    public SaasHomepagePrefetch(C587160Mtj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 254));
        this.LIZJ = new Object();
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final Map<String, Object> getExtraParams(String apiKey) {
        IECMallFeedOptService iECMallFeedOptServiceOptServiceForFirstScreen;
        Map<String, Object> mapLJ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Map<String, Object> map$default$getExtraParams = INetworkExtraApplier.CC.$default$getExtraParams(this, apiKey);
        Intrinsics.checkNotNull(map$default$getExtraParams);
        map$default$getExtraParams.put("page_name", this.LIZ.LIZ);
        map$default$getExtraParams.put("cursor", "0");
        map$default$getExtraParams.put("page_num", ProfileManager.VERSION);
        map$default$getExtraParams.put("enter_from", "");
        map$default$getExtraParams.put("recommend_back_up_offset", "0");
        IECMallAddressService iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL();
        if (iECMallAddressServiceLIZLLL != null && (strLIZ = iECMallAddressServiceLIZLLL.LIZ(null, "a1.b1923.c0.d0")) != null && strLIZ.length() > 0) {
            map$default$getExtraParams.put("ec_address_data", strLIZ);
        }
        if (Intrinsics.areEqual(this.LIZ.LIZ, "order_list_page")) {
            IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
            if (iECMallFeedServiceLIZJ != null && (iECMallFeedOptServiceOptServiceForFirstScreen = iECMallFeedServiceLIZJ.optServiceForFirstScreen()) != null && (mapLJ = iECMallFeedOptServiceOptServiceForFirstScreen.LJ(this.LIZ.LIZIZ)) != null) {
                map$default$getExtraParams.putAll(mapLJ);
            }
        } else {
            map$default$getExtraParams.putAll(this.LIZ.LIZIZ);
        }
        Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
        if (Intrinsics.areEqual(C585850Mrc.LIZ().LIZ(), Boolean.TRUE)) {
            map$default$getExtraParams.put("is_active_refresh", Boolean.FALSE);
        }
        return map$default$getExtraParams;
    }
}
