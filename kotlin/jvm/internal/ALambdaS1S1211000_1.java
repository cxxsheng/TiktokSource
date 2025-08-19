package kotlin.jvm.internal;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS1S1211000_1 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1211000_1 aLambdaS1S1211000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Activity) aLambdaS1S1211000_1.l1), aLambdaS1S1211000_1.i4, (ViewGroup) aLambdaS1S1211000_1.l2, aLambdaS1S1211000_1.z3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1211000_1 aLambdaS1S1211000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS1S1211000_1.l1, aLambdaS1S1211000_1.i4, (ViewGroup) aLambdaS1S1211000_1.l2, aLambdaS1S1211000_1.z3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1211000_1(String str, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = layoutInflater;
        this.i4 = i;
        this.l2 = viewGroup;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1211000_1(String str, Activity activity, int i, ViewGroup viewGroup, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = activity;
        this.i4 = i;
        this.l2 = viewGroup;
        this.z3 = z;
    }
}
