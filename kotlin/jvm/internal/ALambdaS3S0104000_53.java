package kotlin.jvm.internal;

import com.bytedance.aweme.fluent.view.FluentImageButton;
import com.bytedance.aweme.fluent.view.FluentImageView;
import com.bytedance.aweme.fluent.view.FluentView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS3S0104000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0104000_53 aLambdaS3S0104000_53) {
        super/*android.widget.ImageButton*/.layout(aLambdaS3S0104000_53.i2, aLambdaS3S0104000_53.i4, aLambdaS3S0104000_53.i3, aLambdaS3S0104000_53.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0104000_53 aLambdaS3S0104000_53) {
        super/*android.widget.ImageView*/.layout(aLambdaS3S0104000_53.i2, aLambdaS3S0104000_53.i4, aLambdaS3S0104000_53.i3, aLambdaS3S0104000_53.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0104000_53 aLambdaS3S0104000_53) {
        super/*android.view.View*/.layout(aLambdaS3S0104000_53.i2, aLambdaS3S0104000_53.i4, aLambdaS3S0104000_53.i3, aLambdaS3S0104000_53.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0104000_53(FluentImageButton fluentImageButton, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentImageButton;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.i1 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0104000_53(FluentView fluentView, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentView;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.i1 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0104000_53(FluentImageView fluentImageView, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentImageView;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.i1 = i4;
    }
}
