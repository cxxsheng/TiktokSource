package kotlin.jvm.internal;

import X.C15TZ;
import android.content.Context;
import android.util.AttributeSet;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes38.dex */
public class ALambdaS130S0201000_42 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S0201000_42 aLambdaS130S0201000_42) {
        return new PoiCommentLayout((Context) aLambdaS130S0201000_42.l1, (AttributeSet) aLambdaS130S0201000_42.l0, aLambdaS130S0201000_42.i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S0201000_42 aLambdaS130S0201000_42) {
        Function2 function2 = (Function2) aLambdaS130S0201000_42.l0;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aLambdaS130S0201000_42.i2), 1);
        }
        ((C15TZ) aLambdaS130S0201000_42.l1).p = 1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0201000_42(Function2 function2, Function2<? super Integer, ? super Integer, Unit> function22, int i, C15TZ c15tz) {
        super(0);
        this.$t = c15tz;
        this.l0 = function2;
        this.i2 = function22;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0201000_42(Context context, AttributeSet attributeSet, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = context;
        this.l0 = attributeSet;
        this.i2 = i;
    }
}
