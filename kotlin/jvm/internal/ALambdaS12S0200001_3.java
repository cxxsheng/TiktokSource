package kotlin.jvm.internal;

import X.C06OO;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class ALambdaS12S0200001_3 extends Lambda implements Function2 {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0200001_3 aLambdaS12S0200001_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        ((View) aLambdaS12S0200001_3.l1).setTranslationX(fFloatValue);
        ((C06OO) aLambdaS12S0200001_3.l0).LIZLLL((int) (aLambdaS12S0200001_3.f2 - fFloatValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0200001_3 aLambdaS12S0200001_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        ((View) aLambdaS12S0200001_3.l1).setTranslationX(fFloatValue);
        ((C06OO) aLambdaS12S0200001_3.l0).LIZLLL((int) (aLambdaS12S0200001_3.f2 - fFloatValue));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0200001_3(View view, C06OO c06oo, float f, int i) {
        super(2);
        this.$t = i;
        this.l1 = view;
        this.l0 = c06oo;
        this.f2 = f;
    }
}
