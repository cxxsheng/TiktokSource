package kotlin.jvm.internal;

import X.InterfaceC756550TfG;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS33S0100001_46 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((View) aLambdaS33S0100001_46.l0).setScaleX(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((View) aLambdaS33S0100001_46.l0).setScaleY(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((View) aLambdaS33S0100001_46.l0).setTranslationX(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((View) aLambdaS33S0100001_46.l0).setTranslationY(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((InterfaceC756550TfG) aLambdaS33S0100001_46.l0).onCompileProgress(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((InterfaceC756550TfG) aLambdaS33S0100001_46.l0).onCompileProgress(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S0100001_46 aLambdaS33S0100001_46) {
        ((InterfaceC756550TfG) aLambdaS33S0100001_46.l0).onCompileProgress(aLambdaS33S0100001_46.f1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0100001_46(InterfaceC756550TfG interfaceC756550TfG, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC756550TfG;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0100001_46(View view, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.f1 = f;
    }
}
