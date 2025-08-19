package kotlin.jvm.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.MotionEventCompat;
import com.bytedance.aweme.fluent.view.FluentButton;
import com.bytedance.aweme.fluent.view.FluentCheckBox;
import com.bytedance.aweme.fluent.view.FluentEditText;
import com.bytedance.aweme.fluent.view.FluentImageButton;
import com.bytedance.aweme.fluent.view.FluentImageView;
import com.bytedance.aweme.fluent.view.FluentProgressBar;
import com.bytedance.aweme.fluent.view.FluentRadioButton;
import com.bytedance.aweme.fluent.view.FluentSeekBar;
import com.bytedance.aweme.fluent.view.FluentTextView;
import com.bytedance.aweme.fluent.view.FluentToggleButton;
import com.bytedance.aweme.fluent.view.FluentView;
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
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function2;

/* loaded from: classes37.dex */
public class AFLambdaS455S0000000_41 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(21);
    public final int $t;

    public static AFLambdaS455S0000000_41 get$arr$(int i) {
        AFLambdaS455S0000000_41 aFLambdaS455S0000000_41 = (AFLambdaS455S0000000_41) arr$.get(i);
        if (aFLambdaS455S0000000_41 != null) {
            return aFLambdaS455S0000000_41;
        }
        arr$.compareAndSet(i, null, new AFLambdaS455S0000000_41(i));
        return (AFLambdaS455S0000000_41) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS455S0000000_41(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentGridLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentListView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentRelativeLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentToggleButton((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentTextView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentSeekBar((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentProgressBar((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentFrameLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentLinearLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentScrollView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentTableLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentSearchView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentAbsoluteLayout((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentButton((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentEditText((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentImageButton((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentImageView((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentRadioGroup((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentCheckBox((Context) obj, (AttributeSet) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS455S0000000_41 aFLambdaS455S0000000_41, Object obj, Object obj2) {
        return new FluentRadioButton((Context) obj, (AttributeSet) obj2);
    }
}
