package kotlin.jvm.internal;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class ALambdaS29S0301000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0301000_1 aLambdaS29S0301000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ViewGroup.LayoutParams layoutParams = ((ViewPager) aLambdaS29S0301000_1.l2).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        ((ViewPager) aLambdaS29S0301000_1.l2).requestLayout();
        ((Ref.IntRef) aLambdaS29S0301000_1.l1).element = iIntValue;
        ((Ref.IntRef) aLambdaS29S0301000_1.l0).element = aLambdaS29S0301000_1.i3 - iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0301000_1 aLambdaS29S0301000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ViewGroup.LayoutParams layoutParams = ((ViewPager) aLambdaS29S0301000_1.l1).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        ((ViewPager) aLambdaS29S0301000_1.l1).requestLayout();
        ((Ref.IntRef) aLambdaS29S0301000_1.l2).element = iIntValue;
        ((Ref.IntRef) aLambdaS29S0301000_1.l0).element = aLambdaS29S0301000_1.i3 - iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0301000_1 aLambdaS29S0301000_1, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TextView) aLambdaS29S0301000_1.l2).setText((CharSequence) aLambdaS29S0301000_1.l0);
        ((TextView) aLambdaS29S0301000_1.l2).setMaxLines(aLambdaS29S0301000_1.i3);
        Function1 function1 = (Function1) aLambdaS29S0301000_1.l1;
        if (function1 != null) {
            function1.invoke((CharSequence) aLambdaS29S0301000_1.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0301000_1(TextView textView, TextView textView2, CharSequence charSequence, int i, Function1<? super CharSequence, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = textView;
        this.l0 = textView2;
        this.i3 = charSequence;
        this.l1 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS29S0301000_1(androidx.viewpager.widget.ViewPager r3, kotlin.jvm.internal.Ref.IntRef r4, kotlin.jvm.internal.Ref.IntRef r5, int r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r1.i3 = r6
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r1.i3 = r6
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S0301000_1.<init>(androidx.viewpager.widget.ViewPager, kotlin.jvm.internal.Ref$IntRef, kotlin.jvm.internal.Ref$IntRef, int, int):void");
    }
}
