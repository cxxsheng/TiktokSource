package kotlin.jvm.internal;

import X.InterfaceC705330Req;
import com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS8S1102000_16 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1102000_16 aLambdaS8S1102000_16) {
        InterfaceC705330Req interfaceC705330Req = ((SessionEventDispatcherWrapper) aLambdaS8S1102000_16.l1).LIZIZ;
        if (interfaceC705330Req != null) {
            interfaceC705330Req.LJI(aLambdaS8S1102000_16.i2, aLambdaS8S1102000_16.i3, aLambdaS8S1102000_16.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1102000_16 aLambdaS8S1102000_16) {
        InterfaceC705330Req interfaceC705330Req = ((SessionEventDispatcherWrapper) aLambdaS8S1102000_16.l1).LIZIZ;
        if (interfaceC705330Req != null) {
            interfaceC705330Req.LJ(aLambdaS8S1102000_16.i2, aLambdaS8S1102000_16.i3, aLambdaS8S1102000_16.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1102000_16(SessionEventDispatcherWrapper sessionEventDispatcherWrapper, int i, int i2, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = sessionEventDispatcherWrapper;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
    }
}
