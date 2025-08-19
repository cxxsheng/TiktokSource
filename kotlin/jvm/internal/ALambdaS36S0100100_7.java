package kotlin.jvm.internal;

import X.C0D5L;
import X.C0D9W;
import X.C0DDR;
import X.C0DDS;
import X.C0DJU;
import X.C0DNU;
import X.C0DQI;
import X.C0DQO;
import X.C0OL7;
import X.C1886380z4z;
import X.C326750Ckg;
import X.C338820D9x;
import X.C338980DAn;
import X.C339960DEh;
import X.C357840Dtj;
import X.InterfaceC361720Dzz;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PriceV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.fullproductinflow.view.priceview.InflowFullPriceView;
import com.bytedance.android.shopping.feed.widget.InFlowPriceViewV0;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardFeedResponse;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.data.api.PromoFeedActivityConfResponse;
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.model.OrderListPreloadResultCode;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS36S0100100_7 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(InterfaceC361720Dzz interfaceC361720Dzz, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC361720Dzz;
        this.j1 = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String strLIZIZ;
        C0DDS c0ddsLIZ;
        C0DDS c0ddsLIZ2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        C0DDR c0ddr = ((InflowFullPriceView) aLambdaS36S0100100_7.l0).f;
        String strLIZJ = null;
        if (c0ddr != null && (c0ddsLIZ2 = c0ddr.LIZ()) != null) {
            strLIZIZ = c0ddsLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        it.setPrefixText(strLIZIZ);
        C0DDR c0ddr2 = ((InflowFullPriceView) aLambdaS36S0100100_7.l0).f;
        if (c0ddr2 != null && (c0ddsLIZ = c0ddr2.LIZ()) != null) {
            strLIZJ = c0ddsLIZ.LIZJ();
        }
        it.setSuffixText(strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        InterfaceC361720Dzz interfaceC361720Dzz = (InterfaceC361720Dzz) aLambdaS36S0100100_7.l0;
        OrderListPreloadResultCode orderListPreloadResultCode = OrderListPreloadResultCode.GET_SCHEMA_FAILURE;
        interfaceC361720Dzz.onResult(false, orderListPreloadResultCode.getCode(), orderListPreloadResultCode.getMsg());
        OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode.getCode());
        OrderListPreloadController.LJIIJ = System.currentTimeMillis() - aLambdaS36S0100100_7.j1;
        OrderListPreloadController.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String str;
        PromotionDiscountPrice promotionDiscountPrice;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        C338820D9x c338820D9x = ((ProductFlowCardDiscountOrMarketPriceView) aLambdaS36S0100100_7.l0).g;
        if (c338820D9x != null && (promotionDiscountPrice = c338820D9x.q) != null && C0D9W.LJIL(promotionDiscountPrice)) {
            str = ((ProductFlowCardDiscountOrMarketPriceView) aLambdaS36S0100100_7.l0).f;
        } else {
            str = null;
        }
        it.setSuffixText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String header;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        PromotionProductPriceStruct promotionProductPriceStruct = ((InFlowPriceViewV0) aLambdaS36S0100100_7.l0).e;
        String suffix = null;
        if (promotionProductPriceStruct != null) {
            header = promotionProductPriceStruct.getHeader();
        } else {
            header = null;
        }
        it.setPrefixText(header);
        PromotionProductPriceStruct promotionProductPriceStruct2 = ((InFlowPriceViewV0) aLambdaS36S0100100_7.l0).e;
        if (promotionProductPriceStruct2 != null) {
            suffix = promotionProductPriceStruct2.getSuffix();
        }
        it.setSuffixText(suffix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String header;
        PromotionDiscountPrice discountPrice;
        PromotionDiscountPrice discountPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        PromotionProductPriceStruct promotionProductPriceStruct = ((InFlowPriceViewV0) aLambdaS36S0100100_7.l0).e;
        String suffix = null;
        if (promotionProductPriceStruct != null && (discountPrice2 = promotionProductPriceStruct.getDiscountPrice()) != null) {
            header = discountPrice2.getHeader();
        } else {
            header = null;
        }
        it.setPrefixText(header);
        PromotionProductPriceStruct promotionProductPriceStruct2 = ((InFlowPriceViewV0) aLambdaS36S0100100_7.l0).e;
        if (promotionProductPriceStruct2 != null && (discountPrice = promotionProductPriceStruct2.getDiscountPrice()) != null) {
            suffix = discountPrice.getSuffix();
        }
        it.setSuffixText(suffix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String header;
        PromotionDiscountPrice discountPrice;
        PromotionDiscountPrice discountPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        PromotionProductPriceStruct promotionProductPriceStruct = ((C339960DEh) aLambdaS36S0100100_7.l0).c;
        String suffix = null;
        if (promotionProductPriceStruct != null && (discountPrice2 = promotionProductPriceStruct.getDiscountPrice()) != null) {
            header = discountPrice2.getHeader();
        } else {
            header = null;
        }
        it.setPrefixText(header);
        PromotionProductPriceStruct promotionProductPriceStruct2 = ((C339960DEh) aLambdaS36S0100100_7.l0).c;
        if (promotionProductPriceStruct2 != null && (discountPrice = promotionProductPriceStruct2.getDiscountPrice()) != null) {
            suffix = discountPrice.getSuffix();
        }
        it.setSuffixText(suffix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String header;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        PromotionProductPriceStruct promotionProductPriceStruct = ((C339960DEh) aLambdaS36S0100100_7.l0).c;
        String suffix = null;
        if (promotionProductPriceStruct != null) {
            header = promotionProductPriceStruct.getHeader();
        } else {
            header = null;
        }
        it.setPrefixText(header);
        PromotionProductPriceStruct promotionProductPriceStruct2 = ((C339960DEh) aLambdaS36S0100100_7.l0).c;
        if (promotionProductPriceStruct2 != null) {
            suffix = promotionProductPriceStruct2.getSuffix();
        }
        it.setSuffixText(suffix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = ((C0D5L) aLambdaS36S0100100_7.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        priceBuilder.setPriceTextColor(companion.getColor(context, R.color.white));
        priceBuilder.setBasePriceTextSize(C357840Dtj.LIZIZ(21));
        priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
        priceBuilder.setYuanSymbolTextSizeRatio(0.8f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = ((C0D5L) aLambdaS36S0100100_7.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        priceBuilder.setPriceTextColor(companion.getColor(context, R.color.white));
        priceBuilder.setBasePriceTextSize(C357840Dtj.LIZIZ(21));
        priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
        priceBuilder.setYuanSymbolTextSizeRatio(0.8f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String prefix;
        PriceV2 mainPrice;
        PriceV2 mainPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        PromotionProductPriceStructV2 promotionProductPriceStructV2 = ((C0DJU) aLambdaS36S0100100_7.l0).e;
        String suffix = null;
        if (promotionProductPriceStructV2 != null && (mainPrice2 = promotionProductPriceStructV2.getMainPrice()) != null) {
            prefix = mainPrice2.getPrefix();
        } else {
            prefix = null;
        }
        it.setPrefixText(prefix);
        PromotionProductPriceStructV2 promotionProductPriceStructV22 = ((C0DJU) aLambdaS36S0100100_7.l0).e;
        if (promotionProductPriceStructV22 != null && (mainPrice = promotionProductPriceStructV22.getMainPrice()) != null) {
            suffix = mainPrice.getSuffix();
        }
        it.setSuffixText(suffix);
        it.setSuffixTextMarginLeft(C357840Dtj.LIZ(2));
        it.setPrefixMarginRight(C357840Dtj.LIZ(2));
        it.setPrefixTextBold(true);
        it.setSuffixTextBold(true);
        it.setYuanSymbolBold(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        PromoFeedActivityConfResponse promoFeedActivityConfResponse = (PromoFeedActivityConfResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS36S0100100_7.j1, "/aweme/v2/commerce/inner/feed_activity");
        MutableLiveData mutableLiveData = ((PromoFeedActivityRepository) aLambdaS36S0100100_7.l0).d;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue(Boolean.FALSE);
        if (promoFeedActivityConfResponse.getPageConfig() != null) {
            MutableLiveData mutableLiveData2 = ((PromoFeedActivityRepository) aLambdaS36S0100100_7.l0).e;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            mutableLiveData2.setValue(promoFeedActivityConfResponse.getPageConfig());
        }
        List<FeedCard> feed = promoFeedActivityConfResponse.getFeed();
        if (feed != null && !feed.isEmpty()) {
            MutableLiveData mutableLiveData3 = ((PromoFeedActivityRepository) aLambdaS36S0100100_7.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            mutableLiveData3.setValue(promoFeedActivityConfResponse.getFeed());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = ((C0D5L) aLambdaS36S0100100_7.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        priceBuilder.setPriceTextColor(companion.getColor(context, R.color.__res_0x7f060b08));
        priceBuilder.setBasePriceTextSize(C357840Dtj.LIZIZ(15));
        priceBuilder.setYuanSymbolTextSizeRatio(0.8f);
        priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
        priceBuilder.setPriceBold(true);
        priceBuilder.setYuanSymbolBold(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        String strLIZJ;
        String strLJ;
        C338980DAn c338980DAnLJFF;
        String strLIZ;
        Object objCreateFailure;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS36S0100100_7.j1));
        C0DDR c0ddr = ((InflowFullPriceView) aLambdaS36S0100100_7.l0).f;
        Object obj2 = null;
        if (c0ddr != null) {
            strLIZJ = c0ddr.LIZJ();
        } else {
            strLIZJ = null;
        }
        it.setPrefixText(strLIZJ);
        C0DDR c0ddr2 = ((InflowFullPriceView) aLambdaS36S0100100_7.l0).f;
        if (c0ddr2 != null) {
            strLJ = c0ddr2.LJ();
        } else {
            strLJ = null;
        }
        it.setSuffixText(strLJ);
        C0DDR c0ddr3 = ((InflowFullPriceView) aLambdaS36S0100100_7.l0).f;
        if (c0ddr3 != null && (c338980DAnLJFF = c0ddr3.LJFF()) != null && (strLIZ = c338980DAnLJFF.LIZ()) != null) {
            ((InflowFullPriceView) aLambdaS36S0100100_7.l0).getClass();
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.pri45.inf137", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            Integer num = (Integer) obj2;
            if (num != null) {
                int iIntValue = num.intValue();
                it.setPriceTextColor(iIntValue);
                it.setPrefixTextColor(iIntValue);
                it.setSuffixTextColor(iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS36S0100100_7 aLambdaS36S0100100_7, Object obj) {
        int iIntValue;
        Object orNull;
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        boolean zLIZIZ;
        Integer numLIZ;
        InFeedCardFeedResponse inFeedCardFeedResponse = (InFeedCardFeedResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS36S0100100_7.j1, "/aweme/v2/commerce/inner/feed");
        InFeedCardRepository inFeedCardRepository = (InFeedCardRepository) aLambdaS36S0100100_7.l0;
        inFeedCardRepository.j = false;
        inFeedCardRepository.e++;
        C0DQI page = inFeedCardFeedResponse.getPage();
        if (page != null && (numLIZ = page.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        inFeedCardRepository.g = iIntValue;
        List<FeedCard> cards = inFeedCardFeedResponse.getCards();
        if (cards != null && !cards.isEmpty()) {
            ((InFeedCardRepository) aLambdaS36S0100100_7.l0).LJJ(inFeedCardFeedResponse.getCards(), inFeedCardFeedResponse.getExtra(), false);
            ((ArrayList) ((InFeedCardRepository) aLambdaS36S0100100_7.l0).h).addAll(inFeedCardFeedResponse.getCards());
        }
        InFeedCardRepository inFeedCardRepository2 = (InFeedCardRepository) aLambdaS36S0100100_7.l0;
        Consumer<C0DNU> consumer = inFeedCardRepository2.i;
        if (consumer != null) {
            List<FeedCard> list = inFeedCardRepository2.h;
            C0DQI page2 = inFeedCardFeedResponse.getPage();
            if (page2 != null) {
                zLIZIZ = page2.LIZIZ();
            } else {
                zLIZIZ = true;
            }
            consumer.accept(new C0DNU(true, list, zLIZIZ));
        }
        Object value = ((InFeedCardRepository) aLambdaS36S0100100_7.l0).k.getValue();
        List<FeedCard> list2 = ((InFeedCardRepository) aLambdaS36S0100100_7.l0).h;
        value.getClass();
        Intrinsics.checkNotNullParameter(list2, "list");
        if (C326750Ckg.LIZ()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                FeedCardProduct product2 = ((FeedCard) it.next()).getProduct();
                if (product2 != null && (product = product2.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (images = baseInfo.getImages()) != null) {
                    arrayList.add(images);
                }
            }
            Iterator it2 = CollectionsKt__IterablesKt.flatten(arrayList).iterator();
            while (it2.hasNext()) {
                List<String> urlList = ((ECUrlModel) it2.next()).getUrlList();
                if (urlList != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
                } else {
                    orNull = null;
                }
                C0OL7.LIZLLL(new C0OL7(orNull, new C1886380z4z("ec_mall_infeed", "mall_infeed_product_image")));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, PromoFeedActivityRepository promoFeedActivityRepository, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = promoFeedActivityRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, InFeedCardRepository inFeedCardRepository, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = inFeedCardRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, C0D5L c0d5l, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0d5l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, C0DJU c0dju, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0dju;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, C339960DEh c339960DEh, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c339960DEh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, InflowFullPriceView inflowFullPriceView, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = inflowFullPriceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, InFlowPriceViewV0 inFlowPriceViewV0, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = inFlowPriceViewV0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0100100_7(long j, ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = productFlowCardDiscountOrMarketPriceView;
    }
}
