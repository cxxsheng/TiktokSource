package kotlin.jvm.internal;

import com.bytedance.aweme.fluent.view.viewgroup.FluentAbsoluteLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentFrameLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentGridLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentLinearLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentListView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentRadioGroup;
import com.bytedance.aweme.fluent.view.viewgroup.FluentRelativeLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentScrollView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentSearchView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentTableLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS0S0114000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentLinearLayout fluentLinearLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentLinearLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentListView fluentListView, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentListView;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentRadioGroup fluentRadioGroup, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentRadioGroup;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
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
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.AbsoluteLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.FrameLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.GridLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.LinearLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.ListView*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.RadioGroup*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.RelativeLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.ScrollView*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.SearchView*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS0S0114000_53 aLambdaS0S0114000_53) {
        super/*android.widget.TableLayout*/.onLayout(aLambdaS0S0114000_53.z1, aLambdaS0S0114000_53.i3, aLambdaS0S0114000_53.i5, aLambdaS0S0114000_53.i4, aLambdaS0S0114000_53.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentAbsoluteLayout fluentAbsoluteLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentAbsoluteLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentRelativeLayout fluentRelativeLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentRelativeLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentSearchView fluentSearchView, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentSearchView;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentFrameLayout fluentFrameLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentFrameLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentScrollView fluentScrollView, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentScrollView;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentGridLayout fluentGridLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentGridLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0114000_53(FluentTableLayout fluentTableLayout, boolean z, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$t = i5;
        this.l0 = fluentTableLayout;
        this.z1 = z;
        this.i3 = i;
        this.i5 = i2;
        this.i4 = i3;
        this.i2 = i4;
    }
}
