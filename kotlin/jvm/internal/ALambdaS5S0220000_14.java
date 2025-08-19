package kotlin.jvm.internal;

import X.C0NL9;
import android.os.SystemClock;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data.ExplainCardPopStrategyConfig;
import com.bytedance.android.shopping.store.mall.follows.PageLoadStatus;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS5S0220000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0220000_14 aLambdaS5S0220000_14, Object obj) {
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        ECLivePerformanceMonitor eCLivePerformanceMonitorLJ = ((RelatedCardWidgetController) aLambdaS5S0220000_14.l1).LJ();
        if (eCLivePerformanceMonitorLJ != null) {
            eCLivePerformanceMonitorLJ.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "request_end");
        }
        ((RelatedCardWidgetController) aLambdaS5S0220000_14.l1).LJI(eCUIPromotion, aLambdaS5S0220000_14.z3, aLambdaS5S0220000_14.z2, (Function1) aLambdaS5S0220000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0220000_14 aLambdaS5S0220000_14, Object obj) {
        Integer numValueOf;
        String str;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        ECLivePerformanceMonitor eCLivePerformanceMonitorLIZLLL = ((ExplainCardWidgetController) aLambdaS5S0220000_14.l1).LIZLLL();
        if (eCLivePerformanceMonitorLIZLLL != null) {
            eCLivePerformanceMonitorLIZLLL.LJI();
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5});
        ExplainCardPopStrategyConfig ec_live_card_popup_strategy = ECLiveABUtils.INSTANCE.getEC_LIVE_CARD_POPUP_STRATEGY();
        if (ec_live_card_popup_strategy != null) {
            numValueOf = Integer.valueOf(ec_live_card_popup_strategy.getCardPopupType());
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
            str = "first_auto_host";
        } else {
            str = "first_explain";
        }
        ((ExplainCardWidgetController) aLambdaS5S0220000_14.l1).LJFF(eCUIPromotion, aLambdaS5S0220000_14.z3, aLambdaS5S0220000_14.z2, false, str, (Function1) aLambdaS5S0220000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0220000_14 aLambdaS5S0220000_14, Object obj) {
        LoadStatus loadStatus;
        Function1 function1 = (Function1) aLambdaS5S0220000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        if (aLambdaS5S0220000_14.z2) {
            C0NL9 c0nl9 = ((BaseFollowStoreViewModel) aLambdaS5S0220000_14.l1).n;
            if (c0nl9 != null) {
                c0nl9.LJ = Long.valueOf(System.currentTimeMillis());
            }
            C0NL9 c0nl92 = ((BaseFollowStoreViewModel) aLambdaS5S0220000_14.l1).n;
            if (c0nl92 != null) {
                c0nl92.LIZ(aLambdaS5S0220000_14.z2, PageLoadStatus.ERROR, 100);
            }
        }
        QLiveData<LoadStatus> qLiveData = ((BaseFollowStoreViewModel) aLambdaS5S0220000_14.l1).f;
        if (!aLambdaS5S0220000_14.z2 && !aLambdaS5S0220000_14.z3) {
            loadStatus = LoadStatus.LoadMoreError;
        } else {
            loadStatus = LoadStatus.InitializeError;
        }
        qLiveData.setValue(loadStatus);
        ((BaseFollowStoreViewModel) aLambdaS5S0220000_14.l1).i = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0220000_14(ExplainCardWidgetController explainCardWidgetController, ExplainCardWidgetController explainCardWidgetController2, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = explainCardWidgetController;
        this.z3 = explainCardWidgetController2;
        this.z2 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0220000_14(RelatedCardWidgetController relatedCardWidgetController, RelatedCardWidgetController relatedCardWidgetController2, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = relatedCardWidgetController;
        this.z3 = relatedCardWidgetController2;
        this.z2 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0220000_14(Function1 function1, Function1<? super Boolean, Unit> function12, boolean z, BaseFollowStoreViewModel baseFollowStoreViewModel, boolean z2) {
        super(1);
        this.$t = z2 ? 1 : 0;
        this.l0 = function1;
        this.z2 = function12;
        this.l1 = z;
        this.z3 = baseFollowStoreViewModel;
    }
}
