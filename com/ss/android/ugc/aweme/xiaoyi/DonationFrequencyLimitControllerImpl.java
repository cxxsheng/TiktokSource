package com.ss.android.ugc.aweme.xiaoyi;

import X.C13EY;
import X.C439140H3t;
import Y.ACallableS427S0100000_40;
import android.net.Uri;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.xiaoyi.experiment.DonationFrequencyController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS8S0000200_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DonationFrequencyLimitControllerImpl implements C13EY {
    public static final DonationFrequencyLimitControllerImpl LIZIZ = new DonationFrequencyLimitControllerImpl();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(918));

    public static Keva LJ() {
        return (Keva) LIZJ.getValue();
    }

    @Override // X.C13EY
    public final void LIZ() {
        LJ().storeLong("card_show_last_time", System.currentTimeMillis());
    }

    @Override // X.C13EY
    public final void onCancelSuccess() {
        LJ().storeLong("donation_last_time", Long.MAX_VALUE);
    }

    @Override // X.C13EY
    public final void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJ().storeLong("donation_last_time", jCurrentTimeMillis);
        if (LJ().getLong("base_line_time", Long.MAX_VALUE) == Long.MAX_VALUE) {
            LJ().storeLong("base_line_time", jCurrentTimeMillis);
        }
    }

    @Override // X.C13EY
    public final boolean LIZIZ() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = LJ().getLong("donation_last_time", Long.MAX_VALUE);
        long j3 = LJ().getLong("base_line_time", Long.MAX_VALUE);
        if (j2 != Long.MAX_VALUE && j3 != Long.MAX_VALUE) {
            long j4 = LJ().getLong("card_show_last_time", Long.MAX_VALUE);
            if (j4 == Long.MAX_VALUE) {
                j = jCurrentTimeMillis - j3;
            } else {
                j = jCurrentTimeMillis - j4;
            }
            long j5 = jCurrentTimeMillis - j2;
            if (j >= 0 && j5 >= 0) {
                if (j > ((Number) DonationFrequencyController.LJFF.getValue()).longValue()) {
                    C439140H3t.LIZ(new ALambdaS8S0000200_39(j2, j4, 0));
                    if (j5 >= ((Number) DonationFrequencyController.LJI.getValue()).longValue()) {
                        return true;
                    }
                    return false;
                }
                if (j <= ((Number) DonationFrequencyController.LIZLLL.getValue()).longValue()) {
                    return true;
                }
                C439140H3t.LIZ(new ALambdaS8S0000200_39(j2, j4, 1));
                if (j5 >= ((Number) DonationFrequencyController.LJ.getValue()).longValue()) {
                    return true;
                }
                return false;
            }
            LJ().storeLong("donation_last_time", Long.MAX_VALUE);
            LJ().storeLong("base_line_time", Long.MAX_VALUE);
            LJ().storeLong("card_show_last_time", Long.MAX_VALUE);
        }
        return true;
    }

    @Override // X.C13EY
    public final void LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Task.callInBackground(new ACallableS427S0100000_40(uri, 33));
    }
}
