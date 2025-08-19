package kotlin.jvm.internal;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class ALambdaS98S0201000_2 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S0201000_2 aLambdaS98S0201000_2) {
        CharSequence text;
        ((FollowSetUpdateReminderViewModel) aLambdaS98S0201000_2.l1).hl1(true);
        ((FollowSetUpdateReminderViewModel) aLambdaS98S0201000_2.l1).h.setValue(Integer.valueOf(aLambdaS98S0201000_2.i2));
        Context context = (Context) aLambdaS98S0201000_2.l0;
        if (context != null) {
            text = context.getText(R.string.__res_0x7f113225);
        } else {
            text = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, text, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S0201000_2 aLambdaS98S0201000_2) {
        CharSequence text;
        ((FollowSetUpdateReminderViewModel) aLambdaS98S0201000_2.l1).jl1(true);
        ((FollowSetUpdateReminderViewModel) aLambdaS98S0201000_2.l1).g.setValue(Integer.valueOf(aLambdaS98S0201000_2.i2));
        Context context = (Context) aLambdaS98S0201000_2.l0;
        if (context != null) {
            text = context.getText(R.string.__res_0x7f11322a);
        } else {
            text = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, text, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0201000_2(FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel, int i, Context context, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = followSetUpdateReminderViewModel;
        this.i2 = i;
        this.l0 = context;
    }
}
