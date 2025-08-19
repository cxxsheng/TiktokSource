package kotlin.jvm.internal;

import X.C1838840xqJ;
import X.C1839270xr0;
import X.C552400Lel;
import X.C556930Lm4;
import X.InterfaceC559180Lph;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public class ALambdaS86S2100000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S2100000_13 aLambdaS86S2100000_13, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
        long jLIZIZ = ((C556930Lm4) aLambdaS86S2100000_13.l2).LIZIZ();
        String strLJ = ((C556930Lm4) aLambdaS86S2100000_13.l2).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        interfaceC559180LphLIZ.LJ(jLIZIZ, strLJ);
        C552400Lel.LIZJ(aLambdaS86S2100000_13.s0, "remove_from_group_favorites", aLambdaS86S2100000_13.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S2100000_13 aLambdaS86S2100000_13, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        C1839270xr0.LIZIZ.LJIIIZ((C556930Lm4) aLambdaS86S2100000_13.l2);
        C552400Lel.LIZJ(aLambdaS86S2100000_13.s0, "download", aLambdaS86S2100000_13.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S2100000_13(C556930Lm4 c556930Lm4, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = c556930Lm4;
        this.s0 = str;
        this.s1 = str2;
    }
}
