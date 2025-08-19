package kotlin.jvm.internal;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS39S1100100_2 extends Lambda implements Function2 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S1100100_2 aLambdaS39S1100100_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function2) aLambdaS39S1100100_2.l1).invoke(Long.valueOf(aLambdaS39S1100100_2.j2), aLambdaS39S1100100_2.s0);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S1100100_2 aLambdaS39S1100100_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function2) aLambdaS39S1100100_2.l1).invoke(Long.valueOf(aLambdaS39S1100100_2.j2), aLambdaS39S1100100_2.s0);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS39S1100100_2) (LINE:67239943) kotlin.jvm.internal.ALambdaS39S1100100_2.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS39S1100100_2(Function2 function2, Function2<? super Long, ? super String, Unit> function22, long j, String str) {
        String str2;
        super(2);
        this.$t = str;
        this.l1 = function2;
        this.j2 = function22;
        this.s0 = str2;
    }
}
