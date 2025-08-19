package kotlin.jvm.internal;

import X.AbstractViewOnClickListenerC600230NZi;
import X.C620730OGe;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.prebind.ECHybridRecyclerViewPreBindHelper;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ProductIndex;
import com.bytedance.android.ec.model.playback.ReplayCard;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.playback.ReplayParams;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.FansClubBubbleConfig;
import com.bytedance.android.shopping.store.home.entity.FansClubInfo;
import com.bytedance.android.shopping.store.lifecycle.StoreLogLifecycle;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECFullDiscountProductCardGroupPresenter;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECShopClassificationProductCardGroupPresenter;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class ALambdaS159S0101000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        ((MallSloganLoadingComponent) aLambdaS159S0101000_14.l0).LIZIZ().j3(aLambdaS159S0101000_14.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        final ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS159S0101000_14.l0;
        TransmitHandler transmitHandler = eCMallFeed.LJIIZILJ;
        final int i = aLambdaS159S0101000_14.i1;
        transmitHandler.post(new Runnable() { // from class: X.0MsE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ECHybridListEngine eCHybridListEngine;
                ECHybridRecyclerView recyclerView;
                ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper;
                ECMallFeed eCMallFeed2 = eCMallFeed;
                if (eCMallFeed2.LJJLIIIJLJLI && (eCHybridListEngine = eCMallFeed2.LJJIL) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && recyclerView.getScrollState() == 0 && (eCHybridRecyclerViewPreBindHelper = eCMallFeed.LJLJLLL) != null) {
                    eCHybridRecyclerViewPreBindHelper.LIZJ(null, Integer.valueOf(i), null, null, true);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        int iIntValue;
        FansClubBubbleConfig fansClubBubbleConfig;
        Integer showLimit;
        AbstractViewOnClickListenerC600230NZi abstractViewOnClickListenerC600230NZi = (AbstractViewOnClickListenerC600230NZi) aLambdaS159S0101000_14.l0;
        int i = aLambdaS159S0101000_14.i1 + 1;
        FansClubInfo fansInfo = abstractViewOnClickListenerC600230NZi.d0().f.getFansInfo();
        if (fansInfo != null && (fansClubBubbleConfig = fansInfo.getFansClubBubbleConfig()) != null && (showLimit = fansClubBubbleConfig.getShowLimit()) != null) {
            iIntValue = showLimit.intValue();
        } else {
            iIntValue = 2;
        }
        int iMin = Math.min(i, iIntValue);
        SharedPrefHelper sharedPrefHelperC0 = abstractViewOnClickListenerC600230NZi.c0();
        sharedPrefHelperC0.LJIIIZ(Integer.valueOf(iMin), abstractViewOnClickListenerC600230NZi.R0());
        sharedPrefHelperC0.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        Function1<? super Integer, Unit> function1 = ((ECFullDiscountProductCardGroupPresenter) aLambdaS159S0101000_14.l0).LLJZ().k;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aLambdaS159S0101000_14.i1));
        }
        UIUtils.displayToast(((ECFullDiscountProductCardGroupPresenter) aLambdaS159S0101000_14.l0).getQContext().context(), ((ECFullDiscountProductCardGroupPresenter) aLambdaS159S0101000_14.l0).getQContext().context().getString(R.string.__res_0x7f112941));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        String tabNameSecond = ((ECShopClassificationProductCardGroupPresenter) aLambdaS159S0101000_14.l0).LLJZ().Zk1().getTabNameSecond();
        if (tabNameSecond != null && !StringsKt__StringsKt.isBlank(tabNameSecond)) {
            String tabNameSecond2 = ((ECShopClassificationProductCardGroupPresenter) aLambdaS159S0101000_14.l0).LLJZ().Zk1().getTabNameSecond();
            if (tabNameSecond2 == null) {
                return "";
            }
            return tabNameSecond2;
        }
        if (aLambdaS159S0101000_14.i1 == 1) {
            return "103";
        }
        return "102";
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        String secShopId;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onTabSelected]tabID:");
        sb.append(aLambdaS159S0101000_14.i1);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onTabSelected]secShopID:");
        ECStoreParam eCStoreParam = ((StoreLogLifecycle) aLambdaS159S0101000_14.l0).LIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        sb2.append(secShopId);
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS159S0101000_14 aLambdaS159S0101000_14) {
        List<ProductIndex> productsWithIndex;
        ArrayList arrayList;
        List<ReplayCard> productReplayCards;
        boolean zBooleanValue;
        Boolean boolIsFromLive;
        List<ProductIndex> productsWithIndex2;
        ExplainPlaybackRequest commentaryV2QuestParams = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getCommentaryV2QuestParams();
        int i = aLambdaS159S0101000_14.i1;
        ReplayCards initialReplayCards = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getInitialReplayCards();
        String targetEntranceInfo = null;
        if (initialReplayCards != null) {
            productsWithIndex = initialReplayCards.getProductsWithIndex();
        } else {
            productsWithIndex = null;
        }
        ReplayCards initialReplayCards2 = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getInitialReplayCards();
        if (initialReplayCards2 != null && (productsWithIndex2 = initialReplayCards2.getProductsWithIndex()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(productsWithIndex2, 10));
            Iterator<T> it = productsWithIndex2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ProductIndex) it.next()).getPromotionId());
            }
        } else {
            arrayList = null;
        }
        ReplayCards initialReplayCards3 = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getInitialReplayCards();
        if (initialReplayCards3 != null) {
            productReplayCards = initialReplayCards3.getProductReplayCards();
        } else {
            productReplayCards = null;
        }
        long initialReplayCardsServerTime = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getInitialReplayCardsServerTime();
        String replayType = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getReplayType();
        ReplayParams replayExtraParams = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getReplayExtraParams();
        if (replayExtraParams != null && (boolIsFromLive = replayExtraParams.isFromLive()) != null) {
            zBooleanValue = boolIsFromLive.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        ReplayParams replayExtraParams2 = ((IECLiveReplayParams) aLambdaS159S0101000_14.l0).getReplayExtraParams();
        if (replayExtraParams2 != null) {
            targetEntranceInfo = replayExtraParams2.getTargetEntranceInfo();
        }
        return new C620730OGe(commentaryV2QuestParams, i, productsWithIndex, arrayList, productReplayCards, initialReplayCardsServerTime, replayType, boolValueOf, targetEntranceInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(IECLiveReplayParams iECLiveReplayParams, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iECLiveReplayParams;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(ECFullDiscountProductCardGroupPresenter eCFullDiscountProductCardGroupPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCFullDiscountProductCardGroupPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(MallSloganLoadingComponent mallSloganLoadingComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mallSloganLoadingComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(ECShopClassificationProductCardGroupPresenter eCShopClassificationProductCardGroupPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCShopClassificationProductCardGroupPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(ECMallFeed eCMallFeed, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCMallFeed;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(AbstractViewOnClickListenerC600230NZi abstractViewOnClickListenerC600230NZi, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = abstractViewOnClickListenerC600230NZi;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0101000_14(int i, StoreLogLifecycle storeLogLifecycle, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = storeLogLifecycle;
    }
}
