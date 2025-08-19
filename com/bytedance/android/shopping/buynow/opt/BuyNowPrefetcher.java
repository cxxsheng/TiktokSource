package com.bytedance.android.shopping.buynow.opt;

import X.C0OP6;
import X.C325090Ci0;
import X.C337620D5h;
import X.C349570DgO;
import X.C350050DhA;
import X.C350090DhE;
import X.C350400Dhj;
import Y.AActionS201S0300000_7;
import Y.AConsumerS95S0100000_7;
import android.net.Uri;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes53.dex */
public final class BuyNowPrefetcher {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(IOrderSchema orderSchema) {
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        BuyNowPrefetchPitayaJudger.LIZLLL(orderSchema.getQueryParam("id"), "pdp", new ALambdaS838S0100000_7(orderSchema, 503));
    }

    public static C350400Dhj LIZ(IOrderSchema orderSchema) {
        JSONArray jSONArrayOrNull;
        String strOptString;
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        String str = null;
        if (!orderSchema.LIZIZ()) {
            return null;
        }
        String queryParam = orderSchema.getQueryParam("id");
        String queryParam2 = orderSchema.getQueryParam("sku_promotion_id");
        String queryParam3 = orderSchema.getQueryParam("scene_type");
        String queryParam4 = orderSchema.getQueryParam("default_spec_id");
        if (queryParam4 != null && (jSONArrayOrNull = StringExtensionsKt.toJSONArrayOrNull(queryParam4)) != null && (strOptString = jSONArrayOrNull.optString(0)) != null && ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(strOptString) && !Intrinsics.areEqual(strOptString, "null")) {
            str = strOptString;
        }
        C350400Dhj c350400Dhj = new C350400Dhj(queryParam2, queryParam, queryParam3, str);
        orderSchema.LJIIIIZZ(c350400Dhj);
        return c350400Dhj;
    }

    public static void LIZJ(IOrderSchema iOrderSchema) {
        C350400Dhj c350400DhjLIZ = LIZ(iOrderSchema);
        if (!(c350400DhjLIZ instanceof C350400Dhj)) {
            c350400DhjLIZ = null;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("BuyNowPrefetcher");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache key ");
        sb.append(c350400DhjLIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        if (UltimateBuyCacheHelper.LIZ(c350400DhjLIZ)) {
            eCLogService.tag("BuyNowPrefetcher").d("prefetchBuyOrderSchema cache VALID");
            return;
        }
        eCLogService.tag("BuyNowPrefetcher").d("prefetchBuyOrderSchema cache INVALID");
        new C349570DgO().LIZ(iOrderSchema);
        eCLogService.tag("BuyNowPrefetcher").d("prefetchDirectly");
        BuyNowRepository.LIZIZ(new C350090DhE(iOrderSchema, null));
    }

    public static void LJ(C0OP6 c0op6, PrefetchExtraParams prefetchExtraParams) {
        ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetchByPitaya");
        if (BuyNowPrefetchPitayaJudger.LIZIZ) {
            BuyNowPrefetchPitayaJudger.LIZLLL(c0op6.getProductId(), "live", new ALambdaS532S0200000_7(c0op6, prefetchExtraParams, 90));
        } else {
            LIZIZ(c0op6, prefetchExtraParams);
        }
    }

    public static void LIZIZ(C0OP6 c0op6, PrefetchExtraParams prefetchExtraParams) {
        IOrderSchema iOrderSchemaConvertToOrderSchema;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("BuyNowPrefetcher").d("prefetchAsyncOnLiveRoom");
        C350400Dhj c350400Dhj = new C350400Dhj(c0op6.getPromotionId(), c0op6.getProductId(), "201", C337620D5h.LJIJJ(prefetchExtraParams.getDefaultSpecIds()));
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("BuyNowPrefetcher");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" prefetchAsyncOnLiveRoomcache key ");
        sb.append(c350400Dhj);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        if (UltimateBuyCacheHelper.LIZ(c350400Dhj)) {
            eCLogService.tag("BuyNowPrefetcher").d("prefetch cache VALID");
            return;
        }
        eCLogService.tag("BuyNowPrefetcher").d("prefetch cache INVALID");
        Uri.Builder builderAuthority = new Uri.Builder().scheme("sslocal").authority("buy_now");
        builderAuthority.appendQueryParameter("id", c0op6.getProductId());
        builderAuthority.appendQueryParameter("is_single_sku", String.valueOf(c0op6.getSingleSku()));
        builderAuthority.appendQueryParameter("group_type", String.valueOf(c0op6.isMultiGroupBuy()));
        builderAuthority.appendQueryParameter("scene_type", "201");
        builderAuthority.appendQueryParameter("auto_apply_coupon", "false");
        List<String> defaultSpecIds = prefetchExtraParams.getDefaultSpecIds();
        if (defaultSpecIds != null) {
            builderAuthority.appendQueryParameter("default_spec_id", C337620D5h.LJIJJ(defaultSpecIds));
        }
        String channelId = c0op6.getChannelId();
        if (channelId != null) {
            builderAuthority.appendQueryParameter("product_channel_id", channelId);
        }
        Integer channelType = c0op6.getChannelType();
        if (channelType != null) {
            builderAuthority.appendQueryParameter("product_channel_type", String.valueOf(channelType.intValue()));
        }
        builderAuthority.appendQueryParameter("sku_enter_from", "live");
        builderAuthority.appendQueryParameter("disable_server_specs_default_select", "false");
        builderAuthority.appendQueryParameter("enter_from_live_saas", String.valueOf(ECAppInfoService.INSTANCE.isSaas()));
        builderAuthority.appendQueryParameter("ultimate_buy_version", ProfileManager.VERSION);
        builderAuthority.appendQueryParameter("ultimate_buy_ab", "2");
        builderAuthority.appendQueryParameter("sku_promotion_id", c0op6.getPromotionId());
        builderAuthority.appendQueryParameter("panel_width", String.valueOf(C350050DhA.LIZIZ()));
        builderAuthority.appendQueryParameter("panel_height", String.valueOf(C350050DhA.LIZ()));
        builderAuthority.appendQueryParameter("biz_identity", c0op6.getBizIdentity());
        Uri uriBuild = builderAuthority.build();
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null) {
            Intrinsics.checkNotNull(uriBuild);
            iOrderSchemaConvertToOrderSchema = iECCommonService.convertToOrderSchema(uriBuild, new EntranceInfoScene("ecomLive", "enterOrderPage"));
            if (iOrderSchemaConvertToOrderSchema != null) {
                iOrderSchemaConvertToOrderSchema.markInBuyNowSide();
            }
        } else {
            iOrderSchemaConvertToOrderSchema = null;
        }
        eCLogService.tag("BuyNowPrefetcher").d("prefetchDirectly");
        if (iOrderSchemaConvertToOrderSchema != null) {
            BuyNowRepository.LIZIZ(new C350090DhE(iOrderSchemaConvertToOrderSchema, null));
        }
    }

