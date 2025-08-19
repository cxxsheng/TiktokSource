package kotlin.jvm.internal;

import X.C19921412qH;
import X.C19921512qI;
import X.C2190621Ahd;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS106S0110000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS106S0110000_40 aLambdaS106S0110000_40, Object obj) {
        int i;
        MutableLiveData<Integer> mutableLiveData = ((C2190621Ahd) aLambdaS106S0110000_40.l0).s;
        if (aLambdaS106S0110000_40.z1) {
            i = -1;
        } else {
            i = 0;
        }
        mutableLiveData.postValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS106S0110000_40 aLambdaS106S0110000_40, Object obj) {
        String str = C19921412qH.LIZIZ;
        C19921412qH c19921412qHLIZ = C19921512qI.LIZ();
        c19921412qHLIZ.LIZ.storeBoolean("HAS_WATERMARK", aLambdaS106S0110000_40.z1);
        ((Function1) aLambdaS106S0110000_40.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0110000_40(C2190621Ahd c2190621Ahd, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2190621Ahd;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS106S0110000_40(boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z1 = z;
        this.l0 = z2;
    }
}
