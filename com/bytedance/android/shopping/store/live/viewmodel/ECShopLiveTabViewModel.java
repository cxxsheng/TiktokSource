package com.bytedance.android.shopping.store.live.viewmodel;

import X.C600810Nae;
import X.C602430NdG;
import X.C613820Nvd;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabConfig;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECShopLiveTabViewModel extends C613820Nvd {
    public final C602430NdG<C600810Nae> f;
    public final Lazy g;
    public ECStoreParam h;
    public int i;

    public ECShopLiveTabViewModel() {
        super(0);
        this.f = new C602430NdG<>(7, false);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(417));
    }

    public final void Zk1(boolean z) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[fetchInfoArea]error secShopId:");
        ECStoreParam eCStoreParam = this.h;
        if (eCStoreParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam = null;
        }
        sb.append(eCStoreParam.getSecShopId());
        ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
    }

    public final void al1(ECStoreParam storeParam, String str, StoreTabConfig storeTabConfig) {
        String apiPath;
        Map<String, String> mapEmptyMap;
        boolean z;
        String string;
        String str2;
        ECStoreDynamicTabDTO dynamicTabVO;
        ECStoreDynamicTabConfig config;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.h = storeParam;
        ECStoreParam eCStoreParam = null;
        if (storeTabConfig != null && (dynamicTabVO = storeTabConfig.getDynamicTabVO()) != null && (config = dynamicTabVO.getConfig()) != null) {
            apiPath = config.getApiPath();
        } else {
            apiPath = null;
        }
        if (storeTabConfig == null || (mapEmptyMap = storeTabConfig.getApiExtraParamsWith(new LinkedHashMap())) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (apiPath != null && !StringsKt__StringsKt.isBlank(apiPath)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("SHOP"), "[fetchLiveTabInfo]error apiPath is null", null, 2, null);
            return;
        }
        CompositeDisposable compositeDisposable = compositeDisposable();
        this.g.getValue().getClass();
        compositeDisposable.add(SchedulerUtilKt.io2main(ECStoreDataSource.LJ(storeParam, apiPath, mapEmptyMap)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 326), 65), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 327), 65)));
        Pair[] pairArr = new Pair[18];
        ECStoreParam eCStoreParam2 = this.h;
        if (eCStoreParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam2 = null;
        }
        pairArr[0] = TuplesKt.to("author_id", eCStoreParam2.getStoreAccountParam().getUserId());
        ECStoreParam eCStoreParam3 = this.h;
        if (eCStoreParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam3 = null;
        }
        pairArr[1] = TuplesKt.to("sec_author_id", eCStoreParam3.getStoreAccountParam().getSecUserId());
        ECStoreParam eCStoreParam4 = this.h;
        if (eCStoreParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam4 = null;
        }
        pairArr[2] = TuplesKt.to("shop_id", eCStoreParam4.getShopId());
        ECStoreParam eCStoreParam5 = this.h;
        if (eCStoreParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam5 = null;
        }
        pairArr[3] = TuplesKt.to("sec_shop_id", eCStoreParam5.getSecShopId());
        ECStoreParam eCStoreParam6 = this.h;
        if (eCStoreParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam6 = null;
        }
        pairArr[4] = TuplesKt.to("enter_from", eCStoreParam6.getEnterFrom());
        ECStoreParam eCStoreParam7 = this.h;
        if (eCStoreParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam7 = null;
        }
        pairArr[5] = TuplesKt.to("entrance_location", eCStoreParam7.getEntranceLocation());
        ECStoreParam eCStoreParam8 = this.h;
        if (eCStoreParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam8 = null;
        }
        pairArr[6] = TuplesKt.to("store_source_page", eCStoreParam8.getStoreSourcePage());
        ECStoreParam eCStoreParam9 = this.h;
        if (eCStoreParam9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam9 = null;
        }
        pairArr[7] = TuplesKt.to("store_source_method", eCStoreParam9.getStoreSourceMethod());
        ECStoreParam eCStoreParam10 = this.h;
        if (eCStoreParam10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam10 = null;
        }
        pairArr[8] = TuplesKt.to("store_group_type", eCStoreParam10.getStoreGroupType());
        ECStoreParam eCStoreParam11 = this.h;
        if (eCStoreParam11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam11 = null;
        }
        pairArr[9] = TuplesKt.to("live_anchor_id", eCStoreParam11.getLiveAnchorId());
        ECStoreParam eCStoreParam12 = this.h;
        if (eCStoreParam12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam12 = null;
        }
        pairArr[10] = TuplesKt.to("page_name", eCStoreParam12.getPageName());
        ECStoreParam eCStoreParam13 = this.h;
        if (eCStoreParam13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam13 = null;
        }
        pairArr[11] = TuplesKt.to("source_page", eCStoreParam13.getPageName());
        ECStoreParam eCStoreParam14 = this.h;
        if (eCStoreParam14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam14 = null;
        }
        Integer followStatus = eCStoreParam14.getFollowStatus();
        if (followStatus != null) {
            string = followStatus.toString();
        } else {
            string = null;
        }
        pairArr[12] = TuplesKt.to("follow_status", string);
        ECStoreParam eCStoreParam15 = this.h;
        if (eCStoreParam15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
            eCStoreParam15 = null;
        }
        if (eCStoreParam15.isPreview()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[13] = TuplesKt.to("is_enter_preview", str2);
        ECStoreParam eCStoreParam16 = this.h;
        if (eCStoreParam16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storeParam");
        } else {
            eCStoreParam = eCStoreParam16;
        }
        pairArr[14] = TuplesKt.to("page_type", eCStoreParam.getPageType());
        pairArr[15] = TuplesKt.to("store_type", "shop");
        pairArr[16] = TuplesKt.to("entrance_info", str);
        pairArr[17] = TuplesKt.to("tab_name", "shop_live_tab");
        initEventContext(MapsKt__MapsKt.mapOf(pairArr));
    }
}
