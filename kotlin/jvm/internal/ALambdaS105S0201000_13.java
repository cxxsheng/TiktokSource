package kotlin.jvm.internal;

import X.C410370FwG;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS105S0201000_13 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S0201000_13 aLambdaS105S0201000_13) {
        double dCurrentTimeMillis = System.currentTimeMillis();
        Ref.DoubleRef doubleRef = (Ref.DoubleRef) aLambdaS105S0201000_13.l1;
        if (dCurrentTimeMillis - doubleRef.element >= aLambdaS105S0201000_13.i2) {
            doubleRef.element = dCurrentTimeMillis;
            ((Function0) aLambdaS105S0201000_13.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S0201000_13 aLambdaS105S0201000_13) {
        if (aLambdaS105S0201000_13.i2 >= 0) {
            ((RecyclerView) ((MultiImageSelectionDialog) aLambdaS105S0201000_13.l1).findViewById(R.id.rm7)).scrollTo(aLambdaS105S0201000_13.i2, 0);
        } else if (!C410370FwG.LIZ((List) aLambdaS105S0201000_13.l0)) {
            RecyclerView recyclerView = (RecyclerView) ((MultiImageSelectionDialog) aLambdaS105S0201000_13.l1).findViewById(R.id.rm7);
            List list = (List) aLambdaS105S0201000_13.l0;
            Intrinsics.checkNotNull(list);
            recyclerView.scrollToPosition(((Number) list.get(0)).intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S0201000_13(int i, int i2, MultiImageSelectionDialog multiImageSelectionDialog, List<Integer> list) {
        super(0);
        this.$t = list;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = multiImageSelectionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S0201000_13(Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = doubleRef;
        this.i2 = doubleRef2;
        this.l0 = i;
    }
}
