package kotlin.jvm.internal;

import X.C709130Rky;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS1S1001100_13 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1001100_13 aLambdaS1S1001100_13, Object obj) {
        ((Boolean) obj).booleanValue();
        String str = aLambdaS1S1001100_13.s0;
        if (str == null) {
            str = "";
        }
        EventBusWrapper.post(new C709130Rky(aLambdaS1S1001100_13.i1, aLambdaS1S1001100_13.j2, str, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1001100_13 aLambdaS1S1001100_13, Object obj) {
        ((Boolean) obj).booleanValue();
        String str = aLambdaS1S1001100_13.s0;
        if (str == null) {
            str = "";
        }
        EventBusWrapper.post(new C709130Rky(aLambdaS1S1001100_13.i1, aLambdaS1S1001100_13.j2, str, false));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1001100_13(String str, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.j2 = j;
        this.i1 = i;
    }
}
