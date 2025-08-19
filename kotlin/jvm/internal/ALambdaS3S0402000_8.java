package kotlin.jvm.internal;

import X.C0F0S;
import X.C0F2J;
import X.C0F2Y;
import X.C0F43;
import X.C0F5S;
import X.C0FMT;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC388040F3f;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS3S0402000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0402000_8 aLambdaS3S0402000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyLayoutKt.LIZ((Function0) aLambdaS3S0402000_8.l0, (InterfaceC387190Ezy) aLambdaS3S0402000_8.l2, (C0F0S) aLambdaS3S0402000_8.l3, (Function2) aLambdaS3S0402000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS3S0402000_8.i4 | 1), aLambdaS3S0402000_8.i5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0402000_8 aLambdaS3S0402000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AndroidPopup_androidKt.LIZ((InterfaceC388040F3f) aLambdaS3S0402000_8.l2, (Function0) aLambdaS3S0402000_8.l1, (C0FMT) aLambdaS3S0402000_8.l3, (Function2) aLambdaS3S0402000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS3S0402000_8.i4 | 1), aLambdaS3S0402000_8.i5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0402000_8(InterfaceC388040F3f interfaceC388040F3f, InterfaceC388040F3f interfaceC388040F3f2, Function0<Unit> function0, C0FMT c0fmt, Function2<? super C0F5S, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = interfaceC388040F3f;
        this.l1 = interfaceC388040F3f2;
        this.l3 = function0;
        this.l0 = c0fmt;
        this.i4 = function2;
        this.i5 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0402000_8(Function0 function0, Function0<? extends C0F2J> function02, InterfaceC387190Ezy interfaceC387190Ezy, C0F0S c0f0s, Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j> function2, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = function0;
        this.l2 = function02;
        this.l3 = interfaceC387190Ezy;
        this.l1 = c0f0s;
        this.i4 = function2;
        this.i5 = i;
    }
}
