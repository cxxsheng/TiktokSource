package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import com.bytedance.kmp.live.ug.reflow.ui.LiveShareReflowCardKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS12S1102000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1102000_8 aLambdaS12S1102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveShareReflowCardKt.LIZ(aLambdaS12S1102000_8.s0, (InterfaceC387190Ezy) aLambdaS12S1102000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS12S1102000_8.i2 | 1), aLambdaS12S1102000_8.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1102000_8 aLambdaS12S1102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveShareReflowCardKt.LIZ(aLambdaS12S1102000_8.s0, (InterfaceC387190Ezy) aLambdaS12S1102000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS12S1102000_8.i2 | 1), aLambdaS12S1102000_8.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1102000_8(String str, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.s0 = str;
        this.l1 = interfaceC387190Ezy;
        this.i2 = i;
        this.i3 = i2;
    }
}
