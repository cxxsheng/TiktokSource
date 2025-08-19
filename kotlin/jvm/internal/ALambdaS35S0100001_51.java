package kotlin.jvm.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS35S0100001_51 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0100001_51 aLambdaS35S0100001_51) {
        ((View) aLambdaS35S0100001_51.l0).setAlpha(aLambdaS35S0100001_51.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0100001_51 aLambdaS35S0100001_51) {
        ((View) aLambdaS35S0100001_51.l0).getForeground().setAlpha((int) ((1 - aLambdaS35S0100001_51.f1) * 255));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100001_51(View view, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.f1 = f;
    }
}
