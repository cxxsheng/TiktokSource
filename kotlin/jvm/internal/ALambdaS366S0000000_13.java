package kotlin.jvm.internal;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS366S0000000_13 extends Lambda implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS366S0000000_13(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS366S0000000_13 aLambdaS366S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxTextView duxTextView = (DuxTextView) it;
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060097));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS366S0000000_13 aLambdaS366S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxTextView duxTextView = (DuxTextView) it;
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060192));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P2);
        return Unit.INSTANCE;
    }
}
