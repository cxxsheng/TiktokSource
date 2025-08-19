package kotlin.jvm.internal;

import X.InterfaceC2242101CiT;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS58S0001000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0001000_48(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0001000_48 aLambdaS58S0001000_48, Object obj) {
        SettingSearchState setState = (SettingSearchState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS58S0001000_48.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0001000_48 aLambdaS58S0001000_48, Object obj) {
        InterfaceC2242101CiT batchOptPageStateChange = (InterfaceC2242101CiT) obj;
        Intrinsics.checkNotNullParameter(batchOptPageStateChange, "$this$batchOptPageStateChange");
        batchOptPageStateChange.LIZ();
        return Unit.INSTANCE;
    }
}