    public static void LIZLLL(C0OP6 c0op6, PrefetchExtraParams prefetchExtraParams, BuyNowPrefetchType buyNowPrefetchType) {
        if (buyNowPrefetchType == BuyNowPrefetchType.FIRST_SHOW) {
            if (ECSettingKeys.getLIVE_FIRST_SHOW_PREFETCH() == 2) {
                ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetch use pitaya");
                LJ(c0op6, prefetchExtraParams);
                return;
            } else if (ECSettingKeys.getLIVE_FIRST_SHOW_PREFETCH() == 1) {
                ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetch not use pitaya");
                LIZIZ(c0op6, prefetchExtraParams);
                return;
            } else {
                ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("do not prefetch");
                return;
            }
        }
        if (buyNowPrefetchType != BuyNowPrefetchType.CLICK) {
            return;
        }
        if (ECSettingKeys.getLIVE_PRODUCT_CLICK_PREFETCH() == 2) {
            ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetch use pitaya");
            LJ(c0op6, prefetchExtraParams);
        } else {
            if (ECSettingKeys.getLIVE_PRODUCT_CLICK_PREFETCH() != 1) {
                return;
            }
            ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("prefetch not use pitaya");
            LIZIZ(c0op6, prefetchExtraParams);
        }
    }

    public static void LJFF(C0OP6 c0op6, PrefetchExtraParams extraParams, BuyNowPrefetchType type) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(type, "type");
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("BuyNowPrefetcher").d("prefetchOnLiveRoom");
        if (c0op6 == null) {
            return;
        }
        if (type == BuyNowPrefetchType.FIRST_SHOW) {
            Disposable disposableSubscribe = Completable.timer(500L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS201S0300000_7(c0op6, extraParams, type, 1), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(156), 55));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C325090Ci0.LIZIZ(disposableSubscribe);
        } else {
            eCLogService.tag("BuyNowPrefetchPitayaJudger").d("prefetchIfNeedWithDelay after 0s");
            LIZLLL(c0op6, extraParams, type);
        }
    }
}
