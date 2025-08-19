package kotlin.jvm.internal;

import X.C0NAR;
import X.C1800306uc;
import X.C1EM4;
import X.C593770NAm;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS33S1201000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S1201000_14 aLambdaS33S1201000_14) {
        ((C0NAR) aLambdaS33S1201000_14.l2).LJ((C593770NAm) aLambdaS33S1201000_14.l1, aLambdaS33S1201000_14.i3, aLambdaS33S1201000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S1201000_14 aLambdaS33S1201000_14) {
        ((C0NAR) aLambdaS33S1201000_14.l2).LJ((C593770NAm) aLambdaS33S1201000_14.l1, aLambdaS33S1201000_14.i3, aLambdaS33S1201000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S1201000_14 aLambdaS33S1201000_14) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJJLIIIJLJLI = ((EntryController) aLambdaS33S1201000_14.l2).LJJLIIIJLJLI();
        if (viewLJJLIIIJLJLI != null) {
            C1EM4 c1em4 = (C1EM4) aLambdaS33S1201000_14.l1;
            String str = aLambdaS33S1201000_14.s0;
            if (c1em4.LIZLLL() != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1em4.LIZLLL(), R.id.g_t_res_0x7f0a333a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(str);
            c1em4.LJ(viewLJJLIIIJLJLI, 1, 0, -C1800306uc.LIZ(22.0f), -C1800306uc.LIZ(4.0f));
        }
        PopupWindow popupWindow = ((C1EM4) aLambdaS33S1201000_14.l1).a;
        if (popupWindow != null && popupWindow.isShowing()) {
            ECBaseHostService.INSTANCE.getIECSPService().setInt("ec_task_shopping_cart_popUp_show_times", aLambdaS33S1201000_14.i3 + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1201000_14(C0NAR c0nar, C593770NAm c593770NAm, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c0nar;
        this.l1 = c593770NAm;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1201000_14(EntryController entryController, C1EM4 c1em4, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = entryController;
        this.l1 = c1em4;
        this.i3 = i;
        this.s0 = str;
    }
}
