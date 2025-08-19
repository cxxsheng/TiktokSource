package kotlin.jvm.internal;

import X.InterfaceC472570IYi;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class ALambdaS12S1001000_11 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1001000_11 aLambdaS12S1001000_11, Object obj) {
        ((Bundle) obj).putInt(aLambdaS12S1001000_11.s0, aLambdaS12S1001000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1001000_11 aLambdaS12S1001000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLaunchError(aLambdaS12S1001000_11.i1, aLambdaS12S1001000_11.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1001000_11(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1001000_11(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
