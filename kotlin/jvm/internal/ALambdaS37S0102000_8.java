package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS37S0102000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0102000_8 aLambdaS37S0102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS37S0102000_8.l0;
        DuxListFooterLayoutKt.LIZIZ(C385010EwS.LIZ(aLambdaS37S0102000_8.i1 | 1), aLambdaS37S0102000_8.i2, (C0F5S) obj, interfaceC387190Ezy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0102000_8 aLambdaS37S0102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS37S0102000_8.l0;
        DuxListFooterLayoutKt.LJ(C385010EwS.LIZ(aLambdaS37S0102000_8.i1 | 1), aLambdaS37S0102000_8.i2, (C0F5S) obj, interfaceC387190Ezy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0102000_8 aLambdaS37S0102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS37S0102000_8.l0;
        FlexStatusViewKt.LIZIZ(C385010EwS.LIZ(aLambdaS37S0102000_8.i1 | 1), aLambdaS37S0102000_8.i2, (C0F5S) obj, interfaceC387190Ezy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0102000_8 aLambdaS37S0102000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS37S0102000_8.l0;
        FlexStatusViewKt.LIZJ(C385010EwS.LIZ(aLambdaS37S0102000_8.i1 | 1), aLambdaS37S0102000_8.i2, (C0F5S) obj, interfaceC387190Ezy);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0102000_8(InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l0 = interfaceC387190Ezy;
        this.i1 = i;
        this.i2 = i2;
    }
}
