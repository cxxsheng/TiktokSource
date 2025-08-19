package kotlin.jvm.internal;

import X.C1621630sBy;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS22S1400000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1400000_22 aLambdaS22S1400000_22, Object obj) {
        GradientDrawable gradientDrawable;
        ((Appointment) aLambdaS22S1400000_22.l1).isReserved = Boolean.FALSE;
        ToastUtil.centerToast(R.string.__res_0x7f11922a);
        ((TextView) aLambdaS22S1400000_22.l3).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adf8));
        Drawable background = ((TextView) aLambdaS22S1400000_22.l3).getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f06211f));
        }
        ((AppointmentService) aLambdaS22S1400000_22.l4).logClickReserve("cancel_reserve", (FeedItem) aLambdaS22S1400000_22.l2, aLambdaS22S1400000_22.s0, Long.valueOf(((Appointment) aLambdaS22S1400000_22.l1).appointmentId), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1400000_22 aLambdaS22S1400000_22, Object obj) {
        GradientDrawable gradientDrawable;
        ((Appointment) aLambdaS22S1400000_22.l1).isReserved = Boolean.TRUE;
        ToastUtil.centerToast(R.string.__res_0x7f11adfb);
        ((TextView) aLambdaS22S1400000_22.l3).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a13));
        Drawable background = ((TextView) aLambdaS22S1400000_22.l3).getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f0622af));
        }
        ((AppointmentService) aLambdaS22S1400000_22.l4).logClickReserve("reserve", (FeedItem) aLambdaS22S1400000_22.l2, aLambdaS22S1400000_22.s0, Long.valueOf(((Appointment) aLambdaS22S1400000_22.l1).appointmentId), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1400000_22(Appointment appointment, TextView textView, AppointmentService appointmentService, FeedItem feedItem, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = appointment;
        this.l3 = textView;
        this.l4 = appointmentService;
        this.l2 = feedItem;
        this.s0 = str;
    }
}
