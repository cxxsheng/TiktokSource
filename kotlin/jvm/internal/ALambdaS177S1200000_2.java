package kotlin.jvm.internal;

import X.C1243104mw;
import X.C1867610yai;
import Y.AConsumerS90S0100000_2;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ALambdaS177S1200000_2 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS177S1200000_2 aLambdaS177S1200000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ClipboardCompat.setText((FragmentActivity) aLambdaS177S1200000_2.l1, "", aLambdaS177S1200000_2.s0);
        DuxToast.showText((FragmentActivity) aLambdaS177S1200000_2.l1, R.string.__res_0x7f111401);
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS177S1200000_2.l1;
        final String str = aLambdaS177S1200000_2.s0;
        final Function1 function1 = (Function1) aLambdaS177S1200000_2.l2;
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.054L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C539130KyS.LIZ(fragmentActivity, str, function1);
            }
        }, 1000L);
        dialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS177S1200000_2 aLambdaS177S1200000_2, Object obj, Object obj2) {
        String string;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        String str2 = aLambdaS177S1200000_2.s0;
        Integer num = ((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1).d;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        String strValueOf = String.valueOf(((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1).LIZ());
        String name = ((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1).getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel_");
        if (iIntValue == 1) {
            str = "on";
        } else {
            str = "off";
        }
        sb.append(str);
        C1867610yai.LJ(str2, string, strValueOf, name, StringBuilderCache.release(sb));
        if (zBooleanValue) {
            int iLIZ = ((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1).LIZ();
            String name2 = ((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1).getName();
            if (name2 == null) {
                name2 = "";
            }
            NoticeConfigModel.LJFF(iLIZ, iIntValue, null, name2, false).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS57S0201000_2((NoticeSubscribeStruct) aLambdaS177S1200000_2.l1, iIntValue, (C1243104mw) aLambdaS177S1200000_2.l2, 5), 91), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2((C1243104mw) aLambdaS177S1200000_2.l2, 302), 91));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S1200000_2(String str, NoticeSubscribeStruct noticeSubscribeStruct, C1243104mw c1243104mw, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = noticeSubscribeStruct;
        this.l2 = c1243104mw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS177S1200000_2(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, String str, Function1<? super Throwable, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = fragmentActivity;
        this.s0 = fragmentActivity2;
        this.l2 = str;
    }
}
