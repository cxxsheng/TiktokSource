package kotlin.jvm.internal;

import X.C1821540xOP;
import android.view.View;
import com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS9S0100002_36 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
    public float f2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0100002_36 aLambdaS9S0100002_36) {
        View view = ((SingleMemberDisplayDelegate) aLambdaS9S0100002_36.l0).e;
        if (view != null) {
            float f = aLambdaS9S0100002_36.f1;
            float f2 = aLambdaS9S0100002_36.f2;
            C1821540xOP.LIZ.getClass();
            C1821540xOP.LJII(view, f, f2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0100002_36 aLambdaS9S0100002_36) {
        View view = ((SingleMemberDisplayDelegate) aLambdaS9S0100002_36.l0).e;
        if (view != null) {
            float f = aLambdaS9S0100002_36.f1;
            float f2 = aLambdaS9S0100002_36.f2;
            C1821540xOP.LIZ.getClass();
            C1821540xOP.LJII(view, f, f2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0100002_36(SingleMemberDisplayDelegate singleMemberDisplayDelegate, float f, float f2, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleMemberDisplayDelegate;
        this.f1 = f;
        this.f2 = f2;
    }
}
