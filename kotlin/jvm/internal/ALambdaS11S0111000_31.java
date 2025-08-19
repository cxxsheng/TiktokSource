package kotlin.jvm.internal;

import X.C1511280pJz;
import X.C1511290pK0;
import X.C1511300pK1;
import X.C857530Xdk;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.lynx.syncjsb.FilterTabInfoMethod;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS11S0111000_31 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0111000_31 aLambdaS11S0111000_31) {
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<C1511280pJz> mutableLiveData;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((FilterTabInfoMethod) aLambdaS11S0111000_31.l0).LIZ);
        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.g) != null) {
            mutableLiveData.setValue(new C1511280pJz(aLambdaS11S0111000_31.i2, aLambdaS11S0111000_31.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0111000_31 aLambdaS11S0111000_31) {
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<C1511290pK0> mutableLiveData;
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((com.ss.android.ugc.aweme.live.lynx.syncjsb.FilterTabInfoMethod) aLambdaS11S0111000_31.l0).LIZ);
        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.g) != null) {
            mutableLiveData.setValue(new C1511290pK0(aLambdaS11S0111000_31.i2, aLambdaS11S0111000_31.z1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0111000_31(FilterTabInfoMethod filterTabInfoMethod, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = filterTabInfoMethod;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0111000_31(com.ss.android.ugc.aweme.live.lynx.syncjsb.FilterTabInfoMethod filterTabInfoMethod, int i, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = filterTabInfoMethod;
        this.i2 = i;
        this.z1 = z;
    }
}
