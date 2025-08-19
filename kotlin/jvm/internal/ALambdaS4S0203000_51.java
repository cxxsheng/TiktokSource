package kotlin.jvm.internal;

import X.C2344691GjY;
import X.C2345451Gkm;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS4S0203000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0203000_51 aLambdaS4S0203000_51, Object obj) {
        ((LivePromotionListPagingDataSource) aLambdaS4S0203000_51.l1).LJIJI((C2345451Gkm) obj, aLambdaS4S0203000_51.i2, aLambdaS4S0203000_51.i4, aLambdaS4S0203000_51.i3, (PositionalDataSource.LoadInitialCallback) aLambdaS4S0203000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0203000_51 aLambdaS4S0203000_51, Object obj) {
        ((LivePromotionListPagingDataSource) aLambdaS4S0203000_51.l1).LJIJI((C2345451Gkm) obj, aLambdaS4S0203000_51.i2, aLambdaS4S0203000_51.i4, aLambdaS4S0203000_51.i3, (PositionalDataSource.LoadInitialCallback) aLambdaS4S0203000_51.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0203000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, LivePromotionListPagingDataSource livePromotionListPagingDataSource2, int i, int i2, int i3, PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback) {
        super(1);
        this.$t = loadInitialCallback;
        this.l1 = livePromotionListPagingDataSource;
        this.i2 = livePromotionListPagingDataSource2;
        this.i4 = i;
        this.i3 = i2;
        this.l0 = i3;
    }
}
