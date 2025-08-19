package kotlin.jvm.internal;

import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS9S0002000_35 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0002000_35 aLambdaS9S0002000_35, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVideoRes(aLambdaS9S0002000_35.i1, aLambdaS9S0002000_35.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0002000_35 aLambdaS9S0002000_35, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVideoRes(aLambdaS9S0002000_35.i1, aLambdaS9S0002000_35.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0002000_35 aLambdaS9S0002000_35, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVideoRes(aLambdaS9S0002000_35.i1, aLambdaS9S0002000_35.i0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0002000_35(int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i0 = i2;
    }
}
