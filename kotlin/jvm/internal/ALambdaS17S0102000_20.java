package kotlin.jvm.internal;

import X.C0WP0;
import X.C0WP2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS17S0102000_20 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0102000_20 aLambdaS17S0102000_20) {
        View view = ((RecyclerView.ViewHolder) aLambdaS17S0102000_20.l0).itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        view.setTranslationX(-aLambdaS17S0102000_20.i1);
        view.setTranslationY(-aLambdaS17S0102000_20.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0102000_20 aLambdaS17S0102000_20) {
        List<Integer> list = ((C0WP2) aLambdaS17S0102000_20.l0).j;
        if (list != null) {
            list.set(aLambdaS17S0102000_20.i1, Integer.valueOf(aLambdaS17S0102000_20.i2));
        }
        ((C0WP2) aLambdaS17S0102000_20.l0).notifyItemChanged(aLambdaS17S0102000_20.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0102000_20 aLambdaS17S0102000_20) {
        List<Integer> list = ((C0WP0) aLambdaS17S0102000_20.l0).j;
        if (list != null) {
            list.set(aLambdaS17S0102000_20.i1, Integer.valueOf(aLambdaS17S0102000_20.i2));
        }
        ((C0WP0) aLambdaS17S0102000_20.l0).notifyItemChanged(aLambdaS17S0102000_20.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0102000_20(C0WP2 c0wp2, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = c0wp2;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0102000_20(C0WP0 c0wp0, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = c0wp0;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0102000_20(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = viewHolder;
        this.i1 = i;
        this.i2 = i2;
    }
}
