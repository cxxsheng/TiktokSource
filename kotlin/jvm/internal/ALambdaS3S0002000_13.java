package kotlin.jvm.internal;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS3S0002000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0002000_13 aLambdaS3S0002000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", aLambdaS3S0002000_13.i1);
        creativeMobEvent.appendParam("code", aLambdaS3S0002000_13.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0002000_13 aLambdaS3S0002000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", aLambdaS3S0002000_13.i1);
        creativeMobEvent.appendParam("code", aLambdaS3S0002000_13.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0002000_13 aLambdaS3S0002000_13, Object obj) {
        TextView v = (TextView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        int i = aLambdaS3S0002000_13.i0;
        int i2 = aLambdaS3S0002000_13.i1;
        v.setPadding(i, i2, i, i2);
        v.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
        v.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(v.getContext(), R.color.ConstTextInverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0002000_13 aLambdaS3S0002000_13, Object obj) {
        TextView v = (TextView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        int i = aLambdaS3S0002000_13.i0;
        int i2 = aLambdaS3S0002000_13.i1;
        v.setPadding(i, i2, i, i2);
        v.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
        v.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(v.getContext(), R.color.ConstTextInverse));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S0002000_13(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S0002000_13.<init>(int, int, int):void");
    }
}
