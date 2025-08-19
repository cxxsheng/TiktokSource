package kotlin.jvm.internal;

import X.C06OO;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class ALambdaS0S0203001_3 extends Lambda implements Function2 {
    public final int $t;
    public float f5;
    public int i2;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0203001_3 aLambdaS0S0203001_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        View view = (View) aLambdaS0S0203001_3.l1;
        float f = aLambdaS0S0203001_3.f5;
        view.setTranslationX(f - (fFloatValue * f));
        C06OO c06oo = (C06OO) aLambdaS0S0203001_3.l0;
        int i = aLambdaS0S0203001_3.i2;
        c06oo.LIZJ((int) (i + ((aLambdaS0S0203001_3.i3 - i) * fFloatValue)), (int) (i + (fFloatValue * (aLambdaS0S0203001_3.i4 - i))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0203001_3 aLambdaS0S0203001_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        View view = (View) aLambdaS0S0203001_3.l1;
        float f = aLambdaS0S0203001_3.f5;
        view.setTranslationX(f - (fFloatValue * f));
        C06OO c06oo = (C06OO) aLambdaS0S0203001_3.l0;
        int i = aLambdaS0S0203001_3.i2;
        c06oo.LIZJ((int) (i + ((aLambdaS0S0203001_3.i3 - i) * fFloatValue)), (int) (i + (fFloatValue * (aLambdaS0S0203001_3.i4 - i))));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0203001_3(View view, float f, C06OO c06oo, int i, int i2, int i3, int i4) {
        super(2);
        this.$t = i4;
        this.l1 = view;
        this.f5 = f;
        this.l0 = c06oo;
        this.i2 = i;
        this.i3 = i2;
        this.i4 = i3;
    }
}
