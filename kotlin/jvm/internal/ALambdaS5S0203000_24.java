package kotlin.jvm.internal;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonNoPlane;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonWithPlane;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS5S0203000_24 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0203000_24 aLambdaS5S0203000_24) {
        ((TextView) aLambdaS5S0203000_24.l0).setBackgroundResource(aLambdaS5S0203000_24.i2);
        TextView textView = (TextView) aLambdaS5S0203000_24.l0;
        textView.setText(textView.getContext().getResources().getString(aLambdaS5S0203000_24.i4));
        TextView textView2 = (TextView) aLambdaS5S0203000_24.l0;
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getContext().getResources(), aLambdaS5S0203000_24.i3));
        RecallableMessageButtonNoPlane recallableMessageButtonNoPlane = (RecallableMessageButtonNoPlane) aLambdaS5S0203000_24.l1;
        TextView textView3 = (TextView) aLambdaS5S0203000_24.l0;
        recallableMessageButtonNoPlane.getClass();
        AbsRecallableMessageButton.LIZ(1.0f, textView3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0203000_24 aLambdaS5S0203000_24) {
        ((TextView) aLambdaS5S0203000_24.l0).setBackgroundResource(aLambdaS5S0203000_24.i2);
        TextView textView = (TextView) aLambdaS5S0203000_24.l0;
        textView.setText(textView.getContext().getResources().getString(aLambdaS5S0203000_24.i4));
        TextView textView2 = (TextView) aLambdaS5S0203000_24.l0;
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getContext().getResources(), aLambdaS5S0203000_24.i3));
        RecallableMessageButtonWithPlane recallableMessageButtonWithPlane = (RecallableMessageButtonWithPlane) aLambdaS5S0203000_24.l1;
        TextView textView3 = (TextView) aLambdaS5S0203000_24.l0;
        recallableMessageButtonWithPlane.getClass();
        AbsRecallableMessageButton.LIZ(1.0f, textView3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0203000_24(TextView textView, int i, int i2, int i3, RecallableMessageButtonNoPlane recallableMessageButtonNoPlane, int i4) {
        super(0);
        this.$t = i4;
        this.l0 = textView;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.l1 = recallableMessageButtonNoPlane;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0203000_24(TextView textView, int i, int i2, int i3, RecallableMessageButtonWithPlane recallableMessageButtonWithPlane, int i4) {
        super(0);
        this.$t = i4;
        this.l0 = textView;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.l1 = recallableMessageButtonWithPlane;
    }
}
