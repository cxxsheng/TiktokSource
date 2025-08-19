package kotlin.jvm.internal;

import com.bytedance.ott.cast.entity.log.CastLoggerManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS50S2000000_53 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S2000000_53 aLambdaS50S2000000_53) {
        CastLoggerManager.LIZIZ.d(aLambdaS50S2000000_53.s1, aLambdaS50S2000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S2000000_53 aLambdaS50S2000000_53) {
        CastLoggerManager.LIZIZ.e(aLambdaS50S2000000_53.s1, aLambdaS50S2000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S2000000_53 aLambdaS50S2000000_53) {
        CastLoggerManager.LIZIZ.i(aLambdaS50S2000000_53.s1, aLambdaS50S2000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S2000000_53 aLambdaS50S2000000_53) {
        CastLoggerManager.LIZIZ.v(aLambdaS50S2000000_53.s1, aLambdaS50S2000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S2000000_53 aLambdaS50S2000000_53) {
        CastLoggerManager.LIZIZ.w(aLambdaS50S2000000_53.s1, aLambdaS50S2000000_53.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S2000000_53(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
