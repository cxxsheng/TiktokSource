package kotlin.jvm.internal;

import com.bytedance.aweme.fluent.view.FluentButton;
import com.bytedance.aweme.fluent.view.FluentCheckBox;
import com.bytedance.aweme.fluent.view.FluentEditText;
import com.bytedance.aweme.fluent.view.FluentProgressBar;
import com.bytedance.aweme.fluent.view.FluentRadioButton;
import com.bytedance.aweme.fluent.view.FluentSeekBar;
import com.bytedance.aweme.fluent.view.FluentTextView;
import com.bytedance.aweme.fluent.view.FluentToggleButton;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS21S0102000_41 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(DBServiceImplV4 dBServiceImplV4, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = dBServiceImplV4;
        this.i1 = i;
        this.i2 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.Button*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.CheckBox*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.EditText*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.ProgressBar*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.RadioButton*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.SeekBar*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.TextView*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        super/*android.widget.ToggleButton*/.onMeasure(aLambdaS21S0102000_41.i2, aLambdaS21S0102000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS21S0102000_41 aLambdaS21S0102000_41) {
        return ((DBServiceImplV4) aLambdaS21S0102000_41.l0).LJLJLJ().LIZ(aLambdaS21S0102000_41.i1, aLambdaS21S0102000_41.i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentToggleButton fluentToggleButton, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentToggleButton;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentRadioButton fluentRadioButton, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentRadioButton;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentTextView fluentTextView, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentTextView;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentCheckBox fluentCheckBox, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentCheckBox;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentProgressBar fluentProgressBar, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentProgressBar;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentEditText fluentEditText, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentEditText;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentSeekBar fluentSeekBar, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentSeekBar;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0102000_41(FluentButton fluentButton, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = fluentButton;
        this.i2 = i;
        this.i1 = i2;
    }
}
