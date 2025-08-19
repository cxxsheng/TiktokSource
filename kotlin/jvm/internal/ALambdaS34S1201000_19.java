package kotlin.jvm.internal;

import X.C0V9R;
import X.C0V9S;
import X.C793650Uy0;
import Y.ACListenerS73S1100000_19;
import bolts.Task;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS34S1201000_19 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S1201000_19 aLambdaS34S1201000_19) {
        C0V9S c0v9s;
        C0V9R c0v9rLIZ;
        Map<String, String> mapLIZIZ;
        C0V9S c0v9s2;
        C0V9R c0v9rLIZ2;
        Map<String, String> mapLIZIZ2;
        int i = aLambdaS34S1201000_19.i3;
        String str = null;
        if (i == 5) {
            DmtDialog.Builder builder = new DmtDialog.Builder(((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).getActivity());
            Task task = (Task) aLambdaS34S1201000_19.l1;
            if (task != null && (c0v9s2 = (C0V9S) task.getResult()) != null && (c0v9rLIZ2 = c0v9s2.LIZ()) != null && (mapLIZIZ2 = c0v9rLIZ2.LIZIZ()) != null) {
                str = mapLIZIZ2.get("desc");
            }
            builder.setMessage(str);
            builder.setPositiveButton(R.string.__res_0x7f110888, new ACListenerS73S1100000_19((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 0));
            builder.create().showDmtDialog();
            ((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).pW(aLambdaS34S1201000_19.s0, "btn");
        } else if (i == 6) {
            Task task2 = (Task) aLambdaS34S1201000_19.l1;
            if (task2 != null && (c0v9s = (C0V9S) task2.getResult()) != null && (c0v9rLIZ = c0v9s.LIZ()) != null && (mapLIZIZ = c0v9rLIZ.LIZIZ()) != null) {
                str = mapLIZIZ.get("desc_with_find_account");
            }
            DmtDialog.Builder builder2 = new DmtDialog.Builder(((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).getActivity());
            builder2.setTitle(((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).getString(R.string.__res_0x7f116702));
            builder2.setMessage(str);
            builder2.setNegativeButton(R.string.__res_0x7f1108d8, new ACListenerS73S1100000_19((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 1));
            builder2.setPositiveButton(R.string.__res_0x7f1154b9, new ACListenerS73S1100000_19((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 2));
            builder2.create().showDmtDialog();
            ((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).pW(aLambdaS34S1201000_19.s0, "btns");
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((AccountSmsInputCodeContainerFragment) aLambdaS34S1201000_19.l2).getEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$checkPhoneNumberState$1$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S1201000_19 aLambdaS34S1201000_19) {
        C0V9S c0v9s;
        C0V9R c0v9rLIZ;
        Map<String, String> mapLIZIZ;
        C0V9S c0v9s2;
        C0V9R c0v9rLIZ2;
        Map<String, String> mapLIZIZ2;
        int i = aLambdaS34S1201000_19.i3;
        String str = null;
        if (i == 5) {
            DmtDialog.Builder builder = new DmtDialog.Builder(((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).getActivity());
            Task task = (Task) aLambdaS34S1201000_19.l1;
            if (task != null && (c0v9s2 = (C0V9S) task.getResult()) != null && (c0v9rLIZ2 = c0v9s2.LIZ()) != null && (mapLIZIZ2 = c0v9rLIZ2.LIZIZ()) != null) {
                str = mapLIZIZ2.get("desc");
            }
            builder.setMessage(str);
            builder.setPositiveButton(R.string.__res_0x7f110888, new ACListenerS73S1100000_19((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 3));
            builder.create().showDmtDialog();
            ((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).ZV(aLambdaS34S1201000_19.s0, "btn");
        } else if (i == 6) {
            Task task2 = (Task) aLambdaS34S1201000_19.l1;
            if (task2 != null && (c0v9s = (C0V9S) task2.getResult()) != null && (c0v9rLIZ = c0v9s.LIZ()) != null && (mapLIZIZ = c0v9rLIZ.LIZIZ()) != null) {
                str = mapLIZIZ.get("desc_with_find_account");
            }
            DmtDialog.Builder builder2 = new DmtDialog.Builder(((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).getActivity());
            builder2.setTitle(((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).getString(R.string.__res_0x7f116702));
            builder2.setMessage(str);
            builder2.setNegativeButton(R.string.__res_0x7f1108d8, new ACListenerS73S1100000_19((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 4));
            builder2.setPositiveButton(R.string.__res_0x7f1154b9, new ACListenerS73S1100000_19((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2, aLambdaS34S1201000_19.s0, 5));
            builder2.create().showDmtDialog();
            ((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).ZV(aLambdaS34S1201000_19.s0, "btns");
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((BaseSmsLoginInputSmsLogic) aLambdaS34S1201000_19.l2).getEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$checkPhoneNumberState$1$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S1201000_19(int i, int i2, AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment, Task<C0V9S> task, String str) {
        super(0);
        this.$t = str;
        this.i3 = i;
        this.l2 = i2;
        this.l1 = accountSmsInputCodeContainerFragment;
        this.s0 = task;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S1201000_19(int i, int i2, BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic, Task<C0V9S> task, String str) {
        super(0);
        this.$t = str;
        this.i3 = i;
        this.l2 = i2;
        this.l1 = baseSmsLoginInputSmsLogic;
        this.s0 = task;
    }
}
