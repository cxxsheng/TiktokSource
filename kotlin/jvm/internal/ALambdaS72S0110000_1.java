package kotlin.jvm.internal;

import X.C03Y6;
import X.C03Y7;
import android.animation.Animator;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS72S0110000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0110000_1 aLambdaS72S0110000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarWithBoxWidget titleBarWithBoxWidget = (TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0;
        TitleBarWithBoxWidget.LJJIIZ((Map) titleBarWithBoxWidget.I.getValue(), aLambdaS72S0110000_1.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S0110000_1 aLambdaS72S0110000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C03Y6.LIZ(50L, new ALambdaS72S0110000_1((TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0, aLambdaS72S0110000_1.z1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0110000_1 aLambdaS72S0110000_1, Object obj) {
        C03Y7 doAnimate = (C03Y7) obj;
        Intrinsics.checkNotNullParameter(doAnimate, "$this$doAnimate");
        ALambdaS72S0110000_1 aLambdaS72S0110000_12 = new ALambdaS72S0110000_1((TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0, aLambdaS72S0110000_1.z1, 0);
        doAnimate.getClass();
        doAnimate.a = aLambdaS72S0110000_12;
        doAnimate.c = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0, 64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS72S0110000_1 aLambdaS72S0110000_1, Object obj) {
        C03Y7 doAnimate = (C03Y7) obj;
        Intrinsics.checkNotNullParameter(doAnimate, "$this$doAnimate");
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0, 63);
        doAnimate.getClass();
        doAnimate.c = aLambdaS885S0100000_1;
        doAnimate.b = new ALambdaS72S0110000_1((TitleBarWithBoxWidget) aLambdaS72S0110000_1.l0, aLambdaS72S0110000_1.z1, 2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0110000_1(TitleBarWithBoxWidget titleBarWithBoxWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = titleBarWithBoxWidget;
        this.z1 = z;
    }
}
