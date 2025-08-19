package kotlin.jvm.internal;

import X.InterfaceC330490Cqi;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS18S0010000_7 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0010000_7(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL(aLambdaS18S0010000_7.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJIFFI(aLambdaS18S0010000_7.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJ(aLambdaS18S0010000_7.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJI(aLambdaS18S0010000_7.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        CartState setState = (CartState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS18S0010000_7.z0, setState.fpsValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS18S0010000_7 aLambdaS18S0010000_7, Object obj) {
        ProductFeedState setState = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.navBtnVO, setState.activityVO, setState.isLoadingMore, setState.hasMore, setState.headerList, setState.guessULikeList, setState.firstLoadGuessULikeResourceCardList, setState.isRecommendUpdateRequest, setState.isResourceCardLoaded, setState.cardList, setState.topicCardPosition, setState.mallDivertResourceCard, aLambdaS18S0010000_7.z0, setState.searchCard, setState.goodPriceCards, setState.goodPriceStrips, setState.removeGoodPriceCardByProdId);
    }
}
