package kotlin.jvm.internal;

import X.C03B7;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS15S0010000_4 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0010000_4(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0010000_4 aLambdaS15S0010000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS15S0010000_4.z0) {
            it.setBackground(ContextCompat.getDrawable(it.getRootView().getContext(), R.color.__res_0x7f060091));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0010000_4 aLambdaS15S0010000_4, Object obj) {
        float f;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS15S0010000_4.z0) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        it.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S0010000_4 aLambdaS15S0010000_4, Object obj) {
        String str;
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        if (aLambdaS15S0010000_4.z0) {
            str = "cancel_follow";
        } else {
            str = "follow_button";
        }
        trackModel.LIZJ(str, "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0010000_4 aLambdaS15S0010000_4, Object obj) {
        long j;
        LVideoMetaAppointmentInfo changeAppointmentState = (LVideoMetaAppointmentInfo) obj;
        Intrinsics.checkNotNullParameter(changeAppointmentState, "$this$changeAppointmentState");
        long jLongValue = 0;
        if (aLambdaS15S0010000_4.z0) {
            Long lLIZIZ = changeAppointmentState.LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            }
            j = jLongValue + 1;
        } else {
            Long lLIZIZ2 = changeAppointmentState.LIZIZ();
            if (lLIZIZ2 != null) {
                jLongValue = lLIZIZ2.longValue();
            }
            j = jLongValue - 1;
        }
        return LVideoMetaAppointmentInfo.LIZ(changeAppointmentState, Boolean.valueOf(aLambdaS15S0010000_4.z0), Long.valueOf(j));
    }
}
