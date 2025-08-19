package com.bytedance.android.shopping.buynow.data.repo;

import X.C337620D5h;
import X.C350090DhE;
import X.C350120DhH;
import X.C350130DhI;
import X.C350230DhS;
import X.C350350Dhe;
import X.C350400Dhj;
import X.C350710DiE;
import X.C350720DiF;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;
import com.bytedance.android.shopping.buynow.opt.BuyNowPrefetcher;
import com.bytedance.android.shopping.buynow.ultimate.data.remote.UltimateBuyNowApi;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class BuyNowRepository {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IOrderSchema orderSchema) {
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        if (C337620D5h.LJIILJJIL(orderSchema.getQueryParam("ultimate_buy_ab"), 0) > 0) {
            return "/order/component/confirmOrder/";
        }
        if (Intrinsics.areEqual(orderSchema.getHost(), "continue_pay")) {
            return "/order/yata/getPayMethod";
        }
        return "/order/yata/confirmOrderRender";
    }

    public static void LIZIZ(C350090DhE requestBuilder) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        C350230DhS c350230DhSLIZ = requestBuilder.LIZ(false);
        if (!(c350230DhSLIZ.LIZ instanceof C350120DhH)) {
            return;
        }
        C350400Dhj c350400DhjLIZ = BuyNowPrefetcher.LIZ(requestBuilder.LIZ);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetcher");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetch api cache key ");
        sb.append(c350400DhjLIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C350120DhH req = (C350120DhH) c350230DhSLIZ.LIZ;
        int i = c350230DhSLIZ.LIZIZ;
        int i2 = c350230DhSLIZ.LIZJ;
        String queryParam = requestBuilder.LIZ.getQueryParam("shape");
        if (queryParam != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam);
        } else {
            intOrNull = null;
        }
        String queryParam2 = requestBuilder.LIZ.getQueryParam("biz_identity");
        Intrinsics.checkNotNullParameter(req, "req");
        UltimateBuyNowApi.LIZ.getClass();
        Observable observableSubscribeOn = C350350Dhe.LIZ(C350720DiF.LIZJ.getPrefetchForUltimateBuy(req, i, i2, intOrNull, queryParam2), c350400DhjLIZ).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null) {
            observableSubscribeOn.subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(154), 52), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository$prefetchUltimateBuy$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BuyNowPrefetcher");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prefetch api on error ");
                    sb2.append(th.getCause());
                    eCLoggerTag2.d(StringBuilderCache.release(sb2));
                    return Unit.INSTANCE;
                }
            }, 52));
        }
    }

    public static Observable LIZJ(C350130DhI req, int i, int i2, Integer num) {
        String webcastAppId;
        Intrinsics.checkNotNullParameter(req, "req");
        BuyNowApi.LIZ.getClass();
        BuyNowApi buyNowApi = C350710DiE.LIZJ;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            webcastAppId = iAdapterService.getWebcastAppId();
        } else {
            webcastAppId = null;
        }
        return buyNowApi.getQuery(req, i, i2, num, webcastAppId);
    }

    public static Observable LIZLLL(C350120DhH req, int i, int i2, Integer num, boolean z) {
        String webcastAppId;
        Intrinsics.checkNotNullParameter(req, "req");
        if (z) {
            UltimateBuyNowApi.LIZ.getClass();
            return C350720DiF.LIZJ.getPrefetchForUltimateBuy(req, i, i2, num, null);
        }
        UltimateBuyNowApi.LIZ.getClass();
        UltimateBuyNowApi ultimateBuyNowApi = C350720DiF.LIZJ;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            webcastAppId = iAdapterService.getWebcastAppId();
        } else {
            webcastAppId = null;
        }
        return ultimateBuyNowApi.getQueryForUltimateBuy(req, i, i2, num, webcastAppId);
    }
}
