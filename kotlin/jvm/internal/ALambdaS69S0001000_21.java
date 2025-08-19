package kotlin.jvm.internal;

import X.C1178580gfN;
import X.C877210YMq;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS69S0001000_21 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0001000_21 aLambdaS69S0001000_21) {
        return Integer.valueOf(aLambdaS69S0001000_21.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0001000_21 aLambdaS69S0001000_21) {
        return Integer.valueOf(aLambdaS69S0001000_21.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0001000_21 aLambdaS69S0001000_21) {
        SearchCommonMobParam searchCommonMobParamLJII;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJI();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(aLambdaS69S0001000_21.i0)) != null) {
                return searchCommonMobParamLJII.LIZ;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0001000_21 aLambdaS69S0001000_21) {
        SearchCommonMobParam searchCommonMobParamLJII;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJI();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(aLambdaS69S0001000_21.i0)) != null) {
                return searchCommonMobParamLJII.LIZIZ;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0001000_21(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
