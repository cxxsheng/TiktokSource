package kotlin.jvm.internal;

import X.C2285151EPu;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.dux.button.DuxButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS145S0101000_49 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S0101000_49 aLambdaS145S0101000_49, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setTextColor(aLambdaS145S0101000_49.i1);
        Function1<Button, Unit> function1 = ((C2285151EPu) aLambdaS145S0101000_49.l0).LJIIIIZZ;
        if (function1 != null) {
            function1.invoke(duxButton);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S0101000_49 aLambdaS145S0101000_49, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        DrawableCompat.setTint(imageView.getDrawable(), aLambdaS145S0101000_49.i1);
        Function1<ImageView, Unit> function1 = ((C2285151EPu) aLambdaS145S0101000_49.l0).LJIIJ;
        if (function1 != null) {
            function1.invoke(imageView);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0101000_49(int i, C2285151EPu c2285151EPu, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c2285151EPu;
    }
}
