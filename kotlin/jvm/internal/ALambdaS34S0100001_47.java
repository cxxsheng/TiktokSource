package kotlin.jvm.internal;

import X.InterfaceC2235051CTc;
import com.ss.android.ugc.aweme.listen.v2.widget.HorizontalSlideView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS34S0100001_47 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0100001_47 aLambdaS34S0100001_47) {
        HorizontalSlideView horizontalSlideView = (HorizontalSlideView) aLambdaS34S0100001_47.l0;
        horizontalSlideView.w = false;
        horizontalSlideView.LIZIZ(aLambdaS34S0100001_47.f1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0100001_47 aLambdaS34S0100001_47) {
        ((HorizontalSlideView) aLambdaS34S0100001_47.l0).performHapticFeedback(3);
        InterfaceC2235051CTc mSlideListener = ((HorizontalSlideView) aLambdaS34S0100001_47.l0).getMSlideListener();
        if (mSlideListener != null) {
            mSlideListener.LIZIZ();
        }
        ((HorizontalSlideView) aLambdaS34S0100001_47.l0).LIZIZ(aLambdaS34S0100001_47.f1, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100001_47(HorizontalSlideView horizontalSlideView, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = horizontalSlideView;
        this.f1 = f;
    }
}
