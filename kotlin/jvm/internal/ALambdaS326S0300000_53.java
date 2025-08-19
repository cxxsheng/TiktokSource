package kotlin.jvm.internal;

import android.view.View;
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
import com.bytedance.aweme.fluent.view.viewgroup.FluentViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS326S0300000_53 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentAbsoluteLayout fluentAbsoluteLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentAbsoluteLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentGridLayout fluentGridLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentGridLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentListView fluentListView, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentListView;
        this.l0 = view;
        this.l1 = view2;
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
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.AbsoluteLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.FrameLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.view.ViewGroup*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.GridLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.LinearLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.ListView*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.RadioGroup*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.RelativeLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.ScrollView*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.SearchView*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS326S0300000_53 aLambdaS326S0300000_53) {
        super/*android.widget.TableLayout*/.onDescendantInvalidated((View) aLambdaS326S0300000_53.l0, (View) aLambdaS326S0300000_53.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentTableLayout fluentTableLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentTableLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentViewGroup fluentViewGroup, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentViewGroup;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentSearchView fluentSearchView, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentSearchView;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentFrameLayout fluentFrameLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentFrameLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentRadioGroup fluentRadioGroup, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentRadioGroup;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentRelativeLayout fluentRelativeLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentRelativeLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentLinearLayout fluentLinearLayout, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentLinearLayout;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS326S0300000_53(FluentScrollView fluentScrollView, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fluentScrollView;
        this.l0 = view;
        this.l1 = view2;
    }
}
