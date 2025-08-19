package kotlin.jvm.internal;

import X.C0DJO;
import X.C0DJU;
import X.C0DQ7;
import X.C0DQ9;
import X.C0DQH;
import X.C0DQI;
import X.C0DQO;
import X.C0E07;
import X.C342030DMg;
import X.C342330DNk;
import X.C361670Dzu;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PriceV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardListFeedResponse;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardPackResponse;
import com.bytedance.android.shopping.inflow.common.data.api.MixedProductFeedFirstCardResponse;
import com.bytedance.android.shopping.inflow.common.data.api.MixedProductFeedResponse;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS833S0100000_2;

/* loaded from: classes53.dex */
public class ALambdaS24S0200100_7 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(OrderListRequestViewModel orderListRequestViewModel, long j, C0E07 c0e07, int i) {
        super(1);
        this.$t = i;
        this.l1 = orderListRequestViewModel;
        this.j2 = j;
        this.l0 = c0e07;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        ChunkDataStream chunkDataStream = (ChunkDataStream) obj;
        if (chunkDataStream != null) {
            final OrderListRequestViewModel orderListRequestViewModel = (OrderListRequestViewModel) aLambdaS24S0200100_7.l1;
            final long j = aLambdaS24S0200100_7.j2;
            final C0E07 c0e07 = (C0E07) aLambdaS24S0200100_7.l0;
            chunkDataStream.subscribe(new ChunkDataObserver<DownLinkDataResponse>() { // from class: com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel$doChunkRequest$2$1
                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onComplete() {
                    C361670Dzu c361670Dzu;
                    Lazy lazy = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(551));
                    OrderListViewModel orderListViewModel = orderListRequestViewModel.f;
                    if (orderListViewModel != null && (c361670Dzu = orderListViewModel.b) != null) {
                        c361670Dzu.LJIIJJI = false;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "OrderListRequestViewModel$doChunkRequest$2$1_onComplete");
                    final OrderListRequestViewModel orderListRequestViewModel2 = orderListRequestViewModel;
                    transmitHandler.post(new Runnable() { // from class: X.0Dwn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DownLinkDataResponse downLinkDataResponse;
                            C361670Dzu c361670Dzu2;
                            OrderListRequestViewModel orderListRequestViewModel3 = orderListRequestViewModel2;
                            OrderListViewModel orderListViewModel2 = orderListRequestViewModel3.f;
                            if (orderListViewModel2 != null && (c361670Dzu2 = orderListViewModel2.b) != null) {
                                downLinkDataResponse = c361670Dzu2.LJIIL;
                            } else {
                                downLinkDataResponse = null;
                            }
                            C359760Dwp c359760Dwp = new C359760Dwp(true, false, downLinkDataResponse);
                            orderListRequestViewModel3.n = c359760Dwp;
                            Function1<? super C359760Dwp, Unit> function1 = orderListRequestViewModel3.p;
                            if (function1 != null) {
                                function1.invoke(c359760Dwp);
                            }
                        }
                    });
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onFailed(Throwable th) {
                    Lazy lazy = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZIZ("OrderListRequestViewModel", new ALambdaS833S0100000_2(th, 128));
                    OrderListRequestViewModel orderListRequestViewModel2 = orderListRequestViewModel;
                    if (!orderListRequestViewModel2.q) {
                        orderListRequestViewModel2.LIZ(c0e07, false);
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "OrderListRequestViewModel$doChunkRequest$2$1_onFailed");
                    final OrderListRequestViewModel orderListRequestViewModel3 = orderListRequestViewModel;
                    transmitHandler.post(new Runnable() { // from class: X.0Dwo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            OrderListRequestViewModel orderListRequestViewModel4 = orderListRequestViewModel3;
                            C359760Dwp c359760Dwp = new C359760Dwp(true, 5);
                            orderListRequestViewModel4.n = c359760Dwp;
                            Function1<? super C359760Dwp, Unit> function1 = orderListRequestViewModel4.p;
                            if (function1 != null) {
                                function1.invoke(c359760Dwp);
                            }
                        }
                    });
                }

                /* JADX WARN: Removed duplicated region for block: B:61:0x012e A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:67:0x0140  */
                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onNext(com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r12) {
                    /*
                        Method dump skipped, instructions count: 414
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel$doChunkRequest$2$1.onNext(java.lang.Object):void");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String header;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        BaseMainProductView baseMainProductView = (BaseMainProductView) aLambdaS24S0200100_7.l1;
        PromotionProductPriceStruct promotionProductPriceStruct = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (promotionProductPriceStruct != null) {
            header = promotionProductPriceStruct.getHeader();
        } else {
            header = null;
        }
        PromotionProductPriceStruct promotionProductPriceStruct2 = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        if (promotionProductPriceStruct2 != null) {
            suffix = promotionProductPriceStruct2.getSuffix();
        }
        baseMainProductView.getClass();
        it.setSuffixText(BaseMainProductView.LIZIZ(header, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String prefix;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        BaseMainProductView baseMainProductView = (BaseMainProductView) aLambdaS24S0200100_7.l1;
        PriceV2 priceV2 = (PriceV2) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (priceV2 != null) {
            prefix = priceV2.getPrefix();
        } else {
            prefix = null;
        }
        PriceV2 priceV22 = (PriceV2) aLambdaS24S0200100_7.l0;
        if (priceV22 != null) {
            suffix = priceV22.getSuffix();
        }
        baseMainProductView.getClass();
        it.setSuffixText(BaseMainProductView.LIZIZ(prefix, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String header;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        C0DJO c0djo = (C0DJO) aLambdaS24S0200100_7.l1;
        PromotionProductPriceStruct promotionProductPriceStruct = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (promotionProductPriceStruct != null) {
            header = promotionProductPriceStruct.getHeader();
        } else {
            header = null;
        }
        PromotionProductPriceStruct promotionProductPriceStruct2 = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        if (promotionProductPriceStruct2 != null) {
            suffix = promotionProductPriceStruct2.getSuffix();
        }
        it.setSuffixText(c0djo.LIZIZ(header, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String prefix;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        C0DJO c0djo = (C0DJO) aLambdaS24S0200100_7.l1;
        PriceV2 priceV2 = (PriceV2) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (priceV2 != null) {
            prefix = priceV2.getPrefix();
        } else {
            prefix = null;
        }
        PriceV2 priceV22 = (PriceV2) aLambdaS24S0200100_7.l0;
        if (priceV22 != null) {
            suffix = priceV22.getSuffix();
        }
        it.setSuffixText(c0djo.LIZIZ(prefix, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String header;
        PromotionDiscountPrice discountPrice;
        PromotionDiscountPrice discountPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        BaseMainProductView baseMainProductView = (BaseMainProductView) aLambdaS24S0200100_7.l1;
        PromotionProductPriceStruct promotionProductPriceStruct = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (promotionProductPriceStruct != null && (discountPrice2 = promotionProductPriceStruct.getDiscountPrice()) != null) {
            header = discountPrice2.getHeader();
        } else {
            header = null;
        }
        PromotionProductPriceStruct promotionProductPriceStruct2 = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        if (promotionProductPriceStruct2 != null && (discountPrice = promotionProductPriceStruct2.getDiscountPrice()) != null) {
            suffix = discountPrice.getSuffix();
        }
        baseMainProductView.getClass();
        it.setSuffixText(BaseMainProductView.LIZIZ(header, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String header;
        PromotionDiscountPrice discountPrice;
        PromotionDiscountPrice discountPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        C0DJO c0djo = (C0DJO) aLambdaS24S0200100_7.l1;
        PromotionProductPriceStruct promotionProductPriceStruct = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        String suffix = null;
        if (promotionProductPriceStruct != null && (discountPrice2 = promotionProductPriceStruct.getDiscountPrice()) != null) {
            header = discountPrice2.getHeader();
        } else {
            header = null;
        }
        PromotionProductPriceStruct promotionProductPriceStruct2 = (PromotionProductPriceStruct) aLambdaS24S0200100_7.l0;
        if (promotionProductPriceStruct2 != null && (discountPrice = promotionProductPriceStruct2.getDiscountPrice()) != null) {
            suffix = discountPrice.getSuffix();
        }
        it.setSuffixText(c0djo.LIZIZ(header, suffix));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        InFeedCardPackResponse inFeedCardPackResponse = (InFeedCardPackResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS24S0200100_7.j2, "/aweme/v2/commerce/common/pack");
        C342330DNk.LIZ(System.currentTimeMillis(), "request_end");
        List<FeedCard> cards = inFeedCardPackResponse.getCards();
        if (cards != null && !cards.isEmpty()) {
            ((InFeedCardRepository) aLambdaS24S0200100_7.l1).LJJ(inFeedCardPackResponse.getCards(), inFeedCardPackResponse.getExtra(), true);
            ((ArrayList) ((InFeedCardRepository) aLambdaS24S0200100_7.l1).h).addAll(0, inFeedCardPackResponse.getCards());
            ((Function1) aLambdaS24S0200100_7.l0).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS24S0200100_7.l0).invoke(Boolean.FALSE);
        }
        C342330DNk.LIZ(System.currentTimeMillis(), "render_start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        MixedProductFeedFirstCardResponse mixedProductFeedFirstCardResponse = (MixedProductFeedFirstCardResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS24S0200100_7.j2, "/aweme/v2/commerce/common/pack");
        if (mixedProductFeedFirstCardResponse.getCards() != null && (!mixedProductFeedFirstCardResponse.getCards().isEmpty())) {
            ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).LJJI(mixedProductFeedFirstCardResponse.getCards(), mixedProductFeedFirstCardResponse.getExtra(), true);
            ((ArrayList) ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).n).addAll(0, mixedProductFeedFirstCardResponse.getCards());
            ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).i = true;
            if (!((ArrayList) r0.j).isEmpty()) {
                MixedProductFeedRepository mixedProductFeedRepository = (MixedProductFeedRepository) aLambdaS24S0200100_7.l1;
                ((ArrayList) mixedProductFeedRepository.n).addAll(1, mixedProductFeedRepository.j);
                ((ArrayList) ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).j).clear();
            }
            MutableLiveData mutableLiveData = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).f;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).n);
            MutableLiveData mutableLiveData2 = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).g;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            Boolean bool = Boolean.TRUE;
            mutableLiveData2.setValue(bool);
            Function1 function1 = (Function1) aLambdaS24S0200100_7.l0;
            if (function1 != null) {
                function1.invoke(bool);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS24S0200100_7.l0;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        String prefix;
        String suffix;
        Integer styleType;
        Object objCreateFailure;
        PriceV2 subPrice;
        PriceV2 subPrice2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS24S0200100_7.j2));
        PromotionProductPriceStructV2 promotionProductPriceStructV2 = ((C0DJU) aLambdaS24S0200100_7.l1).e;
        Object obj2 = null;
        if (promotionProductPriceStructV2 != null && (subPrice2 = promotionProductPriceStructV2.getSubPrice()) != null) {
            prefix = subPrice2.getPrefix();
        } else {
            prefix = null;
        }
        it.setPrefixText(prefix);
        PromotionProductPriceStructV2 promotionProductPriceStructV22 = ((C0DJU) aLambdaS24S0200100_7.l1).e;
        if (promotionProductPriceStructV22 != null && (subPrice = promotionProductPriceStructV22.getSubPrice()) != null) {
            suffix = subPrice.getSuffix();
        } else {
            suffix = null;
        }
        it.setSuffixText(suffix);
        it.setSuffixTextMarginLeft(0);
        it.setPrefixMarginRight(0);
        PriceV2 priceV2 = (PriceV2) aLambdaS24S0200100_7.l0;
        if (priceV2 != null && (styleType = priceV2.getStyleType()) != null && styleType.intValue() == 2) {
            it.setShowStrikeThrough(true);
            it.setBasePriceTextSize(UIUtils.sp2px(((C0DJU) aLambdaS24S0200100_7.l1).getContext(), 13.0f));
            ((C0DJU) aLambdaS24S0200100_7.l1).getClass();
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73161823"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.bas145", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            Integer num = (Integer) obj2;
            if (num != null) {
                it.setPriceTextColor(num.intValue());
            }
        } else {
            it.setShowStrikeThrough(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        int iIntValue;
        Boolean boolValueOf;
        Integer numLIZ;
        MixedProductFeedResponse mixedProductFeedResponse = (MixedProductFeedResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS24S0200100_7.j2, "/aweme/v2/commerce/mix/inner/feed");
        MixedProductFeedRepository mixedProductFeedRepository = (MixedProductFeedRepository) aLambdaS24S0200100_7.l1;
        mixedProductFeedRepository.k++;
        C0DQI page = mixedProductFeedResponse.getPage();
        if (page != null && (numLIZ = page.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        mixedProductFeedRepository.f7143m = iIntValue;
        if (mixedProductFeedResponse.getCards() != null && (!mixedProductFeedResponse.getCards().isEmpty())) {
            ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).LJJI(mixedProductFeedResponse.getCards(), mixedProductFeedResponse.getExtra(), false);
            MixedProductFeedRepository mixedProductFeedRepository2 = (MixedProductFeedRepository) aLambdaS24S0200100_7.l1;
            if (mixedProductFeedRepository2.i) {
                ((ArrayList) mixedProductFeedRepository2.n).addAll(mixedProductFeedResponse.getCards());
                MutableLiveData mutableLiveData = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).f;
                Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
                mutableLiveData.setValue(((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).n);
            } else {
                ((ArrayList) mixedProductFeedRepository2.j).addAll(mixedProductFeedResponse.getCards());
            }
            MutableLiveData mutableLiveData2 = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).d;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            mutableLiveData2.setValue(LoadStatus.SUCCESS);
            Function1 function1 = (Function1) aLambdaS24S0200100_7.l0;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            MutableLiveData mutableLiveData3 = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).d;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            mutableLiveData3.setValue(LoadStatus.FINISH_NO_MORE);
        }
        MutableLiveData mutableLiveData4 = ((MixedProductFeedRepository) aLambdaS24S0200100_7.l1).e;
        Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
        C0DQI page2 = mixedProductFeedResponse.getPage();
        if (page2 != null) {
            boolValueOf = Boolean.valueOf(page2.LIZIZ());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        mutableLiveData4.setValue(boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS24S0200100_7 aLambdaS24S0200100_7, Object obj) {
        int iIntValue;
        String strLJ;
        String strLJII;
        Integer numLIZ;
        InFeedCardListFeedResponse inFeedCardListFeedResponse = (InFeedCardListFeedResponse) obj;
        C0DQO.LIZ(SystemClock.uptimeMillis() - aLambdaS24S0200100_7.j2, "/aweme/v2/commerce/inner/activity_feed");
        C342330DNk.LIZ(System.currentTimeMillis(), "request_end");
        ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).k = inFeedCardListFeedResponse.getCartUrl();
        InFeedCardListStyleRepository inFeedCardListStyleRepository = (InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1;
        inFeedCardListStyleRepository.d++;
        C0DQI page = inFeedCardListFeedResponse.getPage();
        if (page != null && (numLIZ = page.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        inFeedCardListStyleRepository.f = iIntValue;
        if (inFeedCardListFeedResponse.getFeed() != null && (!inFeedCardListFeedResponse.getFeed().isEmpty())) {
            InFeedCardListStyleRepository inFeedCardListStyleRepository2 = (InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1;
            List<C0DQ9> feed = inFeedCardListFeedResponse.getFeed();
            C342030DMg extra = inFeedCardListFeedResponse.getExtra();
            inFeedCardListStyleRepository2.getClass();
            for (C0DQ9 c0dq9 : feed) {
                C0DQH c0dqhLIZ = c0dq9.LIZ();
                String strLIZ = null;
                if (c0dqhLIZ != null) {
                    if (extra != null) {
                        strLIZ = extra.LIZ();
                    }
                    c0dqhLIZ.LIZIZ = strLIZ;
                }
                C0DQ7 c0dq7LIZIZ = c0dq9.LIZIZ();
                if (c0dq7LIZIZ == null || (strLJII = c0dq7LIZIZ.LJII()) == null || strLJII.length() == 0) {
                    C0DQ7 c0dq7LIZIZ2 = c0dq9.LIZIZ();
                    if (c0dq7LIZIZ2 != null) {
                        c0dq7LIZIZ2.LJIIL(inFeedCardListStyleRepository2.b.getRecommendInfo());
                    }
                }
            }
            if (inFeedCardListStyleRepository2.b.getInFeedType() == 2 || inFeedCardListStyleRepository2.b.getInFeedType() == 3) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = feed.iterator();
                while (it.hasNext()) {
                    C0DQ7 c0dq7LIZIZ3 = ((C0DQ9) it.next()).LIZIZ();
                    if (c0dq7LIZIZ3 != null && (strLJ = c0dq7LIZIZ3.LJ()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("2_");
                        sb.append(strLJ);
                        arrayList.add(StringBuilderCache.release(sb));
                    }
                }
                inFeedCardListStyleRepository2.b.appendRecFilters(arrayList);
            }
            ((ArrayList) ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).g).addAll(inFeedCardListFeedResponse.getFeed());
            MutableLiveData mutableLiveData = ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).j;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).g);
            MutableLiveData mutableLiveData2 = ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).h;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            mutableLiveData2.setValue(LoadStatus.SUCCESS);
            Function1 function1 = (Function1) aLambdaS24S0200100_7.l0;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            MutableLiveData mutableLiveData3 = ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).h;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            mutableLiveData3.setValue(LoadStatus.FINISH_NO_MORE);
        }
        C0DQI page2 = inFeedCardListFeedResponse.getPage();
        if (page2 != null) {
            boolean zLIZIZ = page2.LIZIZ();
            MutableLiveData mutableLiveData4 = ((InFeedCardListStyleRepository) aLambdaS24S0200100_7.l1).i;
            Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
            mutableLiveData4.setValue(Boolean.valueOf(zLIZIZ));
        }
        C342330DNk.LIZ(System.currentTimeMillis(), "render_start");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67239939) kotlin.jvm.internal.ALambdaS24S0200100_7.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67239941) kotlin.jvm.internal.ALambdaS24S0200100_7.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS24S0200100_7, kotlin.jvm.internal.Lambda] */
    public ALambdaS24S0200100_7(long j, long j2, InFeedCardRepository inFeedCardRepository, Function1<? super Boolean, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = inFeedCardRepository;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67305475) kotlin.jvm.internal.ALambdaS24S0200100_7.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67305477) kotlin.jvm.internal.ALambdaS24S0200100_7.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS24S0200100_7, kotlin.jvm.internal.Lambda] */
    public ALambdaS24S0200100_7(long j, long j2, MixedProductFeedRepository mixedProductFeedRepository, Function1<? super Boolean, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = mixedProductFeedRepository;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(long j, C0DJO c0djo, PriceV2 priceV2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c0djo;
        this.l0 = priceV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(long j, C0DJU c0dju, PriceV2 priceV2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c0dju;
        this.l0 = priceV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(long j, BaseMainProductView baseMainProductView, PriceV2 priceV2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = baseMainProductView;
        this.l0 = priceV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(long j, BaseMainProductView baseMainProductView, PromotionProductPriceStruct promotionProductPriceStruct, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = baseMainProductView;
        this.l0 = promotionProductPriceStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0200100_7(long j, C0DJO c0djo, PromotionProductPriceStruct promotionProductPriceStruct, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c0djo;
        this.l0 = promotionProductPriceStruct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67698691) kotlin.jvm.internal.ALambdaS24S0200100_7.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS24S0200100_7) (LINE:67698693) kotlin.jvm.internal.ALambdaS24S0200100_7.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS24S0200100_7, kotlin.jvm.internal.Lambda] */
    public ALambdaS24S0200100_7(long j, long j2, InFeedCardListStyleRepository inFeedCardListStyleRepository, Function1<? super Boolean, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = inFeedCardListStyleRepository;
        ?? lambda = new Lambda(1);
    }
}
